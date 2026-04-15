// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.particle;

import com.brandon3055.brandonscore.client.particle.BCEffectHandler;
import com.brandon3055.draconicevolution.client.DEParticles;
import net.minecraft.client.particle.Particle;
import com.brandon3055.brandonscore.client.particle.IBCParticleFactory;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.lib.Vec3D;
import com.brandon3055.brandonscore.client.particle.BCParticle;

public class ParticleDragonHeart extends BCParticle
{
    public Vec3D targetPos;
    public double startDist;
    
    public ParticleDragonHeart(final World worldIn, final Vec3D pos) {
        super(worldIn, pos);
        this.startDist = 1.0;
    }
    
    public ParticleDragonHeart(final World worldIn, final Vec3D pos, final Vec3D targetPos) {
        super(worldIn, pos, new Vec3D(0.0, 0.0, 0.0));
        this.startDist = 1.0;
        this.targetPos = targetPos;
        this.startDist = Utils.getDistanceAtoB(pos, targetPos);
        this.field_70547_e = 3000;
        this.field_70544_f = 0.0f;
        this.texturesPerRow = 8.0f;
    }
    
    public boolean func_187111_c() {
        return true;
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        final double dist = Utils.getDistanceAtoB(new Vec3D(this.field_187126_f, this.field_187127_g, this.field_187128_h), this.targetPos);
        final double progress = dist / this.startDist;
        this.field_70544_f = (float)progress;
        final Vec3D dir = Vec3D.getDirectionVec(new Vec3D(this.field_187126_f, this.field_187127_g, this.field_187128_h), this.targetPos);
        final double speed = 0.5 * progress;
        this.field_187129_i = dir.x * speed;
        this.field_187130_j = dir.y * speed;
        this.field_187131_k = dir.z * speed;
        this.moveEntityNoClip(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        if (this.field_70546_d++ > this.field_70547_e || Utils.getDistanceAtoB(this.field_187126_f, this.field_187127_g, this.field_187128_h, this.targetPos.x, this.targetPos.y, this.targetPos.z) < 0.01) {
            this.func_187112_i();
        }
    }
    
    public void func_180434_a(final BufferBuilder vertexbuffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        super.func_180434_a(vertexbuffer, entityIn, partialTicks, rotationX, rotationZ, rotationYZ, rotationXY, rotationXZ);
    }
    
    public static class Factory implements IBCParticleFactory
    {
        public Particle getEntityFX(final int particleID, final World world, final Vec3D pos, final Vec3D speed, final int... args) {
            final ParticleDragonHeart particleHeart = new ParticleDragonHeart(world, pos, speed);
            if (args.length >= 3) {
                particleHeart.func_70538_b(args[0] / 255.0f, args[1] / 255.0f, args[2] / 255.0f);
            }
            if (args.length >= 4) {
                pos.add(0.0, 0.5, 0.0);
                particleHeart.func_187112_i();
                final Vec3D playerDir = Vec3D.getDirectionVec(pos, speed);
                final double dist = Utils.getDistanceAtoB(pos, speed);
                for (int i = 0; i < 100; ++i) {
                    final double d = dist * 0.01;
                    final double randX = world.field_73012_v.nextDouble() - 0.5;
                    final double randY = world.field_73012_v.nextDouble() - 0.5;
                    final double randZ = world.field_73012_v.nextDouble() - 0.5;
                    BCEffectHandler.spawnFX(DEParticles.LINE_INDICATOR, world, pos.add(playerDir.x * d, playerDir.y * d, playerDir.z * d), new Vec3D(randX * 0.05000000074505806, randY * 0.05000000074505806, randZ * 0.05000000074505806), 512.0, new int[] { 255, 0, 0 });
                }
            }
            return (Particle)particleHeart;
        }
    }
}
