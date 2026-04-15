// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;

public class DistanceUtil
{
    public static EnumFacing getFastestWay(final BlockPos from, final BlockPos to) {
        EnumFacing rec = EnumFacing.DOWN;
        double prevDist = Double.POSITIVE_INFINITY;
        for (final EnumFacing f : EnumFacing.field_82609_l) {
            final double currDist = from.func_177972_a(f).func_185332_f(to.func_177958_n(), to.func_177956_o(), to.func_177952_p());
            if (currDist <= prevDist) {
                prevDist = currDist;
                rec = f;
            }
        }
        return rec.func_176734_d();
    }
    
    public static EnumFacing[] sortByDistance(final BlockPos from, final BlockPos to) {
        final EnumFacing[] map = new EnumFacing[6];
        final EnumFacing fast = getFastestWay(from, to);
        map[0] = fast;
        map[5] = fast.func_176734_d();
        if (fast == EnumFacing.EAST) {
            map[1] = EnumFacing.UP;
            map[2] = EnumFacing.DOWN;
            map[3] = EnumFacing.SOUTH;
            map[4] = EnumFacing.NORTH;
        }
        if (fast == EnumFacing.WEST) {
            map[1] = EnumFacing.UP;
            map[2] = EnumFacing.DOWN;
            map[3] = EnumFacing.SOUTH;
            map[4] = EnumFacing.NORTH;
        }
        if (fast == EnumFacing.SOUTH) {
            map[1] = EnumFacing.UP;
            map[2] = EnumFacing.DOWN;
            map[3] = EnumFacing.EAST;
            map[4] = EnumFacing.WEST;
        }
        if (fast == EnumFacing.NORTH) {
            map[1] = EnumFacing.UP;
            map[2] = EnumFacing.DOWN;
            map[3] = EnumFacing.EAST;
            map[4] = EnumFacing.WEST;
        }
        if (fast == EnumFacing.UP) {
            map[1] = EnumFacing.SOUTH;
            map[2] = EnumFacing.NORTH;
            map[3] = EnumFacing.EAST;
            map[4] = EnumFacing.WEST;
        }
        if (fast == EnumFacing.DOWN) {
            map[1] = EnumFacing.SOUTH;
            map[2] = EnumFacing.NORTH;
            map[3] = EnumFacing.EAST;
            map[4] = EnumFacing.WEST;
        }
        return map;
    }
}
