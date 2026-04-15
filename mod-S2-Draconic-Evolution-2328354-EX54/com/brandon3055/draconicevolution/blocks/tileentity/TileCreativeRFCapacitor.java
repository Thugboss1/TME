// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import net.minecraft.world.IBlockAccess;
import com.brandon3055.brandonscore.blocks.TileEnergyBase;
import net.minecraft.util.EnumFacing;
import cofh.redstoneflux.api.IEnergyReceiver;
import net.minecraft.util.ITickable;
import cofh.redstoneflux.api.IEnergyProvider;
import com.brandon3055.brandonscore.blocks.TileBCBase;

public class TileCreativeRFCapacitor extends TileBCBase implements IEnergyProvider, ITickable, IEnergyReceiver
{
    public int extractEnergy(final EnumFacing from, final int maxExtract, final boolean simulate) {
        return maxExtract;
    }
    
    public int getEnergyStored(final EnumFacing from) {
        return 1073741823;
    }
    
    public int getMaxEnergyStored(final EnumFacing from) {
        return Integer.MAX_VALUE;
    }
    
    public boolean canConnectEnergy(final EnumFacing from) {
        return true;
    }
    
    public void func_73660_a() {
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final int value = Integer.MAX_VALUE;
        for (final EnumFacing direction : EnumFacing.field_82609_l) {
            TileEnergyBase.sendEnergyTo((IBlockAccess)this.field_145850_b, this.field_174879_c, value, direction);
        }
    }
    
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        return maxReceive;
    }
}
