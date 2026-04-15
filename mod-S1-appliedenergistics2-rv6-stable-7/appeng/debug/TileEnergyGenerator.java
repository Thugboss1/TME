// 
// Decompiled by Procyon v0.6.0
// 

package appeng.debug;

import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.Capability;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import com.google.common.math.IntMath;
import net.minecraftforge.energy.CapabilityEnergy;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraft.util.ITickable;
import appeng.tile.AEBaseTile;

public class TileEnergyGenerator extends AEBaseTile implements ITickable, IEnergyStorage
{
    private static final int BASE_ENERGY = 8;
    
    public void func_73660_a() {
        int tier = 1;
        final EnumSet<EnumFacing> validEnergyReceivers = EnumSet.noneOf(EnumFacing.class);
        for (final EnumFacing facing : EnumFacing.values()) {
            final TileEntity te = this.func_145831_w().func_175625_s(this.func_174877_v().func_177972_a(facing));
            if (te instanceof TileEnergyGenerator) {
                ++tier;
            }
            if (te != null && te.hasCapability(CapabilityEnergy.ENERGY, facing.func_176734_d())) {
                validEnergyReceivers.add(facing);
            }
        }
        final int energyToInsert = IntMath.pow(8, tier);
        for (final EnumFacing facing2 : validEnergyReceivers) {
            final TileEntity te2 = this.func_145831_w().func_175625_s(this.func_174877_v().func_177972_a(facing2));
            final IEnergyStorage cap = (IEnergyStorage)te2.getCapability(CapabilityEnergy.ENERGY, facing2.func_176734_d());
            if (cap.canReceive()) {
                cap.receiveEnergy(energyToInsert, false);
            }
        }
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityEnergy.ENERGY || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityEnergy.ENERGY) {
            return (T)this;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        return 0;
    }
    
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        return maxExtract;
    }
    
    public int getEnergyStored() {
        return Integer.MAX_VALUE;
    }
    
    public int getMaxEnergyStored() {
        return Integer.MAX_VALUE;
    }
    
    public boolean canExtract() {
        return true;
    }
    
    public boolean canReceive() {
        return false;
    }
}
