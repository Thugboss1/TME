// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.IEnergyStorage;

public class TileTrashCanEnergy extends XUTile
{
    IEnergyStorage ABSORB_HANDLER;
    
    public TileTrashCanEnergy() {
        this.ABSORB_HANDLER = (IEnergyStorage)new IEnergyStorage() {
            public int receiveEnergy(final int maxReceive, final boolean simulate) {
                return maxReceive;
            }
            
            public int extractEnergy(final int maxExtract, final boolean simulate) {
                return 0;
            }
            
            public int getEnergyStored() {
                return 0;
            }
            
            public int getMaxEnergyStored() {
                return 1000000;
            }
            
            public boolean canExtract() {
                return false;
            }
            
            public boolean canReceive() {
                return true;
            }
        };
    }
    
    @Nullable
    @Override
    public IEnergyStorage getEnergyHandler(final EnumFacing facing) {
        return this.ABSORB_HANDLER;
    }
}
