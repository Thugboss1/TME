// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.lumbermill.recipes;

import com.google.common.base.MoreObjects;
import java.util.Collections;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import binnie.extratrees.api.recipes.ILumbermillRecipe;

public class LumbermillRecipe implements ILumbermillRecipe
{
    private final ItemStack input;
    private final ItemStack output;
    
    public LumbermillRecipe(final ItemStack input, final ItemStack output) {
        this.input = input;
        this.output = output;
    }
    
    @Override
    public ItemStack getOutput() {
        return this.output;
    }
    
    @Override
    public ItemStack getInput() {
        return this.input;
    }
    
    @Override
    public Collection<Object> getInputs() {
        return (Collection<Object>)Collections.singleton(this.input);
    }
    
    @Override
    public Collection<Object> getOutputs() {
        return (Collection<Object>)Collections.singleton(this.output);
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper((Object)this).add("input", (Object)this.input).add("output", (Object)this.output).toString();
    }
}
