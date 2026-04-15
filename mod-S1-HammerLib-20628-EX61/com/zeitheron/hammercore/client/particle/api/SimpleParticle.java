// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.particle.api;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import com.zeitheron.hammercore.proxy.ParticleProxy_Client;
import net.minecraft.world.World;
import net.minecraft.client.particle.Particle;

public abstract class SimpleParticle extends Particle implements IRenderedParticle
{
    private boolean render;
    
    public SimpleParticle(final World worldIn, final double posXIn, final double posYIn, final double posZIn) {
        super(worldIn, posXIn, posYIn, posZIn);
    }
    
    public SimpleParticle(final World worldIn, final double xCoordIn, final double yCoordIn, final double zCoordIn, final double xSpeedIn, final double ySpeedIn, final double zSpeedIn) {
        super(worldIn, xCoordIn, yCoordIn, zCoordIn, xSpeedIn, ySpeedIn, zSpeedIn);
    }
    
    public void spawn() {
        ParticleProxy_Client.queueParticleSpawn(this);
    }
    
    public void func_187114_a(final int age) {
        this.field_70547_e = age;
    }
    
    public void setARGB(final int argb) {
        this.field_82339_as = (argb >> 24 & 0xFF) / 255.0f;
        this.field_70552_h = (argb >> 16 & 0xFF) / 255.0f;
        this.field_70553_i = (argb >> 8 & 0xFF) / 255.0f;
        this.field_70551_j = (argb >> 0 & 0xFF) / 255.0f;
    }
    
    public void setRGB(final int rgb) {
        this.field_70552_h = (rgb >> 16 & 0xFF) / 255.0f;
        this.field_70553_i = (rgb >> 8 & 0xFF) / 255.0f;
        this.field_70551_j = (rgb >> 0 & 0xFF) / 255.0f;
    }
    
    public abstract void doRenderParticle(final double p0, final double p1, final double p2, final float p3, final float p4, final float p5, final float p6, final float p7, final float p8);
    
    public final void func_180434_a(final BufferBuilder buffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        this.render = true;
    }
    
    public boolean isRendered() {
        return this.render;
    }
    
    public void setRendered() {
        this.render = false;
    }
}
