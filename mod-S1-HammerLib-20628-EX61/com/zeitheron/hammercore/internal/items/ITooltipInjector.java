// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.items;

import java.util.Map;
import net.minecraft.item.ItemStack;

public interface ITooltipInjector
{
    void injectVariables(final ItemStack p0, final Map<String, String> p1);
}
