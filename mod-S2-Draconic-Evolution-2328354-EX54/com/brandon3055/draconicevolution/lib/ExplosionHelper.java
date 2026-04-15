// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.lib;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.brandon3055.draconicevolution.DraconicEvolution;
import com.brandon3055.draconicevolution.network.PacketExplosionFX;
import net.minecraft.block.BlockFalling;
import gnu.trove.iterator.hash.TObjectHashIterator;
import net.minecraft.network.play.server.SPacketChunkData;
import java.util.Iterator;
import net.minecraft.server.MinecraftServer;
import net.minecraft.init.Blocks;
import com.brandon3055.brandonscore.handlers.IProcess;
import com.brandon3055.brandonscore.handlers.ProcessHandler;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.chunk.storage.ExtendedBlockStorage;
import net.minecraft.server.management.PlayerChunkMapEntry;
import net.minecraft.server.management.PlayerChunkMap;
import net.minecraft.network.Packet;
import net.minecraft.world.World;
import net.minecraft.network.play.server.SPacketBlockChange;
import java.util.Collection;
import java.util.LinkedList;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.ChunkPos;
import java.util.HashMap;
import java.util.HashSet;
import net.minecraft.world.chunk.Chunk;
import gnu.trove.set.hash.THashSet;
import com.brandon3055.brandonscore.lib.ShortPos;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;

public class ExplosionHelper
{
    private final WorldServer serverWorld;
    private BlockPos start;
    private ShortPos shortPos;
    private THashSet<Chunk> modifiedChunks;
    private HashSet<Integer> blocksToUpdate;
    private HashSet<Integer> tilesToRemove;
    private HashMap<ChunkPos, Chunk> chunkCache;
    private static final IBlockState AIR;
    public LinkedList<HashSet<Integer>> toRemove;
    
    public ExplosionHelper(final WorldServer serverWorld, final BlockPos start, final ShortPos shortPos) {
        this.modifiedChunks = (THashSet<Chunk>)new THashSet();
        this.blocksToUpdate = new HashSet<Integer>();
        this.tilesToRemove = new HashSet<Integer>();
        this.chunkCache = new HashMap<ChunkPos, Chunk>();
        this.toRemove = new LinkedList<HashSet<Integer>>();
        this.serverWorld = serverWorld;
        this.start = start;
        this.shortPos = shortPos;
    }
    
    public void setBlocksForRemoval(final LinkedList<HashSet<Integer>> list) {
        this.toRemove = list;
    }
    
    public void addBlocksForUpdate(final Collection<Integer> blocksToUpdate) {
        this.blocksToUpdate.addAll((Collection<?>)blocksToUpdate);
    }
    
    private void removeBlock(final BlockPos pos) {
        final Chunk chunk = this.getChunk(pos);
        final IBlockState oldState = chunk.func_177435_g(pos);
        if (oldState.func_177230_c().hasTileEntity(oldState)) {
            this.serverWorld.func_175698_g(pos);
            final PlayerChunkMap playerChunkMap = this.serverWorld.func_184164_w();
            if (playerChunkMap != null) {
                final PlayerChunkMapEntry watcher = playerChunkMap.func_187301_b(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4);
                if (watcher != null) {
                    watcher.func_187267_a((Packet)new SPacketBlockChange((World)this.serverWorld, pos));
                }
            }
            return;
        }
        final ExtendedBlockStorage storage = this.getBlockStorage(pos);
        if (storage != null) {
            storage.func_177484_a(pos.func_177958_n() & 0xF, pos.func_177956_o() & 0xF, pos.func_177952_p() & 0xF, ExplosionHelper.AIR);
        }
        this.setChunkModified(pos);
    }
    
    public void setChunkModified(final BlockPos blockPos) {
        final Chunk chunk = this.getChunk(blockPos);
        this.setChunkModified(chunk);
    }
    
    public void setChunkModified(final Chunk chunk) {
        this.modifiedChunks.add((Object)chunk);
    }
    
    private Chunk getChunk(final BlockPos pos) {
        final ChunkPos cp = new ChunkPos(pos);
        if (!this.chunkCache.containsKey(cp)) {
            this.chunkCache.put(cp, this.serverWorld.func_72964_e(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4));
        }
        return this.chunkCache.get(cp);
    }
    
    private boolean hasBlockStorage(final BlockPos pos) {
        final Chunk chunk = this.getChunk(pos);
        return chunk.field_76652_q[pos.func_177956_o() >> 4] != null;
    }
    
    private ExtendedBlockStorage getBlockStorage(final BlockPos pos) {
        final Chunk chunk = this.getChunk(pos);
        return chunk.field_76652_q[pos.func_177956_o() >> 4];
    }
    
