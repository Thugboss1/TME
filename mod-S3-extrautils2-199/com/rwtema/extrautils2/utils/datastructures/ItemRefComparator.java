// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import net.minecraft.item.Item;
import java.util.Comparator;

public abstract class ItemRefComparator implements Comparator<ItemRef>
{
    public static final ItemRefComparator id;
    public static final ItemRefComparator names;
    
    @Override
    public int compare(final ItemRef o1, final ItemRef o2) {
        if (o1 == o2) {
            return 0;
        }
        if (o1 == ItemRef.NULL) {
            return 1;
        }
        if (o2 == ItemRef.NULL) {
            return -1;
        }
        return this.doCompare(o1, o2);
    }
    
    protected abstract int doCompare(final ItemRef p0, final ItemRef p1);
    
    public int compareInt(final int a, final int b) {
        return Integer.compare(a, b);
    }
    
    static {
        id = new ItemRefComparator() {
            public int doCompare(final ItemRef o1, final ItemRef o2) {
                int i = this.compareInt(Item.func_150891_b(o1.getItem()), Item.func_150891_b(o2.getItem()));
                if (i != 0) {
                    return i;
                }
                i = this.compareInt(o1.getMeta(), o2.getMeta());
                if (i != 0) {
                    return i;
                }
                return this.compareInt(o1.getTagHash(), o2.getTagHash());
            }
        };
        names = new ItemRefComparator() {
            public int doCompare(final ItemRef o1, final ItemRef o2) {
                final int i = o1.getDisplayName().compareTo(o2.getDisplayName());
                if (i != 0) {
                    return i;
                }
                return ItemRefComparator$2.id.doCompare(o1, o2);
            }
        };
    }
}
