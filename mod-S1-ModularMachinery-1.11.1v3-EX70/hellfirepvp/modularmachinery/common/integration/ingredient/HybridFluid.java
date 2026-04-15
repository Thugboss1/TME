// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.integration.ingredient;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;

public class HybridFluid
{
    @Nullable
    private final FluidStack underlyingFluid;
    
    public HybridFluid(@Nullable final FluidStack underlyingFluid) {
        this.underlyingFluid = underlyingFluid;
    }
    
    public int getAmount() {
        if (this.underlyingFluid == null) {
            return 0;
        }
        return this.underlyingFluid.amount;
    }
    
    public void setAmount(final int amount) {
        if (this.underlyingFluid != null) {
            this.underlyingFluid.amount = amount;
        }
    }
    
    @Nullable
    public FluidStack asFluidStack() {
        return this.underlyingFluid;
    }
    
    public HybridFluid copy() {
        if (this.underlyingFluid == null) {
            return new HybridFluid(null);
        }
        return new HybridFluid(this.underlyingFluid.copy());
    }
}
