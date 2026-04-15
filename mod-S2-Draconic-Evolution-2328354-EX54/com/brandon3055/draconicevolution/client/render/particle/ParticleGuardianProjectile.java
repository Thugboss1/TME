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
import com.brandon3055.draconicevolution.entity.EntityGuardianProjectile;
import com.brandon3055.brandonscore.client.particle.BCParticle;

public class ParticleGuardianProjectile extends BCParticle
{
    public EntityGuardianProjectile entity;
    
    protected ParticleGuardianProjectile(final World worldIn, final Vec3D pos) {
        super(worldIn, pos);
    }
    
    public ParticleGuardianProjectile(final World worldIn, final Vec3D pos, final Vec3D speed) {
        super(worldIn, pos, speed);
        this.field_70547_e = 50;
        final float field_70552_h = 1.0f;
        this.field_70551_j = field_70552_h;
        this.field_70553_i = field_70552_h;
        this.field_70552_h = field_70552_h;
        final double m = 0.4;
        this.field_187129_i = (worldIn.field_73012_v.nextDouble() - 0.5) * m;
        this.field_187130_j = (worldIn.field_73012_v.nextDouble() - 0.5) * m;
        this.field_187131_k = (worldIn.field_73012_v.nextDouble() - 0.5) * m;
        this.field_94054_b = 7;
    }
    
    public boolean func_187111_c() {
        return true;
    }
    
    public void func_189213_a() {
        if (this.field_70546_d++ > this.field_70547_e) {
            this.func_187112_i();
        }
        this.field_82339_as = 1.0f - (float)(this.field_70546_d / (double)this.field_70547_e);
        this.field_70544_f = 1.0f * (1.0f - (float)(this.field_70546_d / (double)this.field_70547_e));
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        this.moveEntityNoClip(this.field_187129_i, this.field_187130_j, this.field_187131_k);
    }
    
    public void func_180434_a(final BufferBuilder vertexbuffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        final float minU = this.field_94054_b / 8.0f;
        final float maxU = minU + 0.125f;
        final float minV = this.field_94055_c / 8.0f;
        final float maxV = minV + 0.125f;
        final float scale = 0.1f * this.field_70544_f;
        final float renderX = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - ParticleGuardianProjectile.field_70556_an);
        final float renderY = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - ParticleGuardianProjectile.field_70554_ao);
        final float renderZ = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - ParticleGuardianProjectile.field_70555_ap);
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
            final ParticleGuardianProjectile particle = new ParticleGuardianProjectile(world, pos, speed);
            if (args.length > 0) {
                final Entity projectile = world.func_73045_a(args[0]);
                if (projectile instanceof EntityGuardianProjectile) {
                    particle.entity = (EntityGuardianProjectile)projectile;
                }
            }
            if (args.length > 3) {
                particle.func_70538_b(args[1] / 255.0f, args[2] / 255.0f, args[3] / 255.0f);
            }
            return (Particle)particle;
        }
    }
}
