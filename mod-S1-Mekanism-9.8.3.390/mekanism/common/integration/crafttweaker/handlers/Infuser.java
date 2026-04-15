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
import mekanism.api.infuse.InfuseType;
import crafttweaker.IAction;
import java.util.List;
import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.outputs.MachineOutput;
import mekanism.common.recipe.inputs.MachineInput;
import mekanism.common.integration.crafttweaker.util.AddMekanismRecipe;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.integration.crafttweaker.CrafttweakerIntegration;
import mekanism.common.recipe.inputs.InfusionInput;
import mekanism.common.recipe.machines.MetallurgicInfuserRecipe;
import java.util.ArrayList;
import mekanism.common.recipe.outputs.ItemStackOutput;
import crafttweaker.api.minecraft.CraftTweakerMC;
import mekanism.api.infuse.InfuseRegistry;
import mekanism.common.integration.crafttweaker.helpers.IngredientHelper;
import crafttweaker.CraftTweakerAPI;
import crafttweaker.api.item.IItemStack;
import crafttweaker.api.item.IIngredient;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.mekanism.infuser")
@ZenRegister
public class Infuser
{
    public static final String NAME = "Mekanism Metallurgic Infuser";
    
    @ZenMethod
    public static void addRecipe(final String infuseType, final int infuseAmount, final IIngredient ingredientInput, final IItemStack itemOutput) {
        if (infuseType == null || infuseType.isEmpty()) {
            CraftTweakerAPI.logError(String.format("Required parameters missing for %s Recipe.", "Mekanism Metallurgic Infuser"));
            return;
        }
        if (IngredientHelper.checkNotNull("Mekanism Metallurgic Infuser", ingredientInput, (IIngredient)itemOutput)) {
            final InfuseType type = InfuseRegistry.get(infuseType);
            final ItemStackOutput output = new ItemStackOutput(CraftTweakerMC.getItemStack(itemOutput));
            final List<MetallurgicInfuserRecipe> recipes = new ArrayList<MetallurgicInfuserRecipe>();
            for (final ItemStack stack : CraftTweakerMC.getIngredient(ingredientInput).func_193365_a()) {
                recipes.add(new MetallurgicInfuserRecipe(new InfusionInput(type, infuseAmount, stack), output));
            }
            CrafttweakerIntegration.LATE_ADDITIONS.add((IAction)new AddMekanismRecipe("Mekanism Metallurgic Infuser", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.METALLURGIC_INFUSER, (List<MachineRecipe>)recipes));
        }
    }
    
    @ZenMethod
    public static void removeRecipe(final IIngredient itemOutput, @Optional final IIngredient itemInput, @Optional final String infuseType) {
        if (IngredientHelper.checkNotNull("Mekanism Metallurgic Infuser", itemOutput)) {
            CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveMekanismRecipe("Mekanism Metallurgic Infuser", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.METALLURGIC_INFUSER, new IngredientWrapper(itemOutput), new IngredientWrapper(itemInput, infuseType)));
        }
    }
    
    @ZenMethod
    public static void removeAllRecipes() {
        CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveAllMekanismRecipe("Mekanism Metallurgic Infuser", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.METALLURGIC_INFUSER));
    }
}
