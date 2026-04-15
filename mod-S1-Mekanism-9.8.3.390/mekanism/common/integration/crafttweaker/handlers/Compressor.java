// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.handlers;

import mekanism.common.integration.crafttweaker.util.RemoveAllMekanismRecipe;
import mekanism.common.integration.crafttweaker.util.RemoveMekanismRecipe;
import mekanism.common.integration.crafttweaker.util.IngredientWrapper;
import stanhebben.zenscript.annotations.Optional;
import mekanism.api.gas.Gas;
import mekanism.common.recipe.inputs.AdvancedMachineInput;
import mekanism.common.integration.crafttweaker.helpers.GasHelper;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.common.integration.crafttweaker.gas.IGasStack;
import stanhebben.zenscript.annotations.ZenMethod;
import net.minecraft.item.ItemStack;
import crafttweaker.IAction;
import java.util.List;
import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.outputs.MachineOutput;
import mekanism.common.recipe.inputs.MachineInput;
import mekanism.common.integration.crafttweaker.util.AddMekanismRecipe;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.integration.crafttweaker.CrafttweakerIntegration;
import mekanism.common.recipe.machines.OsmiumCompressorRecipe;
import java.util.ArrayList;
import crafttweaker.api.minecraft.CraftTweakerMC;
import mekanism.common.integration.crafttweaker.helpers.IngredientHelper;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.IIngredient;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.mekanism.compressor")
@ZenRegister
public class Compressor
{
    public static final String NAME = "Mekanism Compressor";
    
    @ZenMethod
    public static void addRecipe(final IIngredient ingredientInput, final IItemStack itemOutput) {
        if (IngredientHelper.checkNotNull("Mekanism Compressor", ingredientInput, (IIngredient)itemOutput)) {
            final ItemStack output = CraftTweakerMC.getItemStack(itemOutput);
            final List<OsmiumCompressorRecipe> recipes = new ArrayList<OsmiumCompressorRecipe>();
            for (final ItemStack stack : CraftTweakerMC.getIngredient(ingredientInput).func_193365_a()) {
                recipes.add(new OsmiumCompressorRecipe(stack, output));
            }
            CrafttweakerIntegration.LATE_ADDITIONS.add((IAction)new AddMekanismRecipe("Mekanism Compressor", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.OSMIUM_COMPRESSOR, (List<MachineRecipe>)recipes));
        }
    }
    
    @ZenMethod
    public static void addRecipe(final IIngredient ingredientInput, final IGasStack gasInput, final IItemStack itemOutput) {
        if (IngredientHelper.checkNotNull("Mekanism Compressor", ingredientInput, (IIngredient)gasInput, (IIngredient)itemOutput)) {
            final ItemStackOutput output = new ItemStackOutput(CraftTweakerMC.getItemStack(itemOutput));
            final Gas gas = GasHelper.toGas(gasInput).getGas();
            final List<OsmiumCompressorRecipe> recipes = new ArrayList<OsmiumCompressorRecipe>();
            for (final ItemStack stack : CraftTweakerMC.getIngredient(ingredientInput).func_193365_a()) {
                recipes.add(new OsmiumCompressorRecipe(new AdvancedMachineInput(stack, gas), output));
            }
            CrafttweakerIntegration.LATE_ADDITIONS.add((IAction)new AddMekanismRecipe("Mekanism Compressor", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.OSMIUM_COMPRESSOR, (List<MachineRecipe>)recipes));
        }
    }
    
    @ZenMethod
    public static void removeRecipe(final IIngredient itemOutput, @Optional final IIngredient itemInput, @Optional final IIngredient gasInput) {
        if (IngredientHelper.checkNotNull("Mekanism Compressor", itemOutput)) {
            CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveMekanismRecipe("Mekanism Compressor", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.OSMIUM_COMPRESSOR, new IngredientWrapper(itemOutput), new IngredientWrapper(itemInput, gasInput)));
        }
    }
    
    @ZenMethod
    public static void removeAllRecipes() {
        CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveAllMekanismRecipe("Mekanism Compressor", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.OSMIUM_COMPRESSOR));
    }
}
