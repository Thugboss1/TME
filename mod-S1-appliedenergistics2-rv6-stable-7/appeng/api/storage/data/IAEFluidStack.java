// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.storage.data;

import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;

public interface IAEFluidStack extends IAEStack<IAEFluidStack>
{
    FluidStack getFluidStack();
    
    void add(final IAEFluidStack p0);
    
    IAEFluidStack copy();
    
    Fluid getFluid();
}
