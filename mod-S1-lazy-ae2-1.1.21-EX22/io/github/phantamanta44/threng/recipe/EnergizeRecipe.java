// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.recipe;

import io.github.phantamanta44.libnine.recipe.input.IRcpIn;
import io.github.phantamanta44.libnine.recipe.output.IRcpOut;
import io.github.phantamanta44.libnine.util.IDisplayableMatcher;
import io.github.phantamanta44.libnine.recipe.output.ItemStackOutput;
import io.github.phantamanta44.threng.recipe.component.ItemEnergyInput;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.util.tuple.IPair;
import io.github.phantamanta44.libnine.recipe.IRcp;

public class EnergizeRecipe implements IRcp<IPair<ItemStack, Integer>, ItemEnergyInput, ItemStackOutput>
{
    private final ItemEnergyInput input;
    private final ItemStackOutput output;
    
    public EnergizeRecipe(final IDisplayableMatcher<ItemStack> itemInput, final int energyCost, final ItemStack output) {
        this.input = new ItemEnergyInput(itemInput, energyCost);
        this.output = new ItemStackOutput(output);
    }
    
    public ItemStackOutput getOutput() {
        return this.output;
    }
    
    public ItemEnergyInput input() {
        return this.input;
    }
    
    public ItemStackOutput mapToOutput(final IPair<ItemStack, Integer> input) {
        return this.output;
    }
}
