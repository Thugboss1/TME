// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.util;

import java.util.List;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.outputs.MachineOutput;
import mekanism.common.recipe.inputs.MachineInput;

public class AddMekanismRecipe<INPUT extends MachineInput<INPUT>, OUTPUT extends MachineOutput<OUTPUT>, RECIPE extends MachineRecipe<INPUT, OUTPUT, RECIPE>> extends RecipeMapModification<INPUT, RECIPE>
{
    public AddMekanismRecipe(final String name, final RecipeHandler.Recipe<INPUT, OUTPUT, RECIPE> recipeType, final RECIPE recipe) {
        super(name, true, recipeType);
        this.recipes.put((INPUT)recipe.getInput(), (RECIPE)recipe);
    }
    
    public AddMekanismRecipe(final String name, final RecipeHandler.Recipe<INPUT, OUTPUT, RECIPE> recipeType, final List<RECIPE> newRecipes) {
        super(name, true, recipeType);
        newRecipes.forEach(recipe -> {
            final MachineRecipe<INPUT, ?, RECIPE> machineRecipe = this.recipes.put(recipe.getInput(), (RECIPE)recipe);
        });
    }
}
