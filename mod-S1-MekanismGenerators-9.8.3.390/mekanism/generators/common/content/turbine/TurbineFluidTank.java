// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.content.turbine;

import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.tile.TileEntityMultiblock;
import mekanism.generators.common.tile.turbine.TileEntityTurbineCasing;
import mekanism.common.base.MultiblockFluidTank;

public class TurbineFluidTank extends MultiblockFluidTank<TileEntityTurbineCasing>
{
    public TurbineFluidTank(final TileEntityTurbineCasing tileEntity) {
        super((TileEntityMultiblock)tileEntity);
    }
    
    @Nullable
    public FluidStack getFluid() {
        return (((TileEntityTurbineCasing)this.multiblock).structure != null) ? ((SynchronizedTurbineData)((TileEntityTurbineCasing)this.multiblock).structure).fluidStored : null;
    }
    
    public void setFluid(final FluidStack stack) {
        if (((TileEntityTurbineCasing)this.multiblock).structure != null) {
            ((SynchronizedTurbineData)((TileEntityTurbineCasing)this.multiblock).structure).fluidStored = stack;
        }
    }
    
    public int getCapacity() {
        return (((TileEntityTurbineCasing)this.multiblock).structure != null) ? ((SynchronizedTurbineData)((TileEntityTurbineCasing)this.multiblock).structure).getFluidCapacity() : 0;
    }
    
    protected void updateValveData() {
    }
}
