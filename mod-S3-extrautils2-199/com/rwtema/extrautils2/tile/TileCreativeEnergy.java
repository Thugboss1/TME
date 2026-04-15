// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import com.rwtema.extrautils2.utils.CapGetter;
import com.rwtema.extrautils2.transfernodes.FacingHelper;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraft.util.ITickable;

public class TileCreativeEnergy extends XUTile implements ITickable
{
    static final int MAX_SEND = 16777216;
    static final IEnergyStorage INFINIENERGY;
    
    @Nullable
    @Override
    public IEnergyStorage getEnergyHandler(final EnumFacing facing) {
        return TileCreativeEnergy.INFINIENERGY;
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K) {
            for (final EnumFacing facing : FacingHelper.randOrders[this.field_145850_b.field_73012_v.nextInt(12)]) {
                final TileEntity tileEntity = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a(facing));
                if (tileEntity != null) {
                    final IEnergyStorage storage = CapGetter.energyReceiver.getInterface((ICapabilityProvider)tileEntity, facing.func_176734_d());
                    if (storage != null && storage.canReceive()) {
                        for (int i = 0; i < 100; ++i) {
                            final int receiveEnergy = storage.receiveEnergy(16777216, false);
                            if (receiveEnergy == 0) {
                                break;
                            }
                        }
                    }
                }
            }
        }
    }
    
    static {
        INFINIENERGY = (IEnergyStorage)new IEnergyStorage() {
            public int receiveEnergy(final int maxReceive, final boolean simulate) {
                return 0;
            }
            
            public int extractEnergy(final int maxExtract, final boolean simulate) {
                return maxExtract;
            }
            
            public int getEnergyStored() {
                return 16777216;
            }
            
            public int getMaxEnergyStored() {
                return 16777216;
            }
            
            public boolean canExtract() {
                return true;
            }
            
            public boolean canReceive() {
                return false;
            }
        };
    }
}
