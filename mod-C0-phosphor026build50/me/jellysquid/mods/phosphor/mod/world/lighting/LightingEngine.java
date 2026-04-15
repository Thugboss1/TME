// 
// Decompiled by Procyon v0.6.0
// 

package me.jellysquid.mods.phosphor.mod.world.lighting;

import net.minecraft.util.math.Vec3i;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.MathHelper;
import net.minecraft.world.IBlockAccess;
import me.jellysquid.mods.phosphor.api.IChunkLighting;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.block.state.IBlockState;
import me.jellysquid.mods.phosphor.mod.PhosphorMod;
import me.jellysquid.mods.phosphor.mixins.plugins.LightingEnginePlugin;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.world.EnumSkyBlock;
import java.util.concurrent.locks.ReentrantLock;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.util.math.BlockPos;
import me.jellysquid.mods.phosphor.mod.collections.PooledLongQueue;
import net.minecraft.profiler.Profiler;
import net.minecraft.world.World;
import me.jellysquid.mods.phosphor.api.ILightingEngine;

public class LightingEngine implements ILightingEngine
{
    private static final int MAX_SCHEDULED_COUNT = 4194304;
    private static final int MAX_LIGHT = 15;
    private final Thread ownedThread;
    private final World world;
    private final Profiler profiler;
    private final PooledLongQueue[] queuedLightUpdates;
    private final PooledLongQueue[] queuedDarkenings;
    private final PooledLongQueue[] queuedBrightenings;
    private final PooledLongQueue initialBrightenings;
    private final PooledLongQueue initialDarkenings;
    private boolean updating;
    private static final int lX = 26;
    private static final int lY = 8;
    private static final int lZ = 26;
    private static final int lL = 4;
    private static final int sZ = 0;
    private static final int sX = 26;
    private static final int sY = 52;
    private static final int sL = 60;
    private static final long mX = 67108863L;
    private static final long mY = 255L;
    private static final long mZ = 67108863L;
    private static final long mL = 15L;
    private static final long mPos = 1152921504606846975L;
    private static final long yCheck = 1152921504606846976L;
    private static final long[] neighborShifts;
    private static final long mChunk = 4503598620737520L;
    private final BlockPos.MutableBlockPos curPos;
    private Chunk curChunk;
    private long curChunkIdentifier;
    private long curData;
    private boolean isNeighborDataValid;
    private final NeighborInfo[] neighborInfos;
    private PooledLongQueue.LongQueueIterator queueIt;
    private final ReentrantLock lock;
    private static int ITEMS_PROCESSED;
    private static int CHUNKS_FETCHED;
    
    public LightingEngine(final World world) {
        this.ownedThread = Thread.currentThread();
        this.queuedLightUpdates = new PooledLongQueue[EnumSkyBlock.values().length];
        this.queuedDarkenings = new PooledLongQueue[16];
        this.queuedBrightenings = new PooledLongQueue[16];
        this.updating = false;
        this.curPos = new BlockPos.MutableBlockPos();
        this.isNeighborDataValid = false;
        this.neighborInfos = new NeighborInfo[6];
        this.lock = new ReentrantLock();
        this.world = world;
        this.profiler = world.field_72984_F;
        final PooledLongQueue.Pool pool = new PooledLongQueue.Pool();
        this.initialBrightenings = new PooledLongQueue(pool);
        this.initialDarkenings = new PooledLongQueue(pool);
        for (int i = 0; i < EnumSkyBlock.values().length; ++i) {
            this.queuedLightUpdates[i] = new PooledLongQueue(pool);
        }
        for (int i = 0; i < this.queuedDarkenings.length; ++i) {
            this.queuedDarkenings[i] = new PooledLongQueue(pool);
        }
        for (int i = 0; i < this.queuedBrightenings.length; ++i) {
            this.queuedBrightenings[i] = new PooledLongQueue(pool);
        }
        for (int i = 0; i < this.neighborInfos.length; ++i) {
            this.neighborInfos[i] = new NeighborInfo();
        }
    }
    
    @Override
    public void scheduleLightUpdate(final EnumSkyBlock lightType, final BlockPos pos) {
        this.acquireLock();
        try {
            this.scheduleLightUpdate(lightType, encodeWorldCoord(pos));
        }
        finally {
            this.releaseLock();
        }
    }
    
    private void scheduleLightUpdate(final EnumSkyBlock lightType, final long pos) {
        final PooledLongQueue queue = this.queuedLightUpdates[lightType.ordinal()];
        queue.add(pos);
        if (queue.size() >= 4194304) {
            this.processLightUpdatesForType(lightType);
        }
    }
    
    @Override
    public void processLightUpdates() {
        this.processLightUpdatesForType(EnumSkyBlock.SKY);
        this.processLightUpdatesForType(EnumSkyBlock.BLOCK);
    }
    
