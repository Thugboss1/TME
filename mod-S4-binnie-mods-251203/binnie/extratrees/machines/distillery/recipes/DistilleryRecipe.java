// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.machines.distillery.recipes;

import binnie.core.util.FluidStackUtil;
import com.google.common.base.MoreObjects;
import java.util.Collections;
import java.util.Collection;
import net.minecraftforge.fluids.FluidStack;
import binnie.extratrees.api.recipes.IDistilleryRecipe;

public class DistilleryRecipe implements IDistilleryRecipe
{
    private final FluidStack input;
    private final FluidStack output;
    private final int level;
    
    public DistilleryRecipe(final FluidStack input, final FluidStack output, final int level) {
        this.input = input;
        this.output = output;
        this.level = level;
    }
    
    @Override
    public FluidStack getOutput() {
        return this.output;
    }
    
    @Override
    public FluidStack getInput() {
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
    public int getLevel() {
        return this.level;
    }
    
    @Override
    public String toString() {
        return MoreObjects.toStringHelper((Object)this).add("input", (Object)FluidStackUtil.toString(this.input)).add("output", (Object)FluidStackUtil.toString(this.output)).add("level", this.level).toString();
    }
}
