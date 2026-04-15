// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.betterwithmods;

import betterwithmods.common.BWRegistry;
import betterwithmods.common.registry.block.managers.CraftingManagerBlock;
import betterwithmods.common.BWMRecipes;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.IIngredient;
import stanhebben.zenscript.annotations.ZenMethod;
import com.blamejared.compat.betterwithmods.base.blockrecipes.TurntableBuilder;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.betterwithmods.Turntable")
@ModOnly("betterwithmods")
@ZenRegister
public class Turntable
{
    public static TurntableBuilder INSTANCE;
    
    @ZenMethod
    public static TurntableBuilder builder() {
        return Turntable.INSTANCE;
    }
    
    @ZenMethod
    public static void add(final IIngredient inputBlock, final IItemStack[] additionalOutput) {
        builder().buildRecipe(inputBlock, additionalOutput).build();
    }
    
    @ZenMethod
    public static void add(final IIngredient inputBlock, final IItemStack productState, final IItemStack[] additionalOutput) {
        builder().buildRecipe(inputBlock, additionalOutput).setProductState(productState).build();
    }
    
    @ZenMethod
    public static void remove(final IItemStack input) {
        Turntable.INSTANCE.removeRecipe(input);
    }
    
    @ZenMethod
    public static void removeByProductState(final IItemStack output) {
        Turntable.INSTANCE.removeRecipe(BWMRecipes.getStateFromStack(CraftTweakerMC.getItemStack(output)));
    }
    
    @ZenMethod
    public static void removeAll() {
        builder().removeAll();
    }
    
    static {
        Turntable.INSTANCE = new TurntableBuilder(() -> BWRegistry.TURNTABLE, "Turntable");
    }
}
