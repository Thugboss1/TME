// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.items;

import net.minecraft.item.ItemStack;

public interface ICustomEnchantColorItem
{
    int getEnchantEffectColor(final ItemStack p0);
    
    default boolean shouldTruncateColorBrightness(final ItemStack stack) {
        return true;
    }
}
