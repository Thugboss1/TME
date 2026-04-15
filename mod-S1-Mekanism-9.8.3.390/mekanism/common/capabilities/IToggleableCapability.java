// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.capabilities;

import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public interface IToggleableCapability extends ICapabilityProvider
{
    default boolean isCapabilityDisabled(@Nonnull final Capability<?> capability, @Nullable final EnumFacing side) {
        return false;
    }
}
