// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.integration.forestry;

import com.latmod.mods.itemfilters.api.IRegisteredItemFilter;
import java.util.function.Supplier;
import com.latmod.mods.itemfilters.api.ItemFiltersAPI;

public class ForestryIntegration
{
    public static void init() {
        ItemFiltersAPI.register("bee", (Supplier<IRegisteredItemFilter>)BeeFilter::new);
    }
}
