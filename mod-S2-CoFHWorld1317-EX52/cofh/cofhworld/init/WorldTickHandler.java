// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.init;

import net.minecraft.nbt.NBTTagList;
import gnu.trove.set.hash.THashSet;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.world.World;
import java.util.Random;
import cofh.cofhworld.CoFHWorld;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import cofh.cofhworld.util.ChunkCoord;
import java.util.ArrayDeque;
import gnu.trove.map.hash.TIntObjectHashMap;

public class WorldTickHandler
{
    public static final WorldTickHandler INSTANCE;
    public static TIntObjectHashMap<ArrayDeque<RetroChunkCoord>> chunksToGen;
    public static TIntObjectHashMap<ArrayDeque<ChunkCoord>> chunksToPreGen;
    private static byte pregenC;
    private static byte retroC;
    
    @SubscribeEvent
    public void tickEnd(final TickEvent.WorldTickEvent event) {
        if (event.side != Side.SERVER) {
            return;
        }
        final World world = event.world;
        final int dim = world.field_73011_w.getDimension();
        if (event.phase == TickEvent.Phase.END) {
            final ArrayDeque<RetroChunkCoord> chunks = (ArrayDeque<RetroChunkCoord>)WorldTickHandler.chunksToGen.get(dim);
            if (chunks != null && chunks.size() > 0) {
                final RetroChunkCoord r = chunks.pollFirst();
                final ChunkCoord c = r.coord;
                final byte retroC = WorldTickHandler.retroC;
                WorldTickHandler.retroC = (byte)(retroC + 1);
                if (retroC == 0 || chunks.size() < 3) {
                    CoFHWorld.log.info("Retro-Generating " + c.toString() + ".");
                }
                else {
                    CoFHWorld.log.debug("Retro-Generating " + c.toString() + ".");
                }
                WorldTickHandler.retroC &= 0x1F;
                final long worldSeed = world.func_72905_C();
                final Random rand = new Random(worldSeed);
                final long xSeed = rand.nextLong() >> 3;
                final long zSeed = rand.nextLong() >> 3;
                rand.setSeed(xSeed * c.chunkX + zSeed * c.chunkZ ^ worldSeed);
                WorldHandler.INSTANCE.generateWorld(rand, r, world, false);
                WorldTickHandler.chunksToGen.put(dim, (Object)chunks);
            }
            else if (chunks != null) {
                WorldTickHandler.chunksToGen.remove(dim);
            }
        }
        else {
            final ArrayDeque<ChunkCoord> chunks2 = (ArrayDeque<ChunkCoord>)WorldTickHandler.chunksToPreGen.get(dim);
            if (chunks2 != null && chunks2.size() > 0) {
                final ChunkCoord c2 = chunks2.pollFirst();
                final byte pregenC = WorldTickHandler.pregenC;
                WorldTickHandler.pregenC = (byte)(pregenC + 1);
                if (pregenC == 0 || chunks2.size() < 5) {
                    CoFHWorld.log.info("Pre-Generating " + c2.toString() + ".");
                }
                else {
                    CoFHWorld.log.debug("Pre-Generating " + c2.toString() + ".");
                }
                WorldTickHandler.pregenC &= 0x1F;
                world.func_72964_e(c2.chunkX, c2.chunkZ);
            }
            else if (chunks2 != null) {
                WorldTickHandler.chunksToPreGen.remove(dim);
            }
        }
    }
    
    static {
        INSTANCE = new WorldTickHandler();
        WorldTickHandler.chunksToGen = (TIntObjectHashMap<ArrayDeque<RetroChunkCoord>>)new TIntObjectHashMap();
        WorldTickHandler.chunksToPreGen = (TIntObjectHashMap<ArrayDeque<ChunkCoord>>)new TIntObjectHashMap();
    }
    
    public static class RetroChunkCoord
    {
        private static final THashSet<String> emptySet;
        public final ChunkCoord coord;
        public final THashSet<String> generatedFeatures;
        
        public RetroChunkCoord(final ChunkCoord pos, final NBTTagList features) {
            this.coord = pos;
            if (features == null) {
                this.generatedFeatures = RetroChunkCoord.emptySet;
            }
            else {
                int i = 0;
                final int e = features.func_74745_c();
                this.generatedFeatures = (THashSet<String>)new THashSet(e);
                while (i < e) {
                    this.generatedFeatures.add((Object)features.func_150307_f(i));
                    ++i;
                }
            }
        }
        
        @Override
        public boolean equals(final Object o) {
            if (o instanceof RetroChunkCoord) {
                return ((RetroChunkCoord)o).coord.equals(this.coord);
            }
            return o instanceof ChunkCoord && o.equals(this.coord);
        }
        
        @Override
        public int hashCode() {
            return this.coord.hashCode();
        }
        
        static {
            emptySet = new THashSet(0);
        }
    }
}
