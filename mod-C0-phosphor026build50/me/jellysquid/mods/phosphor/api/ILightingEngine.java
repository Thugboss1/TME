// 
// Decompiled by Procyon v0.6.0
// 

package me.jellysquid.mods.phosphor.api;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EnumSkyBlock;

public interface ILightingEngine
{
    void scheduleLightUpdate(final EnumSkyBlock p0, final BlockPos p1);
    
    void processLightUpdates();
    
    void processLightUpdatesForType(final EnumSkyBlock p0);
}
