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
import mekanism.api.gas.Gas;
import crafttweaker.IAction;
import java.util.List;
import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.outputs.MachineOutput;
import mekanism.common.recipe.inputs.MachineInput;
import mekanism.common.integration.crafttweaker.util.AddMekanismRecipe;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.integration.crafttweaker.CrafttweakerIntegration;
import mekanism.common.recipe.inputs.AdvancedMachineInput;
import mekanism.common.recipe.machines.InjectionRecipe;
import java.util.ArrayList;
import mekanism.common.integration.crafttweaker.helpers.GasHelper;
import mekanism.common.recipe.outputs.ItemStackOutput;
import crafttweaker.api.minecraft.CraftTweakerMC;
import mekanism.common.integration.crafttweaker.helpers.IngredientHelper;
import crafttweaker.api.item.IItemStack;
import mekanism.common.integration.crafttweaker.gas.IGasStack;
import crafttweaker.api.item.IIngredient;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.mekanism.chemical.injection")
@ZenRegister
public class ChemicalInjection
{
    public static final String NAME = "Mekanism Chemical Injection Chamber";
    
    @ZenMethod
    public static void addRecipe(final IIngredient ingredientInput, final IGasStack gasInput, final IItemStack itemOutput) {
        if (IngredientHelper.checkNotNull("Mekanism Chemical Injection Chamber", ingredientInput, (IIngredient)gasInput, (IIngredient)itemOutput)) {
            final ItemStackOutput output = new ItemStackOutput(CraftTweakerMC.getItemStack(itemOutput));
            final Gas gas = GasHelper.toGas(gasInput).getGas();
            final List<InjectionRecipe> recipes = new ArrayList<InjectionRecipe>();
            for (final ItemStack stack : CraftTweakerMC.getIngredient(ingredientInput).func_193365_a()) {
                recipes.add(new InjectionRecipe(new AdvancedMachineInput(stack, gas), output));
            }
            CrafttweakerIntegration.LATE_ADDITIONS.add((IAction)new AddMekanismRecipe("Mekanism Chemical Injection Chamber", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.CHEMICAL_INJECTION_CHAMBER, (List<MachineRecipe>)recipes));
        }
    }
    
    @ZenMethod
    public static void removeRecipe(final IIngredient itemOutput, @Optional final IIngredient itemInput, @Optional final IIngredient gasInput) {
        if (IngredientHelper.checkNotNull("Mekanism Chemical Injection Chamber", itemOutput)) {
            CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveMekanismRecipe("Mekanism Chemical Injection Chamber", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.CHEMICAL_INJECTION_CHAMBER, new IngredientWrapper(itemOutput), new IngredientWrapper(itemInput, gasInput)));
        }
    }
    
    @ZenMethod
    public static void removeAllRecipes() {
        CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveAllMekanismRecipe("Mekanism Chemical Injection Chamber", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.CHEMICAL_INJECTION_CHAMBER));
    }
}
