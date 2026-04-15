// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.items.misc;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import com.verdantartifice.thaumicwonders.common.items.base.ItemTW;

public class ItemDisjunctionCloth extends ItemTW
{
    public ItemDisjunctionCloth() {
        super("disjunction_cloth");
        this.func_77656_e(50);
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
        final ItemStack newStack = itemStack.func_77946_l();
        newStack.func_77964_b(itemStack.func_77952_i() + 1);
        return newStack;
    }
}
