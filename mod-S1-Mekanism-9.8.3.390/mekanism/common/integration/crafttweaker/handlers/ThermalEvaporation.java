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
import mekanism.common.recipe.machines.ThermalEvaporationRecipe;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.integration.crafttweaker.CrafttweakerIntegration;
import mekanism.common.integration.crafttweaker.helpers.IngredientHelper;
import crafttweaker.api.item.IIngredient;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.mekanism.thermalevaporation")
@ZenRegister
public class ThermalEvaporation
{
    public static final String NAME = "Mekanism Solar Evaporation";
    
    @ZenMethod
    public static void addRecipe(final ILiquidStack liquidInput, final ILiquidStack liquidOutput) {
        if (IngredientHelper.checkNotNull("Mekanism Solar Evaporation", (IIngredient)liquidInput, (IIngredient)liquidOutput)) {
            CrafttweakerIntegration.LATE_ADDITIONS.add((IAction)new AddMekanismRecipe("Mekanism Solar Evaporation", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.THERMAL_EVAPORATION_PLANT, new ThermalEvaporationRecipe(IngredientHelper.toFluid(liquidInput), IngredientHelper.toFluid(liquidOutput))));
        }
    }
    
    @ZenMethod
    public static void removeRecipe(final IIngredient liquidInput, @Optional final IIngredient liquidOutput) {
        if (IngredientHelper.checkNotNull("Mekanism Solar Evaporation", liquidInput)) {
            CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveMekanismRecipe("Mekanism Solar Evaporation", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.THERMAL_EVAPORATION_PLANT, new IngredientWrapper(liquidOutput), new IngredientWrapper(liquidInput)));
        }
    }
    
    @ZenMethod
    public static void removeAllRecipes() {
        CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveAllMekanismRecipe("Mekanism Solar Evaporation", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.THERMAL_EVAPORATION_PLANT));
    }
}
