// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.particle;

import net.minecraft.client.particle.Particle;
import com.brandon3055.brandonscore.client.particle.IBCParticleFactory;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.client.particle.BCParticle;

public class ParticleCustom extends BCParticle
{
    public int maxFade;
    public int fadeAge;
    public float spawnAlpha;
    
    public ParticleCustom(final World worldIn, final Vec3D pos, final Vec3D speed) {
        super(worldIn, pos, speed);
        this.maxFade = 0;
        this.fadeAge = 0;
        this.spawnAlpha = 0.0f;
        this.field_187129_i = speed.x;
        this.field_187130_j = speed.y;
        this.field_187131_k = speed.z;
        this.texturesPerRow = 4.0f;
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            if (this.fadeAge++ >= this.maxFade) {
                this.func_187112_i();
            }
            if (this.maxFade > 0) {
                this.func_82338_g(this.spawnAlpha - this.spawnAlpha * (this.fadeAge / (float)this.maxFade));
            }
        }
        this.field_187130_j -= this.field_70545_g;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
    }
    
    public boolean func_187111_c() {
        return true;
    }
    
    public static class Factory implements IBCParticleFactory
    {
        public Particle getEntityFX(final int particleID, final World world, final Vec3D pos, final Vec3D speed, final int... args) {
            final ParticleCustom particle = new ParticleCustom(world, pos, speed);
            if (args.length >= 10) {
                particle.setColour(args[0] / 255.0f, args[1] / 255.0f, args[2] / 255.0f);
                particle.func_82338_g(args[3] / 255.0f);
                particle.spawnAlpha = args[3] / 255.0f;
                particle.setScale(args[4] / 10000.0f);
                particle.func_187114_a(args[5]);
                particle.setGravity(args[6] / 10000.0);
                particle.maxFade = args[7];
                particle.field_94054_b = args[8] % 4;
                particle.field_94055_c = args[8] / 4;
                particle.field_190017_n = (args[9] == 1);
            }
            return (Particle)particle;
        }
    }
}
