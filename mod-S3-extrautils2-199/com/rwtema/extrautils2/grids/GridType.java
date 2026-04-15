// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.grids;

import java.util.Iterator;

public abstract class GridType
{
    public abstract Grid createGrid();
    
    public Grid mergeGrids(Grid a, Grid b) {
        if (a.refList.size() < b.refList.size()) {
            final Grid t = b;
            b = a;
            a = t;
        }
        b.isValid = false;
        for (final TileGridRef<XUTileGrid> refs : b.refList) {
            refs.grids.remove((Object)b);
            a.refList.add(refs);
            refs.grids.add((Object)a);
        }
        a.onMerge();
        return a;
    }
}
