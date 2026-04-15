// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.particle;

import net.minecraft.client.particle.Particle;
import com.brandon3055.brandonscore.client.particle.IBCParticleFactory;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.lib.Vec3D;
import com.brandon3055.brandonscore.client.particle.BCParticle;

public class ParticleInfuser extends BCParticle
{
    public Vec3D targetPos;
    public int type;
    
    public ParticleInfuser(final World worldIn, final Vec3D pos) {
        super(worldIn, pos);
        this.type = 0;
    }
    
    public ParticleInfuser(final World worldIn, final Vec3D pos, final Vec3D targetPos) {
        super(worldIn, pos, new Vec3D(0.0, 0.0, 0.0));
        this.type = 0;
        this.targetPos = targetPos;
        this.field_70547_e = 60;
    }
    
    public boolean func_187111_c() {
        return true;
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_94055_c == 1) {
            this.field_94054_b = this.field_187136_p.nextInt(5);
        }
        final Vec3D dir = Vec3D.getDirectionVec(new Vec3D(this.field_187126_f, this.field_187127_g, this.field_187128_h), this.targetPos);
        final double speed = 0.01;
        this.field_187129_i = dir.x * speed;
        this.field_187130_j = dir.y * speed;
        this.field_187131_k = dir.z * speed;
        this.moveEntityNoClip(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        if (this.type == 0) {
            this.field_70544_f -= 0.01f;
            if (Utils.getDistanceAtoB(this.field_187126_f, this.field_187127_g, this.field_187128_h, this.targetPos.x, this.targetPos.y, this.targetPos.z) < 0.01) {
                this.func_187112_i();
            }
        }
        else {
            if (this.field_70546_d < 1) {
                this.field_70544_f = 2.0f;
                this.field_82339_as = 0.2f;
                this.field_94055_c = 0;
                this.field_94054_b = 0;
            }
            else if (this.field_70546_d == 3) {
                this.field_94055_c = 1;
                this.setScale(0.5f);
                this.field_82339_as = 1.0f;
            }
            this.field_70544_f -= 0.01f;
            if (Utils.getDistanceAtoB(this.field_187126_f, this.field_187127_g, this.field_187128_h, this.targetPos.x, this.targetPos.y, this.targetPos.z) < 0.01) {
                this.field_70544_f = 2.0f;
                this.field_82339_as = 0.2f;
                this.field_94055_c = 0;
                this.field_94054_b = 0;
            }
        }
        if (this.field_70546_d++ > this.field_70547_e) {
            this.func_187112_i();
        }
    }
    
    public void func_180434_a(final BufferBuilder vertexbuffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        final float minU = this.field_94054_b / 8.0f;
        final float maxU = minU + 0.125f;
        final float minV = this.field_94055_c / 8.0f;
        final float maxV = minV + 0.125f;
        final float scale = 0.1f * this.field_70544_f;
        final float renderX = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - ParticleInfuser.field_70556_an);
        final float renderY = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - ParticleInfuser.field_70554_ao);
        final float renderZ = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - ParticleInfuser.field_70555_ap);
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
            final ParticleInfuser particleEnergy = new ParticleInfuser(world, pos, speed);
            if (args.length >= 1) {
                if (args[0] == 0) {
                    particleEnergy.type = 0;
                    particleEnergy.func_70538_b(1.0f, 0.2f, 0.0f);
                    particleEnergy.setScale(0.5f);
                }
                else {
                    particleEnergy.type = 1;
                    particleEnergy.func_70538_b(0.0f, 1.0f, 1.0f);
                    particleEnergy.setScale(0.5f);
                }
            }
            return (Particle)particleEnergy;
        }
    }
}
