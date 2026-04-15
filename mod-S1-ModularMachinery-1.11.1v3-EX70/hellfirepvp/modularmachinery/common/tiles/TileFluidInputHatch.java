// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.tiles;

import hellfirepvp.modularmachinery.common.machine.IOType;
import hellfirepvp.modularmachinery.common.block.prop.FluidHatchSize;
import hellfirepvp.modularmachinery.common.tiles.base.MachineComponentTile;
import hellfirepvp.modularmachinery.common.tiles.base.TileFluidTank;

public class TileFluidInputHatch extends TileFluidTank implements MachineComponentTile
{
    public TileFluidInputHatch() {
    }
    
    public TileFluidInputHatch(final FluidHatchSize size) {
        super(size, IOType.INPUT);
    }
}
