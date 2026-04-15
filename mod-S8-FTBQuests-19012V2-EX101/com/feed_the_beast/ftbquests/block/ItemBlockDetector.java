// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.block;

import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockDetector extends ItemBlock
{
    public ItemBlockDetector(final Block block) {
        super(block);
        this.func_77627_a(true);
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
    
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + "." + BlockDetector.Variant.VALUES[stack.func_77960_j()].func_176610_l();
    }
}
