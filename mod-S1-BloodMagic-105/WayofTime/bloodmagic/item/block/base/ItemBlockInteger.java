// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.block.base;

import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import WayofTime.bloodmagic.block.base.BlockInteger;
import net.minecraft.item.ItemBlock;

public class ItemBlockInteger extends ItemBlock
{
    public ItemBlockInteger(final BlockInteger block) {
        super((Block)block);
        if (block.getMaxMeta() > 1) {
            this.func_77627_a(true);
        }
    }
    
    public BlockInteger getBlock() {
        return (BlockInteger)super.func_179223_d();
    }
    
    public String func_77667_c(final ItemStack stack) {
        return this.getBlock().func_149739_a() + "." + stack.func_77952_i();
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
}
