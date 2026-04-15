// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.boiler;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.tile.TileEntityBoilerCasing;

public class BoilerWaterTank extends BoilerTank
{
    public BoilerWaterTank(final TileEntityBoilerCasing tileEntity) {
        super(tileEntity);
    }
    
    @Nullable
    public FluidStack getFluid() {
        return (((TileEntityBoilerCasing)this.multiblock).structure != null) ? ((SynchronizedBoilerData)((TileEntityBoilerCasing)this.multiblock).structure).waterStored : null;
    }
    
    @Override
    public void setFluid(final FluidStack stack) {
        if (((TileEntityBoilerCasing)this.multiblock).structure != null) {
            ((SynchronizedBoilerData)((TileEntityBoilerCasing)this.multiblock).structure).waterStored = stack;
        }
    }
    
    public int getCapacity() {
        return (((TileEntityBoilerCasing)this.multiblock).structure != null) ? (((SynchronizedBoilerData)((TileEntityBoilerCasing)this.multiblock).structure).waterVolume * 16000) : 0;
    }
}
