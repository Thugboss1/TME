// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.plants;

import net.minecraft.world.IBlockAccess;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.BlockCrops;

public abstract class AbstractBlockMysticCrop extends BlockCrops
{
    protected static final AxisAlignedBB CROP_AABB;
    
    public AbstractBlockMysticCrop(final String name) {
        this.setRegistryName("thaumicwonders", name);
        this.func_149663_c("thaumicwonders." + this.getRegistryName().func_110623_a());
    }
    
    protected abstract IBlockState getMatureBlockState();
    
    public void func_180650_b(final World worldIn, final BlockPos pos, final IBlockState state, final Random rand) {
        super.func_180650_b(worldIn, pos, state, rand);
        if (this.func_185525_y(worldIn.func_180495_p(pos))) {
            worldIn.func_180501_a(pos, this.getMatureBlockState(), 3);
        }
    }
    
    public void func_176487_g(final World worldIn, final BlockPos pos, final IBlockState state) {
        super.func_176487_g(worldIn, pos, state);
        if (this.func_185525_y(worldIn.func_180495_p(pos))) {
            worldIn.func_180501_a(pos, this.getMatureBlockState(), 3);
        }
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return AbstractBlockMysticCrop.CROP_AABB;
    }
    
    static {
        CROP_AABB = new AxisAlignedBB(0.3, 0.0, 0.3, 0.7, 0.6, 0.7);
    }
}
