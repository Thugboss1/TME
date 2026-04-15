// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public class ItemSpellCloth extends ItemMod
{
    public ItemSpellCloth() {
        super("spellCloth");
        this.func_77656_e(35);
        this.func_77625_d(1);
        this.setNoRepair();
    }
    
    public boolean isBookEnchantable(final ItemStack stack, final ItemStack book) {
        return false;
    }
    
    public boolean hasContainerItem(final ItemStack stack) {
        return true;
    }
    
    @Nonnull
    public ItemStack getContainerItem(@Nonnull final ItemStack itemStack) {
        final ItemStack stack = itemStack.func_77946_l();
        stack.func_77964_b(stack.func_77952_i() + 1);
        return stack;
    }
}
