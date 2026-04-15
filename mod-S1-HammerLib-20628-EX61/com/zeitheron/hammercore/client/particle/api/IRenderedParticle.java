// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.particle.api;

public interface IRenderedParticle
{
    default void doRenderParticle(final double x, final double y, final double z, final float partialTicks) {
    }
    
    default void doRenderParticle(final double x, final double y, final double z, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        this.doRenderParticle(x, y, z, partialTicks);
    }
    
    default boolean isRendered() {
        return false;
    }
    
    default void setRendered() {
    }
}
