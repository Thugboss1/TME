// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.chunk;

import com.zeitheron.hammercore.world.WorldGenHelper;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.ArrayList;
import net.minecraft.world.WorldServer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.List;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class ChunkloadAPI
{
    private static ChunkPredicate predicate;
    public static List<Long> chunks;
    
    public static void addChunkLoader(final ChunkPredicate.IChunkLoader loader) {
        ChunkloadAPI.predicate = new ChunkPredicate(ChunkloadAPI.predicate, loader);
    }
    
    @SubscribeEvent
    public static void serverTick(final TickEvent.ServerTickEvent e) {
        final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        for (int i = 0; i < ChunkloadAPI.chunks.size(); --i, ++i) {
            final BlockPos pos = BlockPos.func_177969_a((long)ChunkloadAPI.chunks.get(i));
            final int dim = pos.func_177958_n();
            final int x = pos.func_177956_o();
            final int z = pos.func_177952_p();
            final WorldServer ws = server.func_71218_a(dim);
            ws.func_72863_F().func_186025_d(x, z);
            ChunkloadAPI.chunks.remove(i);
        }
        final ArrayList<ChunkPredicate.LoadableChunk> chunks = getForcedChunks();
        for (int j = 0; j < chunks.size(); ++j) {
            final ChunkPredicate.LoadableChunk c = chunks.get(j);
            final WorldServer ws2 = server.func_71218_a(c.dim);
            ws2.func_72863_F().func_186025_d(c.x, c.z);
        }
    }
    
    @SubscribeEvent
    public static void chunkUnload(final ChunkEvent.Unload evt) {
        final Chunk c = evt.getChunk();
        if (shouldBeLoaded(c.func_177412_p(), c.field_76635_g, c.field_76647_h)) {
            final long l = new BlockPos(c.func_177412_p().field_73011_w.getDimension(), c.field_76635_g, c.field_76647_h).func_177986_g();
            if (!ChunkloadAPI.chunks.contains(l)) {
                ChunkloadAPI.chunks.add(l);
            }
        }
    }
    
    public static boolean shouldBeLoaded(final World world, final int x, final int z) {
        return ChunkloadAPI.predicate != null && ChunkloadAPI.predicate.isKeptLoaded(world, x, z);
    }
    
    public static ArrayList<ChunkPredicate.LoadableChunk> getForcedChunks() {
        if (ChunkloadAPI.predicate != null) {
            return ChunkloadAPI.predicate.getAllForcedChunks();
        }
        return new ArrayList<ChunkPredicate.LoadableChunk>();
    }
    
    static {
        addChunkLoader(ChunkLoaderHC.INSTANCE);
        addChunkLoader(WorldGenHelper.chunkLoader());
        ChunkloadAPI.chunks = new ArrayList<Long>();
    }
}
