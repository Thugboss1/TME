// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.utils;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;

public class MultiBlockHelper
{
    public BlockPos invalidBlock;
    public String expectedBlock;
    
    public MultiBlockHelper() {
        this.invalidBlock = null;
        this.expectedBlock = null;
    }
    
    public boolean checkBlock(final String name, final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        if (name.equals("")) {
            return true;
        }
        if (name.equals("air")) {
            return state.func_177230_c().isAir(state, (IBlockAccess)world, pos);
        }
        return ((ResourceLocation)Block.field_149771_c.func_177774_c((Object)state.func_177230_c())).toString().equals(name);
    }
    
    public void setBlock(final String name, final World world, final BlockPos pos) {
        final Block block = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation(name));
        if (block != null) {
            world.func_175656_a(pos, block.func_176223_P());
        }
        else {
            world.func_175698_g(pos);
        }
    }
    
    public void forBlock(final String name, final World world, final BlockPos pos, final BlockPos startPos, final int flag) {
    }
}
