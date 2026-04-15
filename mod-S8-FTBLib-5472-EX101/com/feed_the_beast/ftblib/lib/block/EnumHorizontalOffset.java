// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.block;

import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import com.feed_the_beast.ftblib.lib.util.misc.EnumScreenPosition;
import com.feed_the_beast.ftblib.lib.util.misc.NameMap;
import net.minecraft.util.IStringSerializable;

public enum EnumHorizontalOffset implements IStringSerializable
{
    CENTER("center", EnumScreenPosition.CENTER), 
    NORTH("north", EnumScreenPosition.BOTTOM), 
    NORTH_EAST("north_east", EnumScreenPosition.BOTTOM_RIGHT), 
    EAST("east", EnumScreenPosition.RIGHT), 
    SOUTH_EAST("south_east", EnumScreenPosition.TOP_RIGHT), 
    SOUTH("south", EnumScreenPosition.TOP), 
    SOUTH_WEST("south_west", EnumScreenPosition.TOP_LEFT), 
    WEST("west", EnumScreenPosition.LEFT), 
    NORTH_WEST("north_west", EnumScreenPosition.BOTTOM_LEFT);
    
    public static final EnumHorizontalOffset[] VALUES;
    private static final EnumHorizontalOffset[] OPPOSITES;
    public static final NameMap<EnumHorizontalOffset> NAME_MAP;
    private final String name;
    public final EnumScreenPosition screenPosition;
    public final BlockPos offset;
    
    private EnumHorizontalOffset(final String n, final EnumScreenPosition p) {
        this.name = n;
        this.screenPosition = p;
        this.offset = new BlockPos(p.offsetX, 0, p.offsetY);
    }
    
    public String func_176610_l() {
        return this.name;
    }
    
    public BlockPos offset(final BlockPos pos) {
        return pos.func_177971_a((Vec3i)this.offset);
    }
    
    public boolean isCenter() {
        return this == EnumHorizontalOffset.CENTER;
    }
    
    public EnumHorizontalOffset opposite() {
        return EnumHorizontalOffset.OPPOSITES[this.ordinal()];
    }
    
    static {
        VALUES = values();
        OPPOSITES = new EnumHorizontalOffset[] { EnumHorizontalOffset.CENTER, EnumHorizontalOffset.SOUTH, EnumHorizontalOffset.SOUTH_WEST, EnumHorizontalOffset.WEST, EnumHorizontalOffset.NORTH_WEST, EnumHorizontalOffset.NORTH, EnumHorizontalOffset.NORTH_EAST, EnumHorizontalOffset.EAST, EnumHorizontalOffset.SOUTH_EAST };
        NAME_MAP = NameMap.create(EnumHorizontalOffset.CENTER, EnumHorizontalOffset.VALUES);
    }
}
