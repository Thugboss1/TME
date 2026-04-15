// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.crafting.impl;

import net.minecraft.item.crafting.Ingredient;
import net.minecraftforge.oredict.OreIngredient;

public class ODIngredient extends MCIngredient
{
    public final String ore;
    
    public ODIngredient(final String ore) {
        super((Ingredient)new OreIngredient(ore));
        this.ore = ore;
    }
}