    @Override
    public void processLightUpdatesForType(final EnumSkyBlock lightType) {
        if (this.world.field_72995_K && !this.isCallingFromMainThread()) {
            return;
        }
        final PooledLongQueue queue = this.queuedLightUpdates[lightType.ordinal()];
        if (queue.isEmpty()) {
            return;
        }
        this.acquireLock();
        try {
            this.processLightUpdatesForTypeInner(lightType, queue);
        }
        finally {
            this.releaseLock();
        }
    }
    
    @SideOnly(Side.CLIENT)
    private boolean isCallingFromMainThread() {
        return Minecraft.func_71410_x().func_152345_ab();
    }
    
    private void acquireLock() {
        if (!this.lock.tryLock()) {
            if (LightingEnginePlugin.ENABLE_ILLEGAL_THREAD_ACCESS_WARNINGS) {
                final Thread current = Thread.currentThread();
                if (current != this.ownedThread) {
                    final IllegalAccessException e = new IllegalAccessException(String.format("World is owned by '%s' (ID: %s), but was accessed from thread '%s' (ID: %s)", this.ownedThread.getName(), this.ownedThread.getId(), current.getName(), current.getId()));
                    PhosphorMod.LOGGER.warn("Something (likely another mod) has attempted to modify the world's state from the wrong thread!\nThis is *bad practice* and can cause severe issues in your game. Phosphor has done as best as it can to mitigate this violation, but it may negatively impact performance or introduce stalls.\nIn a future release, this violation may result in a hard crash instead of the current soft warning. You should report this issue to our issue tracker with the following stacktrace information.\n(If you are aware you have misbehaving mods and cannot resolve this issue, you can safely disable this warning by setting `enable_illegal_thread_access_warnings` to `false` in Phosphor's configuration file for the time being.)", (Throwable)e);
                }
            }
            this.lock.lock();
        }
    }
    
    private void releaseLock() {
        this.lock.unlock();
    }
    
    private void processLightUpdatesForTypeInner(final EnumSkyBlock lightType, final PooledLongQueue queue) {
        if (this.updating) {
            throw new IllegalStateException("Already processing updates!");
        }
        this.updating = true;
        this.curChunkIdentifier = -1L;
        this.profiler.func_76320_a("lighting");
        this.profiler.func_76320_a("checking");
        this.queueIt = queue.iterator();
        while (this.nextItem()) {
            if (this.curChunk == null) {
                continue;
            }
            final int oldLight = this.getCursorCachedLight(lightType);
            final int newLight = this.calculateNewLightFromCursor(lightType);
            if (oldLight < newLight) {
                this.initialBrightenings.add((long)newLight << 60 | this.curData);
            }
            else {
                if (oldLight <= newLight) {
                    continue;
                }
                this.initialDarkenings.add(this.curData);
            }
        }
        this.queueIt = this.initialBrightenings.iterator();
        while (this.nextItem()) {
            final int newLight2 = (int)(this.curData >> 60 & 0xFL);
            if (newLight2 > this.getCursorCachedLight(lightType)) {
                this.enqueueBrightening((BlockPos)this.curPos, this.curData & 0xFFFFFFFFFFFFFFFL, newLight2, this.curChunk, lightType);
            }
        }
        this.queueIt = this.initialDarkenings.iterator();
        while (this.nextItem()) {
            final int oldLight = this.getCursorCachedLight(lightType);
            if (oldLight != 0) {
                this.enqueueDarkening((BlockPos)this.curPos, this.curData, oldLight, this.curChunk, lightType);
            }
        }
        this.profiler.func_76319_b();
        for (int curLight = 15; curLight >= 0; --curLight) {
            this.profiler.func_76320_a("darkening");
            this.queueIt = this.queuedDarkenings[curLight].iterator();
            while (this.nextItem()) {
                if (this.getCursorCachedLight(lightType) >= curLight) {
                    continue;
                }
                final IBlockState state = LightingEngineHelpers.posToState((BlockPos)this.curPos, this.curChunk);
                final int luminosity = this.getCursorLuminosity(state, lightType);
                int opacity;
                if (luminosity >= 14) {
                    opacity = 1;
                }
                else {
                    opacity = this.getPosOpacity((BlockPos)this.curPos, state);
                }
                if (this.calculateNewLightFromCursor(luminosity, opacity, lightType) < curLight) {
                    int newLight3 = luminosity;
                    this.fetchNeighborDataFromCursor(lightType);
                    for (final NeighborInfo info : this.neighborInfos) {
                        final Chunk nChunk = info.chunk;
                        if (nChunk != null) {
                            final int nLight = info.light;
                            if (nLight != 0) {
                                final BlockPos.MutableBlockPos nPos = info.pos;
                                if (curLight - this.getPosOpacity((BlockPos)nPos, LightingEngineHelpers.posToState((BlockPos)nPos, info.section)) >= nLight) {
                                    this.enqueueDarkening((BlockPos)nPos, info.key, nLight, nChunk, lightType);
                                }
                                else {
                                    newLight3 = Math.max(newLight3, nLight - opacity);
                                }
                            }
                        }
                    }
                    this.enqueueBrighteningFromCursor(newLight3, lightType);
                }
                else {
                    this.enqueueBrighteningFromCursor(curLight, lightType);
                }
            }
            this.profiler.func_76318_c("brightening");
            this.queueIt = this.queuedBrightenings[curLight].iterator();
            while (this.nextItem()) {
                final int oldLight2 = this.getCursorCachedLight(lightType);
                if (oldLight2 == curLight) {
                    this.world.func_175679_n((BlockPos)this.curPos);
                    if (curLight <= 1) {
                        continue;
                    }
                    this.spreadLightFromCursor(curLight, lightType);
                }
            }
            this.profiler.func_76319_b();
        }
        this.profiler.func_76319_b();
        this.updating = false;
    }
    
