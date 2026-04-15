// 
// Decompiled by Procyon v0.6.0
// 

package net.modcrafters.mclib.machines;

import org.jetbrains.annotations.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import org.jetbrains.annotations.NotNull;
import net.minecraft.world.World;
import kotlin.Metadata;
import net.modcrafters.mclib.features.IFeaturesHolder;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\n" }, d2 = { "Lnet/modcrafters/mclib/machines/IFeaturesMachine;", "Lnet/modcrafters/mclib/features/IFeaturesHolder;", "machinePos", "Lnet/minecraft/util/math/BlockPos;", "getMachinePos", "()Lnet/minecraft/util/math/BlockPos;", "machineWorld", "Lnet/minecraft/world/World;", "getMachineWorld", "()Lnet/minecraft/world/World;", "tesla-core-lib" })
public interface IFeaturesMachine extends IFeaturesHolder
{
    @NotNull
    World getMachineWorld();
    
    @NotNull
    BlockPos getMachinePos();
    
    @Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 3)
    public static final class DefaultImpls
    {
        public static void deserializeFeaturesNBT(final IFeaturesMachine $this, @Nullable final NBTTagCompound nbt) {
            IFeaturesHolder.DefaultImpls.deserializeFeaturesNBT($this, nbt);
        }
        
        @Nullable
        public static NBTTagCompound serializeFeaturesNBT(final IFeaturesMachine $this) {
            return IFeaturesHolder.DefaultImpls.serializeFeaturesNBT($this);
        }
    }
}
