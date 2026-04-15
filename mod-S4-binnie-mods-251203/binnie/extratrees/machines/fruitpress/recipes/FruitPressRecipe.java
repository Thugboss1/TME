// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.fruitpress.recipes;

import binnie.core.util.FluidStackUtil;
import com.google.common.base.MoreObjects;
import java.util.Collections;
import java.util.Collection;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import binnie.extratrees.api.recipes.IFruitPressRecipe;

public class FruitPressRecipe implements IFruitPressRecipe
{
    private final ItemStack input;
    private final FluidStack output;
    
    public FruitPressRecipe(final ItemStack input, final FluidStack output) {
        this.input = input;
        this.output = output;
    }
    
    @Override
    public FluidStack getOutput() {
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
        return MoreObjects.toStringHelper((Object)this).add("input", (Object)this.input).add("output", (Object)FluidStackUtil.toString(this.output)).toString();
    }
}
