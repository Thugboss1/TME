// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.particle;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.client.particle.BCParticle;

public class ParticleStarSpark extends BCParticle
{
    public float sparkSize;
    
    public ParticleStarSpark(final World worldIn, final Vec3D pos) {
        super(worldIn, pos);
        this.sparkSize = 0.5f;
        final double speed = 0.1;
        this.field_187129_i = (-0.5 + this.field_187136_p.nextDouble()) * speed;
        this.field_187130_j = (-0.5 + this.field_187136_p.nextDouble()) * speed;
        this.field_187131_k = (-0.5 + this.field_187136_p.nextDouble()) * speed;
        this.field_70547_e = 10 + this.field_187136_p.nextInt(10);
        this.field_94055_c = 1;
    }
    
    public boolean func_187111_c() {
        return true;
    }
    
    public void func_189213_a() {
        if (this.field_70546_d++ > this.field_70547_e) {
            this.func_187112_i();
        }
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        this.field_187130_j += this.field_70545_g;
        this.field_94054_b = this.field_187136_p.nextInt(5);
        final int ttd = this.field_70547_e - this.field_70546_d;
        if (ttd < 10) {
            this.field_70544_f = ttd / 10.0f * this.baseScale;
        }
        if (ttd < 1) {
            this.field_70544_f = this.sparkSize;
        }
        this.field_187129_i *= 1.0f - this.airResistance;
        this.field_187130_j *= 1.0f - this.airResistance;
        this.field_187131_k *= 1.0f - this.airResistance;
        this.moveEntityNoClip(this.field_187129_i, this.field_187130_j, this.field_187131_k);
    }
    
    public void func_180434_a(final BufferBuilder vertexbuffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        if (this.field_70546_d == 0) {
            return;
        }
        final float minU = this.field_94054_b / 8.0f;
        final float maxU = minU + 0.125f;
        final float minV = this.field_94055_c / 8.0f;
        final float maxV = minV + 0.125f;
        final float scale = 0.1f * this.field_70544_f;
        final float renderX = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - ParticleStarSpark.field_70556_an);
        final float renderY = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - ParticleStarSpark.field_70554_ao);
        final float renderZ = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - ParticleStarSpark.field_70555_ap);
        final int brightnessForRender = this.func_189214_a(partialTicks);
        final int j = brightnessForRender >> 16 & 0xFFFF;
        final int k = brightnessForRender & 0xFFFF;
        vertexbuffer.func_181662_b((double)(renderX - rotationX * scale - rotationXY * scale), (double)(renderY - rotationZ * scale), (double)(renderZ - rotationYZ * scale - rotationXZ * scale)).func_187315_a((double)maxU, (double)maxV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        vertexbuffer.func_181662_b((double)(renderX - rotationX * scale + rotationXY * scale), (double)(renderY + rotationZ * scale), (double)(renderZ - rotationYZ * scale + rotationXZ * scale)).func_187315_a((double)maxU, (double)minV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        vertexbuffer.func_181662_b((double)(renderX + rotationX * scale + rotationXY * scale), (double)(renderY + rotationZ * scale), (double)(renderZ + rotationYZ * scale + rotationXZ * scale)).func_187315_a((double)minU, (double)minV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        vertexbuffer.func_181662_b((double)(renderX + rotationX * scale - rotationXY * scale), (double)(renderY - rotationZ * scale), (double)(renderZ + rotationYZ * scale - rotationXZ * scale)).func_187315_a((double)minU, (double)maxV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
    }
}
