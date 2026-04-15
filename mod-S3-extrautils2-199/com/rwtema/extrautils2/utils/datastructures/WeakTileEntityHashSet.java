// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import javax.annotation.Nonnull;
import com.rwtema.extrautils2.tile.XUTile;
import net.minecraft.tileentity.TileEntity;
import java.util.Iterator;
import java.util.WeakHashMap;

public class WeakTileEntityHashSet<T> extends WeakSet<T>
{
    public WeakTileEntityHashSet() {
    }
    
    public WeakTileEntityHashSet(final WeakHashMap<T, Object> baseMap) {
        super(baseMap);
    }
    
    @Nonnull
    @Override
    public Iterator<T> iterator() {
        final Iterator<T> base = super.iterator();
        return new Iterator<T>() {
            T next;
            
            @Override
            public boolean hasNext() {
                while (base.hasNext()) {
                    this.next = base.next();
                    if (this.next != null && XUTile.isLoaded((TileEntity)this.next)) {
                        return true;
                    }
                }
                return false;
            }
            
            @Override
            public T next() {
                return this.next;
            }
            
            @Override
            public void remove() {
                base.remove();
            }
        };
    }
}
