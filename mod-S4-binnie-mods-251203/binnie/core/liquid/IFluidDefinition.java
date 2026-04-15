// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.liquid;

import net.minecraftforge.fluids.FluidStack;

public interface IFluidDefinition
{
    FluidStack get(final int p0);
    
    default FluidStack get() {
        return this.get(1000);
    }
    
    FluidType getType();
}
