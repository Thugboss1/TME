// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.integration.crafttweaker;

import crafttweaker.api.minecraft.CraftTweakerMC;
import stanhebben.zenscript.annotations.ZenMethod;
import io.github.phantamanta44.libnine.recipe.IRcp;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.threng.recipe.EtchRecipe;
import io.github.phantamanta44.libnine.LibNine;
import io.github.phantamanta44.threng.ThrEng;
import stanhebben.zenscript.annotations.Optional;
import javax.annotation.Nullable;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.item.IItemStack;
import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;

@ModOnly("crafttweaker")
@ZenRegister
@ZenClass("mods.threng.Etcher")
public class CrTClassEtcher
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient input, @Nullable @Optional final IIngredient topInput, @Nullable @Optional final IIngredient bottomInput) {
        if (topInput != null) {
            if (bottomInput != null) {
                ThrEng.PROXY.registerPostInitTask(() -> LibNine.PROXY.getRecipeManager().getRecipeList((Class)EtchRecipe.class).add((IRcp)new EtchRecipe(CrTUtils.matchInputItemStack(topInput), CrTUtils.matchInputItemStack(bottomInput), CrTUtils.matchInputItemStack(input), (ItemStack)output.getInternal())));
            }
            else {
                ThrEng.LOGGER.warn("Top ingredient specified without bottom ingredient in CraftTweaker Etcher.addRecipe call: {}", (Object)output);
            }
        }
        else {
            ThrEng.PROXY.registerPostInitTask(() -> LibNine.PROXY.getRecipeManager().getRecipeList((Class)EtchRecipe.class).add((IRcp)new EtchRecipe(CrTUtils.matchInputItemStack(input), (ItemStack)output.getInternal())));
        }
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack output) {
        ThrEng.PROXY.registerPostInitTask(() -> {
            if (!LibNine.PROXY.getRecipeManager().getRecipeList((Class)EtchRecipe.class).recipes().removeIf(r -> output.matches(CraftTweakerMC.getIItemStack(r.getOutput().getOutput())))) {
                ThrEng.LOGGER.warn("No recipes were removed for CraftTweaker Etcher.removeRecipe call: {}", (Object)output);
            }
        });
    }
}
