// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.item;

import net.minecraft.util.IStringSerializable;

public enum EnumUpgradeStorage implements IStringSerializable
{
    OBSIDIAN(0, 2, "obsidian", "obsidian"), 
    IRON(1, 3, "iron", "iron"), 
    GOLD(2, 4, "gold", "gold"), 
    DIAMOND(3, 5, "diamond", "diamond"), 
    EMERALD(4, 6, "emerald", "emerald");
    
    private static final EnumUpgradeStorage[] META_LOOKUP;
    private static final EnumUpgradeStorage[] LEVEL_LOOKUP;
    private final int meta;
    private final int level;
    private final String name;
    private final String unlocalizedName;
    
    private EnumUpgradeStorage(final int meta, final int level, final String name, final String unlocalizedName) {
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
    
    public static EnumUpgradeStorage byMetadata(int meta) {
        if (meta < 0 || meta >= EnumUpgradeStorage.META_LOOKUP.length) {
            meta = 0;
        }
        return EnumUpgradeStorage.META_LOOKUP[meta];
    }
    
    public static EnumUpgradeStorage byLevel(int level) {
        if (level < 0 || level >= EnumUpgradeStorage.LEVEL_LOOKUP.length) {
            level = 0;
        }
        return EnumUpgradeStorage.LEVEL_LOOKUP[level];
    }
    
    @Override
    public String toString() {
        return this.unlocalizedName;
    }
    
    public String func_176610_l() {
        return this.name;
    }
    
    static {
        META_LOOKUP = new EnumUpgradeStorage[values().length];
        for (final EnumUpgradeStorage upgrade : values()) {
            EnumUpgradeStorage.META_LOOKUP[upgrade.getMetadata()] = upgrade;
        }
        int maxLevel = 0;
        for (final EnumUpgradeStorage upgrade2 : values()) {
            if (upgrade2.getLevel() > maxLevel) {
                maxLevel = upgrade2.getLevel();
            }
        }
        LEVEL_LOOKUP = new EnumUpgradeStorage[maxLevel + 1];
        for (final EnumUpgradeStorage upgrade2 : values()) {
            EnumUpgradeStorage.LEVEL_LOOKUP[upgrade2.getLevel()] = upgrade2;
        }
    }
}
