// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.recipe;

import io.github.phantamanta44.libnine.recipe.input.IRcpIn;
import io.github.phantamanta44.libnine.recipe.output.IRcpOut;
import io.github.phantamanta44.libnine.util.IDisplayableMatcher;
import io.github.phantamanta44.libnine.recipe.output.ItemStackOutput;
import io.github.phantamanta44.libnine.recipe.input.ItemStackInput;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.recipe.IRcp;

public class PurifyRecipe implements IRcp<ItemStack, ItemStackInput, ItemStackOutput>
{
    private final ItemStackInput input;
    private final ItemStackOutput output;
    
    public PurifyRecipe(final IDisplayableMatcher<ItemStack> in, final ItemStack output) {
        this.input = new ItemStackInput((IDisplayableMatcher)in, 1);
        this.output = new ItemStackOutput(output);
    }
    
    public ItemStackOutput getOutput() {
        return this.output;
    }
    
    public ItemStackInput input() {
        return this.input;
    }
    
    public ItemStackOutput mapToOutput(final ItemStack input) {
        return this.output;
    }
}
