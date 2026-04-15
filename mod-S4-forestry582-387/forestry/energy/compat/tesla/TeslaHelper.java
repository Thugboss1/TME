// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.compat.tesla;

import forestry.core.utils.Log;
import net.minecraftforge.fml.common.Optional;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.darkhax.tesla.api.ITeslaHolder;
import net.darkhax.tesla.api.ITeslaProducer;
import net.minecraftforge.common.capabilities.CapabilityInject;
import javax.annotation.Nullable;
import net.darkhax.tesla.api.ITeslaConsumer;
import net.minecraftforge.common.capabilities.Capability;

public class TeslaHelper
{
    @Nullable
    @CapabilityInject(ITeslaConsumer.class)
    public static Capability<ITeslaConsumer> TESLA_CONSUMER;
    @Nullable
    @CapabilityInject(ITeslaProducer.class)
    public static Capability<ITeslaProducer> TESLA_PRODUCER;
    @Nullable
    @CapabilityInject(ITeslaHolder.class)
    public static Capability<ITeslaHolder> TESLA_HOLDER;
    
    public static boolean isLoaded() {
        return TeslaHelper.TESLA_CONSUMER != null && TeslaHelper.TESLA_PRODUCER != null && TeslaHelper.TESLA_HOLDER != null;
    }
    
    public static boolean isEnergyReceiver(final TileEntity tile, final EnumFacing side) {
        return isLoaded() && _isEnergyReceiver(tile, side);
    }
    
    public static int sendEnergy(final TileEntity tile, final EnumFacing side, final int amount, final boolean simulate) {
        if (isLoaded()) {
            return _sendEnergy(tile, side, amount, simulate);
        }
        return 0;
    }
    
    @Optional.Method(modid = "tesla")
    private static boolean _isEnergyReceiver(final TileEntity tile, final EnumFacing side) {
        return TeslaHelper.TESLA_CONSUMER != null && tile.hasCapability((Capability)TeslaHelper.TESLA_CONSUMER, side);
    }
    
    @Optional.Method(modid = "tesla")
    private static int _sendEnergy(final TileEntity tile, final EnumFacing side, final int amount, final boolean simulate) {
        final ITeslaConsumer consumer = (ITeslaConsumer)tile.getCapability((Capability)TeslaHelper.TESLA_CONSUMER, side);
        if (consumer == null) {
            if (tile.hasCapability((Capability)TeslaHelper.TESLA_CONSUMER, side)) {
                Log.error("Tile claims to support Tesla but does not have the capability. {} {}", tile.func_174877_v(), tile);
            }
            return 0;
        }
        return (int)consumer.givePower((long)amount, simulate);
    }
    
    public static boolean isTeslaCapability(final Capability<?> capability) {
        return isLoaded() && (capability == TeslaHelper.TESLA_CONSUMER || capability == TeslaHelper.TESLA_HOLDER || capability == TeslaHelper.TESLA_PRODUCER);
    }
    
    static {
        TeslaHelper.TESLA_CONSUMER = null;
        TeslaHelper.TESLA_PRODUCER = null;
        TeslaHelper.TESLA_HOLDER = null;
    }
}
