// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.item.addon;

import com.buuz135.industrial.IndustrialForegoing;
import net.ndrei.teslacorelib.items.BaseAddon;

public abstract class CustomAddon extends BaseAddon
{
    protected CustomAddon(final String registryName) {
        super("industrialforegoing", IndustrialForegoing.creativeTab, registryName);
    }
    
    public abstract void createRecipe();
}
