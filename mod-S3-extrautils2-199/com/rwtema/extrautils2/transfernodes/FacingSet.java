// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.transfernodes;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import javax.annotation.Nonnull;
import java.util.Iterator;
import java.util.Collection;
import java.util.Set;
import net.minecraft.util.EnumFacing;
import java.util.AbstractSet;

public class FacingSet extends AbstractSet<EnumFacing> implements Set<EnumFacing>
{
    private static Collection<EnumFacing>[] facings;
    int mask;
    
    @Override
    public int size() {
        return FacingSet.facings[this.mask].size();
    }
    
    @Override
    public boolean isEmpty() {
        return this.mask == 0;
    }
    
    @Override
    public boolean contains(final Object o) {
        final EnumFacing facing = (EnumFacing)o;
        return (this.mask & 1 << facing.ordinal()) != 0x0;
    }
    
    @Nonnull
    @Override
    public Iterator<EnumFacing> iterator() {
        return FacingSet.facings[this.mask].iterator();
    }
    
    @Nonnull
    @Override
    public Object[] toArray() {
        return FacingSet.facings[this.mask].toArray();
    }
    
    @Nonnull
    @Override
    public <T> T[] toArray(@Nonnull final T[] a) {
        return FacingSet.facings[this.mask].toArray(a);
    }
    
    @Override
    public boolean add(final EnumFacing facing) {
        if ((this.mask & 1 << facing.ordinal()) == 0x0) {
            this.mask |= 1 << facing.ordinal();
            return true;
        }
        return false;
    }
    
    @Override
    public boolean remove(final Object o) {
        final EnumFacing facing = (EnumFacing)o;
        if ((this.mask & 1 << facing.ordinal()) != 0x0) {
            this.mask &= ~(1 << facing.ordinal());
            return true;
        }
        return false;
    }
    
    @Override
    public void clear() {
        this.mask = 0;
    }
    
    static {
        FacingSet.facings = new Collection[64];
        for (int i = 0; i < 64; ++i) {
            final ArrayList<EnumFacing> list = new ArrayList<EnumFacing>();
            for (final EnumFacing facing : EnumFacing.values()) {
                if ((i & 1 << facing.ordinal()) != 0x0) {
                    list.add(facing);
                }
            }
            FacingSet.facings[i] = (Collection<EnumFacing>)ImmutableList.copyOf((Collection)list);
        }
    }
}
