// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.tileentity.TileEntity;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.IEEnums;

public class TileEntityCapacitorCreative extends TileEntityCapacitorLV
{
    public TileEntityCapacitorCreative() {
        for (int i = 0; i < this.sideConfig.length; ++i) {
            this.sideConfig[i] = IEEnums.SideConfig.OUTPUT;
        }
    }
    
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        if (this.field_145850_b.field_72995_K || from.ordinal() >= this.sideConfig.length || this.sideConfig[from.ordinal()] != IEEnums.SideConfig.INPUT) {
            return 0;
        }
        return maxReceive;
    }
    
    public int extractEnergy(final EnumFacing from, final int maxExtract, final boolean simulate) {
        if (this.field_145850_b.field_72995_K || from.ordinal() >= this.sideConfig.length || this.sideConfig[from.ordinal()] != IEEnums.SideConfig.OUTPUT) {
            return 0;
        }
        return maxExtract;
    }
    
    public int getEnergyStored(final EnumFacing from) {
        return Integer.MAX_VALUE;
    }
    
    public int getMaxEnergyStored(final EnumFacing from) {
        return Integer.MAX_VALUE;
    }
    
    @Override
    protected void transferEnergy(final int side) {
        if (this.sideConfig[side] != IEEnums.SideConfig.OUTPUT) {
            return;
        }
        final EnumFacing to = EnumFacing.func_82600_a(side);
        final TileEntity te = Utils.getExistingTileEntity(this.field_145850_b, this.field_174879_c.func_177972_a(to));
        EnergyHelper.insertFlux(te, to.func_176734_d(), Integer.MAX_VALUE, false);
    }
}
