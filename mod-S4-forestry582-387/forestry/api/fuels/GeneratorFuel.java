// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.fuels;

import net.minecraftforge.fluids.FluidStack;

public class GeneratorFuel
{
    private final FluidStack fuelConsumed;
    private final int eu;
    private final int rate;
    
    public GeneratorFuel(final FluidStack fuelConsumed, final int eu, final int rate) {
        this.fuelConsumed = fuelConsumed;
        this.eu = eu;
        this.rate = rate;
    }
    
    public FluidStack getFuelConsumed() {
        return this.fuelConsumed;
    }
    
    public int getEu() {
        return this.eu;
    }
    
    public int getRate() {
        return this.rate;
    }
}
