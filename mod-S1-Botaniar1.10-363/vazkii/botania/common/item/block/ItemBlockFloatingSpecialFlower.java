// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.block;

import net.minecraft.util.text.translation.I18n;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;

public class ItemBlockFloatingSpecialFlower extends ItemBlockSpecialFlower
{
    public ItemBlockFloatingSpecialFlower(final Block block1) {
        super(block1);
    }
    
    @Nonnull
    public String func_77653_i(@Nonnull final ItemStack stack) {
        final String flowerName = this.func_77667_c(stack) + ".name";
        return String.format(I18n.func_74838_a("botaniamisc.floatingPrefix"), I18n.func_74838_a(flowerName));
    }
}
