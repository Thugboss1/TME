// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.integration.crafttweaker;

import crafttweaker.api.minecraft.CraftTweakerMC;
import stanhebben.zenscript.annotations.ZenMethod;
import io.github.phantamanta44.libnine.recipe.IRcp;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.threng.recipe.EnergizeRecipe;
import io.github.phantamanta44.libnine.LibNine;
import io.github.phantamanta44.threng.ThrEng;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;

@ModOnly("crafttweaker")
@ZenRegister
@ZenClass("mods.threng.Energizer")
public class CrTClassEnergizer
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient input, final int energy) {
        ThrEng.PROXY.registerPostInitTask(() -> LibNine.PROXY.getRecipeManager().getRecipeList((Class)EnergizeRecipe.class).add((IRcp)new EnergizeRecipe(CrTUtils.matchInputItemStack(input), energy, (ItemStack)output.getInternal())));
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack output) {
        ThrEng.PROXY.registerPostInitTask(() -> {
            if (!LibNine.PROXY.getRecipeManager().getRecipeList((Class)EnergizeRecipe.class).recipes().removeIf(r -> output.matches(CraftTweakerMC.getIItemStack(r.getOutput().getOutput())))) {
                ThrEng.LOGGER.warn("No recipes were removed for CraftTweaker Energizer.removeRecipe call: {}", (Object)output.toString());
            }
        });
    }
}
