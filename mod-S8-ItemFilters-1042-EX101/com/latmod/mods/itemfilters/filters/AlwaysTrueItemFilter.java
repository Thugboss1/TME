// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.filters;

import net.minecraft.item.ItemStack;
import com.latmod.mods.itemfilters.api.IRegisteredItemFilter;

public enum AlwaysTrueItemFilter implements IRegisteredItemFilter
{
    INSTANCE;
    
    @Override
    public String getID() {
        return "always_true";
    }
    
    @Override
    public boolean filter(final ItemStack stack) {
        return true;
    }
}
