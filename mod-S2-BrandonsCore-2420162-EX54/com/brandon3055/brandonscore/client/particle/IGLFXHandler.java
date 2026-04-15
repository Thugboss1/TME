// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.particle;

import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;

public interface IGLFXHandler
{
    void preDraw(final int p0, final BufferBuilder p1, final Entity p2, final float p3, final float p4, final float p5, final float p6, final float p7, final float p8);
    
    void postDraw(final int p0, final BufferBuilder p1, final Tessellator p2);
}
