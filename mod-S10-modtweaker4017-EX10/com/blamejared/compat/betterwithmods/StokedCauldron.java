// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.betterwithmods;

import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.NotNull;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@Deprecated
@ZenClass("mods.betterwithmods.StokedCauldron")
@ModOnly("betterwithmods")
@ZenRegister
public class StokedCauldron
{
    @Deprecated
    @ZenMethod
    public static void add(final IItemStack output, final IItemStack secondaryOutput, @NotNull final IIngredient[] inputs) {
        Cauldron.INSTANCE.buildRecipe(inputs, new IItemStack[] { output, secondaryOutput }).setHeat(2).build();
    }
    
    @Deprecated
    @ZenMethod
    public static void add(final IItemStack output, @NotNull final IIngredient[] inputs) {
        Cauldron.INSTANCE.buildRecipe(inputs, new IItemStack[] { output }).setHeat(2).build();
    }
    
    @Deprecated
    @ZenMethod
    public static void remove(final IItemStack[] output) {
        Cauldron.remove(output);
    }
}
