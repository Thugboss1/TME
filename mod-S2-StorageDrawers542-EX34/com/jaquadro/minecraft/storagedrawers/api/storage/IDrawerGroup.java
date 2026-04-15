// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.api.storage;

import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nonnull;
import net.minecraftforge.common.capabilities.ICapabilityProvider;

public interface IDrawerGroup extends ICapabilityProvider
{
    int getDrawerCount();
    
    @Nonnull
    IDrawer getDrawer(final int p0);
    
    @Nonnull
    int[] getAccessibleDrawerSlots();
    
    default boolean hasCapability(@Nonnull final Capability<?> capability, @Nullable final EnumFacing facing) {
        return false;
    }
    
    @Nullable
    default <T> T getCapability(@Nonnull final Capability<T> capability, @Nullable final EnumFacing facing) {
        return null;
    }
}
