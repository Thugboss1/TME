// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.api.storage;

import javax.annotation.Nonnull;
import net.minecraft.util.IStringSerializable;

public enum EnumBasicDrawer implements IDrawerGeometry, IStringSerializable
{
    FULL1(0, 1, false, "full1", "fulldrawers1"), 
    FULL2(1, 2, false, "full2", "fulldrawers2"), 
    FULL4(2, 4, false, "full4", "fulldrawers4"), 
    HALF2(3, 2, true, "half2", "halfdrawers2"), 
    HALF4(4, 4, true, "half4", "halfdrawers4");
    
    private static final EnumBasicDrawer[] META_LOOKUP;
    private final int meta;
    private final int drawerCount;
    private final boolean halfDepth;
    private final String name;
    private final String unlocalizedName;
    
    private EnumBasicDrawer(final int meta, final int drawerCount, final boolean halfDepth, final String name, final String unlocalizedName) {
        this.meta = meta;
        this.name = name;
        this.drawerCount = drawerCount;
        this.halfDepth = halfDepth;
        this.unlocalizedName = unlocalizedName;
    }
    
    public int getMetadata() {
        return this.meta;
    }
    
    @Override
    public int getDrawerCount() {
        return this.drawerCount;
    }
    
    @Override
    public boolean isHalfDepth() {
        return this.halfDepth;
    }
    
    public String getUnlocalizedName() {
        return this.unlocalizedName;
    }
    
    public static EnumBasicDrawer byMetadata(int meta) {
        if (meta < 0 || meta >= EnumBasicDrawer.META_LOOKUP.length) {
            meta = 0;
        }
        return EnumBasicDrawer.META_LOOKUP[meta];
    }
    
    @Override
    public String toString() {
        return this.func_176610_l();
    }
    
    @Nonnull
    public String func_176610_l() {
        return this.name;
    }
    
    static {
        META_LOOKUP = new EnumBasicDrawer[values().length];
        for (final EnumBasicDrawer upgrade : values()) {
            EnumBasicDrawer.META_LOOKUP[upgrade.getMetadata()] = upgrade;
        }
    }
}
