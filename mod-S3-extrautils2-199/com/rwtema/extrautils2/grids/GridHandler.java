// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.grids;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import gnu.trove.iterator.hash.TObjectHashIterator;
import java.util.Iterator;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import com.rwtema.extrautils2.utils.datastructures.WeakSet;
import java.lang.ref.ReferenceQueue;

public class GridHandler
{
    public static final ReferenceQueue<? super XUTileGrid> gridQueue;
    static WeakSet<XUTileGrid> pendingTiles;
    
    @SubscribeEvent
    public void handlePendingTiles(final TickEvent.ServerTickEvent event) {
        for (final XUTileGrid pendingTile : GridHandler.pendingTiles) {
            if (pendingTile.isLoaded()) {
                pendingTile.loadIntoGrids();
            }
        }
        Object x;
        while ((x = GridHandler.gridQueue.poll()) != null) {
            final TileGridRef<?> x2 = (TileGridRef<?>)x;
            for (final Grid grid : x2.grids) {
                grid.destroy();
            }
        }
    }
    
    static {
        gridQueue = new ReferenceQueue<Object>();
        GridHandler.pendingTiles = new WeakSet<XUTileGrid>();
    }
}
