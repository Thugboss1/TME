// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.common.recipe.inputs.DoubleMachineInput;

public class CombinerRecipe extends DoubleMachineRecipe<CombinerRecipe>
{
    public CombinerRecipe(final DoubleMachineInput input, final ItemStackOutput output) {
        super(input, output);
    }
    
    public CombinerRecipe(final ItemStack input, final ItemStack extra, final ItemStack output) {
        super(input, extra, output);
    }
    
    @Deprecated
    public CombinerRecipe(final ItemStack input, final ItemStack output) {
        super(input, new ItemStack(Blocks.field_150347_e), output);
    }
    
    @Override
    public CombinerRecipe copy() {
        return new CombinerRecipe(((MachineRecipe<DoubleMachineInput, OUTPUT, RECIPE>)this).getInput().copy(), ((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)this).getOutput().copy());
    }
}
