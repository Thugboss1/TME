// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.block;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;

public class ItemBlockWithMetadataAndName extends ItemBlockMod
{
    public ItemBlockWithMetadataAndName(final Block block) {
        super(block);
        this.func_77627_a(true);
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + stack.func_77952_i();
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
}
