// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.grids;

import java.lang.ref.ReferenceQueue;
import gnu.trove.set.hash.THashSet;
import java.lang.ref.WeakReference;

public final class TileGridRef<T extends XUTileGrid> extends WeakReference<T>
{
    final int hash;
    public THashSet<Grid> grids;
    
    public TileGridRef(final T referent) {
        super(referent, GridHandler.gridQueue);
        this.grids = (THashSet<Grid>)new THashSet(2);
        this.hash = System.identityHashCode(referent);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null) {
            return false;
        }
        final Object t = this.get();
        if (t == null) {
            return false;
        }
        if (this.getClass() != o.getClass()) {
            return t == o;
        }
        final TileGridRef<?> tileGridRef = (TileGridRef<?>)o;
        return this.hash == tileGridRef.hash && t == tileGridRef.get();
    }
    
    @Override
    public int hashCode() {
        return this.hash;
    }
}
