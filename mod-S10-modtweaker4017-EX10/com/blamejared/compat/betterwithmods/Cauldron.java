// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.betterwithmods;

import betterwithmods.common.BWRegistry;
import betterwithmods.common.registry.bulk.manager.CraftingManagerBulk;
import stanhebben.zenscript.annotations.NotNull;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.annotations.ZenMethod;
import com.blamejared.compat.betterwithmods.base.bulkrecipes.CookingPotBuilder;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.betterwithmods.Cauldron")
@ModOnly("betterwithmods")
@ZenRegister
public class Cauldron
{
    public static CookingPotBuilder INSTANCE;
    
    @ZenMethod
    public static CookingPotBuilder builder() {
        return Cauldron.INSTANCE;
    }
    
    @ZenMethod
    public static void addStoked(final IIngredient[] inputs, final IItemStack[] outputs) {
        Cauldron.INSTANCE.buildRecipe(inputs, outputs).setHeat(2).build();
    }
    
    @ZenMethod
    public static void addUnstoked(final IIngredient[] inputs, final IItemStack[] outputs) {
        Cauldron.INSTANCE.buildRecipe(inputs, outputs).setHeat(1).build();
    }
    
    @Deprecated
    @ZenMethod
    public static void add(final IItemStack output, final IItemStack secondaryOutput, @NotNull final IIngredient[] inputs) {
        addUnstoked(inputs, new IItemStack[] { output, secondaryOutput });
    }
    
    @Deprecated
    @ZenMethod
    public static void add(final IItemStack output, @NotNull final IIngredient[] inputs) {
        addUnstoked(inputs, new IItemStack[] { output });
    }
    
    @ZenMethod
    public static void remove(final IItemStack[] output) {
        Cauldron.INSTANCE.removeRecipe(output);
    }
    
    @ZenMethod
    public static void removeAll() {
        builder().removeAll();
    }
    
    static {
        Cauldron.INSTANCE = new CookingPotBuilder(() -> BWRegistry.CAULDRON, "Cauldron");
    }
}
