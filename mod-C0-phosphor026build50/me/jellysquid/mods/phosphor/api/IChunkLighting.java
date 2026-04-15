// 
// Decompiled by Procyon v0.6.0
// 

package me.jellysquid.mods.phosphor.api;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.EnumSkyBlock;

public interface IChunkLighting
{
    int getCachedLightFor(final EnumSkyBlock p0, final BlockPos p1);
}
