// 
// Decompiled by Procyon v0.6.0
// 

package net.xalcon.energyconverters.common.tiles;

import net.minecraft.tileentity.TileEntity;
import net.darkhax.tesla.api.ITeslaConsumer;
import net.darkhax.tesla.capability.TeslaCapabilities;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.xalcon.energyconverters.common.energy.IEnergyBridgeOutputAccessProvider;
import net.xalcon.energyconverters.common.energy.TeslaEnergyProductionHandler;
import net.minecraft.util.ITickable;

public class TileEntityTeslaProducer extends TileEntityEnergyConvertersProducer implements ITickable
{
    private TeslaEnergyProductionHandler teslaProducer;
    
    public TileEntityTeslaProducer() {
        this.teslaProducer = new TeslaEnergyProductionHandler(this);
    }
    
    @Nonnull
    public <T> T getCapability(@Nonnull final Capability<T> capability, final EnumFacing facing) {
        if (capability == TeslaCapabilities.CAPABILITY_PRODUCER) {
            return (T)this.teslaProducer;
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public boolean hasCapability(@Nonnull final Capability<?> capability, final EnumFacing facing) {
        return capability == TeslaCapabilities.CAPABILITY_PRODUCER || super.hasCapability((Capability)capability, facing);
    }
    
    public void func_73660_a() {
        if (this.func_145831_w().field_72995_K) {
            return;
        }
        for (final EnumFacing f : EnumFacing.values()) {
            final long available = (long)this.getBridgeEnergyStored();
            if (available < 1L) {
                break;
            }
            final TileEntity te = this.func_145831_w().func_175625_s(this.field_174879_c.func_177972_a(f));
            if (te != null) {
                if (te.hasCapability(TeslaCapabilities.CAPABILITY_CONSUMER, f.func_176734_d())) {
                    final ITeslaConsumer consumer = (ITeslaConsumer)te.getCapability(TeslaCapabilities.CAPABILITY_CONSUMER, f.func_176734_d());
                    final long accepted = consumer.givePower(available, true);
                    final long reallyAccepted = consumer.givePower(accepted, false);
                    this.retrieveEnergyFromBridge((double)reallyAccepted, false);
                }
            }
        }
    }
}
