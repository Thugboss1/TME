// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.energy.systems;

import net.minecraft.item.ItemStack;
import net.minecraftforge.energy.IEnergyStorage;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import org.jetbrains.annotations.Nullable;
import net.modcrafters.mclib.energy.IGenericEnergyStorage;
import net.minecraftforge.energy.CapabilityEnergy;
import kotlin.jvm.internal.Intrinsics;
import net.minecraftforge.common.capabilities.Capability;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.ndrei.teslacorelib.energy.IEnergySystem;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u0019\u001aB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\b\u001a\u00020\t2\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0016J+\u0010\f\u001a\u0004\u0018\u0001H\r\"\u0004\b\u0000\u0010\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\r0\u000b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016¢\u0006\u0002\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001b" }, d2 = { "Lnet/ndrei/teslacorelib/energy/systems/ForgeEnergySystem;", "Lnet/ndrei/teslacorelib/energy/IEnergySystem;", "()V", "MODID", "", "ModId", "getModId", "()Ljava/lang/String;", "hasCapability", "", "capability", "Lnet/minecraftforge/common/capabilities/Capability;", "wrapCapability", "T", "energy", "Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;", "(Lnet/minecraftforge/common/capabilities/Capability;Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;)Ljava/lang/Object;", "wrapItemStack", "stack", "Lnet/minecraft/item/ItemStack;", "wrapTileEntity", "te", "Lnet/minecraft/tileentity/TileEntity;", "side", "Lnet/minecraft/util/EnumFacing;", "ReverseWrapper", "Wrapper", "tesla-core-lib" })
public final class ForgeEnergySystem implements IEnergySystem
{
    @NotNull
    public static final String MODID = "minecraft";
    public static final ForgeEnergySystem INSTANCE;
    
    @NotNull
    @Override
    public String getModId() {
        return "minecraft";
    }
    
    @Override
    public boolean hasCapability(@NotNull final Capability<?> capability) {
        Intrinsics.checkParameterIsNotNull((Object)capability, "capability");
        return Intrinsics.areEqual((Object)capability, (Object)CapabilityEnergy.ENERGY);
    }
    
    @Nullable
    @Override
    public <T> T wrapCapability(@NotNull final Capability<T> capability, @NotNull final IGenericEnergyStorage energy) {
        Intrinsics.checkParameterIsNotNull((Object)capability, "capability");
        Intrinsics.checkParameterIsNotNull((Object)energy, "energy");
        T t;
        if (Intrinsics.areEqual((Object)capability, (Object)CapabilityEnergy.ENERGY)) {
            Wrapper wrapper;
            if (!((wrapper = new Wrapper(energy)) instanceof Object)) {
                wrapper = null;
            }
            t = (T)wrapper;
        }
        else {
            t = null;
        }
        return t;
    }
    
    @Nullable
    @Override
    public IGenericEnergyStorage wrapTileEntity(@NotNull final TileEntity te, @NotNull final EnumFacing side) {
        Intrinsics.checkParameterIsNotNull((Object)te, "te");
        Intrinsics.checkParameterIsNotNull((Object)side, "side");
        if (te instanceof IEnergyStorage) {
            return new ReverseWrapper((IEnergyStorage)te);
        }
        if (te.hasCapability(CapabilityEnergy.ENERGY, side)) {
            final IEnergyStorage energy = (IEnergyStorage)te.getCapability(CapabilityEnergy.ENERGY, side);
            if (energy != null) {
                return new ReverseWrapper(energy);
            }
        }
        return null;
    }
    
    @Nullable
    @Override
    public IGenericEnergyStorage wrapItemStack(@NotNull final ItemStack stack) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        if (!stack.func_190926_b() && stack.hasCapability(CapabilityEnergy.ENERGY, (EnumFacing)null)) {
            final IEnergyStorage energy = (IEnergyStorage)stack.getCapability(CapabilityEnergy.ENERGY, (EnumFacing)null);
            if (energy != null) {
                return new ReverseWrapper(energy);
            }
        }
        return null;
    }
    
    private ForgeEnergySystem() {
    }
    
    static {
        INSTANCE = new ForgeEnergySystem();
    }
    
    @Override
    public boolean isAvailable() {
        return DefaultImpls.isAvailable(this);
    }
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\b\u0010\u000f\u001a\u00020\u000bH\u0016J\u0018\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0012" }, d2 = { "Lnet/ndrei/teslacorelib/energy/systems/ForgeEnergySystem$Wrapper;", "Lnet/minecraftforge/energy/IEnergyStorage;", "energy", "Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;", "(Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;)V", "getEnergy", "()Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;", "canExtract", "", "canReceive", "extractEnergy", "", "maxExtract", "simulate", "getEnergyStored", "getMaxEnergyStored", "receiveEnergy", "maxReceive", "tesla-core-lib" })
    public static final class Wrapper implements IEnergyStorage
    {
        @NotNull
        private final IGenericEnergyStorage energy;
        
        public boolean canExtract() {
            return this.energy.getCanTake();
        }
        
        public int getMaxEnergyStored() {
            return (int)this.energy.getCapacity();
        }
        
        public int getEnergyStored() {
            return (int)this.energy.getStored();
        }
        
        public boolean canReceive() {
            return this.energy.getCanGive();
        }
        
        public int extractEnergy(final int maxExtract, final boolean simulate) {
            return (int)this.energy.takePower(maxExtract, simulate);
        }
        
        public int receiveEnergy(final int maxReceive, final boolean simulate) {
            return (int)this.energy.givePower(maxReceive, simulate);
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
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0006H\u0016J\u0018\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0006H\u0016R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u0017" }, d2 = { "Lnet/ndrei/teslacorelib/energy/systems/ForgeEnergySystem$ReverseWrapper;", "Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;", "energy", "Lnet/minecraftforge/energy/IEnergyStorage;", "(Lnet/minecraftforge/energy/IEnergyStorage;)V", "canGive", "", "getCanGive", "()Z", "canTake", "getCanTake", "capacity", "", "getCapacity", "()J", "getEnergy", "()Lnet/minecraftforge/energy/IEnergyStorage;", "stored", "getStored", "givePower", "power", "simulated", "takePower", "tesla-core-lib" })
    public static final class ReverseWrapper implements IGenericEnergyStorage
    {
        @NotNull
        private final IEnergyStorage energy;
        
        @Override
        public long getCapacity() {
            return this.energy.getMaxEnergyStored();
        }
        
        @Override
        public long getStored() {
            return this.energy.getEnergyStored();
        }
        
        @Override
        public boolean getCanGive() {
            return this.energy.canReceive();
        }
        
        @Override
        public long givePower(final long power, final boolean simulated) {
            return this.energy.receiveEnergy((int)power, simulated);
        }
        
        @Override
        public boolean getCanTake() {
            return this.energy.canExtract();
        }
        
        @Override
        public long takePower(final long power, final boolean simulated) {
            return this.energy.extractEnergy((int)power, simulated);
        }
        
        @NotNull
        public final IEnergyStorage getEnergy() {
            return this.energy;
        }
        
        public ReverseWrapper(@NotNull final IEnergyStorage energy) {
            Intrinsics.checkParameterIsNotNull((Object)energy, "energy");
            this.energy = energy;
        }
        
        @Override
        public boolean tryGive() {
            return IGenericEnergyStorage.DefaultImpls.tryGive(this);
        }
        
        @Override
        public boolean tryTake() {
            return IGenericEnergyStorage.DefaultImpls.tryTake(this);
        }
    }
}
