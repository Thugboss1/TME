// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.profiling;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.RejectedExecutionException;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ExecutorService;

public class ProfilingExecutor
{
    private final ExecutorService executor;
    private final Profiler profiler;
    
    public ProfilingExecutor(final Profiler profiler) {
        this.profiler = profiler;
        final int processors = Runtime.getRuntime().availableProcessors();
        this.executor = Executors.newFixedThreadPool(processors * 2);
    }
    
    public void addChunkProfiler(final DummyWorld dummyWorld, final List<Chunk> chunks) {
        final int dimId = dummyWorld.field_73011_w.getDimension();
        final ProfiledDimensionData dimensionData = this.profiler.getAllDimensionData().get(dimId);
        this.execute(new ChunkProfiler((World)dummyWorld, chunks, dimensionData, this.profiler.getTimer(), this.profiler.getBlacklist()));
    }
    
    public void execute(final Runnable runnable) {
        try {
            this.executor.execute(runnable);
        }
        catch (final RejectedExecutionException ex) {}
    }
    
    public void shutdown() {
        this.executor.shutdown();
    }
    
    public void shutdownNow() {
        this.executor.shutdownNow();
    }
    
    public void awaitTermination() {
        while (true) {
            try {
                while (!this.executor.awaitTermination(10L, TimeUnit.SECONDS)) {}
            }
            catch (final InterruptedException ex) {
                continue;
            }
            break;
        }
    }
}
