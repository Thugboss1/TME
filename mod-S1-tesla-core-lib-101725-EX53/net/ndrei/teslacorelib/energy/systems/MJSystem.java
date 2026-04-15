// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.energy.systems;

import buildcraft.api.mj.IMjConnector;
import net.minecraftforge.fml.common.Optional;
import buildcraft.api.mj.IMjReceiver;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import org.jetbrains.annotations.Nullable;
import net.modcrafters.mclib.energy.IGenericEnergyStorage;
import buildcraft.api.mj.MjAPI;
import kotlin.jvm.internal.Intrinsics;
import net.minecraftforge.common.capabilities.Capability;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.ndrei.teslacorelib.energy.IEnergySystem;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016J+\u0010\f\u001a\u0004\u0018\u0001H\r\"\u0004\b\u0000\u0010\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\r0\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¢\u0006\u0002\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001b" }, d2 = { "Lnet/ndrei/teslacorelib/energy/systems/MJSystem;", "Lnet/ndrei/teslacorelib/energy/IEnergySystem;", "()V", "MODID", "", "ModId", "getModId", "()Ljava/lang/String;", "hasCapability", "", "capability", "Lnet/minecraftforge/common/capabilities/Capability;", "wrapCapability", "T", "energy", "Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;", "(Lnet/minecraftforge/common/capabilities/Capability;Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;)Ljava/lang/Object;", "wrapItemStack", "", "stack", "Lnet/minecraft/item/ItemStack;", "wrapTileEntity", "te", "Lnet/minecraft/tileentity/TileEntity;", "side", "Lnet/minecraft/util/EnumFacing;", "Wrapper", "tesla-core-lib" })
public final class MJSystem implements IEnergySystem
{
    @NotNull
    public static final String MODID = "buildcraftlib";
    public static final MJSystem INSTANCE;
    
    @NotNull
    @Override
    public String getModId() {
        return "buildcraftlib";
    }
    
    @Override
    public boolean hasCapability(@NotNull final Capability<?> capability) {
        Intrinsics.checkParameterIsNotNull((Object)capability, "capability");
        return this.isAvailable() && (Intrinsics.areEqual((Object)capability, (Object)MjAPI.CAP_RECEIVER) || Intrinsics.areEqual((Object)capability, (Object)MjAPI.CAP_CONNECTOR));
    }
    
    @Nullable
    @Override
    public <T> T wrapCapability(@NotNull final Capability<T> capability, @NotNull final IGenericEnergyStorage energy) {
        Intrinsics.checkParameterIsNotNull((Object)capability, "capability");
        Intrinsics.checkParameterIsNotNull((Object)energy, "energy");
        if (this.isAvailable() && Intrinsics.areEqual((Object)capability, (Object)MjAPI.CAP_RECEIVER)) {
            return (T)MjAPI.CAP_RECEIVER.cast((Object)new Wrapper(energy));
        }
        if (this.isAvailable() && Intrinsics.areEqual((Object)capability, (Object)MjAPI.CAP_CONNECTOR)) {
            return (T)MjAPI.CAP_CONNECTOR.cast((Object)MJSystem$wrapCapability.MJSystem$wrapCapability$1.INSTANCE);
        }
        return null;
    }
    
    @Nullable
    public Void wrapTileEntity(@NotNull final TileEntity te, @NotNull final EnumFacing side) {
        Intrinsics.checkParameterIsNotNull((Object)te, "te");
        Intrinsics.checkParameterIsNotNull((Object)side, "side");
        return null;
    }
    
    @Nullable
    public Void wrapItemStack(@NotNull final ItemStack stack) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        return null;
    }
    
    private MJSystem() {
    }
    
    static {
        INSTANCE = new MJSystem();
    }
    
    @Override
    public boolean isAvailable() {
        return DefaultImpls.isAvailable(this);
    }
    
    @Optional.Interface(iface = "buildcraft.api.mj.IMjReceiver", modid = "buildcraftlib", striprefs = true)
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\bH\u0016J\f\u0010\u0010\u001a\u00020\f*\u00020\fH\u0002J\f\u0010\u0011\u001a\u00020\f*\u00020\fH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012" }, d2 = { "Lnet/ndrei/teslacorelib/energy/systems/MJSystem$Wrapper;", "Lbuildcraft/api/mj/IMjReceiver;", "energy", "Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;", "(Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;)V", "getEnergy", "()Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;", "canConnect", "", "other", "Lbuildcraft/api/mj/IMjConnector;", "getPowerRequested", "", "receivePower", "microJoules", "simulate", "fromJoules", "toJoules", "tesla-core-lib" })
    public static final class Wrapper implements IMjReceiver
    {
        @NotNull
        private final IGenericEnergyStorage energy;
        
        public boolean canConnect(@NotNull final IMjConnector other) {
            Intrinsics.checkParameterIsNotNull((Object)other, "other");
            return true;
        }
        
        private final long fromJoules(final long $receiver) {
            return $receiver / 10 / MjAPI.MJ;
        }
        
        private final long toJoules(final long $receiver) {
            return $receiver * 10 * MjAPI.MJ;
        }
        
        public long getPowerRequested() {
            return this.toJoules(this.energy.getCapacity() - this.energy.getStored());
        }
        
        public long receivePower(final long microJoules, final boolean simulate) {
            return this.toJoules(this.energy.givePower(this.fromJoules(microJoules), simulate));
        }
        
        @NotNull
        public final IGenericEnergyStorage getEnergy() {
            return this.energy;
        }
        
        public Wrapper(@NotNull final IGenericEnergyStorage energy) {
            Intrinsics.checkParameterIsNotNull((Object)energy, "energy");
            this.energy = energy;
        }
    }
}
