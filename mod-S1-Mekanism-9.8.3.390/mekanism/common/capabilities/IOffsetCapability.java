// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import net.minecraft.util.math.Vec3i;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;

public interface IOffsetCapability extends IToggleableCapability
{
    boolean hasOffsetCapability(@Nonnull final Capability<?> p0, @Nullable final EnumFacing p1, @Nonnull final Vec3i p2);
    
    @Nullable
     <T> T getOffsetCapability(@Nonnull final Capability<T> p0, @Nullable final EnumFacing p1, @Nonnull final Vec3i p2);
    
    default boolean isOffsetCapabilityDisabled(@Nonnull final Capability<?> capability, @Nullable final EnumFacing side, @Nonnull final Vec3i offset) {
        return false;
    }
}
