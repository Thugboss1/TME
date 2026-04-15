// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.particle;

import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.world.World;
import net.minecraft.client.particle.Particle;

public class BCParticle extends Particle
{
    protected float texturesPerRow;
    protected float airResistance;
    protected float baseScale;
    private static IGLFXHandler DEFAULT_FX_HANDLER;
    
    public BCParticle(final World worldIn, final Vec3D pos) {
        super(worldIn, pos.x, pos.y, pos.z);
        this.texturesPerRow = 16.0f;
        this.airResistance = 0.0f;
        this.baseScale = 1.0f;
    }
    
    public BCParticle(final World worldIn, final Vec3D pos, final Vec3D speed) {
        super(worldIn, pos.x, pos.y, pos.z, speed.x, speed.y, speed.z);
        this.texturesPerRow = 16.0f;
        this.airResistance = 0.0f;
        this.baseScale = 1.0f;
    }
    
    public int func_70537_b() {
        return super.func_70537_b();
    }
    
    public IGLFXHandler getFXHandler() {
        return BCParticle.DEFAULT_FX_HANDLER;
    }
    
    public boolean isRawGLParticle() {
        return false;
    }
    
    public BCParticle setScale(final float scale) {
        this.field_70544_f = scale;
        this.baseScale = scale;
        return this;
    }
    
    public BCParticle setColour(final float red, final float green, final float blue) {
        super.func_70538_b(red, green, blue);
        return this;
    }
    
    public BCParticle setMaxAge(final int age, final int randAdditive) {
        super.func_187114_a(age + this.field_187136_p.nextInt(randAdditive));
        return this;
    }
    
    public BCParticle setGravity(final double gravity) {
        this.field_70545_g = (float)gravity;
        return this;
    }
    
    public BCParticle setAirResistance(final float airResistance) {
        this.airResistance = airResistance;
        return this;
    }
    
    public BCParticle setSizeAndRandMotion(final double scale, final double xMotion, final double yMotion, final double zMotion) {
        this.field_70544_f = (float)scale;
        this.baseScale = (float)scale;
        this.field_187129_i = (-0.5 + this.field_187136_p.nextDouble()) * xMotion;
        this.field_187130_j = (-0.5 + this.field_187136_p.nextDouble()) * yMotion;
        this.field_187131_k = (-0.5 + this.field_187136_p.nextDouble()) * zMotion;
        return this;
    }
    
    public Vec3D getPos() {
        return new Vec3D(this.field_187126_f, this.field_187127_g, this.field_187128_h);
    }
    
    public World getWorld() {
        return this.field_187122_b;
    }
    
    public BCParticle setPosition(final Vec3D pos) {
        this.func_187109_b(pos.x, pos.y, pos.z);
        return this;
    }
    
    public void moveEntityNoClip(final double x, final double y, final double z) {
        this.func_187108_a(this.func_187116_l().func_72317_d(0.0, y, 0.0));
        this.func_187108_a(this.func_187116_l().func_72317_d(x, 0.0, 0.0));
        this.func_187108_a(this.func_187116_l().func_72317_d(0.0, 0.0, z));
        this.func_187118_j();
    }
    
    public void func_180434_a(final BufferBuilder vertexbuffer, final Entity entity, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        float minU = this.field_94054_b / this.texturesPerRow;
        float maxU = minU + 1.0f / this.texturesPerRow;
        float minV = this.field_94055_c / this.texturesPerRow;
        float maxV = minV + 1.0f / this.texturesPerRow;
        final float scale = 0.1f * this.field_70544_f;
        if (this.field_187119_C != null) {
            minU = this.field_187119_C.func_94209_e();
            maxU = this.field_187119_C.func_94212_f();
            minV = this.field_187119_C.func_94206_g();
            maxV = this.field_187119_C.func_94210_h();
        }
        final float renderX = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - BCParticle.field_70556_an);
        final float renderY = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - BCParticle.field_70554_ao);
        final float renderZ = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - BCParticle.field_70555_ap);
        final int brightnessForRender = this.func_189214_a(partialTicks);
        final int j = brightnessForRender >> 16 & 0xFFFF;
        final int k = brightnessForRender & 0xFFFF;
        vertexbuffer.func_181662_b((double)(renderX - rotationX * scale - rotationXY * scale), (double)(renderY - rotationZ * scale), (double)(renderZ - rotationYZ * scale - rotationXZ * scale)).func_187315_a((double)maxU, (double)maxV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        vertexbuffer.func_181662_b((double)(renderX - rotationX * scale + rotationXY * scale), (double)(renderY + rotationZ * scale), (double)(renderZ - rotationYZ * scale + rotationXZ * scale)).func_187315_a((double)maxU, (double)minV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        vertexbuffer.func_181662_b((double)(renderX + rotationX * scale + rotationXY * scale), (double)(renderY + rotationZ * scale), (double)(renderZ + rotationYZ * scale + rotationXZ * scale)).func_187315_a((double)minU, (double)minV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        vertexbuffer.func_181662_b((double)(renderX + rotationX * scale - rotationXY * scale), (double)(renderY - rotationZ * scale), (double)(renderZ + rotationYZ * scale - rotationXZ * scale)).func_187315_a((double)minU, (double)maxV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
    }
    
    static {
        BCParticle.DEFAULT_FX_HANDLER = new IGLFXHandler() {
            @Override
            public void preDraw(final int layer, final BufferBuilder vertexbuffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
            }
            
            @Override
            public void postDraw(final int layer, final BufferBuilder vertexbuffer, final Tessellator tessellator) {
            }
        };
    }
}
