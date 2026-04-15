// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import mekanism.common.InfuseStorage;
import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.common.recipe.inputs.InfusionInput;

public class MetallurgicInfuserRecipe extends MachineRecipe<InfusionInput, ItemStackOutput, MetallurgicInfuserRecipe>
{
    public MetallurgicInfuserRecipe(final InfusionInput input, final ItemStackOutput output) {
        super(input, output);
    }
    
    public MetallurgicInfuserRecipe(final InfusionInput input, final ItemStack output) {
        this(input, new ItemStackOutput(output));
    }
    
    public boolean inputMatches(final NonNullList<ItemStack> inventory, final int inputIndex, final InfuseStorage infuse) {
        return ((MachineRecipe<InfusionInput, OUTPUT, RECIPE>)this).getInput().use(inventory, inputIndex, infuse, false);
    }
    
    public boolean canOperate(final NonNullList<ItemStack> inventory, final int inputIndex, final int outputIndex, final InfuseStorage infuse) {
        return this.inputMatches(inventory, inputIndex, infuse) && ((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)this).getOutput().applyOutputs(inventory, outputIndex, false);
    }
    
    @Override
    public MetallurgicInfuserRecipe copy() {
        return new MetallurgicInfuserRecipe(((MachineRecipe<InfusionInput, OUTPUT, RECIPE>)this).getInput(), ((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)this).getOutput());
    }
    
    public void output(final NonNullList<ItemStack> inventory, final int inputIndex, final int outputIndex, final InfuseStorage infuseStored) {
        if (((MachineRecipe<InfusionInput, OUTPUT, RECIPE>)this).getInput().use(inventory, inputIndex, infuseStored, true)) {
            ((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)this).getOutput().applyOutputs(inventory, outputIndex, true);
        }
    }
}
