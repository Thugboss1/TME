// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.particle;

import net.minecraft.client.particle.Particle;
import com.brandon3055.brandonscore.client.particle.IBCParticleFactory;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import com.brandon3055.brandonscore.utils.Utils;
import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.DEParticles;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.lib.Vec3D;
import com.brandon3055.brandonscore.client.particle.BCParticle;

public class ParticleSoulExtraction extends BCParticle
{
    public Vec3D targetPos;
    public int clusterSize;
    
    public ParticleSoulExtraction(final World worldIn, final Vec3D pos) {
        super(worldIn, pos);
        this.clusterSize = 0;
    }
    
    public ParticleSoulExtraction(final World worldIn, final Vec3D pos, final Vec3D targetPos) {
        super(worldIn, pos, new Vec3D(0.0, 0.0, 0.0));
        this.clusterSize = 0;
        this.targetPos = targetPos;
        this.field_70547_e = 3000;
        this.field_70544_f = 3.0f;
        this.field_94055_c = 1;
        this.setColour(0.0f, 0.0f, 0.0f);
        this.field_187129_i = (this.field_187136_p.nextFloat() - 0.5f) * 0.4f;
        this.field_187130_j = (this.field_187136_p.nextFloat() - 0.5f) * 0.4f;
        this.field_187131_k = (this.field_187136_p.nextFloat() - 0.5f) * 0.4f;
    }
    
    public boolean func_187111_c() {
        return true;
    }
    
    public void func_189213_a() {
        if (this.clusterSize > 0) {
            while (this.clusterSize > 0) {
                final ParticleSoulExtraction particleSoulExtraction = new ParticleSoulExtraction(this.field_187122_b, new Vec3D(this.field_187126_f, this.field_187127_g, this.field_187128_h), this.targetPos);
                particleSoulExtraction.setColour(this.field_70552_h, this.field_70553_i, this.field_70551_j);
                BCEffectHandler.spawnFXDirect(DEParticles.DE_SHEET, (BCParticle)particleSoulExtraction);
                --this.clusterSize;
            }
        }
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        this.field_94054_b = this.field_187136_p.nextInt(5);
        final Vec3D pos = new Vec3D(this.field_187126_f, this.field_187127_g, this.field_187128_h);
        final Vec3D dir = Vec3D.getDirectionVec(pos, this.targetPos);
        final double distModifier = Math.min(Math.max(Utils.getDistanceAtoB(pos, this.targetPos), 1.0), 30.0);
        this.field_187129_i *= 0.95;
        this.field_187130_j *= 0.95;
        this.field_187131_k *= 0.95;
        final double velocity = Math.abs(this.field_187129_i) + Math.abs(this.field_187130_j) + Math.abs(this.field_187131_k);
        final double speed = 0.05 * (1.0 - velocity) * distModifier;
        this.field_187129_i += dir.x * speed;
        this.field_187130_j += dir.y * speed;
        this.field_187131_k += dir.z * speed;
        this.moveEntityNoClip(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        if (this.field_70546_d++ > this.field_70547_e || Utils.getDistanceAtoB(this.field_187126_f, this.field_187127_g, this.field_187128_h, this.targetPos.x, this.targetPos.y, this.targetPos.z) < 0.5) {
            this.func_187112_i();
        }
    }
    
    public void func_180434_a(final BufferBuilder vertexbuffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        final float minU = this.field_94054_b / 8.0f;
        final float maxU = minU + 0.125f;
        final float minV = this.field_94055_c / 8.0f;
        final float maxV = minV + 0.125f;
        final float scale = 0.1f * this.field_70544_f;
        final float renderX = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - ParticleSoulExtraction.field_70556_an);
        final float renderY = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - ParticleSoulExtraction.field_70554_ao);
        final float renderZ = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - ParticleSoulExtraction.field_70555_ap);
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
            final ParticleSoulExtraction particleSoulExtraction = new ParticleSoulExtraction(world, pos, speed);
            if (args.length > 0) {
                particleSoulExtraction.clusterSize = args[0];
                if (args.length >= 4) {
                    particleSoulExtraction.setColour(args[1] / 255.0f, args[2] / 255.0f, args[3] / 255.0f);
                }
            }
            return (Particle)particleSoulExtraction;
        }
    }
}
