// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.entities;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.world.World;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.particle.Particle;

public class ParticleSnow extends Particle
{
    public static final TextureAtlasSprite[] sprites;
    
    public ParticleSnow(final World world, final double x, final double y, final double z) {
        super(world, x, y, z, 0.0, 0.0, 0.0);
        this.func_187117_a(ParticleSnow.sprites[this.field_187136_p.nextInt(ParticleSnow.sprites.length)]);
        this.field_70544_f *= 0.5f;
        this.field_70547_e = (int)(40.0 / (Math.random() * 0.8 + 0.2));
        this.field_187129_i *= 0.01;
        this.field_187130_j *= -0.4;
        this.field_187131_k *= 0.01;
    }
    
    public int func_70537_b() {
        return 1;
    }
    
    public void func_180434_a(final BufferBuilder buffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        final double x = this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - ParticleSnow.field_70556_an;
        final double y = this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - ParticleSnow.field_70554_ao;
        final double z = this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - ParticleSnow.field_70555_ap;
        float minU = this.field_94054_b / 16.0f;
        float maxU = minU + 0.0624375f;
        float minV = this.field_94055_c / 16.0f;
        float maxV = minV + 0.0624375f;
        final float scale = 0.1f * this.field_70544_f;
        if (this.field_187119_C != null) {
            minU = this.field_187119_C.func_94209_e();
            maxU = this.field_187119_C.func_94212_f();
            minV = this.field_187119_C.func_94206_g();
            maxV = this.field_187119_C.func_94210_h();
        }
        for (int i = 0; i < 5; ++i) {
            this.renderParticle(buffer, x, y, z, rotationX, rotationXZ, rotationZ, rotationYZ, rotationXY, minU, maxU, minV, maxV, scale, partialTicks);
        }
    }
    
    private void renderParticle(final BufferBuilder buffer, final double x, final double y, final double z, final float rotationX, final float rotationXZ, final float rotationZ, final float rotationYZ, final float rotationXY, final float minU, final float maxU, final float minV, final float maxV, final float scale, final float timeStep) {
        final int i = this.func_189214_a(timeStep);
        final int j = i >> 16 & 0xFFFF;
        final int k = i & 0xFFFF;
        buffer.func_181662_b(x - rotationX * scale - rotationYZ * scale, y - rotationXZ * scale, z - rotationZ * scale - rotationXY * scale).func_187315_a((double)maxU, (double)maxV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        buffer.func_181662_b(x - rotationX * scale + rotationYZ * scale, y + rotationXZ * scale, z - rotationZ * scale + rotationXY * scale).func_187315_a((double)maxU, (double)minV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        buffer.func_181662_b(x + rotationX * scale + rotationYZ * scale, y + rotationXZ * scale, z + rotationZ * scale + rotationXY * scale).func_187315_a((double)minU, (double)minV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        buffer.func_181662_b(x + rotationX * scale - rotationYZ * scale, y - rotationXZ * scale, z + rotationZ * scale - rotationXY * scale).func_187315_a((double)minU, (double)maxV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
    }
    
    static {
        sprites = new TextureAtlasSprite[3];
    }
}
