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
import crafttweaker.IAction;
import java.util.List;
import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.outputs.MachineOutput;
import mekanism.common.recipe.inputs.MachineInput;
import mekanism.common.integration.crafttweaker.util.AddMekanismRecipe;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.integration.crafttweaker.CrafttweakerIntegration;
import mekanism.common.recipe.inputs.DoubleMachineInput;
import mekanism.common.recipe.machines.CombinerRecipe;
import java.util.ArrayList;
import mekanism.common.recipe.outputs.ItemStackOutput;
import crafttweaker.api.minecraft.CraftTweakerMC;
import mekanism.common.integration.crafttweaker.helpers.IngredientHelper;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.IIngredient;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.mekanism.combiner")
@ZenRegister
public class Combiner
{
    public static final String NAME = "Mekanism Combiner";
    
    @ZenMethod
    public static void addRecipe(final IIngredient ingredientInput, final IIngredient ingredientExtra, final IItemStack itemOutput) {
        if (IngredientHelper.checkNotNull("Mekanism Combiner", ingredientInput, ingredientExtra, (IIngredient)itemOutput)) {
            final ItemStackOutput output = new ItemStackOutput(CraftTweakerMC.getItemStack(itemOutput));
            final List<CombinerRecipe> recipes = new ArrayList<CombinerRecipe>();
            final ItemStack[] extraInputs = CraftTweakerMC.getIngredient(ingredientExtra).func_193365_a();
            for (final ItemStack stack : CraftTweakerMC.getIngredient(ingredientInput).func_193365_a()) {
                for (final ItemStack extra : extraInputs) {
                    recipes.add(new CombinerRecipe(new DoubleMachineInput(stack, extra), output));
                }
            }
            CrafttweakerIntegration.LATE_ADDITIONS.add((IAction)new AddMekanismRecipe("Mekanism Combiner", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.COMBINER, (List<MachineRecipe>)recipes));
        }
    }
    
    @ZenMethod
    @Deprecated
    public static void addRecipe(final IIngredient ingredientInput, final IItemStack itemOutput) {
        if (IngredientHelper.checkNotNull("Mekanism Combiner", ingredientInput, (IIngredient)itemOutput)) {
            final ItemStack output = CraftTweakerMC.getItemStack(itemOutput);
            final List<CombinerRecipe> recipes = new ArrayList<CombinerRecipe>();
            for (final ItemStack stack : CraftTweakerMC.getIngredient(ingredientInput).func_193365_a()) {
                recipes.add(new CombinerRecipe(stack, output));
            }
            CrafttweakerIntegration.LATE_ADDITIONS.add((IAction)new AddMekanismRecipe("Mekanism Combiner", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.COMBINER, (List<MachineRecipe>)recipes));
        }
    }
    
    @ZenMethod
    public static void removeRecipe(final IIngredient itemOutput, @Optional final IIngredient itemInput, @Optional final IIngredient extraInput) {
        if (IngredientHelper.checkNotNull("Mekanism Combiner", itemOutput)) {
            CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveMekanismRecipe("Mekanism Combiner", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.COMBINER, new IngredientWrapper(itemOutput), new IngredientWrapper(itemInput, extraInput)));
        }
    }
    
    @ZenMethod
    public static void removeAllRecipes() {
        CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveAllMekanismRecipe("Mekanism Combiner", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.COMBINER));
    }
}
