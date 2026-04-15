// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.integration.crafttweaker;

import io.github.phantamanta44.libnine.recipe.IRecipeList;
import crafttweaker.api.minecraft.CraftTweakerMC;
import stanhebben.zenscript.annotations.ZenMethod;
import io.github.phantamanta44.libnine.recipe.IRcp;
import io.github.phantamanta44.libnine.util.IDisplayableMatcher;
import net.minecraft.item.ItemStack;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.stream.Stream;
import java.util.Collection;
import io.github.phantamanta44.threng.recipe.AggRecipe;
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
@ZenClass("mods.threng.Aggregator")
public class CrTClassAggregator
{
    @ZenMethod
    public static void addRecipe(final IItemStack output, final IIngredient in1, final IIngredient in2, @Nullable @Optional final IIngredient in3) {
        ThrEng.PROXY.registerPostInitTask(() -> {
            LibNine.PROXY.getRecipeManager().getRecipeList((Class)AggRecipe.class);
            new AggRecipe((Collection<IDisplayableMatcher<ItemStack>>)Stream.of(new IIngredient[] { in1, in2, in3 }).map((Function<? super IIngredient, ?>)CrTUtils::matchInputItemStack).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()), (ItemStack)output.getInternal());
            final AggRecipe aggRecipe;
            final Object o;
            ((IRecipeList)o).add((IRcp)aggRecipe);
        });
    }
    
    @ZenMethod
    public static void removeRecipe(final IItemStack output) {
        ThrEng.PROXY.registerPostInitTask(() -> {
            if (!LibNine.PROXY.getRecipeManager().getRecipeList((Class)AggRecipe.class).recipes().removeIf(r -> output.matches(CraftTweakerMC.getIItemStack(r.getOutput().getOutput())))) {
                ThrEng.LOGGER.warn("No recipes were removed for CraftTweaker Aggregator.removeRecipe call: {}", (Object)output.toString());
            }
        });
    }
}
