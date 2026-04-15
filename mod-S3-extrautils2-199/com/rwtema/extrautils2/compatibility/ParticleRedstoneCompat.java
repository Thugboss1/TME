// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.world.World;
import net.minecraft.client.particle.ParticleRedstone;

public class ParticleRedstoneCompat extends ParticleRedstone
{
    protected ParticleRedstoneCompat(final World worldIn, final double xCoordIn, final double yCoordIn, final double zCoordIn, final float p_i46349_8_, final float p_i46349_9_, final float p_i46349_10_) {
        super(worldIn, xCoordIn, yCoordIn, zCoordIn, p_i46349_8_, p_i46349_9_, p_i46349_10_);
    }
    
    protected ParticleRedstoneCompat(final World worldIn, final double xCoordIn, final double yCoordIn, final double zCoordIn, final float p_i46350_8_, final float p_i46350_9_, final float p_i46350_10_, final float p_i46350_11_) {
        super(worldIn, xCoordIn, yCoordIn, zCoordIn, p_i46350_8_, p_i46350_9_, p_i46350_10_, p_i46350_11_);
    }
    
    public void func_180434_a(final BufferBuilder buffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        this.render(CompatClientHelper.wrap(buffer), entityIn, partialTicks, rotationX, rotationZ, rotationYZ, rotationXY, rotationXZ);
    }
    
    public void render(final IVertexBuffer buffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        super.func_180434_a(CompatClientHelper.unwrap(buffer), entityIn, partialTicks, rotationX, rotationZ, rotationYZ, rotationXY, rotationXZ);
    }
}
