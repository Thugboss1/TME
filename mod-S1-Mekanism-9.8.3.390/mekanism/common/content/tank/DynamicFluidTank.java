// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.tank;

import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import mekanism.common.tile.TileEntityDynamicTank;
import mekanism.common.base.MultiblockFluidTank;

public class DynamicFluidTank extends MultiblockFluidTank<TileEntityDynamicTank>
{
    public DynamicFluidTank(final TileEntityDynamicTank tileEntity) {
        super(tileEntity);
    }
    
    @Nullable
    public FluidStack getFluid() {
        return (((TileEntityDynamicTank)this.multiblock).structure != null) ? ((SynchronizedTankData)((TileEntityDynamicTank)this.multiblock).structure).fluidStored : null;
    }
    
    @Override
    public void setFluid(final FluidStack stack) {
        if (((TileEntityDynamicTank)this.multiblock).structure != null) {
            ((SynchronizedTankData)((TileEntityDynamicTank)this.multiblock).structure).fluidStored = stack;
        }
    }
    
    public int getCapacity() {
        return (((TileEntityDynamicTank)this.multiblock).structure != null) ? (((SynchronizedTankData)((TileEntityDynamicTank)this.multiblock).structure).volume * 64000) : 0;
    }
    
    @Override
    protected void updateValveData() {
        if (((TileEntityDynamicTank)this.multiblock).structure != null) {
            final Coord4D coord4D = Coord4D.get(this.multiblock);
            for (final SynchronizedTankData.ValveData data : ((SynchronizedTankData)((TileEntityDynamicTank)this.multiblock).structure).valves) {
                if (coord4D.equals(data.location)) {
                    data.onTransfer();
                }
            }
        }
    }
}
