// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import mekanism.common.recipe.outputs.ChanceOutput;
import mekanism.common.recipe.inputs.ItemStackInput;

public abstract class ChanceMachineRecipe<RECIPE extends ChanceMachineRecipe<RECIPE>> extends MachineRecipe<ItemStackInput, ChanceOutput, RECIPE>
{
    public ChanceMachineRecipe(final ItemStackInput input, final ChanceOutput output) {
        super(input, output);
    }
    
    public boolean inputMatches(final NonNullList<ItemStack> inventory, final int inputIndex) {
        return this.getInput().useItemStackFromInventory(inventory, inputIndex, false);
    }
    
    public boolean canOperate(final NonNullList<ItemStack> inventory, final int inputIndex, final int primaryIndex, final int secondaryIndex) {
        return this.inputMatches(inventory, inputIndex) && this.getOutput().applyOutputs(inventory, primaryIndex, secondaryIndex, false);
    }
    
    public void operate(final NonNullList<ItemStack> inventory, final int inputIndex, final int primaryIndex, final int secondaryIndex) {
        if (this.getInput().useItemStackFromInventory(inventory, inputIndex, true)) {
            this.getOutput().applyOutputs(inventory, primaryIndex, secondaryIndex, true);
        }
    }
}
