// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.fx;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.world.World;
import net.minecraft.client.particle.Particle;

public class EntityRainbowFX extends Particle
{
    public static float[][] colorTable;
    float reddustParticleScale;
    
    public EntityRainbowFX(final World world, final double d, final double d1, final double d2, final double f, final double f1, final double f2) {
        this(world, d, d1, d2, 1.0f, f, f1, f2);
    }
    
    public EntityRainbowFX(final World world, final double d, final double d1, final double d2, final float f, double f1, final double f2, final double f3) {
        super(world, d, d1, d2, 0.0, 0.0, 0.0);
        this.field_187129_i *= 0.10000000149011612;
        this.field_187130_j *= 0.10000000149011612;
        this.field_187131_k *= 0.10000000149011612;
        if (f1 == 0.0) {
            f1 = 1.0;
        }
        final int i = world.field_73012_v.nextInt(EntityRainbowFX.colorTable.length);
        this.field_70552_h = EntityRainbowFX.colorTable[i][0];
        this.field_70553_i = EntityRainbowFX.colorTable[i][1];
        this.field_70551_j = EntityRainbowFX.colorTable[i][2];
        this.field_70544_f *= 0.75f;
        this.field_70544_f *= f;
        this.reddustParticleScale = this.field_70544_f;
        this.field_70547_e = (int)(16.0 / (Math.random() * 0.8 + 0.2));
        this.field_70547_e *= (int)f;
    }
    
    public void func_180434_a(final BufferBuilder tessellator, final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        float f6 = (this.field_70546_d + f) / this.field_70547_e * 32.0f;
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        else if (f6 > 1.0f) {
            f6 = 1.0f;
        }
        this.field_70544_f = this.reddustParticleScale * f6;
        super.func_180434_a(tessellator, entity, f, f1, f2, f3, f4, f5);
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
        }
        this.func_70536_a(7 - this.field_70546_d * 8 / this.field_70547_e);
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        if (this.field_187127_g == this.field_187124_d) {
            this.field_187129_i *= 1.1;
            this.field_187131_k *= 1.1;
        }
        this.field_187129_i *= 0.9599999785423279;
        this.field_187130_j *= 0.9599999785423279;
        this.field_187131_k *= 0.9599999785423279;
        if (this.field_187132_l) {
            this.field_187129_i *= 0.699999988079071;
            this.field_187131_k *= 0.699999988079071;
        }
    }
    
    static {
        EntityRainbowFX.colorTable = new float[][] { { 1.0f, 0.0f, 0.0f }, { 1.0f, 0.5f, 0.0f }, { 1.0f, 1.0f, 0.0f }, { 0.0f, 1.0f, 0.0f }, { 0.0f, 0.0f, 1.0f }, { 0.0f, 4375.0f, 0.0f, 1.0f }, { 0.5625f, 0.0f, 1.0f } };
    }
}
