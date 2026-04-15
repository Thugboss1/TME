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
import mekanism.common.recipe.machines.SmeltingRecipe;
import java.util.ArrayList;
import crafttweaker.api.minecraft.CraftTweakerMC;
import mekanism.common.integration.crafttweaker.helpers.IngredientHelper;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.IIngredient;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.mekanism.smelter")
@ZenRegister
public class EnergizedSmelter
{
    public static final String NAME = "Mekanism Smelter";
    private static boolean removedRecipe;
    private static boolean addedRecipe;
    
    public static boolean hasRemovedRecipe() {
        return EnergizedSmelter.removedRecipe;
    }
    
    public static boolean hasAddedRecipe() {
        return EnergizedSmelter.addedRecipe;
    }
    
    @ZenMethod
    public static void addRecipe(final IIngredient ingredientInput, final IItemStack itemOutput) {
        if (IngredientHelper.checkNotNull("Mekanism Smelter", ingredientInput, (IIngredient)itemOutput)) {
            final ItemStack output = CraftTweakerMC.getItemStack(itemOutput);
            final List<SmeltingRecipe> recipes = new ArrayList<SmeltingRecipe>();
            for (final ItemStack stack : CraftTweakerMC.getIngredient(ingredientInput).func_193365_a()) {
                recipes.add(new SmeltingRecipe(stack, output));
            }
            CrafttweakerIntegration.LATE_ADDITIONS.add((IAction)new AddMekanismRecipe("Mekanism Smelter", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.ENERGIZED_SMELTER, (List<MachineRecipe>)recipes));
            EnergizedSmelter.addedRecipe = true;
        }
    }
    
    @ZenMethod
    public static void removeRecipe(final IIngredient itemInput, @Optional final IIngredient itemOutput) {
        if (IngredientHelper.checkNotNull("Mekanism Smelter", itemInput)) {
            CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveMekanismRecipe("Mekanism Smelter", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.ENERGIZED_SMELTER, new IngredientWrapper(itemOutput), new IngredientWrapper(itemInput)));
            EnergizedSmelter.removedRecipe = true;
        }
    }
    
    @ZenMethod
    public static void removeAllRecipes() {
        CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveAllMekanismRecipe("Mekanism Smelter", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.ENERGIZED_SMELTER));
    }
    
    static {
        EnergizedSmelter.removedRecipe = false;
        EnergizedSmelter.addedRecipe = false;
    }
}
