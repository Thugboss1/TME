// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.power;

import net.minecraft.util.math.BlockPos;
import javax.annotation.Nullable;
import net.minecraft.world.World;

public interface IPower
{
    float getPower();
    
    IWorldPowerMultiplier getMultiplier();
    
    int frequency();
    
    void powerChanged(final boolean p0);
    
    @Nullable
    World world();
    
    String getName();
    
    boolean isLoaded();
    
    @Nullable
    BlockPos getLocation();
}
