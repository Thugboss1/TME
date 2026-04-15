// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.item;

import net.minecraft.util.IStringSerializable;

public enum EnumUpgradeStatus implements IStringSerializable
{
    LEVEL1(0, 1, "level1", "level1"), 
    LEVEL2(1, 2, "level2", "level2");
    
    private static final EnumUpgradeStatus[] META_LOOKUP;
    private static final EnumUpgradeStatus[] LEVEL_LOOKUP;
    private final int meta;
    private final int level;
    private final String name;
    private final String unlocalizedName;
    
    private EnumUpgradeStatus(final int meta, final int level, final String name, final String unlocalizedName) {
        this.meta = meta;
        this.name = name;
        this.level = level;
        this.unlocalizedName = unlocalizedName;
    }
    
    public int getMetadata() {
        return this.meta;
    }
    
    public int getLevel() {
        return this.level;
    }
    
    public String getUnlocalizedName() {
        return this.unlocalizedName;
    }
    
    public static EnumUpgradeStatus byMetadata(int meta) {
        if (meta < 0 || meta >= EnumUpgradeStatus.META_LOOKUP.length) {
            meta = 0;
        }
        return EnumUpgradeStatus.META_LOOKUP[meta];
    }
    
    public static EnumUpgradeStatus byLevel(int level) {
        if (level < 0 || level >= EnumUpgradeStatus.LEVEL_LOOKUP.length) {
            level = 0;
        }
        return EnumUpgradeStatus.LEVEL_LOOKUP[level];
    }
    
    @Override
    public String toString() {
        return this.unlocalizedName;
    }
    
    public String func_176610_l() {
        return this.name;
    }
    
    static {
        META_LOOKUP = new EnumUpgradeStatus[values().length];
        for (final EnumUpgradeStatus upgrade : values()) {
            EnumUpgradeStatus.META_LOOKUP[upgrade.getMetadata()] = upgrade;
        }
        int maxLevel = 0;
        for (final EnumUpgradeStatus upgrade2 : values()) {
            if (upgrade2.getLevel() > maxLevel) {
                maxLevel = upgrade2.getLevel();
            }
        }
        LEVEL_LOOKUP = new EnumUpgradeStatus[maxLevel + 1];
        for (final EnumUpgradeStatus upgrade2 : values()) {
            EnumUpgradeStatus.LEVEL_LOOKUP[upgrade2.getLevel()] = upgrade2;
        }
    }
}
