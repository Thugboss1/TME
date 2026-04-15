// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.mhb;

import com.zeitheron.hammercore.utils.math.vec.Cuboid6;

public interface IRayCubeRegistry
{
    void bindBlockCube6(final BlockTraceable p0, final Cuboid6... p1);
    
    void bindBlockCubeManager(final BlockTraceable p0, final ICubeManager p1);
}
