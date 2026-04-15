// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.lighting;

import net.minecraft.world.EnumSkyBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface ILight
{
    World getLightWorld();
    
    float getLightOffset(final BlockPos p0, final EnumSkyBlock p1);
    
    EnumSkyBlock[] getLightType();
}
