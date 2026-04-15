// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import net.minecraft.item.ItemStack;
import mekanism.common.recipe.outputs.ChanceOutput;
import mekanism.common.recipe.inputs.ItemStackInput;

public class SawmillRecipe extends ChanceMachineRecipe<SawmillRecipe>
{
    public SawmillRecipe(final ItemStackInput input, final ChanceOutput output) {
        super(input, output);
    }
    
    public SawmillRecipe(final ItemStack input, final ItemStack primaryOutput, final ItemStack secondaryOutput, final double chance) {
        this(new ItemStackInput(input), new ChanceOutput(primaryOutput, secondaryOutput, chance));
    }
    
    public SawmillRecipe(final ItemStack input, final ItemStack primaryOutput) {
        this(new ItemStackInput(input), new ChanceOutput(primaryOutput));
    }
    
    @Override
    public SawmillRecipe copy() {
        return new SawmillRecipe(((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)this).getInput().copy(), ((MachineRecipe<INPUT, ChanceOutput, RECIPE>)this).getOutput().copy());
    }
}
