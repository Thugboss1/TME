// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.block;

import vazkii.botania.common.block.decor.quartz.BlockSpecialQuartz;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemMultiTexture;

public class ItemBlockSpecialQuartz extends ItemMultiTexture
{
    public ItemBlockSpecialQuartz(final Block par1) {
        super(par1, par1, new String[] { "" });
    }
    
    @Nonnull
    public String func_77667_c(@Nonnull final ItemStack stack) {
        return (stack.func_77952_i() >= 3) ? "" : ((BlockSpecialQuartz)this.field_150939_a).getNames()[stack.func_77952_i()];
    }
}
