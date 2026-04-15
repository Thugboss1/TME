// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import mekanism.common.MekanismFluids;
import net.minecraft.item.ItemStack;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.common.recipe.inputs.AdvancedMachineInput;

public class PurificationRecipe extends AdvancedMachineRecipe<PurificationRecipe>
{
    public PurificationRecipe(final AdvancedMachineInput input, final ItemStackOutput output) {
        super(input, output);
    }
    
    public PurificationRecipe(final ItemStack input, final ItemStack output) {
        super(input, MekanismFluids.Oxygen, output);
    }
    
    @Override
    public PurificationRecipe copy() {
        return new PurificationRecipe(((MachineRecipe<AdvancedMachineInput, OUTPUT, RECIPE>)this).getInput().copy(), ((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)this).getOutput().copy());
    }
}
