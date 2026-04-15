// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import net.minecraft.item.EnumDyeColor;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockPlastic extends ItemBlock
{
    public Block metaBlock;
    
    public ItemBlockPlastic(final Block block) {
        super(block);
        this.metaBlock = block;
        this.func_77627_a(true);
    }
    
    public int func_77647_b(final int i) {
        return i;
    }
    
    @Nonnull
    public String func_77653_i(@Nonnull final ItemStack stack) {
        final EnumDyeColor dyeColour = EnumDyeColor.func_176766_a(stack.func_77952_i() & 0xF);
        final EnumColor colour = EnumColor.DYES[dyeColour.func_176767_b()];
        if (LangUtils.canLocalize(this.func_77667_c(stack) + "." + colour.dyeName)) {
            return LangUtils.localize(this.func_77667_c(stack) + "." + colour.dyeName);
        }
        String colourName;
        if (colour == EnumColor.BLACK) {
            colourName = EnumColor.DARK_GREY + colour.getDyeName();
        }
        else {
            colourName = colour.getDyedName();
        }
        return colourName + " " + super.func_77653_i(stack);
    }
}
