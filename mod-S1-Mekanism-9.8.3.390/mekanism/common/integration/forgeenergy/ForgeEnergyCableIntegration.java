// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.forgeenergy;

import net.minecraft.util.EnumFacing;
import mekanism.common.tile.transmitter.TileEntityUniversalCable;
import net.minecraftforge.energy.IEnergyStorage;

public class ForgeEnergyCableIntegration implements IEnergyStorage
{
    public TileEntityUniversalCable tileEntity;
    public EnumFacing side;
    
    public ForgeEnergyCableIntegration(final TileEntityUniversalCable tile, final EnumFacing facing) {
        this.tileEntity = tile;
        this.side = facing;
    }
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        return ForgeEnergyIntegration.toForge(this.tileEntity.acceptEnergy(this.side, ForgeEnergyIntegration.fromForge(maxReceive), simulate));
    }
    
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        return 0;
    }
    
    public int getEnergyStored() {
        return ForgeEnergyIntegration.toForge(this.tileEntity.getEnergy());
    }
    
    public int getMaxEnergyStored() {
        return ForgeEnergyIntegration.toForge(this.tileEntity.getMaxEnergy());
    }
    
    public boolean canExtract() {
        return false;
    }
    
    public boolean canReceive() {
        return this.tileEntity.canReceiveEnergy(this.side);
    }
}
