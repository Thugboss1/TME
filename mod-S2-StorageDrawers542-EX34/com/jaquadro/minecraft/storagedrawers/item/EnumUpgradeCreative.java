// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.item;

import net.minecraft.util.IStringSerializable;

public enum EnumUpgradeCreative implements IStringSerializable
{
    STORAGE(0, "store", "store"), 
    VENDING(1, "vend", "vend");
    
    private static final EnumUpgradeCreative[] META_LOOKUP;
    private final int meta;
    private final String name;
    private final String unlocalizedName;
    
    private EnumUpgradeCreative(final int meta, final String name, final String unlocalizedName) {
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
    
    public static EnumUpgradeCreative byMetadata(int meta) {
        if (meta < 0 || meta >= EnumUpgradeCreative.META_LOOKUP.length) {
            meta = 0;
        }
        return EnumUpgradeCreative.META_LOOKUP[meta];
    }
    
    @Override
    public String toString() {
        return this.unlocalizedName;
    }
    
    public String func_176610_l() {
        return this.name;
    }
    
    static {
        META_LOOKUP = new EnumUpgradeCreative[values().length];
        for (final EnumUpgradeCreative upgrade : values()) {
            EnumUpgradeCreative.META_LOOKUP[upgrade.getMetadata()] = upgrade;
        }
    }
}
