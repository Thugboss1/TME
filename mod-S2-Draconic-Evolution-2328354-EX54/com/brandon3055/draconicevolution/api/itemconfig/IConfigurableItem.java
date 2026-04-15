// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api.itemconfig;

import net.minecraft.item.ItemStack;

public interface IConfigurableItem
{
    ItemConfigFieldRegistry getFields(final ItemStack p0, final ItemConfigFieldRegistry p1);
    
    default void onFieldChanged(final ItemStack stack, final IItemConfigField field) {
    }
    
    int getProfileCount(final ItemStack p0);
}
