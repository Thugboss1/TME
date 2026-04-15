// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.handlers;

import mekanism.common.integration.crafttweaker.util.RemoveAllMekanismRecipe;
import mekanism.common.integration.crafttweaker.util.RemoveMekanismRecipe;
import mekanism.common.integration.crafttweaker.util.IngredientWrapper;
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
import mekanism.common.recipe.inputs.ItemStackInput;
import mekanism.common.recipe.machines.SawmillRecipe;
import java.util.ArrayList;
import mekanism.common.recipe.outputs.ChanceOutput;
import crafttweaker.api.minecraft.CraftTweakerMC;
import mekanism.common.integration.crafttweaker.helpers.IngredientHelper;
import stanhebben.zenscript.annotations.Optional;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.IIngredient;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.mekanism.sawmill")
@ZenRegister
public class Sawmill
{
    public static final String NAME = "Mekanism Sawmill";
    
    @ZenMethod
    public static void addRecipe(final IIngredient ingredientInput, final IItemStack itemOutput, @Optional final IItemStack optionalItemOutput, @Optional final double optionalChance) {
        if (IngredientHelper.checkNotNull("Mekanism Sawmill", ingredientInput, (IIngredient)itemOutput)) {
            final ChanceOutput output = (optionalItemOutput == null) ? new ChanceOutput(CraftTweakerMC.getItemStack(itemOutput)) : new ChanceOutput(CraftTweakerMC.getItemStack(itemOutput), CraftTweakerMC.getItemStack(optionalItemOutput), optionalChance);
            final List<SawmillRecipe> recipes = new ArrayList<SawmillRecipe>();
            for (final ItemStack stack : CraftTweakerMC.getIngredient(ingredientInput).func_193365_a()) {
                recipes.add(new SawmillRecipe(new ItemStackInput(stack), output));
            }
            CrafttweakerIntegration.LATE_ADDITIONS.add((IAction)new AddMekanismRecipe("Mekanism Sawmill", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.PRECISION_SAWMILL, (List<MachineRecipe>)recipes));
        }
    }
    
    @ZenMethod
    public static void removeRecipe(final IIngredient itemInput, @Optional final IIngredient itemOutput, @Optional final IIngredient optionalItemOutput) {
        if (IngredientHelper.checkNotNull("Mekanism Sawmill", itemInput)) {
            CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveMekanismRecipe("Mekanism Sawmill", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.PRECISION_SAWMILL, new IngredientWrapper(itemOutput, optionalItemOutput), new IngredientWrapper(itemInput)));
        }
    }
    
    @ZenMethod
    public static void removeAllRecipes() {
        CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveAllMekanismRecipe("Mekanism Sawmill", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.PRECISION_SAWMILL));
    }
}
