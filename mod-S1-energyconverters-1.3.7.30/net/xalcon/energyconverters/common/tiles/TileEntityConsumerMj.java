// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.tiles;

import buildcraft.api.mj.MjAPI;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import net.xalcon.energyconverters.common.energy.IEnergyBridgeInputAccessProvider;
import net.xalcon.energyconverters.common.energy.BuildcraftConsumptionHandler;

public class TileEntityConsumerMj extends TileEntityEnergyConvertersConsumer
{
    private BuildcraftConsumptionHandler consumptionHandler;
    
    public TileEntityConsumerMj() {
        this.consumptionHandler = new BuildcraftConsumptionHandler(this);
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return capability == MjAPI.CAP_CONNECTOR || capability == MjAPI.CAP_RECEIVER || super.hasCapability((Capability)capability, facing);
    }
    
    @Nullable
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == MjAPI.CAP_CONNECTOR) {
            return (T)MjAPI.CAP_CONNECTOR.cast((Object)this.consumptionHandler);
        }
        if (capability == MjAPI.CAP_RECEIVER) {
            return (T)MjAPI.CAP_RECEIVER.cast((Object)this.consumptionHandler);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
}
