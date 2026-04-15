// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.math;

import net.minecraft.util.EnumFacing;

public enum SidedDirection
{
    BOTTOM(EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.DOWN, EnumFacing.DOWN, EnumFacing.DOWN, EnumFacing.DOWN), 
    TOP(EnumFacing.SOUTH, EnumFacing.NORTH, EnumFacing.UP, EnumFacing.UP, EnumFacing.UP, EnumFacing.UP), 
    BACK(EnumFacing.UP, EnumFacing.DOWN, EnumFacing.SOUTH, EnumFacing.NORTH, EnumFacing.EAST, EnumFacing.WEST), 
    FRONT(EnumFacing.DOWN, EnumFacing.UP, EnumFacing.NORTH, EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.EAST), 
    LEFT(EnumFacing.WEST, EnumFacing.EAST, EnumFacing.EAST, EnumFacing.WEST, EnumFacing.NORTH, EnumFacing.SOUTH), 
    RIGHT(EnumFacing.EAST, EnumFacing.WEST, EnumFacing.WEST, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.NORTH);
    
    public static final SidedDirection[] VALUES;
    public final EnumFacing[] directions;
    private static final SidedDirection[] CACHED_SIDES;
    
    private SidedDirection(final EnumFacing a, final EnumFacing b, final EnumFacing c, final EnumFacing d, final EnumFacing e, final EnumFacing f) {
        this.directions = new EnumFacing[] { a, b, c, d, e, f };
    }
    
    public static SidedDirection getSide(final EnumFacing side, final EnumFacing rot) {
        return SidedDirection.CACHED_SIDES[side.ordinal() + rot.ordinal() * 6];
    }
    
    public static SidedDirection get(final EnumFacing side, final EnumFacing rot3D, final EnumFacing rot2D) {
        if (side == rot3D) {
            return SidedDirection.FRONT;
        }
        if (side == rot3D.func_176734_d()) {
            return SidedDirection.BACK;
        }
        if (rot3D == EnumFacing.DOWN) {
            if (rot2D == side) {
                return SidedDirection.TOP;
            }
            if (rot2D == side.func_176734_d()) {
                return SidedDirection.BOTTOM;
            }
            return getSide(side, rot2D);
        }
        else if (rot3D == EnumFacing.UP) {
            if (rot2D == side) {
                return SidedDirection.BOTTOM;
            }
            if (rot2D == side.func_176734_d()) {
                return SidedDirection.TOP;
            }
            return getSide(side, rot2D);
        }
        else {
            if (side == EnumFacing.DOWN) {
                return SidedDirection.BOTTOM;
            }
            if (side == EnumFacing.UP) {
                return SidedDirection.TOP;
            }
            return getSide(side, rot3D);
        }
    }
    
    static {
        VALUES = values();
        CACHED_SIDES = new SidedDirection[36];
        for (final EnumFacing side : EnumFacing.field_82609_l) {
            for (final EnumFacing rot : EnumFacing.field_82609_l) {
                for (final SidedDirection d : SidedDirection.VALUES) {
                    if (d.directions[rot.ordinal()] == side) {
                        SidedDirection.CACHED_SIDES[side.ordinal() + rot.ordinal() * 6] = d;
                        break;
                    }
                }
            }
        }
    }
}
