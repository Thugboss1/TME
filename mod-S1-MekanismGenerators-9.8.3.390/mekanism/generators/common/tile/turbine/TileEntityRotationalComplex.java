// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.tile.turbine;

import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import mekanism.api.Coord4D;
import mekanism.generators.common.content.turbine.SynchronizedTurbineData;
import mekanism.common.multiblock.TileEntityInternalMultiblock;

public class TileEntityRotationalComplex extends TileEntityInternalMultiblock
{
    public void setMultiblock(final String id) {
        if (id == null && this.multiblockUUID != null) {
            SynchronizedTurbineData.clientRotationMap.remove(this.multiblockUUID);
        }
        super.setMultiblock(id);
        final Coord4D coord = Coord4D.get((TileEntity)this).offset(EnumFacing.DOWN);
        final TileEntity tile = coord.getTileEntity((IBlockAccess)this.field_145850_b);
        if (tile instanceof TileEntityTurbineRotor) {
            ((TileEntityTurbineRotor)tile).updateRotors();
        }
    }
}
