// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.profiling;

import net.minecraft.world.border.WorldBorder;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.util.ReportedException;
import jeresources.util.LogHelper;
import java.util.List;
import net.minecraft.world.WorldServer;

public class ChunkGetter implements Runnable
{
    public static final int CHUNKS_PER_RUN = 25;
    private final int maxRunCount;
    private final DummyWorld world;
    private final Runnable runnable;
    private IChunkGetterStrategy strategy;
    private int runCount;
    
    public ChunkGetter(final int chunkCount, final DummyWorld world, final ProfilingExecutor executor) {
        this.maxRunCount = (int)Math.ceil(chunkCount / 25.0f);
        this.world = world;
        this.strategy = new ChunkGetterRandom(world);
        this.runnable = new Runnable() {
            @Override
            public void run() {
                try {
                    if (ChunkGetter.this.getRunCount() < ChunkGetter.this.getMaxRunCount()) {
                        final DummyWorld dummyWorld = ChunkGetter.this.getWorld();
                        List<Chunk> chunks = ChunkGetter.this.strategy.generateChunks(dummyWorld);
                        if (ChunkGetter.this.strategy instanceof ChunkGetterRandom && ChunkGetter.this.areAllChunksEmpty(chunks)) {
                            ChunkGetter.this.strategy = new ChunkGetterOrigin(dummyWorld, chunkCount);
                            chunks = ChunkGetter.this.strategy.generateChunks(dummyWorld);
                        }
                        ChunkGetter.this.runCount++;
                        executor.addChunkProfiler(dummyWorld, chunks);
                        executor.execute(() -> dummyWorld.func_152344_a(ChunkGetter.this.runnable));
                    }
                    else {
                        executor.shutdown();
                    }
                }
                catch (final ReportedException re) {
                    LogHelper.info("Chunk getting failed: " + re.getMessage(), new Object[0]);
                    executor.shutdown();
                }
            }
        };
    }
    
    @Override
    public void run() {
        this.runnable.run();
    }
    
    private DummyWorld getWorld() {
        return this.world;
    }
    
    private int getMaxRunCount() {
        return this.maxRunCount;
    }
    
    private int getRunCount() {
        return this.runCount;
    }
    
    private boolean areAllChunksEmpty(final List<Chunk> chunks) {
        for (final Chunk chunk : chunks) {
            if (chunk.func_76625_h() != 0) {
                return false;
            }
        }
        return true;
    }
    
    private static List<Chunk> centerChunks(final DummyWorld dummyWorld, final int chunkX, final int chunkZ, final int generate_size) {
        final List<Chunk> centerChunks = new ArrayList<Chunk>();
        for (int i = 0; i < generate_size; ++i) {
            for (int j = 0; j < generate_size; ++j) {
                final Chunk chunk = dummyWorld.func_72964_e(chunkX + i, chunkZ + j);
                if (i > 0 && i < generate_size - 1 && j > 0 && j < generate_size - 1) {
                    centerChunks.add(chunk);
                }
            }
        }
        return centerChunks;
    }
    
    private static class ChunkGetterRandom implements IChunkGetterStrategy
    {
        private static final int GENERATE_SIZE;
        private final WorldBorder worldBorder;
        
        public ChunkGetterRandom(final WorldServer world) {
            this.worldBorder = world.func_175723_af();
        }
        
        @Override
        public List<Chunk> generateChunks(final DummyWorld dummyWorld) {
            final int maxChunkPos = this.worldBorder.func_177722_l() / 16 - ChunkGetterRandom.GENERATE_SIZE;
            final int chunkX = dummyWorld.field_73012_v.nextInt(2 * maxChunkPos) - maxChunkPos + (int)this.worldBorder.func_177731_f();
            final int chunkZ = dummyWorld.field_73012_v.nextInt(2 * maxChunkPos) - maxChunkPos + (int)this.worldBorder.func_177721_g();
            return centerChunks(dummyWorld, chunkX, chunkZ, ChunkGetterRandom.GENERATE_SIZE);
        }
        
        static {
            GENERATE_SIZE = (int)Math.ceil(Math.sqrt(25.0)) + 2;
        }
    }
    
    private static class ChunkGetterOrigin implements IChunkGetterStrategy
    {
        private static final int GENERATE_SIZE;
        private final int sideLength;
        private final int minX;
        private final int maxX;
        private int posX;
        private int posZ;
        
        public ChunkGetterOrigin(final WorldServer worldServer, final int chunkCount) {
            this.sideLength = (int)Math.ceil(Math.sqrt(chunkCount));
            final WorldBorder worldBorder = worldServer.func_175723_af();
            this.minX = (int)worldBorder.func_177731_f() - this.sideLength / 2;
            this.maxX = (int)worldBorder.func_177731_f() + this.sideLength / 2;
            this.posX = this.minX;
            this.posZ = (int)worldBorder.func_177721_g() - this.sideLength / 2;
        }
        
        @Override
        public List<Chunk> generateChunks(final DummyWorld dummyWorld) {
            final int chunkX = this.posX;
            final int chunkZ = this.posZ;
            this.posX += ChunkGetterOrigin.GENERATE_SIZE - 1;
            if (this.posX > this.maxX) {
                this.posX = this.minX;
                this.posZ += ChunkGetterOrigin.GENERATE_SIZE - 1;
            }
            return centerChunks(dummyWorld, chunkX, chunkZ, ChunkGetterOrigin.GENERATE_SIZE);
        }
        
        static {
            GENERATE_SIZE = (int)Math.ceil(Math.sqrt(25.0)) + 2;
        }
    }
    
    private interface IChunkGetterStrategy
    {
        List<Chunk> generateChunks(final DummyWorld p0);
    }
}
