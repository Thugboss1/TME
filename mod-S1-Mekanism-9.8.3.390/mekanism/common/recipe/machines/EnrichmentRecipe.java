// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import net.minecraft.item.ItemStack;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.common.recipe.inputs.ItemStackInput;

public class EnrichmentRecipe extends BasicMachineRecipe<EnrichmentRecipe>
{
    public EnrichmentRecipe(final ItemStackInput input, final ItemStackOutput output) {
        super(input, output);
    }
    
    public EnrichmentRecipe(final ItemStack input, final ItemStack output) {
        super(input, output);
    }
    
    @Override
    public EnrichmentRecipe copy() {
        return new EnrichmentRecipe(((MachineRecipe<ItemStackInput, OUTPUT, RECIPE>)this).getInput().copy(), ((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)this).getOutput().copy());
    }
}
