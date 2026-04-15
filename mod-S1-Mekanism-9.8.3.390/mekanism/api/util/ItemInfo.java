// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.util;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;

public class ItemInfo
{
    public Item item;
    public int meta;
    
    public ItemInfo(final Item i, final int j) {
        this.item = i;
        this.meta = j;
    }
    
    public static ItemInfo get(final ItemStack stack) {
        return new ItemInfo(stack.func_77973_b(), stack.func_77952_i());
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof ItemInfo && ((ItemInfo)obj).item == this.item && ((ItemInfo)obj).meta == this.meta;
    }
    
    @Override
    public int hashCode() {
        int code = 1;
        code = 31 * code + System.identityHashCode(this.item);
        code = 7 * code + this.meta;
        return code;
    }
}
