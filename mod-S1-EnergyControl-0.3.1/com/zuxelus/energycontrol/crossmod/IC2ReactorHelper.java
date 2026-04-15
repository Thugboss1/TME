// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.crossmod;

import net.minecraft.tileentity.TileEntity;
import ic2.api.reactor.IReactorChamber;
import net.minecraft.util.EnumFacing;
import ic2.api.reactor.IReactor;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class IC2ReactorHelper
{
    private static final double STEAM_PER_EU = 3.2;
    
    public static IReactor getReactorAround(final World world, final BlockPos pos) {
        if (world == null) {
            return null;
        }
        final IReactor reactor = getReactorAt(world, pos);
        if (reactor != null) {
            return reactor;
        }
        return getReactorNextBlock(world, pos);
    }
    
    private static IReactor getReactorNextBlock(final World world, final BlockPos pos) {
        if (world == null) {
            return null;
        }
        IReactor reactor = null;
        for (final EnumFacing dir : EnumFacing.field_82609_l) {
            reactor = getReactorAt(world, pos.func_177972_a(dir));
            if (reactor != null) {
                break;
            }
        }
        return reactor;
    }
    
    public static IReactor getReactorAt(final World world, final BlockPos pos) {
        if (world == null) {
            return null;
        }
        final TileEntity entity = world.func_175625_s(pos);
        if (entity instanceof IReactor) {
            return (IReactor)entity;
        }
        if (entity instanceof IReactorChamber) {
            return ((IReactorChamber)entity).getReactorInstance();
        }
        return null;
    }
    
    public static IReactor getReactor3x3(final World world, final BlockPos pos) {
        if (world == null) {
            return null;
        }
        for (int xoffset = -1; xoffset < 2; ++xoffset) {
            for (int yoffset = -1; yoffset < 2; ++yoffset) {
                for (int zoffset = -1; zoffset < 2; ++zoffset) {
                    final TileEntity te = world.func_175625_s(pos.func_177965_g(xoffset).func_177981_b(yoffset).func_177970_e(zoffset));
                    if (te instanceof IReactor) {
                        return (IReactor)te;
                    }
                    if (te instanceof IReactorChamber) {
                        return ((IReactorChamber)te).getReactorInstance();
                    }
                }
            }
        }
        return null;
    }
    
    public static BlockPos getTargetCoordinates(final World world, final BlockPos pos) {
        final IReactor reactor = getReactorAt(world, pos);
        if (reactor != null) {
            return reactor.getPosition();
        }
        return null;
    }
    
    public static BlockPos get5x5TargetCoordinates(final World world, final BlockPos pos) {
        final IReactor reactor = getReactor3x3(world, pos);
        if (reactor != null) {
            return reactor.getPosition();
        }
        return null;
    }
    
    public static int euToSteam(final int eu) {
        return (int)Math.floor(eu * 3.2);
    }
}
