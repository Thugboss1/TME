// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.world;

import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.world.World;
import java.util.Random;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraft.util.math.ChunkPos;
import java.util.ArrayDeque;
import gnu.trove.map.hash.TIntObjectHashMap;

public class WorldTickHandler
{
    public static TIntObjectHashMap<ArrayDeque<ChunkPos>> chunksToGen;
    private int tick;
    
    public WorldTickHandler() {
        this.tick = 0;
    }
    
    @SubscribeEvent
    public void tickEnd(final TickEvent.WorldTickEvent event) {
        if (event.side != Side.SERVER) {
            return;
        }
        final World world = event.world;
        final int dimension = event.world.field_73011_w.getDimension();
        if (event.phase == TickEvent.Phase.END) {
            final ArrayDeque<ChunkPos> chunks = (ArrayDeque<ChunkPos>)WorldTickHandler.chunksToGen.get(dimension);
            if (chunks != null && chunks.size() > 0) {
                final ChunkPos chunkPos = chunks.pollFirst();
                if (this.tick++ % 20 == 0) {
                    LogHelper.dev((Object)("Retroactively adding ore to {dim: " + dimension + ", chunkPos: " + chunkPos.toString() + ", chunksToGo: " + chunks.size() + "}"));
                }
                final long worldSeed = world.func_72905_C();
                final Random rand = new Random(worldSeed);
                final long xSeed = rand.nextLong() >> 3;
                final long zSeed = rand.nextLong() >> 3;
                rand.setSeed(xSeed * chunkPos.field_77276_a + zSeed * chunkPos.field_77275_b ^ worldSeed);
                DEWorldGenHandler.instance.addOreGen(rand, chunkPos.field_77276_a, chunkPos.field_77275_b, world);
                DEWorldGenHandler.instance.retroGenComplete(dimension, chunkPos.field_77276_a, chunkPos.field_77275_b);
                WorldTickHandler.chunksToGen.put(dimension, (Object)chunks);
            }
            else if (chunks != null) {
                WorldTickHandler.chunksToGen.remove(dimension);
            }
        }
    }
    
    @SubscribeEvent
    public void worldUnload(final WorldEvent.Unload event) {
        if (WorldTickHandler.chunksToGen.containsKey(event.getWorld().field_73011_w.getDimension())) {
            ((ArrayDeque)WorldTickHandler.chunksToGen.get(event.getWorld().field_73011_w.getDimension())).clear();
        }
    }
    
    static {
        WorldTickHandler.chunksToGen = (TIntObjectHashMap<ArrayDeque<ChunkPos>>)new TIntObjectHashMap();
    }
}
