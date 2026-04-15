// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.helpers;

import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;

public class SideHelper
{
    public static EnumFacing[][] edges;
    public static EnumFacing[][] corners;
    public static EnumFacing[][] perp_sides;
    public static EnumFacing[][] crossProd;
    
    static {
        SideHelper.edges = new EnumFacing[][] { { EnumFacing.UP, EnumFacing.WEST, EnumFacing.NORTH }, { EnumFacing.UP, EnumFacing.EAST, EnumFacing.NORTH }, { EnumFacing.UP, EnumFacing.NORTH, EnumFacing.WEST }, { EnumFacing.UP, EnumFacing.SOUTH, EnumFacing.WEST }, { EnumFacing.DOWN, EnumFacing.WEST, EnumFacing.NORTH }, { EnumFacing.DOWN, EnumFacing.EAST, EnumFacing.NORTH }, { EnumFacing.DOWN, EnumFacing.NORTH, EnumFacing.WEST }, { EnumFacing.DOWN, EnumFacing.SOUTH, EnumFacing.WEST }, { EnumFacing.WEST, EnumFacing.NORTH, EnumFacing.UP }, { EnumFacing.NORTH, EnumFacing.EAST, EnumFacing.UP }, { EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.UP }, { EnumFacing.SOUTH, EnumFacing.WEST, EnumFacing.UP } };
        SideHelper.corners = new EnumFacing[][] { { EnumFacing.UP, EnumFacing.WEST, EnumFacing.NORTH }, { EnumFacing.UP, EnumFacing.WEST, EnumFacing.SOUTH }, { EnumFacing.UP, EnumFacing.EAST, EnumFacing.NORTH }, { EnumFacing.UP, EnumFacing.EAST, EnumFacing.SOUTH }, { EnumFacing.DOWN, EnumFacing.WEST, EnumFacing.NORTH }, { EnumFacing.DOWN, EnumFacing.WEST, EnumFacing.SOUTH }, { EnumFacing.DOWN, EnumFacing.EAST, EnumFacing.NORTH }, { EnumFacing.DOWN, EnumFacing.EAST, EnumFacing.SOUTH } };
        SideHelper.perp_sides = new EnumFacing[][] { { EnumFacing.WEST, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.NORTH }, { EnumFacing.WEST, EnumFacing.EAST, EnumFacing.SOUTH, EnumFacing.NORTH }, { EnumFacing.UP, EnumFacing.DOWN, EnumFacing.WEST, EnumFacing.EAST }, { EnumFacing.UP, EnumFacing.DOWN, EnumFacing.WEST, EnumFacing.EAST }, { EnumFacing.UP, EnumFacing.DOWN, EnumFacing.SOUTH, EnumFacing.NORTH }, { EnumFacing.UP, EnumFacing.DOWN, EnumFacing.SOUTH, EnumFacing.NORTH } };
        SideHelper.crossProd = new EnumFacing[6][6];
        final BlockPos zero = new BlockPos(0, 0, 0);
        for (int i = 0; i < EnumFacing.values().length; ++i) {
            for (int j = 0; j < EnumFacing.values().length; ++j) {
                final EnumFacing a = EnumFacing.values()[i];
                final EnumFacing b = EnumFacing.values()[j];
                final BlockPos crossP = zero.func_177972_a(a).func_177955_d((Vec3i)zero.func_177972_a(b));
                if (!crossP.equals((Object)zero)) {
                    SideHelper.crossProd[i][j] = EnumFacing.func_176737_a((float)crossP.func_177958_n(), (float)crossP.func_177956_o(), (float)crossP.func_177952_p());
                }
            }
        }
    }
}
