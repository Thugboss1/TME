// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import com.rwtema.extrautils2.utils.datastructures.WeakLinkedSet;

public class TileLoaderManager
{
    private static final WeakLinkedSet<XUTile> loadingTiles;
    
    public static void loadTile(final XUTile tile) {
        synchronized (TileLoaderManager.loadingTiles) {
            TileLoaderManager.loadingTiles.add(tile);
        }
    }
    
    @SubscribeEvent
    public void checkLoad(final TickEvent.ServerTickEvent event) {
        synchronized (TileLoaderManager.loadingTiles) {
            TileLoaderManager.loadingTiles.removeIf(loadingTile -> loadingTile.isLoaded());
        }
    }
    
    static {
        loadingTiles = new WeakLinkedSet<XUTile>();
    }
}
