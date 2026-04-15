// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.handlers;

import mekanism.common.integration.crafttweaker.util.RemoveAllMekanismRecipe;
import mekanism.common.integration.crafttweaker.util.RemoveMekanismRecipe;
import mekanism.common.integration.crafttweaker.util.IngredientWrapper;
import stanhebben.zenscript.annotations.Optional;
import stanhebben.zenscript.annotations.ZenMethod;
import net.minecraft.item.ItemStack;
import mekanism.api.gas.GasStack;
import crafttweaker.IAction;
import java.util.List;
import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.outputs.MachineOutput;
import mekanism.common.recipe.inputs.MachineInput;
import mekanism.common.integration.crafttweaker.util.AddMekanismRecipe;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.integration.crafttweaker.CrafttweakerIntegration;
import crafttweaker.api.minecraft.CraftTweakerMC;
import mekanism.common.recipe.machines.DissolutionRecipe;
import java.util.ArrayList;
import mekanism.common.integration.crafttweaker.helpers.GasHelper;
import mekanism.common.integration.crafttweaker.helpers.IngredientHelper;
import mekanism.common.integration.crafttweaker.gas.IGasStack;
import crafttweaker.api.item.IIngredient;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.mekanism.chemical.dissolution")
@ZenRegister
public class ChemicalDissolution
{
    public static final String NAME = "Mekanism Chemical Dissolution Chamber";
    
    @ZenMethod
    public static void addRecipe(final IIngredient ingredientInput, final IGasStack gasOutput) {
        if (IngredientHelper.checkNotNull("Mekanism Chemical Dissolution Chamber", ingredientInput, (IIngredient)gasOutput)) {
            final GasStack output = GasHelper.toGas(gasOutput);
            final List<DissolutionRecipe> recipes = new ArrayList<DissolutionRecipe>();
            for (final ItemStack stack : CraftTweakerMC.getIngredient(ingredientInput).func_193365_a()) {
                recipes.add(new DissolutionRecipe(stack, output));
            }
            CrafttweakerIntegration.LATE_ADDITIONS.add((IAction)new AddMekanismRecipe("Mekanism Chemical Dissolution Chamber", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.CHEMICAL_DISSOLUTION_CHAMBER, (List<MachineRecipe>)recipes));
        }
    }
    
    @ZenMethod
    public static void removeRecipe(final IIngredient gasOutput, @Optional final IIngredient itemInput) {
        if (IngredientHelper.checkNotNull("Mekanism Chemical Dissolution Chamber", gasOutput)) {
            CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveMekanismRecipe("Mekanism Chemical Dissolution Chamber", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.CHEMICAL_DISSOLUTION_CHAMBER, new IngredientWrapper(gasOutput), new IngredientWrapper(itemInput)));
        }
    }
    
    @ZenMethod
    public static void removeAllRecipes() {
        CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveAllMekanismRecipe("Mekanism Chemical Dissolution Chamber", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.CHEMICAL_DISSOLUTION_CHAMBER));
    }
}
