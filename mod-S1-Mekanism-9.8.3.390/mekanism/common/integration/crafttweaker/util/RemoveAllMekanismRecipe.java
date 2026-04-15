// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.crafttweaker.util;

import java.util.Map;
import mekanism.common.recipe.RecipeHandler;
import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.outputs.MachineOutput;
import mekanism.common.recipe.inputs.MachineInput;

public class RemoveAllMekanismRecipe<INPUT extends MachineInput<INPUT>, OUTPUT extends MachineOutput<OUTPUT>, RECIPE extends MachineRecipe<INPUT, OUTPUT, RECIPE>> extends RecipeMapModification<INPUT, RECIPE>
{
    public RemoveAllMekanismRecipe(final String name, final RecipeHandler.Recipe<INPUT, OUTPUT, RECIPE> recipeType) {
        super(name, false, recipeType);
    }
    
    @Override
    public void apply() {
        this.recipes.putAll((Map<? extends INPUT, ? extends RECIPE>)this.map);
        super.apply();
    }
    
    @Override
    public String describe() {
        return "Removed all recipes for " + this.name;
    }
}
