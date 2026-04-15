// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

public class FluidSlot
{
    public int fluidStored;
    public int MAX_FLUID;
    public int fluidID;
    
    public FluidSlot(final int max, final int id) {
        this.MAX_FLUID = max;
        this.fluidID = id;
    }
    
    public void setFluid(final int amount) {
        this.fluidStored = Math.max(Math.min(amount, this.MAX_FLUID), 0);
    }
}
