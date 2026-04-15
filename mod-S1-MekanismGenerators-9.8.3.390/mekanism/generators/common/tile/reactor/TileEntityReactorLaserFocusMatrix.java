// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common.tile.reactor;

import mekanism.common.capabilities.Capabilities;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.util.EnumFacing;
import mekanism.api.lasers.ILaserReceptor;

public class TileEntityReactorLaserFocusMatrix extends TileEntityReactorBlock implements ILaserReceptor
{
    @Override
    public boolean isFrame() {
        return false;
    }
    
    public void receiveLaserEnergy(final double energy, final EnumFacing side) {
        if (this.getReactor() != null) {
            this.getReactor().addTemperatureFromEnergyInput(energy);
        }
    }
    
    public boolean canLasersDig() {
        return false;
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing side) {
        return capability == Capabilities.LASER_RECEPTOR_CAPABILITY || super.hasCapability((Capability)capability, side);
    }
    
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing side) {
        if (capability == Capabilities.LASER_RECEPTOR_CAPABILITY) {
            return (T)Capabilities.LASER_RECEPTOR_CAPABILITY.cast((Object)this);
        }
        return (T)super.getCapability((Capability)capability, side);
    }
}
