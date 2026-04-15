// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.zlib.blocks;

import net.minecraft.block.Block;
import net.minecraft.block.properties.IProperty;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;

public abstract class FacingBlockSmall extends FacingBlock
{
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_176198_a(final World world, final BlockPos pos, final EnumFacing side) {
        return canPlaceBlock(world, pos, side.func_176734_d());
    }
    
    public boolean func_176196_c(final World world, final BlockPos pos) {
        for (final EnumFacing enumfacing : EnumFacing.values()) {
            if (canPlaceBlock(world, pos, enumfacing)) {
                return true;
            }
        }
        return false;
    }
    
    protected static boolean canPlaceBlock(final World world, final BlockPos pos, final EnumFacing direction) {
        final BlockPos blockpos = pos.func_177972_a(direction);
        return world.func_180495_p(blockpos).isSideSolid((IBlockAccess)world, blockpos, direction.func_176734_d());
    }
    
    @Override
    public IBlockState func_180642_a(final World world, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return canPlaceBlock(world, pos, facing.func_176734_d()) ? this.func_176223_P().func_177226_a((IProperty)FacingBlockSmall.field_176387_N, (Comparable)facing) : this.func_176223_P().func_177226_a((IProperty)FacingBlockSmall.field_176387_N, (Comparable)EnumFacing.DOWN);
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block block, final BlockPos fromPos) {
        if (this.checkForDrop(world, pos, state) && !canPlaceBlock(world, pos, ((EnumFacing)state.func_177229_b((IProperty)FacingBlockSmall.field_176387_N)).func_176734_d())) {
            this.func_176226_b(world, pos, state, 0);
            world.func_175698_g(pos);
        }
    }
    
    protected boolean checkForDrop(final World world, final BlockPos pos, final IBlockState state) {
        if (this.func_176196_c(world, pos)) {
            return true;
        }
        this.func_176226_b(world, pos, state, 0);
        world.func_175698_g(pos);
        return false;
    }
}
