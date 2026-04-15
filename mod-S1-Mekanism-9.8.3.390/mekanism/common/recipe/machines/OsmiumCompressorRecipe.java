// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.recipe.machines;

import mekanism.common.MekanismFluids;
import net.minecraft.item.ItemStack;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.common.recipe.inputs.AdvancedMachineInput;

public class OsmiumCompressorRecipe extends AdvancedMachineRecipe<OsmiumCompressorRecipe>
{
    public OsmiumCompressorRecipe(final AdvancedMachineInput input, final ItemStackOutput output) {
        super(input, output);
    }
    
    public OsmiumCompressorRecipe(final ItemStack input, final ItemStack output) {
        super(input, MekanismFluids.LiquidOsmium, output);
    }
    
    @Override
    public OsmiumCompressorRecipe copy() {
        return new OsmiumCompressorRecipe(((MachineRecipe<AdvancedMachineInput, OUTPUT, RECIPE>)this).getInput().copy(), ((MachineRecipe<INPUT, ItemStackOutput, RECIPE>)this).getOutput().copy());
    }
}
