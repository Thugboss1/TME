// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.tiles;

import net.minecraftforge.energy.CapabilityEnergy;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.xalcon.energyconverters.common.energy.IEnergyBridgeInputAccessProvider;
import net.xalcon.energyconverters.common.energy.ForgeEnergyConsumptionHandler;

public class TileEntityConsumerFe extends TileEntityEnergyConvertersConsumer
{
    private ForgeEnergyConsumptionHandler consumptionHandler;
    
    public TileEntityConsumerFe() {
        this.consumptionHandler = new ForgeEnergyConsumptionHandler(this);
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == CapabilityEnergy.ENERGY || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        return (T)((capability == CapabilityEnergy.ENERGY) ? CapabilityEnergy.ENERGY.cast((Object)this.consumptionHandler) : super.getCapability((Capability)capability, facing));
    }
}
