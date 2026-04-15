// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.tiles;

import net.darkhax.tesla.capability.TeslaCapabilities;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.xalcon.energyconverters.common.energy.IEnergyBridgeInputAccessProvider;
import net.xalcon.energyconverters.common.energy.TeslaEnergyConsumptionHandler;

public class TileEntityTeslaConsumer extends TileEntityEnergyConvertersConsumer
{
    private TeslaEnergyConsumptionHandler teslaConsumer;
    
    public TileEntityTeslaConsumer() {
        this.teslaConsumer = new TeslaEnergyConsumptionHandler(this);
    }
    
    @Nonnull
    public <T> T getCapability(@Nonnull final Capability<T> capability, @Nonnull final EnumFacing facing) {
        if (capability == TeslaCapabilities.CAPABILITY_CONSUMER) {
            return (T)this.teslaConsumer;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, @Nonnull final EnumFacing facing) {
        return capability == TeslaCapabilities.CAPABILITY_CONSUMER || super.hasCapability((Capability)capability, facing);
    }
}
