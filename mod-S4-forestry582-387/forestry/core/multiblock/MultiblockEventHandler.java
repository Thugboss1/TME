// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.multiblock;

import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.world.World;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.event.world.ChunkEvent;

public class MultiblockEventHandler
{
    @SubscribeEvent
    public void onChunkLoad(final ChunkEvent.Load loadEvent) {
        final Chunk chunk = loadEvent.getChunk();
        final World world = loadEvent.getWorld();
        MultiblockRegistry.onChunkLoaded(world, chunk.field_76635_g, chunk.field_76647_h);
    }
    
    @SubscribeEvent
    public void onWorldUnload(final WorldEvent.Unload unloadWorldEvent) {
        MultiblockRegistry.onWorldUnloaded(unloadWorldEvent.getWorld());
    }
}
