// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils;

import net.minecraft.item.ItemStack;

public interface IEnchantmentColorManager
{
    boolean applies(final ItemStack p0);
    
    int apply(final ItemStack p0, final int p1);
    
    default boolean shouldTruncateColorBrightness(final ItemStack stack) {
        return true;
    }
}
