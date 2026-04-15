// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.util;

import net.minecraftforge.fluids.Fluid;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidTank;

public class FluidTankWithListener extends FluidTank
{
    private IFluidTankListener listener;
    
    public FluidTankWithListener(final int capacity) {
        super(capacity);
    }
    
    public FluidTankWithListener(@Nullable final FluidStack fluidStack, final int capacity) {
        super(fluidStack, capacity);
    }
    
    public FluidTankWithListener(final Fluid fluid, final int amount, final int capacity) {
        super(fluid, amount, capacity);
    }
    
    public FluidTankWithListener setListener(final IFluidTankListener listener) {
        this.listener = listener;
        return this;
    }
    
    protected void onContentsChanged() {
        if (this.listener != null) {
            this.listener.onTankContentChanged();
        }
    }
    
    public interface IFluidTankListener
    {
        void onTankContentChanged();
    }
}
