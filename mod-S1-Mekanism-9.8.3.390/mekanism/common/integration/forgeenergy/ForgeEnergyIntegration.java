// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.integration.forgeenergy;

import mekanism.common.util.MekanismUtils;
import mekanism.common.config.MekanismConfig;
import net.minecraft.util.EnumFacing;
import mekanism.common.base.IEnergyWrapper;
import net.minecraftforge.energy.IEnergyStorage;

public class ForgeEnergyIntegration implements IEnergyStorage
{
    public IEnergyWrapper tileEntity;
    public EnumFacing side;
    
    public ForgeEnergyIntegration(final IEnergyWrapper tile, final EnumFacing facing) {
        this.tileEntity = tile;
        this.side = facing;
    }
    
    public static double fromForge(final int forge) {
        return forge * MekanismConfig.current().general.FROM_FORGE.val();
    }
    
    public static int toForge(final double joules) {
        return MekanismUtils.clampToInt(joules * MekanismConfig.current().general.TO_FORGE.val());
    }
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        return toForge(this.tileEntity.acceptEnergy(this.side, fromForge(maxReceive), simulate));
    }
    
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        return toForge(this.tileEntity.pullEnergy(this.side, fromForge(maxExtract), simulate));
    }
    
    public int getEnergyStored() {
        return toForge(this.tileEntity.getEnergy());
    }
    
    public int getMaxEnergyStored() {
        return toForge(this.tileEntity.getMaxEnergy());
    }
    
    public boolean canExtract() {
        return this.tileEntity.sideIsOutput(this.side);
    }
    
    public boolean canReceive() {
        return this.tileEntity.sideIsConsumer(this.side);
    }
}
