// 
// Decompiled by Procyon v0.6.0
// 

package forestry.energy.compat.mj;

import buildcraft.api.mj.MjAPI;
import forestry.core.utils.Log;
import net.minecraftforge.fml.common.Optional;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import buildcraft.api.mj.IMjPassiveProvider;
import buildcraft.api.mj.IMjReadable;
import buildcraft.api.mj.IMjRedstoneReceiver;
import buildcraft.api.mj.IMjReceiver;
import net.minecraftforge.common.capabilities.CapabilityInject;
import javax.annotation.Nullable;
import buildcraft.api.mj.IMjConnector;
import net.minecraftforge.common.capabilities.Capability;

public class MjHelper
{
    @Nullable
    @CapabilityInject(IMjConnector.class)
    public static Capability<IMjConnector> CAP_CONNECTOR;
    @Nullable
    @CapabilityInject(IMjReceiver.class)
    public static Capability<IMjReceiver> CAP_RECEIVER;
    @Nullable
    @CapabilityInject(IMjRedstoneReceiver.class)
    public static Capability<IMjRedstoneReceiver> CAP_REDSTONE_RECEIVER;
    @Nullable
    @CapabilityInject(IMjReadable.class)
    public static Capability<IMjReadable> CAP_READABLE;
    @Nullable
    @CapabilityInject(IMjPassiveProvider.class)
    public static Capability<IMjPassiveProvider> CAP_PASSIVE_PROVIDER;
    
    public static boolean isLoaded() {
        return MjHelper.CAP_CONNECTOR != null && MjHelper.CAP_RECEIVER != null && MjHelper.CAP_REDSTONE_RECEIVER != null && MjHelper.CAP_READABLE != null && MjHelper.CAP_PASSIVE_PROVIDER != null;
    }
    
    public static boolean isEnergyReceiver(final TileEntity tile, final EnumFacing side) {
        return isLoaded() && _isEnergyReceiver(tile, side);
    }
    
    public static int sendEnergy(final TileEntity tile, final EnumFacing side, final int amount, final boolean simulate) {
        if (isLoaded()) {
            return mjToRf(_sendEnergy(tile, side, rfToMj(amount), simulate));
        }
        return 0;
    }
    
    @Optional.Method(modid = "buildcraftlib")
    private static boolean _isEnergyReceiver(final TileEntity tile, final EnumFacing side) {
        return MjHelper.CAP_RECEIVER != null && tile.hasCapability((Capability)MjHelper.CAP_RECEIVER, side);
    }
    
    @Optional.Method(modid = "buildcraftlib")
    private static int _sendEnergy(final TileEntity tile, final EnumFacing side, final int amount, final boolean simulate) {
        final long amountMicro = toMicroJoules(amount);
        final IMjReceiver consumer = (IMjReceiver)tile.getCapability((Capability)MjHelper.CAP_RECEIVER, side);
        if (consumer == null) {
            if (tile.hasCapability((Capability)MjHelper.CAP_RECEIVER, side)) {
                Log.error("Tile claims to support MJ but does not have the capability. {} {}", tile.func_174877_v(), tile);
            }
            return 0;
        }
        final long req = consumer.getPowerRequested();
        return fromMicroJoules(amountMicro - consumer.receivePower(Math.min(amountMicro, req), simulate) - Math.max(0L, amountMicro - req));
    }
    
    public static boolean isMjCapability(final Capability<?> capability) {
        return isLoaded() && (capability == MjHelper.CAP_CONNECTOR || capability == MjHelper.CAP_RECEIVER || capability == MjHelper.CAP_REDSTONE_RECEIVER || capability == MjHelper.CAP_READABLE || capability == MjHelper.CAP_PASSIVE_PROVIDER);
    }
    
    public static int fromMicroJoules(final long microJoules) {
        return (int)(microJoules / MjAPI.MJ);
    }
    
    public static long toMicroJoules(final long mj) {
        return mj * MjAPI.MJ;
    }
    
    public static int rfToMj(final int rf) {
        return rf / 10;
    }
    
    public static int mjToRf(final int mj) {
        return mj * 10;
    }
    
    public static long rfToMicro(final int rf) {
        return toMicroJoules(rfToMj(rf));
    }
    
    public static int microToRf(final long microJoules) {
        return mjToRf(fromMicroJoules(microJoules));
    }
    
    static {
        MjHelper.CAP_CONNECTOR = null;
        MjHelper.CAP_RECEIVER = null;
        MjHelper.CAP_REDSTONE_RECEIVER = null;
        MjHelper.CAP_READABLE = null;
        MjHelper.CAP_PASSIVE_PROVIDER = null;
    }
}
