// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.util;

import crafttweaker.CraftTweakerAPI;
import mekanism.common.integration.crafttweaker.helpers.IngredientHelper;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.outputs.MachineOutput;
import mekanism.common.recipe.inputs.MachineInput;

public class RemoveMekanismRecipe<INPUT extends MachineInput<INPUT>, OUTPUT extends MachineOutput<OUTPUT>, RECIPE extends MachineRecipe<INPUT, OUTPUT, RECIPE>> extends RecipeMapModification<INPUT, RECIPE>
{
    private final IngredientWrapper input;
    private final IngredientWrapper output;
    
    public RemoveMekanismRecipe(final String name, final RecipeHandler.Recipe<INPUT, OUTPUT, RECIPE> recipeType, final IngredientWrapper output, final IngredientWrapper input) {
        super(name, false, recipeType);
        this.input = input;
        this.output = output;
    }
    
    @Override
    public void apply() {
        this.map.forEach((key, value) -> {
            if (IngredientHelper.matches(key, this.input) && IngredientHelper.matches(value.getOutput(), this.output)) {
                this.recipes.put((INPUT)key, (RECIPE)value);
            }
            return;
        });
        if (this.recipes.isEmpty()) {
            String warning = "";
            if (this.input.isEmpty()) {
                if (!this.output.isEmpty()) {
                    warning = String.format("output: '%s'", this.output.toString());
                }
            }
            else if (this.output.isEmpty()) {
                warning = String.format("input: '%s'", this.input.toString());
            }
            else {
                warning = String.format("input: '%s' and output: '%s'", this.input.toString(), this.output.toString());
            }
            if (!warning.isEmpty()) {
                CraftTweakerAPI.logWarning(String.format("No %s recipe found for %s. Command ignored!", this.name, warning));
            }
        }
        else {
            super.apply();
            CraftTweakerAPI.logInfo(super.describe());
        }
    }
    
    @Override
    public String describe() {
        return null;
    }
}
