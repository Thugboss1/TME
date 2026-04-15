// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.entities;

import net.minecraft.client.renderer.BufferBuilder;
import forestry.apiculture.ModuleApiculture;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.client.particle.Particle;

public class ParticleBeeTargetEntity extends Particle
{
    private final Vec3d origin;
    private final Entity entity;
    
    public ParticleBeeTargetEntity(final World world, final Vec3d origin, final Entity entity, final int color) {
        super(world, origin.field_72450_a, origin.field_72448_b, origin.field_72449_c, 0.0, 0.0, 0.0);
        this.func_187117_a(ModuleApiculture.getBeeSprite());
        this.origin = origin;
        this.entity = entity;
        this.field_187129_i = (entity.field_70165_t - this.field_187126_f) * 0.015;
        this.field_187130_j = (entity.field_70163_u + 1.6200000047683716 - this.field_187127_g) * 0.015;
        this.field_187131_k = (entity.field_70161_v - this.field_187128_h) * 0.015;
        this.field_70552_h = (color >> 16 & 0xFF) / 255.0f;
        this.field_70553_i = (color >> 8 & 0xFF) / 255.0f;
        this.field_70551_j = (color & 0xFF) / 255.0f;
        this.func_187115_a(0.1f, 0.1f);
        this.field_70544_f *= 0.2f;
        this.field_70547_e = (int)(80.0 / (Math.random() * 0.8 + 0.2));
        this.field_187129_i *= 0.9;
        this.field_187130_j *= 0.9;
        this.field_187131_k *= 0.9;
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        if (this.field_70546_d == this.field_70547_e / 2) {
            this.field_187129_i = (this.origin.field_72450_a - this.field_187126_f) * 0.03;
            this.field_187130_j = (this.origin.field_72448_b - this.field_187127_g) * 0.03;
            this.field_187131_k = (this.origin.field_72449_c - this.field_187128_h) * 0.03;
        }
        if (this.field_70546_d < this.field_70547_e * 0.5) {
            this.field_187129_i = (this.entity.field_70165_t - this.field_187126_f) * 0.09;
            this.field_187129_i = (this.field_187129_i + 0.2 * (-0.5 + this.field_187136_p.nextFloat())) / 2.0;
            this.field_187130_j = (this.entity.field_70163_u + 1.6200000047683716 - this.field_187127_g) * 0.03;
            this.field_187130_j = (this.field_187130_j + 0.4 * (-0.5 + this.field_187136_p.nextFloat())) / 4.0;
            this.field_187131_k = (this.entity.field_70161_v - this.field_187128_h) * 0.09;
            this.field_187131_k = (this.field_187131_k + 0.2 * (-0.5 + this.field_187136_p.nextFloat())) / 2.0;
        }
        else if (this.field_70546_d < this.field_70547_e * 0.75) {
            this.field_187129_i *= 0.95;
            this.field_187130_j = (this.origin.field_72448_b - this.field_187127_g) * 0.03;
            this.field_187130_j = (this.field_187130_j + 0.2 * (-0.5 + this.field_187136_p.nextFloat())) / 2.0;
            this.field_187131_k *= 0.95;
        }
        else {
            this.field_187129_i = (this.origin.field_72450_a - this.field_187126_f) * 0.03;
            this.field_187130_j = (this.origin.field_72448_b - this.field_187127_g) * 0.03;
            this.field_187130_j = (this.field_187130_j + 0.2 * (-0.5 + this.field_187136_p.nextFloat())) / 2.0;
            this.field_187131_k = (this.origin.field_72449_c - this.field_187128_h) * 0.03;
        }
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
        }
    }
    
    public void func_180434_a(final BufferBuilder buffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        float minU = 0.0f;
        float maxU = 1.0f;
        float minV = 0.0f;
        float maxV = 1.0f;
        if (this.field_187119_C != null) {
            minU = this.field_187119_C.func_94209_e();
            maxU = this.field_187119_C.func_94212_f();
            minV = this.field_187119_C.func_94206_g();
            maxV = this.field_187119_C.func_94210_h();
        }
        final float f10 = 0.1f * this.field_70544_f;
        final float f11 = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - ParticleBeeTargetEntity.field_70556_an);
        final float f12 = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - ParticleBeeTargetEntity.field_70554_ao);
        final float f13 = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - ParticleBeeTargetEntity.field_70555_ap);
        final int i = this.func_189214_a(partialTicks);
        final int j = i >> 16 & 0xFFFF;
        final int k = i & 0xFFFF;
        buffer.func_181662_b((double)(f11 - rotationX * f10 - rotationXY * f10), (double)(f12 - rotationZ * f10), (double)(f13 - rotationYZ * f10 - rotationXZ * f10)).func_187315_a((double)maxU, (double)maxV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 1.0f).func_187314_a(j, k).func_181675_d();
        buffer.func_181662_b((double)(f11 - rotationX * f10 + rotationXY * f10), (double)(f12 + rotationZ * f10), (double)(f13 - rotationYZ * f10 + rotationXZ * f10)).func_187315_a((double)maxU, (double)minV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 1.0f).func_187314_a(j, k).func_181675_d();
        buffer.func_181662_b((double)(f11 + rotationX * f10 + rotationXY * f10), (double)(f12 + rotationZ * f10), (double)(f13 + rotationYZ * f10 + rotationXZ * f10)).func_187315_a((double)minU, (double)minV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 1.0f).func_187314_a(j, k).func_181675_d();
        buffer.func_181662_b((double)(f11 + rotationX * f10 - rotationXY * f10), (double)(f12 - rotationZ * f10), (double)(f13 + rotationYZ * f10 - rotationXZ * f10)).func_187315_a((double)minU, (double)maxV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 1.0f).func_187314_a(j, k).func_181675_d();
    }
    
    public int func_189214_a(final float p_189214_1_) {
        return 15728880;
    }
    
    public void func_187110_a(final double x, final double y, final double z) {
        this.func_187108_a(this.func_187116_l().func_72317_d(x, y, z));
        this.func_187118_j();
    }
    
    public int func_70537_b() {
        return 1;
    }
}
