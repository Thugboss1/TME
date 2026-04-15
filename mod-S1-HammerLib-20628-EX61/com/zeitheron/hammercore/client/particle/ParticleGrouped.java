// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.particle;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.world.World;
import net.minecraft.client.particle.Particle;

public abstract class ParticleGrouped extends Particle
{
    protected ParticleGrouped(final World worldIn, final double posXIn, final double posYIn, final double posZIn) {
        super(worldIn, posXIn, posYIn, posZIn);
    }
    
    public ParticleGrouped(final World worldIn, final double xCoordIn, final double yCoordIn, final double zCoordIn, final double xSpeedIn, final double ySpeedIn, final double zSpeedIn) {
        super(worldIn, xCoordIn, yCoordIn, zCoordIn, xSpeedIn, ySpeedIn, zSpeedIn);
    }
    
    public void doRenderParticle(final BufferBuilder buffer, final double x, final double y, final double z, final float partialTicks) {
    }
    
    public void doRenderParticle(final BufferBuilder buffer, final double x, final double y, final double z, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        this.doRenderParticle(buffer, x, y, z, partialTicks);
    }
    
    public abstract ResourceLocation getTexture();
}
