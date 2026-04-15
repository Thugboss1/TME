// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block;

import javax.annotation.Nonnull;
import net.minecraft.util.IStringSerializable;

public enum EnumKeyType implements IStringSerializable
{
    DRAWER(0, "drawer"), 
    CONCEALMENT(1, "concealment"), 
    PERSONAL(2, "personal"), 
    QUANTIFY(3, "quantify");
    
    private static final EnumKeyType[] META_LOOKUP;
    private final int meta;
    private final String name;
    
    private EnumKeyType(final int meta, final String name) {
        this.meta = meta;
        this.name = name;
    }
    
    public int getMetadata() {
        return this.meta;
    }
    
    public static EnumKeyType byMetadata(int meta) {
        if (meta < 0 || meta >= EnumKeyType.META_LOOKUP.length) {
            meta = 0;
        }
        return EnumKeyType.META_LOOKUP[meta];
    }
    
    @Nonnull
    public String func_176610_l() {
        return this.name;
    }
    
    @Override
    public String toString() {
        return this.func_176610_l();
    }
    
    static {
        META_LOOKUP = new EnumKeyType[values().length];
        for (final EnumKeyType type : values()) {
            EnumKeyType.META_LOOKUP[type.getMetadata()] = type;
        }
    }
}
