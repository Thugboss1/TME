// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.item;

import hellfirepvp.modularmachinery.common.block.BlockCustomName;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockCustomName extends ItemBlock
{
    public ItemBlockCustomName(final Block block) {
        super(block);
        this.func_77627_a(true);
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
    
    public String func_77667_c(final ItemStack stack) {
        final Block b = this.func_179223_d();
        if (b instanceof BlockCustomName) {
            final String identifier = ((BlockCustomName)b).getIdentifierForMeta(stack.func_77952_i());
            return super.func_77667_c(stack) + "." + identifier;
        }
        return super.func_77667_c(stack);
    }
}
