// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.integration.ingredient;

import net.minecraftforge.fluids.FluidStack;
import javax.annotation.Nonnull;
import mekanism.api.gas.GasStack;

public class HybridFluidGas extends HybridFluid
{
    @Nonnull
    private final GasStack underlyingGas;
    
    public HybridFluidGas(@Nonnull final GasStack gasStack) {
        super(null);
        this.underlyingGas = gasStack;
    }
    
    @Override
    public int getAmount() {
        return this.underlyingGas.amount;
    }
    
    @Override
    public void setAmount(final int amount) {
        this.underlyingGas.amount = amount;
    }
    
    @Nonnull
    public GasStack asGasStack() {
        return this.underlyingGas;
    }
    
    @Override
    public HybridFluid copy() {
        return new HybridFluidGas(this.underlyingGas.copy());
    }
}
