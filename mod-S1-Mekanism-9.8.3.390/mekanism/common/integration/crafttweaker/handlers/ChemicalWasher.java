// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.handlers;

import mekanism.common.integration.crafttweaker.util.RemoveAllMekanismRecipe;
import mekanism.common.integration.crafttweaker.util.RemoveMekanismRecipe;
import mekanism.common.integration.crafttweaker.util.IngredientWrapper;
import stanhebben.zenscript.annotations.Optional;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.outputs.MachineOutput;
import mekanism.common.recipe.inputs.MachineInput;
import mekanism.common.integration.crafttweaker.util.AddMekanismRecipe;
import mekanism.common.recipe.machines.WasherRecipe;
import mekanism.common.integration.crafttweaker.helpers.GasHelper;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.integration.crafttweaker.CrafttweakerIntegration;
import mekanism.common.integration.crafttweaker.helpers.IngredientHelper;
import crafttweaker.api.item.IIngredient;
import mekanism.common.integration.crafttweaker.gas.IGasStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.mekanism.chemical.washer")
@ZenRegister
public class ChemicalWasher
{
    public static final String NAME = "Mekanism Chemical Washer";
    
    @ZenMethod
    public static void addRecipe(final IGasStack gasInput, final IGasStack gasOutput) {
        if (IngredientHelper.checkNotNull("Mekanism Chemical Washer", (IIngredient)gasInput, (IIngredient)gasOutput)) {
            CrafttweakerIntegration.LATE_ADDITIONS.add((IAction)new AddMekanismRecipe("Mekanism Chemical Washer", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.CHEMICAL_WASHER, new WasherRecipe(GasHelper.toGas(gasInput), GasHelper.toGas(gasOutput))));
        }
    }
    
    @ZenMethod
    public static void removeRecipe(final IIngredient gasOutput, @Optional final IIngredient gasInput) {
        if (IngredientHelper.checkNotNull("Mekanism Chemical Washer", gasOutput)) {
            CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveMekanismRecipe("Mekanism Chemical Washer", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.CHEMICAL_WASHER, new IngredientWrapper(gasOutput), new IngredientWrapper(gasInput)));
        }
    }
    
    @ZenMethod
    public static void removeAllRecipes() {
        CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveAllMekanismRecipe("Mekanism Chemical Washer", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.CHEMICAL_WASHER));
    }
}
