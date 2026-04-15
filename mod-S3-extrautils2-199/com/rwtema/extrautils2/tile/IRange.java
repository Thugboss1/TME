// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.tile;

import net.minecraft.world.World;

public interface IRange
{
    boolean inRange(final double p0, final double p1, final double p2);
    
    World world();
}
