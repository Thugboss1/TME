// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.transporter;

import mekanism.common.util.InventoryUtils;
import net.minecraft.item.ItemStack;

public class HashedItem
{
    private final ItemStack itemStack;
    private final int hashCode;
    
    public HashedItem(final ItemStack stack) {
        this.itemStack = stack;
        this.hashCode = this.initHashCode();
    }
    
    public ItemStack getStack() {
        return this.itemStack;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof HashedItem) {
            final HashedItem other = (HashedItem)obj;
            return InventoryUtils.areItemsStackable(this.itemStack, other.itemStack);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return this.hashCode;
    }
    
    private int initHashCode() {
        int code = 1;
        code = 31 * code + this.itemStack.func_77973_b().hashCode();
        if (this.itemStack.func_77942_o()) {
            code = 31 * code + this.itemStack.func_77978_p().hashCode();
        }
        code = 31 * code + this.itemStack.func_77952_i();
        return code;
    }
}
