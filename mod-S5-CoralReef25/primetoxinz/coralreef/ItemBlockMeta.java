// 
// Decompiled by Procyon v0.6.0
// 

package primetoxinz.coralreef;

import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockMeta extends ItemBlock
{
    public ItemBlockMeta(final Block block) {
        super(block);
        this.func_77656_e(0);
        this.func_77627_a(true);
    }
    
    public int func_77647_b(final int meta) {
        return meta;
    }
    
    public String func_77667_c(final ItemStack stack) {
        return super.func_77658_a() + "." + stack.func_77960_j();
    }
}
