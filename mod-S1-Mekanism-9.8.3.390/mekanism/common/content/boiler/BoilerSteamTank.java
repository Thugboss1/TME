// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.boiler;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.tile.TileEntityBoilerCasing;

public class BoilerSteamTank extends BoilerTank
{
    public BoilerSteamTank(final TileEntityBoilerCasing tileEntity) {
        super(tileEntity);
    }
    
    @Nullable
    public FluidStack getFluid() {
        return (((TileEntityBoilerCasing)this.multiblock).structure != null) ? ((SynchronizedBoilerData)((TileEntityBoilerCasing)this.multiblock).structure).steamStored : null;
    }
    
    @Override
    public void setFluid(final FluidStack stack) {
        if (((TileEntityBoilerCasing)this.multiblock).structure != null) {
            ((SynchronizedBoilerData)((TileEntityBoilerCasing)this.multiblock).structure).steamStored = stack;
        }
    }
    
    public int getCapacity() {
        return (((TileEntityBoilerCasing)this.multiblock).structure != null) ? (((SynchronizedBoilerData)((TileEntityBoilerCasing)this.multiblock).structure).steamVolume * 160000) : 0;
    }
}