    private void fetchNeighborDataFromCursor(final EnumSkyBlock lightType) {
        if (this.isNeighborDataValid) {
            return;
        }
        this.isNeighborDataValid = true;
        for (int i = 0; i < this.neighborInfos.length; ++i) {
            final NeighborInfo neighborInfo;
            final NeighborInfo info = neighborInfo = this.neighborInfos[i];
            final long key = this.curData + LightingEngine.neighborShifts[i];
            neighborInfo.key = key;
            final long nLongPos = key;
            if ((nLongPos & 0x1000000000000000L) != 0x0L) {
                info.chunk = null;
                info.section = null;
            }
            else {
                final BlockPos.MutableBlockPos nPos = decodeWorldCoord(info.pos, nLongPos);
                Chunk nChunk;
                if ((nLongPos & 0xFFFFFC3FFFFF0L) == this.curChunkIdentifier) {
                    final NeighborInfo neighborInfo2 = info;
                    final Chunk curChunk = this.curChunk;
                    neighborInfo2.chunk = curChunk;
                    nChunk = curChunk;
                }
                else {
                    final NeighborInfo neighborInfo3 = info;
                    final Chunk chunk = this.getChunk((BlockPos)nPos);
                    neighborInfo3.chunk = chunk;
                    nChunk = chunk;
                }
                if (nChunk != null) {
                    final ExtendedBlockStorage nSection = nChunk.func_76587_i()[nPos.func_177956_o() >> 4];
                    info.light = getCachedLightFor(nChunk, nSection, (BlockPos)nPos, lightType);
                    info.section = nSection;
                }
            }
        }
    }
    
    private static int getCachedLightFor(final Chunk chunk, final ExtendedBlockStorage storage, final BlockPos pos, final EnumSkyBlock type) {
        final int i = pos.func_177958_n() & 0xF;
        final int j = pos.func_177956_o();
        final int k = pos.func_177952_p() & 0xF;
        if (storage == Chunk.field_186036_a) {
            if (type == EnumSkyBlock.SKY && chunk.func_177444_d(pos)) {
                return type.field_77198_c;
            }
            return 0;
        }
        else if (type == EnumSkyBlock.SKY) {
            if (!chunk.func_177412_p().field_73011_w.func_191066_m()) {
                return 0;
            }
            return storage.func_76670_c(i, j & 0xF, k);
        }
        else {
            if (type == EnumSkyBlock.BLOCK) {
                return storage.func_76674_d(i, j & 0xF, k);
            }
            return type.field_77198_c;
        }
    }
    
    private int calculateNewLightFromCursor(final EnumSkyBlock lightType) {
        final IBlockState state = LightingEngineHelpers.posToState((BlockPos)this.curPos, this.curChunk);
        final int luminosity = this.getCursorLuminosity(state, lightType);
        int opacity;
        if (luminosity >= 14) {
            opacity = 1;
        }
        else {
            opacity = this.getPosOpacity((BlockPos)this.curPos, state);
        }
        return this.calculateNewLightFromCursor(luminosity, opacity, lightType);
    }
    
    private int calculateNewLightFromCursor(final int luminosity, final int opacity, final EnumSkyBlock lightType) {
        if (luminosity >= 15 - opacity) {
            return luminosity;
        }
        int newLight = luminosity;
        this.fetchNeighborDataFromCursor(lightType);
        for (final NeighborInfo info : this.neighborInfos) {
            if (info.chunk != null) {
                final int nLight = info.light;
                newLight = Math.max(nLight - opacity, newLight);
            }
        }
        return newLight;
    }
    
