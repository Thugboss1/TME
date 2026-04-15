// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes;

import com.google.common.base.Preconditions;
import net.minecraftforge.fluids.FluidStack;
import forestry.api.recipes.IStillRecipe;

public class StillRecipe implements IStillRecipe
{
    private final int timePerUnit;
    private final FluidStack input;
    private final FluidStack output;
    
    public StillRecipe(final int timePerUnit, final FluidStack input, final FluidStack output) {
        Preconditions.checkNotNull((Object)input, (Object)"Still recipes need an input. Input was null.");
        Preconditions.checkNotNull((Object)output, (Object)"Still recipes need an output. Output was null.");
        this.timePerUnit = timePerUnit;
        this.input = input;
        this.output = output;
    }
    
    @Override
    public int getCyclesPerUnit() {
        return this.timePerUnit;
    }
    
    @Override
    public FluidStack getInput() {
        return this.input;
    }
    
    @Override
    public FluidStack getOutput() {
        return this.output;
    }
}
