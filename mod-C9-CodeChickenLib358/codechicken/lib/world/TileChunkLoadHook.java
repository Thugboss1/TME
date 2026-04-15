// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.world;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import java.util.ArrayList;
import net.minecraftforge.event.world.ChunkEvent;
import net.minecraftforge.common.MinecraftForge;

public class TileChunkLoadHook
{
    private static boolean init;
    
    public static void init() {
        if (TileChunkLoadHook.init) {
            return;
        }
        TileChunkLoadHook.init = true;
        MinecraftForge.EVENT_BUS.register((Object)new TileChunkLoadHook());
    }
    
    @SubscribeEvent
    public void onChunkLoad(final ChunkEvent.Load event) {
        final List<TileEntity> list = new ArrayList<TileEntity>(event.getChunk().func_177434_r().values());
        for (final TileEntity t : list) {
            if (t instanceof IChunkLoadTile) {
                ((IChunkLoadTile)t).onChunkLoad();
            }
        }
    }
}
