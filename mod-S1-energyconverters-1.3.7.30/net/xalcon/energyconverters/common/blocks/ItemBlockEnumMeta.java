// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.blocks;

import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.IStringSerializable;

public class ItemBlockEnumMeta<T extends Enum<T> & IStringSerializable> extends ItemBlock
{
    private T[] values;
    
    public ItemBlockEnumMeta(final Block block, final T[] values) {
        super(block);
        this.func_77627_a(true);
        this.values = values;
    }
    
    public int func_77647_b(final int meta) {
        return meta;
    }
    
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + "." + this.values[stack.func_77960_j()].func_176610_l();
    }
}
