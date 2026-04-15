// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

import net.minecraft.world.gen.ChunkProviderServer;
import java.util.Random;
import mekanism.common.multiblock.MultiblockManager;
import mekanism.common.frequency.FrequencyManager;
import net.minecraft.world.World;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.LinkedList;
import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import net.minecraft.util.math.ChunkPos;
import java.util.Queue;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;

public class CommonWorldTickHandler
{
    private static final long maximumDeltaTimeNanoSecs = 16000000L;
    private Int2ObjectMap<Queue<ChunkPos>> chunkRegenMap;
    
    public void addRegenChunk(final int dimensionId, final ChunkPos chunkCoord) {
        if (this.chunkRegenMap == null) {
            this.chunkRegenMap = (Int2ObjectMap<Queue<ChunkPos>>)new Int2ObjectArrayMap();
        }
        if (!this.chunkRegenMap.containsKey(dimensionId)) {
            final LinkedList<ChunkPos> list = new LinkedList<ChunkPos>();
            list.add(chunkCoord);
            this.chunkRegenMap.put(dimensionId, (Object)list);
        }
        else if (!((Queue)this.chunkRegenMap.get(dimensionId)).contains(chunkCoord)) {
            ((Queue)this.chunkRegenMap.get(dimensionId)).add(chunkCoord);
        }
    }
    
    public void resetRegenChunks() {
        if (this.chunkRegenMap != null) {
            this.chunkRegenMap.clear();
        }
    }
    
    @SubscribeEvent
    public void onTick(final TickEvent.WorldTickEvent event) {
        if (event.side == Side.SERVER) {
            if (event.phase == TickEvent.Phase.START) {
                this.tickStart(event.world);
            }
            else if (event.phase == TickEvent.Phase.END) {
                this.tickEnd(event.world);
            }
        }
    }
    
    public void tickStart(final World world) {
        if (!world.field_72995_K && !FrequencyManager.loaded) {
            FrequencyManager.load(world);
        }
    }
    
    public void tickEnd(final World world) {
        if (!world.field_72995_K) {
            MultiblockManager.tick(world);
            FrequencyManager.tick(world);
            if (this.chunkRegenMap == null) {
                return;
            }
            final int dimensionId = world.field_73011_w.getDimension();
            if (this.chunkRegenMap.containsKey(dimensionId)) {
                final Queue<ChunkPos> chunksToGen = (Queue<ChunkPos>)this.chunkRegenMap.get(dimensionId);
                final long startTime = System.nanoTime();
                while (System.nanoTime() - startTime < 16000000L && !chunksToGen.isEmpty()) {
                    final ChunkPos nextChunk = chunksToGen.poll();
                    if (nextChunk == null) {
                        break;
                    }
                    final Random fmlRandom = new Random(world.func_72905_C());
                    final long xSeed = fmlRandom.nextLong() >> 3;
                    final long zSeed = fmlRandom.nextLong() >> 3;
                    fmlRandom.setSeed(xSeed * nextChunk.field_77276_a + zSeed * nextChunk.field_77275_b ^ world.func_72905_C());
                    Mekanism.genHandler.generate(fmlRandom, nextChunk.field_77276_a, nextChunk.field_77275_b, world, ((ChunkProviderServer)world.func_72863_F()).field_186029_c, world.func_72863_F());
                    Mekanism.logger.info("Regenerating ores at chunk " + nextChunk);
                }
                if (chunksToGen.isEmpty()) {
                    this.chunkRegenMap.remove(dimensionId);
                }
            }
        }
    }
}
