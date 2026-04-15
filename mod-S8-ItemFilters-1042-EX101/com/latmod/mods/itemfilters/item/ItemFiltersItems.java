// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.item;

import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.registry.GameRegistry;

@GameRegistry.ObjectHolder("itemfilters")
public class ItemFiltersItems
{
    public static final Item FILTER;
    public static final Item MISSING;
    
    static {
        FILTER = Items.field_190931_a;
        MISSING = Items.field_190931_a;
    }
}
