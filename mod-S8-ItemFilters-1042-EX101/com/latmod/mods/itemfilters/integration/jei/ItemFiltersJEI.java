// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.integration.jei;

import com.latmod.mods.itemfilters.item.ItemFiltersItems;
import net.minecraft.item.Item;
import mezz.jei.api.ISubtypeRegistry;
import mezz.jei.api.JEIPlugin;
import mezz.jei.api.IModPlugin;

@JEIPlugin
public class ItemFiltersJEI implements IModPlugin
{
    public void registerItemSubtypes(final ISubtypeRegistry r) {
        r.useNbtForSubtypes(new Item[] { ItemFiltersItems.MISSING });
    }
}
