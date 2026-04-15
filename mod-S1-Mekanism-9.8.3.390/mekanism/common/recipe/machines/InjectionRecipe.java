// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import mekanism.api.gas.Gas;
import net.minecraft.item.ItemStack;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.common.recipe.inputs.AdvancedMachineInput;

public class InjectionRecipe extends AdvancedMachineRecipe<InjectionRecipe>
{
    public InjectionRecipe(final AdvancedMachineInput input, final ItemStackOutput output) {
        super(input, output);
    }
    
    public InjectionRecipe(final ItemStack input, final Gas gas, final ItemStack output) {
        super(input, gas, output);
    }
    
    @Override
    public InjectionRecipe copy() {
        return new InjectionRecipe(((MachineRecipe<AdvancedMachineInput, OUTPUT, RECIPE>)this).getInput().copy(), ((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)this).getOutput().copy());
    }
}
