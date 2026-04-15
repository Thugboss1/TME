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
import net.minecraftforge.fluids.FluidStack;
import crafttweaker.IAction;
import java.util.List;
import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.outputs.MachineOutput;
import mekanism.common.recipe.inputs.MachineInput;
import mekanism.common.integration.crafttweaker.util.AddMekanismRecipe;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.integration.crafttweaker.CrafttweakerIntegration;
import mekanism.common.recipe.inputs.PressurizedInput;
import mekanism.common.recipe.machines.PressurizedRecipe;
import java.util.ArrayList;
import mekanism.common.recipe.outputs.PressurizedOutput;
import crafttweaker.api.minecraft.CraftTweakerMC;
import mekanism.common.integration.crafttweaker.helpers.GasHelper;
import mekanism.common.integration.crafttweaker.helpers.IngredientHelper;
import crafttweaker.api.item.IItemStack;
import mekanism.common.integration.crafttweaker.gas.IGasStack;
import crafttweaker.api.liquid.ILiquidStack;
import crafttweaker.api.item.IIngredient;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("mods.mekanism.reaction")
@ZenRegister
public class Reaction
{
    public static final String NAME = "Mekanism Reaction";
    
    @ZenMethod
    public static void addRecipe(final IIngredient ingredientInput, final ILiquidStack liquidInput, final IGasStack gasInput, final IItemStack itemOutput, final IGasStack gasOutput, final double energy, final int duration) {
        if (IngredientHelper.checkNotNull("Mekanism Reaction", ingredientInput, (IIngredient)liquidInput, (IIngredient)gasInput, (IIngredient)gasOutput)) {
            final FluidStack fluidInput = IngredientHelper.toFluid(liquidInput);
            final GasStack gas = GasHelper.toGas(gasInput);
            final PressurizedOutput output = new PressurizedOutput(CraftTweakerMC.getItemStack(itemOutput), GasHelper.toGas(gasOutput));
            final List<PressurizedRecipe> recipes = new ArrayList<PressurizedRecipe>();
            for (final ItemStack stack : CraftTweakerMC.getIngredient(ingredientInput).func_193365_a()) {
                recipes.add(new PressurizedRecipe(new PressurizedInput(stack, fluidInput, gas), output, energy, duration));
            }
            CrafttweakerIntegration.LATE_ADDITIONS.add((IAction)new AddMekanismRecipe("Mekanism Reaction", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.PRESSURIZED_REACTION_CHAMBER, (List<MachineRecipe>)recipes));
        }
    }
    
    @ZenMethod
    public static void removeRecipe(final IIngredient itemOutput, final IIngredient gasOutput, @Optional final IIngredient itemInput, @Optional final IIngredient liquidInput, @Optional final IIngredient gasInput) {
        if (IngredientHelper.checkNotNull("Mekanism Reaction", gasOutput)) {
            CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveMekanismRecipe("Mekanism Reaction", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.PRESSURIZED_REACTION_CHAMBER, new IngredientWrapper(itemOutput, gasOutput), new IngredientWrapper(itemInput, liquidInput, gasInput)));
        }
    }
    
    @ZenMethod
    public static void removeAllRecipes() {
        CrafttweakerIntegration.LATE_REMOVALS.add((IAction)new RemoveAllMekanismRecipe("Mekanism Reaction", (RecipeHandler.Recipe<MachineInput, MachineOutput, MachineRecipe>)RecipeHandler.Recipe.PRESSURIZED_REACTION_CHAMBER));
    }
}
