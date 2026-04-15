// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.energy;

import net.minecraftforge.fml.common.Loader;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import org.jetbrains.annotations.Nullable;
import net.modcrafters.mclib.energy.IGenericEnergyStorage;
import net.minecraftforge.common.capabilities.Capability;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0006\u001a\u00020\u00072\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\tH&J\b\u0010\n\u001a\u00020\u0007H\u0016J+\u0010\u000b\u001a\u0004\u0018\u0001H\f\"\u0004\b\u0000\u0010\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\f0\t2\u0006\u0010\r\u001a\u00020\u000eH&¢\u0006\u0002\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u0012H&J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0018" }, d2 = { "Lnet/ndrei/teslacorelib/energy/IEnergySystem;", "", "ModId", "", "getModId", "()Ljava/lang/String;", "hasCapability", "", "capability", "Lnet/minecraftforge/common/capabilities/Capability;", "isAvailable", "wrapCapability", "T", "energy", "Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;", "(Lnet/minecraftforge/common/capabilities/Capability;Lnet/modcrafters/mclib/energy/IGenericEnergyStorage;)Ljava/lang/Object;", "wrapItemStack", "stack", "Lnet/minecraft/item/ItemStack;", "wrapTileEntity", "te", "Lnet/minecraft/tileentity/TileEntity;", "side", "Lnet/minecraft/util/EnumFacing;", "tesla-core-lib" })
public interface IEnergySystem
{
    @NotNull
    String getModId();
    
    boolean isAvailable();
    
    boolean hasCapability(@NotNull final Capability<?> p0);
    
    @Nullable
     <T> T wrapCapability(@NotNull final Capability<T> p0, @NotNull final IGenericEnergyStorage p1);
    
    @Nullable
    IGenericEnergyStorage wrapTileEntity(@NotNull final TileEntity p0, @NotNull final EnumFacing p1);
    
    @Nullable
    IGenericEnergyStorage wrapItemStack(@NotNull final ItemStack p0);
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        public static boolean isAvailable(final IEnergySystem $this) {
            return Loader.isModLoaded($this.getModId());
        }
    }
}
