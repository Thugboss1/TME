// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.entities;

import net.minecraft.util.EnumParticleTypes;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;

@SideOnly(Side.CLIENT)
public class ParticleIgnition extends Particle
{
    private final float ignitionParticleScale;
    
    public ParticleIgnition(final World world, final double x, final double y, final double z) {
        super(world, x, y, z, 0.0, 0.0, 0.0);
        this.field_187129_i *= 0.8;
        this.field_187130_j *= 0.8;
        this.field_187131_k *= 0.8;
        this.field_187130_j = this.field_187136_p.nextFloat() * 0.4f + 0.05f;
        final float field_70552_h = 1.0f;
        this.field_70551_j = field_70552_h;
        this.field_70553_i = field_70552_h;
        this.field_70552_h = field_70552_h;
        this.field_70544_f *= this.field_187136_p.nextFloat() / 2.0f + 0.3f;
        this.ignitionParticleScale = this.field_70544_f;
        this.field_70547_e = (int)(16.0 / (Math.random() * 0.8 + 0.2));
        this.func_70536_a(49);
    }
    
    public int func_189214_a(final float p_70070_1_) {
        final int i = super.func_189214_a(p_70070_1_);
        final short short1 = 240;
        final int j = i >> 16 & 0xFF;
        return short1 | j << 16;
    }
    
    public void func_180434_a(final BufferBuilder buffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        final float f6 = (this.field_70546_d + partialTicks) / this.field_70547_e;
        this.field_70544_f = this.ignitionParticleScale * (1.0f - f6 * f6);
        super.func_180434_a(buffer, entityIn, partialTicks, rotationX, rotationZ, rotationYZ, rotationXY, rotationXZ);
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
        }
        final float f = this.field_70546_d / (float)this.field_70547_e;
        if (this.field_187136_p.nextFloat() > f * 2.0f) {
            this.field_187122_b.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, this.field_187126_f, this.field_187127_g, this.field_187128_h, this.field_187129_i, this.field_187130_j, this.field_187131_k, new int[0]);
        }
        this.field_187130_j -= 0.03;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        this.field_187129_i *= 0.999;
        this.field_187130_j *= 0.999;
        this.field_187131_k *= 0.999;
        if (this.field_187132_l) {
            this.field_187129_i *= 0.7;
            this.field_187131_k *= 0.7;
        }
    }
}
