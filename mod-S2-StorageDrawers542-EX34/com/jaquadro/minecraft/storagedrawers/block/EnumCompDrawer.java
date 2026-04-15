// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.block;

import net.minecraft.util.IStringSerializable;
import com.jaquadro.minecraft.storagedrawers.api.storage.IDrawerGeometry;

public enum EnumCompDrawer implements IDrawerGeometry, IStringSerializable
{
    OPEN1(0, 1, "open1"), 
    OPEN2(1, 2, "open2"), 
    OPEN3(2, 3, "open3");
    
    private static final EnumCompDrawer[] META_LOOKUP;
    private final int meta;
    private final int openSlots;
    private final String name;
    
    private EnumCompDrawer(final int meta, final int openSlots, final String name) {
        this.meta = meta;
        this.name = name;
        this.openSlots = openSlots;
    }
    
    @Override
    public boolean isHalfDepth() {
        return false;
    }
    
    @Override
    public int getDrawerCount() {
        return 3;
    }
    
    public int getMetadata() {
        return this.meta;
    }
    
    public int getOpenSlots() {
        return this.openSlots;
    }
    
    public static EnumCompDrawer byMetadata(int meta) {
        if (meta < 0 || meta >= EnumCompDrawer.META_LOOKUP.length) {
            meta = 0;
        }
        return EnumCompDrawer.META_LOOKUP[meta];
    }
    
    @Override
    public String toString() {
        return this.func_176610_l();
    }
    
    public String func_176610_l() {
        return this.name;
    }
    
    static {
        META_LOOKUP = new EnumCompDrawer[values().length];
        for (final EnumCompDrawer upgrade : values()) {
            EnumCompDrawer.META_LOOKUP[upgrade.getMetadata()] = upgrade;
        }
    }
}
