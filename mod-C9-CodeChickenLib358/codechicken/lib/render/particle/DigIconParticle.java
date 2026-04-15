// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.particle;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.world.World;
import net.minecraft.client.particle.Particle;

public class DigIconParticle extends Particle
{
    public DigIconParticle(final World world, final double x, final double y, final double z, final double dx, final double dy, final double dz, final TextureAtlasSprite icon) {
        super(world, x, y, z, dx, dy, dz);
        this.field_187119_C = icon;
        this.field_70545_g = 1.0f;
        final float field_70552_h = 0.6f;
        this.field_70551_j = field_70552_h;
        this.field_70553_i = field_70552_h;
        this.field_70552_h = field_70552_h;
        this.field_70544_f /= 2.0f;
    }
    
    public static DigIconParticle newLandingParticle(final World world, final double x, final double y, final double z, final double dx, final double dy, final double dz, final TextureAtlasSprite icon) {
        final DigIconParticle particle = new DigIconParticle(world, x, y, z, dx, dy, dz, icon);
        particle.field_187129_i = dx;
        particle.field_187130_j = dy;
        particle.field_187131_k = dz;
        return particle;
    }
    
    public int func_70537_b() {
        return 1;
    }
    
    public void setScale(final float scale) {
        this.field_70544_f = scale;
    }
    
    public float getScale() {
        return this.field_70544_f;
    }
    
    public void func_187114_a(final int age) {
        this.field_70547_e = age;
    }
    
    public int getMaxAge() {
        return this.field_70547_e;
    }
    
    public void func_180434_a(final BufferBuilder vertexBuffer, final Entity entity, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        float f = (this.field_94054_b + this.field_70548_b / 4.0f) / 16.0f;
        float f2 = f + 0.015609375f;
        float f3 = (this.field_94055_c + this.field_70549_c / 4.0f) / 16.0f;
        float f4 = f3 + 0.015609375f;
        final float f5 = 0.1f * this.field_70544_f;
        if (this.field_187119_C != null) {
            f = this.field_187119_C.func_94214_a((double)(this.field_70548_b / 4.0f * 16.0f));
            f2 = this.field_187119_C.func_94214_a((double)((this.field_70548_b + 1.0f) / 4.0f * 16.0f));
            f3 = this.field_187119_C.func_94207_b((double)(this.field_70549_c / 4.0f * 16.0f));
            f4 = this.field_187119_C.func_94207_b((double)((this.field_70549_c + 1.0f) / 4.0f * 16.0f));
        }
        final float f6 = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - DigIconParticle.field_70556_an);
        final float f7 = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - DigIconParticle.field_70554_ao);
        final float f8 = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - DigIconParticle.field_70555_ap);
        final int i = this.func_189214_a(partialTicks);
        final int j = i >> 16 & 0xFFFF;
        final int k = i & 0xFFFF;
        vertexBuffer.func_181662_b((double)(f6 - rotationX * f5 - rotationXY * f5), (double)(f7 - rotationZ * f5), (double)(f8 - rotationYZ * f5 - rotationXZ * f5)).func_187315_a((double)f, (double)f4).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 1.0f).func_187314_a(j, k).func_181675_d();
        vertexBuffer.func_181662_b((double)(f6 - rotationX * f5 + rotationXY * f5), (double)(f7 + rotationZ * f5), (double)(f8 - rotationYZ * f5 + rotationXZ * f5)).func_187315_a((double)f, (double)f3).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 1.0f).func_187314_a(j, k).func_181675_d();
        vertexBuffer.func_181662_b((double)(f6 + rotationX * f5 + rotationXY * f5), (double)(f7 + rotationZ * f5), (double)(f8 + rotationYZ * f5 + rotationXZ * f5)).func_187315_a((double)f2, (double)f3).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 1.0f).func_187314_a(j, k).func_181675_d();
        vertexBuffer.func_181662_b((double)(f6 + rotationX * f5 - rotationXY * f5), (double)(f7 - rotationZ * f5), (double)(f8 + rotationYZ * f5 - rotationXZ * f5)).func_187315_a((double)f2, (double)f4).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 1.0f).func_187314_a(j, k).func_181675_d();
    }
}
