// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.integration.crafttweaker;

import crafttweaker.api.minecraft.CraftTweakerMC;
import stanhebben.zenscript.annotations.ZenMethod;
import io.github.phantamanta44.libnine.recipe.IRcp;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.threng.recipe.PurifyRecipe;
import io.github.phantamanta44.libnine.LibNine;
import io.github.phantamanta44.threng.ThrEng;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;

@ModOnly("crafttweaker")
@ZenRegister
@ZenClass("mods.threng.Centrifuge")
public class CrTClassCentrifuge
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient input) {
        ThrEng.PROXY.registerPostInitTask(() -> LibNine.PROXY.getRecipeManager().getRecipeList((Class)PurifyRecipe.class).add((IRcp)new PurifyRecipe(CrTUtils.matchInputItemStack(input), (ItemStack)output.getInternal())));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack output) {
        ThrEng.PROXY.registerPostInitTask(() -> {
            if (!LibNine.PROXY.getRecipeManager().getRecipeList((Class)PurifyRecipe.class).recipes().removeIf(r -> output.matches(CraftTweakerMC.getIItemStack(r.getOutput().getOutput())))) {
                ThrEng.LOGGER.warn("No recipes were removed for CraftTweaker Centrifuge.removeRecipe call: {}", (Object)output.toString());
            }
        });
    }
}
