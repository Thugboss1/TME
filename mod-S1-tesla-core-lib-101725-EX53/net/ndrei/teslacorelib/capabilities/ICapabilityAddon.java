// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.capabilities;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import org.jetbrains.annotations.NotNull;
import net.ndrei.teslacorelib.tileentities.SidedTileEntity;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J?\u0010\u0002\u001a\u0004\u0018\u0001H\u0003\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\u000bJ7\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0002\u0010\u000e¨\u0006\u000f" }, d2 = { "Lnet/ndrei/teslacorelib/capabilities/ICapabilityAddon;", "", "getCapability", "T", "sidedTileEntity", "Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;", "capability", "Lnet/minecraftforge/common/capabilities/Capability;", "facing", "Lnet/minecraft/util/EnumFacing;", "orientedFacing", "(Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/util/EnumFacing;Lnet/minecraft/util/EnumFacing;)Ljava/lang/Object;", "hasCapability", "", "(Lnet/ndrei/teslacorelib/tileentities/SidedTileEntity;Lnet/minecraftforge/common/capabilities/Capability;Lnet/minecraft/util/EnumFacing;Lnet/minecraft/util/EnumFacing;)Ljava/lang/Boolean;", "tesla-core-lib" })
public interface ICapabilityAddon
{
    @Nullable
    Boolean hasCapability(@NotNull final SidedTileEntity p0, @NotNull final Capability<?> p1, @Nullable final EnumFacing p2, @Nullable final EnumFacing p3);
    
    @Nullable
     <T> T getCapability(@NotNull final SidedTileEntity p0, @NotNull final Capability<T> p1, @Nullable final EnumFacing p2, @Nullable final EnumFacing p3);
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        @Nullable
        public static Boolean hasCapability(final ICapabilityAddon $this, @NotNull final SidedTileEntity sidedTileEntity, @NotNull final Capability<?> capability, @Nullable final EnumFacing facing, @Nullable final EnumFacing orientedFacing) {
            Intrinsics.checkParameterIsNotNull((Object)sidedTileEntity, "sidedTileEntity");
            Intrinsics.checkParameterIsNotNull((Object)capability, "capability");
            return null;
        }
        
        @Nullable
        public static <T> T getCapability(final ICapabilityAddon $this, @NotNull final SidedTileEntity sidedTileEntity, @NotNull final Capability<T> capability, @Nullable final EnumFacing facing, @Nullable final EnumFacing orientedFacing) {
            Intrinsics.checkParameterIsNotNull((Object)sidedTileEntity, "sidedTileEntity");
            Intrinsics.checkParameterIsNotNull((Object)capability, "capability");
            return null;
        }
    }
}
