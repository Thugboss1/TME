// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.mc;

import net.minecraft.init.Blocks;
import net.minecraft.block.BlockAir;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;

public class BlockUtils
{
    public static IBlockState getState(final ItemStack stack) {
        final Block block = Block.func_149634_a(stack.func_77973_b());
        if (block != null && !(block instanceof BlockAir)) {
            return getState(block, stack.func_77960_j());
        }
        return Blocks.field_150350_a.func_176223_P();
    }
    
    public static IBlockState getState(final Block block, final int meta) {
        try {
            return block.func_176203_a(meta);
        }
        catch (final Exception e) {
            return block.func_176223_P();
        }
    }
}
