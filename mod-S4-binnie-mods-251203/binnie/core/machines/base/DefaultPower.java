// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.base;

import javax.annotation.Nonnull;
import buildcraft.api.mj.IMjConnector;
import binnie.core.machines.power.PowerInterface;
import ic2.api.energy.tile.IEnergyEmitter;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.common.Optional;
import binnie.core.machines.power.PowerInfo;
import binnie.core.machines.power.IPoweredMachine;

class DefaultPower implements IPoweredMachine
{
    public static final DefaultPower INSTANCE;
    
    @Override
    public PowerInfo getPowerInfo() {
        return new PowerInfo(this, 0.0f);
    }
    
    @Optional.Method(modid = "ic2")
    public double getDemandedEnergy() {
        return 0.0;
    }
    
    @Optional.Method(modid = "ic2")
    public int getSinkTier() {
        return 0;
    }
    
    @Optional.Method(modid = "ic2")
    public double injectEnergy(final EnumFacing directionFrom, final double amount, final double voltage) {
        return 0.0;
    }
    
    @Optional.Method(modid = "ic2")
    public boolean acceptsEnergyFrom(final IEnergyEmitter emitter, final EnumFacing direction) {
        return false;
    }
    
    @Override
    public PowerInterface getInterface() {
        return null;
    }
    
    public int receiveEnergy(final int maxReceive, final boolean simulate) {
        return 0;
    }
    
    public int extractEnergy(final int maxExtract, final boolean simulate) {
        return 0;
    }
    
    public int getEnergyStored() {
        return 0;
    }
    
    public int getMaxEnergyStored() {
        return 0;
    }
    
    public boolean canExtract() {
        return false;
    }
    
    @Override
    public boolean canReceive() {
        return false;
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public long extractPower(final long min, final long max, final boolean simulate) {
        return 0L;
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public long getStored() {
        return 0L;
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public long getCapacity() {
        return 0L;
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public long getPowerRequested() {
        return 0L;
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public long receivePower(final long microJoules, final boolean simulate) {
        return 0L;
    }
    
    @Optional.Method(modid = "buildcraftlib")
    public boolean canConnect(@Nonnull final IMjConnector other) {
        return false;
    }
    
    static {
        INSTANCE = new DefaultPower();
    }
}
