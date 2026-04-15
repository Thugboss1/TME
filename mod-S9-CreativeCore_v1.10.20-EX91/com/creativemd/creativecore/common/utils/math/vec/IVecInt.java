// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.vec;

import net.minecraft.util.EnumFacing;

public interface IVecInt
{
    int getX();
    
    int getY();
    
    int getZ();
    
    void setX(final int p0);
    
    void setY(final int p0);
    
    void setZ(final int p0);
    
    int get(final EnumFacing.Axis p0);
    
    void set(final EnumFacing.Axis p0, final int p1);
}
