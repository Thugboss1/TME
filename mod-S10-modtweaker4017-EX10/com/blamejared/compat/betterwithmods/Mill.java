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
import com.blamejared.compat.betterwithmods.base.bulkrecipes.MillBuilder;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.betterwithmods.Mill")
@ModOnly("betterwithmods")
@ZenRegister
public class Mill
{
    public static MillBuilder INSTANCE;
    
    @ZenMethod
    public static MillBuilder builder() {
        return Mill.INSTANCE;
    }
    
    @ZenMethod
    public static void addRecipe(final IIngredient[] inputs, final IItemStack[] outputs) {
        Mill.INSTANCE.buildRecipe(inputs, outputs).build();
    }
    
    @Deprecated
    @ZenMethod
    public static void add(final IItemStack output, final IItemStack secondaryOutput, @NotNull final IIngredient[] inputs) {
        addRecipe(inputs, new IItemStack[] { output, secondaryOutput });
    }
    
    @Deprecated
    @ZenMethod
    public static void add(final IItemStack output, @NotNull final IIngredient[] inputs) {
        addRecipe(inputs, new IItemStack[] { output });
    }
    
    @ZenMethod
    public static void remove(final IItemStack[] output) {
        Mill.INSTANCE.removeRecipe(output);
    }
    
    @ZenMethod
    public static void removeAll() {
        builder().removeAll();
    }
    
    static {
        Mill.INSTANCE = new MillBuilder(() -> BWRegistry.MILLSTONE, "Mill");
    }
}
