// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.grids;

import java.util.Iterator;
import gnu.trove.set.hash.TLinkedHashSet;
import java.util.Set;

public class Grid
{
    public final Set<TileGridRef<XUTileGrid>> refList;
    public final GridType gridType;
    boolean isValid;
    
    public Grid(final GridType gridType) {
        this.refList = (Set<TileGridRef<XUTileGrid>>)new TLinkedHashSet();
        this.isValid = true;
        this.gridType = gridType;
    }
    
    public void add(final XUTileGrid t) {
        final TileGridRef<XUTileGrid> myRef = t.myRef;
        myRef.grids.add((Object)this);
        this.refList.add(new TileGridRef<XUTileGrid>(t));
    }
    
    public void remove(final XUTileGrid t) {
        if (this.refList.remove(t.myRef)) {
            t.myRef.grids.remove((Object)this);
            this.destroy();
        }
    }
    
    public void destroy() {
        this.isValid = false;
        for (final TileGridRef<XUTileGrid> xuTileGridTileGridRef : this.refList) {
            final XUTileGrid tileGrid = xuTileGridTileGridRef.get();
            if (tileGrid != null) {
                xuTileGridTileGridRef.grids.remove((Object)this);
                GridHandler.pendingTiles.add(tileGrid);
            }
        }
    }
    
    public void check() {
        for (final TileGridRef<XUTileGrid> xuTileGridTileGridRef : this.refList) {
            final XUTileGrid tileGrid = xuTileGridTileGridRef.get();
            if (tileGrid == null || !tileGrid.isLoaded()) {
                this.destroy();
                break;
            }
        }
    }
    
    public void onMerge() {
    }
    
    public class TileSet extends TLinkedHashSet<TileGridRef<XUTileGrid>>
    {
    }
}
