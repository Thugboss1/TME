// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.particle;

import net.minecraft.client.particle.Particle;
import com.brandon3055.brandonscore.client.particle.IBCParticleFactory;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.client.particle.BCParticle;

public class ParticleLineIndicator extends BCParticle
{
    protected ParticleLineIndicator(final World worldIn, final Vec3D pos) {
        super(worldIn, pos);
    }
    
    public ParticleLineIndicator(final World worldIn, final Vec3D pos, final Vec3D speed) {
        super(worldIn, pos, speed);
        this.field_187129_i = speed.x;
        this.field_187130_j = speed.y;
        this.field_187131_k = speed.z;
        this.field_70547_e = 60;
        this.field_70544_f = 1.0f;
        this.field_94055_c = 0;
    }
    
    public boolean func_187111_c() {
        return true;
    }
    
    public void func_189213_a() {
        super.func_189213_a();
        this.field_70544_f = 1.0f - this.field_70546_d / (float)this.field_70547_e;
    }
    
    public void func_180434_a(final BufferBuilder vertexbuffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        final float minU = this.field_94054_b / 8.0f;
        final float maxU = minU + 0.125f;
        final float minV = this.field_94055_c / 8.0f;
        final float maxV = minV + 0.125f;
        final float scale = 0.1f * this.field_70544_f;
        final float renderX = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - ParticleLineIndicator.field_70556_an);
        final float renderY = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - ParticleLineIndicator.field_70554_ao);
        final float renderZ = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - ParticleLineIndicator.field_70555_ap);
        final int brightnessForRender = this.func_189214_a(partialTicks);
        final int j = brightnessForRender >> 16 & 0xFFFF;
        final int k = brightnessForRender & 0xFFFF;
        vertexbuffer.func_181662_b((double)(renderX - rotationX * scale - rotationXY * scale), (double)(renderY - rotationZ * scale), (double)(renderZ - rotationYZ * scale - rotationXZ * scale)).func_187315_a((double)maxU, (double)maxV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        vertexbuffer.func_181662_b((double)(renderX - rotationX * scale + rotationXY * scale), (double)(renderY + rotationZ * scale), (double)(renderZ - rotationYZ * scale + rotationXZ * scale)).func_187315_a((double)maxU, (double)minV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        vertexbuffer.func_181662_b((double)(renderX + rotationX * scale + rotationXY * scale), (double)(renderY + rotationZ * scale), (double)(renderZ + rotationYZ * scale + rotationXZ * scale)).func_187315_a((double)minU, (double)minV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        vertexbuffer.func_181662_b((double)(renderX + rotationX * scale - rotationXY * scale), (double)(renderY - rotationZ * scale), (double)(renderZ + rotationYZ * scale - rotationXZ * scale)).func_187315_a((double)minU, (double)maxV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
    }
    
    public static class Factory implements IBCParticleFactory
    {
        public Particle getEntityFX(final int particleID, final World world, final Vec3D pos, final Vec3D speed, final int... args) {
            final ParticleLineIndicator particle = new ParticleLineIndicator(world, pos, speed);
            if (args.length >= 3) {
                particle.func_70538_b(args[0] / 255.0f, args[1] / 255.0f, args[2] / 255.0f);
            }
            if (args.length >= 4) {
                particle.func_187114_a(args[3]);
            }
            return (Particle)particle;
        }
    }
}
