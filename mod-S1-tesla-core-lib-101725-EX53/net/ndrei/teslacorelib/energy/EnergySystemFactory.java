// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.energy;

import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import kotlin.jvm.internal.Intrinsics;
import net.modcrafters.mclib.energy.IGenericEnergyStorage;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0006J)\u0010\u0007\u001a\u0004\u0018\u0001H\b\"\u0004\b\u0000\u0010\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\b0\u00062\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u000eJ\u0018\u0010\u000f\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013JJ\u0010\u0014\u001a\u0004\u0018\u0001H\u0015\"\u0004\b\u0000\u0010\b\"\u0004\b\u0001\u0010\u0015*\b\u0012\u0004\u0012\u0002H\b0\u00162#\u0010\u0017\u001a\u001f\u0012\u0013\u0012\u0011H\b¢\u0006\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b\u0012\u0006\u0012\u0004\u0018\u0001H\u00150\u0018H\u0002¢\u0006\u0002\u0010\u001c¨\u0006\u001d" }, d2 = { "Lnet/ndrei/teslacorelib/energy/EnergySystemFactory;", "", "()V", "isCapabilitySupported", "", "capability", "Lnet/minecraftforge/common/capabilities/Capability;", "wrapCapability", "T", "energy", "Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;", "(Lnet/minecraftforge/common/capabilities/Capability;Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;)Ljava/lang/Object;", "wrapItemStack", "stack", "Lnet/minecraft/item/ItemStack;", "wrapTileEntity", "te", "Lnet/minecraft/tileentity/TileEntity;", "side", "Lnet/minecraft/util/EnumFacing;", "firstNonNull", "R", "", "predicate", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "element", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "tesla-core-lib" })
public final class EnergySystemFactory
{
    public static final EnergySystemFactory INSTANCE;
    
    private final <T, R> R firstNonNull(@NotNull final T[] $receiver, final Function1<? super T, ? extends R> predicate) {
        for (final Object item : $receiver) {
            final Object invoke = predicate.invoke(item);
            if (invoke != null) {
                final Object result = invoke;
                return (R)result;
            }
        }
        return null;
    }
    
    @Nullable
    public final IGenericEnergyStorage wrapTileEntity(@NotNull final TileEntity te, @NotNull final EnumFacing side) {
        Intrinsics.checkParameterIsNotNull((Object)te, "te");
        Intrinsics.checkParameterIsNotNull((Object)side, "side");
        return this.firstNonNull(EnergySystem.Companion.getORDERED(), (kotlin.jvm.functions.Function1<? super EnergySystem, ? extends IGenericEnergyStorage>)new EnergySystemFactory$wrapTileEntity.EnergySystemFactory$wrapTileEntity$1(te, side));
    }
    
    @Nullable
    public final IGenericEnergyStorage wrapItemStack(@NotNull final ItemStack stack) {
        Intrinsics.checkParameterIsNotNull((Object)stack, "stack");
        return this.firstNonNull(EnergySystem.Companion.getORDERED(), (kotlin.jvm.functions.Function1<? super EnergySystem, ? extends IGenericEnergyStorage>)new EnergySystemFactory$wrapItemStack.EnergySystemFactory$wrapItemStack$1(stack));
    }
    
    public final boolean isCapabilitySupported(@NotNull final Capability<?> capability) {
        Intrinsics.checkParameterIsNotNull((Object)capability, "capability");
        for (final EnergySystem it : EnergySystem.Companion.getORDERED()) {
            final Object element$iv = it;
            if (it.getSystem().hasCapability(capability)) {
                return true;
            }
        }
        return false;
    }
    
    @Nullable
    public final <T> T wrapCapability(@NotNull final Capability<T> capability, @NotNull final IGenericEnergyStorage energy) {
        Intrinsics.checkParameterIsNotNull((Object)capability, "capability");
        Intrinsics.checkParameterIsNotNull((Object)energy, "energy");
        return this.firstNonNull(EnergySystem.Companion.getORDERED(), (kotlin.jvm.functions.Function1<? super EnergySystem, ? extends T>)new EnergySystemFactory$wrapCapability.EnergySystemFactory$wrapCapability$1((Capability)capability, energy));
    }
    
    private EnergySystemFactory() {
    }
    
    static {
        INSTANCE = new EnergySystemFactory();
    }
}
