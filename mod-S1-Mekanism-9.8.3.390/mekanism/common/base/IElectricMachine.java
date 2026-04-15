// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import java.util.Map;
import mekanism.common.recipe.machines.MachineRecipe;
import mekanism.common.recipe.outputs.MachineOutput;
import mekanism.common.recipe.inputs.MachineInput;

public interface IElectricMachine<INPUT extends MachineInput<INPUT>, OUTPUT extends MachineOutput<OUTPUT>, RECIPE extends MachineRecipe<INPUT, OUTPUT, RECIPE>>
{
    void onUpdate();
    
    boolean canOperate(final RECIPE p0);
    
    void operate(final RECIPE p0);
    
    Map<INPUT, RECIPE> getRecipes();
    
    RECIPE getRecipe();
    
    INPUT getInput();
}