    private void spreadLightFromCursor(final int curLight, final EnumSkyBlock lightType) {
        this.fetchNeighborDataFromCursor(lightType);
        for (final NeighborInfo info : this.neighborInfos) {
            final Chunk nChunk = info.chunk;
            if (nChunk != null) {
                final int newLight = curLight - this.getPosOpacity((BlockPos)info.pos, LightingEngineHelpers.posToState((BlockPos)info.pos, info.section));
                if (newLight > info.light) {
                    this.enqueueBrightening((BlockPos)info.pos, info.key, newLight, nChunk, lightType);
                }
            }
        }
    }
    
    private void enqueueBrighteningFromCursor(final int newLight, final EnumSkyBlock lightType) {
        this.enqueueBrightening((BlockPos)this.curPos, this.curData, newLight, this.curChunk, lightType);
    }
    
    private void enqueueBrightening(final BlockPos pos, final long longPos, final int newLight, final Chunk chunk, final EnumSkyBlock lightType) {
        this.queuedBrightenings[newLight].add(longPos);
        chunk.func_177431_a(lightType, pos, newLight);
    }
    
    private void enqueueDarkening(final BlockPos pos, final long longPos, final int oldLight, final Chunk chunk, final EnumSkyBlock lightType) {
        this.queuedDarkenings[oldLight].add(longPos);
        chunk.func_177431_a(lightType, pos, 0);
    }
    
    private static BlockPos.MutableBlockPos decodeWorldCoord(final BlockPos.MutableBlockPos pos, final long longPos) {
        final int posX = (int)(longPos >> 26 & 0x3FFFFFFL) - 33554432;
        final int posY = (int)(longPos >> 52 & 0xFFL);
        final int posZ = (int)(longPos >> 0 & 0x3FFFFFFL) - 33554432;
        return pos.func_181079_c(posX, posY, posZ);
    }
    
    private static long encodeWorldCoord(final BlockPos pos) {
        return encodeWorldCoord(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
    }
    
    private static long encodeWorldCoord(final long x, final long y, final long z) {
        return y << 52 | x + 33554432L << 26 | z + 33554432L << 0;
    }
    
    private boolean nextItem() {
        if (!this.queueIt.hasNext()) {
            this.queueIt.finish();
            this.queueIt = null;
            return false;
        }
        this.curData = this.queueIt.next();
        this.isNeighborDataValid = false;
        decodeWorldCoord(this.curPos, this.curData);
        final long chunkIdentifier = this.curData & 0xFFFFFC3FFFFF0L;
        if (this.curChunkIdentifier != chunkIdentifier) {
            this.curChunk = this.getChunk((BlockPos)this.curPos);
            this.curChunkIdentifier = chunkIdentifier;
            ++LightingEngine.CHUNKS_FETCHED;
        }
        ++LightingEngine.ITEMS_PROCESSED;
        return true;
    }
    
    private int getCursorCachedLight(final EnumSkyBlock lightType) {
        return ((IChunkLighting)this.curChunk).getCachedLightFor(lightType, (BlockPos)this.curPos);
    }
    
    private int getCursorLuminosity(final IBlockState state, final EnumSkyBlock lightType) {
        if (lightType != EnumSkyBlock.SKY) {
            return MathHelper.func_76125_a(state.getLightValue((IBlockAccess)this.world, (BlockPos)this.curPos), 0, 15);
        }
        if (this.curChunk.func_177444_d((BlockPos)this.curPos)) {
            return EnumSkyBlock.SKY.field_77198_c;
        }
        return 0;
    }
    
    private int getPosOpacity(final BlockPos pos, final IBlockState state) {
        return MathHelper.func_76125_a(state.getLightOpacity((IBlockAccess)this.world, pos), 1, 15);
    }
    
    private Chunk getChunk(final BlockPos pos) {
        return this.world.func_72863_F().func_186026_b(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4);
    }
    
    static {
        neighborShifts = new long[6];
        for (int i = 0; i < 6; ++i) {
            final Vec3i offset = EnumFacing.field_82609_l[i].func_176730_m();
            LightingEngine.neighborShifts[i] = ((long)offset.func_177956_o() << 52 | (long)offset.func_177958_n() << 26 | (long)offset.func_177952_p() << 0);
        }
        LightingEngine.ITEMS_PROCESSED = 0;
        LightingEngine.CHUNKS_FETCHED = 0;
    }
    
    private static class NeighborInfo
    {
        Chunk chunk;
        ExtendedBlockStorage section;
        int light;
        long key;
        final BlockPos.MutableBlockPos pos;
        
        private NeighborInfo() {
            this.pos = new BlockPos.MutableBlockPos();
        }
    }
}
