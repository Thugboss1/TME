// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumFacing;
import com.buuz135.industrial.tile.block.CustomAreaOrientedBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.buuz135.industrial.tile.block.CustomOrientedBlock;
import net.minecraft.block.Block;

public class WorkUtils
{
    public static boolean isDisabled(final Block block) {
        return block instanceof CustomOrientedBlock && ((CustomOrientedBlock)block).isWorkDisabled();
    }
    
    public static CustomAreaOrientedBlock getBlock(final World world, final BlockPos pos) {
        return (world.func_180495_p(pos).func_177230_c() instanceof CustomAreaOrientedBlock) ? world.func_180495_p(pos).func_177230_c() : null;
    }
    
    public static int getMachineWidth(final World world, final BlockPos pos) {
        return (getBlock(world, pos) != null) ? getBlock(world, pos).getMaxWidth() : 0;
    }
    
    public static int getMachineHeight(final World world, final BlockPos pos) {
        return (getBlock(world, pos) != null) ? getBlock(world, pos).getHeight() : 0;
    }
    
    public static AxisAlignedBB getMachineWorkingArea(final World world, final BlockPos pos, final int width, final int height, final EnumFacing facing) {
        return (getBlock(world, pos) != null) ? getBlock(world, pos).getType().getArea(pos, width, height, facing) : generateBlockSizeBox(pos);
    }
    
    public static AxisAlignedBB generateBlockSizeBox(final BlockPos pos) {
        return new AxisAlignedBB((double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), (double)(pos.func_177958_n() + 1), (double)(pos.func_177956_o() + 1), (double)(pos.func_177952_p() + 1));
    }
    
    public static boolean acceptsRangeAddons(final World world, final BlockPos pos) {
        return getBlock(world, pos) != null && getBlock(world, pos).isAcceptsRangeAddon();
    }
}
