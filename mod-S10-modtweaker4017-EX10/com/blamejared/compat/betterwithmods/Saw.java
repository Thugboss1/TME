// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.betterwithmods;

import betterwithmods.common.BWRegistry;
import betterwithmods.common.registry.block.managers.CraftingManagerBlock;
import stanhebben.zenscript.annotations.NotNull;
import crafttweaker.api.item.IItemStack;
import javax.annotation.Nonnull;
import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.annotations.ZenMethod;
import com.blamejared.compat.betterwithmods.base.blockrecipes.SawBuilder;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.betterwithmods.Saw")
@ModOnly("betterwithmods")
@ZenRegister
public class Saw
{
    public static SawBuilder INSTANCE;
    
    @ZenMethod
    public static SawBuilder builder() {
        return Saw.INSTANCE;
    }
    
    @ZenMethod
    public static void add(@Nonnull final IIngredient input, final IItemStack[] output) {
        builder().buildRecipe(input, output).build();
    }
    
    @Deprecated
    @ZenMethod
    public static void add(final IItemStack[] output, @NotNull final IIngredient input) {
        add(input, output);
    }
    
    @ZenMethod
    public static void remove(final IItemStack input) {
        Saw.INSTANCE.removeRecipe(input);
    }
    
    @ZenMethod
    public static void remove(final IItemStack[] outputs) {
        Saw.INSTANCE.removeRecipe(outputs);
    }
    
    @ZenMethod
    public static void removeAll() {
        builder().removeAll();
    }
    
    static {
        Saw.INSTANCE = new SawBuilder(() -> BWRegistry.WOOD_SAW, "Saw");
    }
}
