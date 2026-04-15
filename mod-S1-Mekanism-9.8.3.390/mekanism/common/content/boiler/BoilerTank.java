// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.content.boiler;

import java.util.Iterator;
import mekanism.common.content.tank.SynchronizedTankData;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import mekanism.common.tile.TileEntityBoilerCasing;
import mekanism.common.base.MultiblockFluidTank;

public abstract class BoilerTank extends MultiblockFluidTank<TileEntityBoilerCasing>
{
    public BoilerTank(final TileEntityBoilerCasing tileEntity) {
        super(tileEntity);
    }
    
    @Override
    protected void updateValveData() {
        if (((TileEntityBoilerCasing)this.multiblock).structure != null) {
            final Coord4D coord4D = Coord4D.get(this.multiblock);
            for (final SynchronizedTankData.ValveData data : ((SynchronizedBoilerData)((TileEntityBoilerCasing)this.multiblock).structure).valves) {
                if (coord4D.equals(data.location)) {
                    data.onTransfer();
                }
            }
        }
    }
}
