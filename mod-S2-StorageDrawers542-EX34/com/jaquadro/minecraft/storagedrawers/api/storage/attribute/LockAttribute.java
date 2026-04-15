// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.api.storage.attribute;

import java.util.Iterator;
import java.util.EnumSet;

public enum LockAttribute
{
    LOCK_POPULATED, 
    LOCK_EMPTY;
    
    public int getFlagValue() {
        return 1 << this.ordinal();
    }
    
    public static int getBitfield(final EnumSet<LockAttribute> attributes) {
        int value = 0;
        if (attributes == null) {
            return value;
        }
        for (final LockAttribute attr : attributes) {
            value |= attr.getFlagValue();
        }
        return value;
    }
    
    public static EnumSet<LockAttribute> getEnumSet(final int bitfield) {
        if (bitfield == 0) {
            return null;
        }
        final EnumSet<LockAttribute> set = EnumSet.noneOf(LockAttribute.class);
        for (final LockAttribute attr : values()) {
            if ((bitfield & attr.getFlagValue()) != 0x0) {
                set.add(attr);
            }
        }
        return set;
    }
}
