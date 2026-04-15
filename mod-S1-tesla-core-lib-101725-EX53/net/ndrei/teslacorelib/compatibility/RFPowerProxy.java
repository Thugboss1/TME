// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.compatibility;

import net.minecraftforge.fml.common.Optional;
import cofh.redstoneflux.api.IEnergyReceiver;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0016\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ*\u0010\u0011\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u0006H\u0007J\u0018\u0010\u0015\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0016" }, d2 = { "Lnet/ndrei/teslacorelib/compatibility/RFPowerProxy;", "", "()V", "MODID", "", "isRFAvailable", "", "()Z", "setRFAvailable", "(Z)V", "getEnergyStored", "", "te", "Lnet/minecraft/tileentity/TileEntity;", "facing", "Lnet/minecraft/util/EnumFacing;", "getMaxEnergyStored", "givePowerTo", "", "power", "simulate", "isRFAcceptor", "tesla-core-lib" })
public final class RFPowerProxy
{
    @NotNull
    public static final String MODID = "redstoneflux";
    private static boolean isRFAvailable;
    public static final RFPowerProxy INSTANCE;
    
    public final boolean isRFAvailable() {
        return RFPowerProxy.isRFAvailable;
    }
    
    public final void setRFAvailable(final boolean <set-?>) {
        RFPowerProxy.isRFAvailable = <set-?>;
    }
    
    @Optional.Method(modid = "redstoneflux")
    public final boolean isRFAcceptor(@NotNull final TileEntity te, @NotNull final EnumFacing facing) {
        Intrinsics.checkParameterIsNotNull((Object)te, "te");
        Intrinsics.checkParameterIsNotNull((Object)facing, "facing");
        return te instanceof IEnergyReceiver && ((IEnergyReceiver)te).canConnectEnergy(facing);
    }
    
    @Optional.Method(modid = "redstoneflux")
    public final long givePowerTo(@NotNull final TileEntity te, @NotNull final EnumFacing facing, final long power, final boolean simulate) {
        Intrinsics.checkParameterIsNotNull((Object)te, "te");
        Intrinsics.checkParameterIsNotNull((Object)facing, "facing");
        Object o = te;
        if (!(te instanceof IEnergyReceiver)) {
            o = null;
        }
        final IEnergyReceiver energyReceiver = (IEnergyReceiver)o;
        if (energyReceiver != null) {
            final IEnergyReceiver receiver = energyReceiver;
            return receiver.canConnectEnergy(facing) ? receiver.receiveEnergy(facing, (int)power, simulate) : 0L;
        }
        return 0L;
    }
    
    public final int getEnergyStored(@NotNull final TileEntity te, @NotNull final EnumFacing facing) {
        Intrinsics.checkParameterIsNotNull((Object)te, "te");
        Intrinsics.checkParameterIsNotNull((Object)facing, "facing");
        Object o = te;
        if (!(te instanceof IEnergyReceiver)) {
            o = null;
        }
        final IEnergyReceiver energyReceiver = (IEnergyReceiver)o;
        if (energyReceiver != null) {
            final IEnergyReceiver receiver = energyReceiver;
            return receiver.getEnergyStored(facing);
        }
        return 0;
    }
    
    public final int getMaxEnergyStored(@NotNull final TileEntity te, @NotNull final EnumFacing facing) {
        Intrinsics.checkParameterIsNotNull((Object)te, "te");
        Intrinsics.checkParameterIsNotNull((Object)facing, "facing");
        Object o = te;
        if (!(te instanceof IEnergyReceiver)) {
            o = null;
        }
        final IEnergyReceiver energyReceiver = (IEnergyReceiver)o;
        if (energyReceiver != null) {
            final IEnergyReceiver receiver = energyReceiver;
            return receiver.getMaxEnergyStored(facing);
        }
        return 0;
    }
    
    private RFPowerProxy() {
    }
    
    static {
        INSTANCE = new RFPowerProxy();
    }
}