    private void setRecalcPrecipitationHeightMap(final BlockPos pos) {
        final Chunk chunk = this.getChunk(pos);
        final int i = (pos.func_177952_p() & 0xF) << 4 | (pos.func_177958_n() & 0xF);
        if (pos.func_177956_o() >= chunk.field_76638_b[i] - 1) {
            chunk.field_76638_b[i] = -999;
        }
    }
    
    private void fireBlockBreak(final BlockPos pos, final IBlockState oldState) {
        oldState.func_177230_c().func_180663_b((World)this.serverWorld, pos, oldState);
    }
    
    private void removeTileEntity(final BlockPos pos) {
        final Chunk chunk = this.getChunk(pos);
        final TileEntity tileEntity = chunk.func_177424_a(pos, Chunk.EnumCreateEntityType.CHECK);
        if (tileEntity != null) {
            this.serverWorld.func_175713_t(pos);
        }
    }
    
    public void finish() {
        LogHelper.dev((Object)"EH: finish");
        final RemovalProcess process = new RemovalProcess(this);
        ProcessHandler.addProcess((IProcess)process);
    }
    
    public boolean isAirBlock(final BlockPos pos) {
        return this.serverWorld.func_175623_d(pos);
    }
    
    public IBlockState getBlockState(final BlockPos pos) {
        final ExtendedBlockStorage storage = this.getBlockStorage(pos);
        if (storage == null) {
            return Blocks.field_150350_a.func_176223_P();
        }
        return storage.func_177485_a(pos.func_177958_n() & 0xF, pos.func_177956_o() & 0xF, pos.func_177952_p() & 0xF);
    }
    
    static {
        AIR = Blocks.field_150350_a.func_176223_P();
    }
    
    private static class RemovalProcess implements IProcess
    {
        public boolean isDead;
        private ExplosionHelper helper;
        int index;
        private MinecraftServer server;
        
        public RemovalProcess(final ExplosionHelper helper) {
            this.isDead = false;
            this.index = 0;
            this.helper = helper;
            this.server = helper.serverWorld.func_73046_m();
        }
        
        public void updateProcess() {
            this.server.field_175591_ab = MinecraftServer.func_130071_aq();
            while (MinecraftServer.func_130071_aq() - this.server.field_175591_ab < 50L && this.helper.toRemove.size() > 0) {
                LogHelper.dev((Object)("Processing chunks at rad: " + this.index));
                final HashSet<Integer> set = this.helper.toRemove.removeFirst();
                for (final int pos : set) {
                    this.helper.removeBlock(this.helper.shortPos.getActualPos(pos));
                }
                ++this.index;
            }
            this.finishChunks();
            if (this.helper.toRemove.isEmpty()) {
                this.isDead = true;
                this.updateBlocks();
            }
        }
        
        public void finishChunks() {
            final PlayerChunkMap playerChunkMap = this.helper.serverWorld.func_184164_w();
            if (playerChunkMap == null) {
                return;
            }
            for (final Chunk chunk : this.helper.modifiedChunks) {
                chunk.func_177427_f(true);
                chunk.func_76603_b();
                final PlayerChunkMapEntry watcher = playerChunkMap.func_187301_b(chunk.field_76635_g, chunk.field_76647_h);
                if (watcher != null) {
                    watcher.func_187267_a((Packet)new SPacketChunkData(chunk, 65535));
                }
            }
            this.helper.modifiedChunks.clear();
        }
        
        private void updateBlocks() {
            LogHelper.startTimer("Updating Blocks");
            try {
                LogHelper.dev((Object)("Updating " + this.helper.blocksToUpdate.size() + " Blocks"));
                BlockFalling.field_149832_M = true;
                for (final int pos : this.helper.blocksToUpdate) {
                    final IBlockState state = this.helper.serverWorld.func_180495_p(this.helper.shortPos.getActualPos(pos));
                    if (state.func_177230_c() instanceof BlockFalling) {
                        state.func_177230_c().func_180650_b((World)this.helper.serverWorld, this.helper.shortPos.getActualPos(pos), state, this.helper.serverWorld.field_73012_v);
                    }
                    state.func_189546_a((World)this.helper.serverWorld, this.helper.shortPos.getActualPos(pos), Blocks.field_150350_a, this.helper.shortPos.getActualPos(pos).func_177984_a());
                }
            }
            catch (final Throwable e) {
                e.printStackTrace();
            }
            LogHelper.stopTimer();
            BlockFalling.field_149832_M = false;
            final PacketExplosionFX packet = new PacketExplosionFX(this.helper.start, 0, true);
            DraconicEvolution.network.sendToAllAround((IMessage)packet, new NetworkRegistry.TargetPoint(this.helper.serverWorld.field_73011_w.getDimension(), (double)this.helper.start.func_177958_n(), (double)this.helper.start.func_177956_o(), (double)this.helper.start.func_177952_p(), 500.0));
        }
        
        public boolean isDead() {
            return this.isDead;
        }
    }
}
