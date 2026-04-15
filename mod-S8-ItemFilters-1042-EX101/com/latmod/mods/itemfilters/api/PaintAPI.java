// 
// Decompiled by Procyon v0.6.0
// 

package com.latmod.mods.itemfilters.api;

import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.common.capabilities.Capability;

public class PaintAPI
{
    @CapabilityInject(IPaintable.class)
    public static Capability<IPaintable> CAPABILITY;
    
    @Nullable
    public static IPaintable get(@Nullable final ICapabilityProvider provider) {
        return (provider == null) ? null : ((IPaintable)provider.getCapability((Capability)PaintAPI.CAPABILITY, (EnumFacing)null));
    }
}
