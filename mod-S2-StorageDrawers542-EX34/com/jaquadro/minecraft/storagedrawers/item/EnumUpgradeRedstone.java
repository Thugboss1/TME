// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.item;

import net.minecraft.util.IStringSerializable;

public enum EnumUpgradeRedstone implements IStringSerializable
{
    COMBINED(0, "combined", "combined"), 
    MAX(1, "max", "max"), 
    MIN(2, "min", "min");
    
    private static final EnumUpgradeRedstone[] META_LOOKUP;
    private final int meta;
    private final String name;
    private final String unlocalizedName;
    
    private EnumUpgradeRedstone(final int meta, final String name, final String unlocalizedName) {
        this.meta = meta;
        this.name = name;
        this.unlocalizedName = unlocalizedName;
    }
    
    public int getMetadata() {
        return this.meta;
    }
    
    public String getUnlocalizedName() {
        return this.unlocalizedName;
    }
    
    public static EnumUpgradeRedstone byMetadata(int meta) {
        if (meta < 0 || meta >= EnumUpgradeRedstone.META_LOOKUP.length) {
            meta = 0;
        }
        return EnumUpgradeRedstone.META_LOOKUP[meta];
    }
    
    @Override
    public String toString() {
        return this.unlocalizedName;
    }
    
    public String func_176610_l() {
        return this.name;
    }
    
    static {
        META_LOOKUP = new EnumUpgradeRedstone[values().length];
        for (final EnumUpgradeRedstone upgrade : values()) {
            EnumUpgradeRedstone.META_LOOKUP[upgrade.getMetadata()] = upgrade;
        }
    }
}
