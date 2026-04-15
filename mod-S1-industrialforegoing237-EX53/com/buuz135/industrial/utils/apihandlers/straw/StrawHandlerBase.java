// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.utils.apihandlers.straw;

import net.minecraftforge.fluids.FluidStack;
import javax.annotation.ParametersAreNonnullByDefault;
import com.buuz135.industrial.api.straw.StrawHandler;

@ParametersAreNonnullByDefault
public abstract class StrawHandlerBase extends StrawHandler
{
    private String fluidName;
    
    public StrawHandlerBase(final String fluidName) {
        this.fluidName = fluidName;
    }
    
    @Override
    public boolean validFluid(final FluidStack stack) {
        return stack.getFluid().getName().equals(this.fluidName);
    }
}
