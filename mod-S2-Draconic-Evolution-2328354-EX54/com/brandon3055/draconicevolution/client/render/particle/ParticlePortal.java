// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.particle;

import net.minecraft.client.particle.Particle;
import com.brandon3055.brandonscore.client.particle.IBCParticleFactory;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraft.client.Minecraft;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.lib.Vec3D;
import com.brandon3055.brandonscore.client.particle.BCParticle;

public class ParticlePortal extends BCParticle
{
    public Vec3D target;
    public Vec3D start;
    public float baseScale;
    
    public ParticlePortal(final World worldIn, final Vec3D pos, final Vec3D target) {
        super(worldIn, pos, new Vec3D(0.0, 0.0, 0.0));
        this.start = pos;
        this.target = target;
        final float speed = 0.12f + this.field_187136_p.nextFloat() * 0.2f;
        this.field_187129_i = (target.x - this.start.x) * speed;
        this.field_187130_j = (target.y - this.start.y) * speed;
        this.field_187131_k = (target.z - this.start.z) * speed;
        this.field_70547_e = 120;
        final float field_70552_h = 1.0f;
        this.field_70551_j = field_70552_h;
        this.field_70553_i = field_70552_h;
        this.field_70552_h = field_70552_h;
        final float baseSize = 0.05f + (float)Minecraft.func_71410_x().field_71439_g.func_70011_f(pos.x, pos.y, pos.z) * 0.007f;
        this.baseScale = baseSize + this.field_187136_p.nextFloat() * (baseSize * 2.0f);
        this.field_70544_f = 0.0f;
        this.texturesPerRow = 8.0f;
        this.field_94054_b = 6;
    }
    
    public void func_189213_a() {
        final double distToTarget = Utils.getDistanceAtoB(new Vec3D(this.field_187126_f, this.field_187127_g, this.field_187128_h), this.target);
        if (this.field_70546_d >= this.field_70547_e || distToTarget < 0.15) {
            this.func_187112_i();
        }
        final double startDist = Utils.getDistanceAtoB(this.start, this.target);
        this.field_70544_f = (float)(distToTarget / startDist) * this.baseScale;
        ++this.field_70546_d;
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        this.moveEntityNoClip(this.field_187129_i, this.field_187130_j, this.field_187131_k);
    }
    
    public static class Factory implements IBCParticleFactory
    {
        public Particle getEntityFX(final int particleID, final World world, final Vec3D pos, final Vec3D speed, final int... args) {
            return (Particle)new ParticlePortal(world, pos, speed);
        }
    }
}
