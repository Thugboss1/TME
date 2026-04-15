// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.threng.recipe.base.component;

import io.github.phantamanta44.libnine.recipe.input.IRcpIn;
import io.github.phantamanta44.libnine.recipe.output.IRcpOut;
import io.github.phantamanta44.libnine.util.IDisplayableMatcher;
import java.util.Collection;
import io.github.phantamanta44.libnine.recipe.output.ItemStackOutput;
import io.github.phantamanta44.threng.recipe.component.TriItemInput;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.util.tuple.ITriple;
import io.github.phantamanta44.libnine.recipe.IRcp;

public abstract class TriItemRecipe implements IRcp<ITriple<ItemStack, ItemStack, ItemStack>, TriItemInput, ItemStackOutput>
{
    private final TriItemInput input;
    private final ItemStackOutput output;
    
    public TriItemRecipe(final Collection<IDisplayableMatcher<ItemStack>> input, final ItemStack output) {
        this.input = this.createInput(input);
        this.output = new ItemStackOutput(output);
    }
    
    protected TriItemInput createInput(final Collection<IDisplayableMatcher<ItemStack>> input) {
        return new TriItemInput(input);
    }
    
    public ItemStackOutput getOutput() {
        return this.output;
    }
    
    public TriItemInput input() {
        return this.input;
    }
    
    public ItemStackOutput mapToOutput(final ITriple<ItemStack, ItemStack, ItemStack> input) {
        return this.output;
    }
}
