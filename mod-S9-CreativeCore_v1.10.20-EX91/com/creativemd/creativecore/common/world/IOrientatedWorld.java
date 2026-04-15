// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.world;

import javax.vecmath.Vector3d;
import com.creativemd.creativecore.common.utils.math.vec.IVecOrigin;
import net.minecraft.world.World;

public interface IOrientatedWorld
{
    boolean hasParent();
    
    World getParent();
    
    World getRealWorld();
    
    IVecOrigin getOrigin();
    
    void setOrigin(final Vector3d p0);
}
