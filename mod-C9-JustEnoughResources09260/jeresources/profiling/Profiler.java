// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.profiling;

import java.util.Iterator;
import java.util.Map;
import jeresources.json.ProfilingAdapter;
import java.util.HashMap;
import net.minecraft.world.WorldServer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.client.Minecraft;
import jeresources.config.Settings;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.entity.Entity;
import net.minecraftforge.common.DimensionManager;
import jeresources.util.LogHelper;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.command.ICommandSender;
import java.util.concurrent.ConcurrentMap;

public class Profiler implements Runnable
{
    private final ConcurrentMap<Integer, ProfiledDimensionData> allDimensionData;
    private final ProfilingTimer timer;
    private final ICommandSender sender;
    private final ProfilingBlacklist blacklist;
    private final int chunkCount;
    private final boolean allWorlds;
    private ProfilingExecutor currentExecutor;
    private static Profiler currentProfiler;
    
    private Profiler(final ICommandSender sender, final int chunkCount, final boolean allWorlds) {
        this.sender = sender;
        this.allDimensionData = new ConcurrentHashMap<Integer, ProfiledDimensionData>();
        this.chunkCount = chunkCount;
        this.timer = new ProfilingTimer(sender, chunkCount);
        this.allWorlds = allWorlds;
        this.blacklist = new ProfilingBlacklist();
    }
    
    @Override
    public void run() {
        LogHelper.warn("There will be messages about world gen lag during the profiling, you can ignore these as that is what you get when profiling.", new Object[0]);
        if (!this.allWorlds) {
            final Entity sendEnt = this.sender.func_174793_f();
            final int dimId = sendEnt.field_71093_bK;
            this.profileWorld(dimId);
        }
        else {
            for (final Integer dimId2 : DimensionManager.getStaticDimensionIDs()) {
                this.profileWorld(dimId2);
            }
        }
        this.writeData();
        this.timer.complete();
    }
    
    private void profileWorld(final int dimId) {
        WorldServer world = DimensionManager.getWorld(dimId);
        if (world == null) {
            DimensionManager.initDimension(dimId);
            world = DimensionManager.getWorld(dimId);
        }
        if (world == null) {
            final String msg = "Unable to profile dimension " + dimId + ".  There is no world for it.";
            LogHelper.error(msg, new Object[0]);
            this.sender.func_145747_a((ITextComponent)new TextComponentString(msg));
            return;
        }
        final WorldServer worldServer = world;
        String msg = "Inspecting dimension " + dimId + ": " + worldServer.field_73011_w.func_186058_p().func_186065_b() + ". ";
        this.sender.func_145747_a((ITextComponent)new TextComponentString(msg));
        msg = msg + "The world thinks it is dimension " + worldServer.field_73011_w.getDimension() + ".";
        LogHelper.info(msg, new Object[0]);
        if (Settings.excludedDimensions.contains(dimId)) {
            msg = "Skipped dimension " + dimId + " during profiling";
            LogHelper.info(msg, new Object[0]);
            this.sender.func_145747_a((ITextComponent)new TextComponentString(msg));
            return;
        }
        final ProfilingExecutor executor = new ProfilingExecutor(this);
        this.currentExecutor = executor;
        this.allDimensionData.put(dimId, new ProfiledDimensionData());
        final DummyWorld dummyWorld = new DummyWorld(worldServer);
        dummyWorld.func_175643_b();
        final ChunkGetter chunkGetter = new ChunkGetter(this.chunkCount, dummyWorld, executor);
        worldServer.func_152344_a((Runnable)chunkGetter);
        executor.awaitTermination();
        this.currentExecutor = null;
        dummyWorld.clearChunks();
        DimensionManager.setWorld(dimId, worldServer, (MinecraftServer)Minecraft.func_71410_x().func_71401_C());
    }
    
    public ProfilingTimer getTimer() {
        return this.timer;
    }
    
    public ProfilingBlacklist getBlacklist() {
        return this.blacklist;
    }
    
    public ConcurrentMap<Integer, ProfiledDimensionData> getAllDimensionData() {
        return this.allDimensionData;
    }
    
    private void writeData() {
        final Map<Integer, ProfilingAdapter.DimensionData> allData = new HashMap<Integer, ProfilingAdapter.DimensionData>();
        for (final Integer dim : this.allDimensionData.keySet()) {
            final ProfiledDimensionData profiledData = this.allDimensionData.get(dim);
            final ProfilingAdapter.DimensionData data = new ProfilingAdapter.DimensionData();
            data.dropsMap = profiledData.dropsMap;
            data.silkTouchMap = profiledData.silkTouchMap;
            for (final Map.Entry<String, Integer[]> entry : profiledData.distributionMap.entrySet()) {
                final Float[] array = new Float[256];
                for (int i = 0; i < 256; ++i) {
                    array[i] = entry.getValue()[i] * 1.0f / this.timer.getBlocksPerLayer(dim);
                }
                data.distribution.put(entry.getKey(), array);
            }
            allData.put(dim, data);
        }
        ProfilingAdapter.write(allData);
    }
    
    public static boolean init(final ICommandSender sender, final int chunks, final boolean allWorlds) {
        if (Profiler.currentProfiler != null && !Profiler.currentProfiler.timer.isCompleted()) {
            return false;
        }
        Profiler.currentProfiler = new Profiler(sender, chunks, allWorlds);
        new Thread(Profiler.currentProfiler).start();
        return true;
    }
    
    public static boolean stop() {
        if (Profiler.currentProfiler == null || Profiler.currentProfiler.timer.isCompleted()) {
            return false;
        }
        if (Profiler.currentProfiler.currentExecutor != null) {
            Profiler.currentProfiler.currentExecutor.shutdownNow();
        }
        Profiler.currentProfiler.writeData();
        return true;
    }
}
