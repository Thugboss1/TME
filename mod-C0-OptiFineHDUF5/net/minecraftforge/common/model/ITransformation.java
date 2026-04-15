// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraftforge.common.model;

import javax.vecmath.Matrix4f;

public interface ITransformation
{
    Matrix4f getMatrix();
    
    fa rotate(final fa p0);
    
    int rotate(final fa p0, final int p1);
}
