// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.api.items;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface IItemFilter
{
    boolean isItemFilter(@Nonnull final ItemStack p0);
    
    boolean matches(@Nonnull final ItemStack p0, final ItemStack p1);
}
