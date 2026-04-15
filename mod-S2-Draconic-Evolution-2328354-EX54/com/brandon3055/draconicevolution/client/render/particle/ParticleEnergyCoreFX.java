// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.particle;

import net.minecraft.client.particle.Particle;
import com.brandon3055.brandonscore.client.particle.IBCParticleFactory;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import com.brandon3055.brandonscore.utils.Utils;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import com.brandon3055.brandonscore.utils.BCProfiler;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import com.brandon3055.brandonscore.lib.Vec3D;
import com.brandon3055.brandonscore.client.particle.BCParticle;

public class ParticleEnergyCoreFX extends BCParticle
{
    public Vec3D targetPos;
    public boolean toCore;
    public int startRotation;
    private EnumFacing.Axis direction;
    public boolean isLargeStabilizer;
    
    public ParticleEnergyCoreFX(final World worldIn, final Vec3D pos) {
        super(worldIn, pos);
        this.toCore = false;
        this.startRotation = 0;
        this.isLargeStabilizer = false;
    }
    
    public ParticleEnergyCoreFX(final World worldIn, final Vec3D pos, final Vec3D targetPos) {
        super(worldIn, pos, new Vec3D(0.0, 0.0, 0.0));
        this.toCore = false;
        this.startRotation = 0;
        this.isLargeStabilizer = false;
        this.targetPos = targetPos;
        this.field_70547_e = 50;
        this.field_70544_f = 1.0f;
        this.field_94055_c = 1;
        final Vec3D dir = Vec3D.getDirectionVec(pos, targetPos);
        this.direction = EnumFacing.func_176737_a((float)dir.x, (float)dir.y, (float)dir.z).func_176740_k();
    }
    
    public boolean func_187111_c() {
        return true;
    }
    
    public void func_189213_a() {
        BCProfiler.TICK.start("core_fx_update");
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        final Vec3D tPos = this.targetPos.copy();
        this.field_94054_b = this.field_187136_p.nextInt(5);
        if (this.toCore) {
            final double rotation = ClientEventHandler.elapsedTicks;
            final double offsetX = Math.sin(rotation / 180.0 * 3.141592653589793 + this.startRotation / 100.0);
            final double offsetY = Math.cos(rotation / 180.0 * 3.141592653589793 + this.startRotation / 100.0);
            final double d = this.isLargeStabilizer ? 1.8 : 0.2;
            if (this.direction == EnumFacing.Axis.Z) {
                tPos.add(offsetX * d, offsetY * d, 0.0);
            }
            else if (this.direction == EnumFacing.Axis.Y) {
                tPos.add(offsetX * d, 0.0, offsetY * d);
            }
            else if (this.direction == EnumFacing.Axis.X) {
                tPos.add(0.0, offsetY * d, offsetX * d);
            }
        }
        final Vec3D dir = Vec3D.getDirectionVec(new Vec3D(this.field_187126_f, this.field_187127_g, this.field_187128_h), tPos);
        final double speed = this.toCore ? 0.5 : 0.25;
        this.field_187129_i = dir.x * speed;
        this.field_187130_j = dir.y * speed;
        this.field_187131_k = dir.z * speed;
        this.moveEntityNoClip(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        if (this.field_70546_d++ > this.field_70547_e || Utils.getDistanceAtoB(this.field_187126_f, this.field_187127_g, this.field_187128_h, tPos.x, tPos.y, tPos.z) < 0.2) {
            this.func_187112_i();
        }
        BCProfiler.TICK.stop();
    }
    
    public void func_180434_a(final BufferBuilder vertexbuffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        BCProfiler.RENDER.start("core_fx");
        final float minU = this.field_94054_b / 8.0f;
        final float maxU = minU + 0.125f;
        final float minV = this.field_94055_c / 8.0f;
        final float maxV = minV + 0.125f;
        final float scale = 0.1f * this.field_70544_f;
        final float renderX = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - ParticleEnergyCoreFX.field_70556_an);
        final float renderY = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - ParticleEnergyCoreFX.field_70554_ao);
        final float renderZ = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - ParticleEnergyCoreFX.field_70555_ap);
        final int brightnessForRender = this.func_189214_a(partialTicks);
        final int j = brightnessForRender >> 16 & 0xFFFF;
        final int k = brightnessForRender & 0xFFFF;
        vertexbuffer.func_181662_b((double)(renderX - rotationX * scale - rotationXY * scale), (double)(renderY - rotationZ * scale), (double)(renderZ - rotationYZ * scale - rotationXZ * scale)).func_187315_a((double)maxU, (double)maxV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        vertexbuffer.func_181662_b((double)(renderX - rotationX * scale + rotationXY * scale), (double)(renderY + rotationZ * scale), (double)(renderZ - rotationYZ * scale + rotationXZ * scale)).func_187315_a((double)maxU, (double)minV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        vertexbuffer.func_181662_b((double)(renderX + rotationX * scale + rotationXY * scale), (double)(renderY + rotationZ * scale), (double)(renderZ + rotationYZ * scale + rotationXZ * scale)).func_187315_a((double)minU, (double)minV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        vertexbuffer.func_181662_b((double)(renderX + rotationX * scale - rotationXY * scale), (double)(renderY - rotationZ * scale), (double)(renderZ + rotationYZ * scale - rotationXZ * scale)).func_187315_a((double)minU, (double)maxV).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(j, k).func_181675_d();
        BCProfiler.RENDER.stop();
    }
    
    public static class Factory implements IBCParticleFactory
    {
        public Particle getEntityFX(final int particleID, final World world, final Vec3D pos, final Vec3D targetPos, final int... args) {
            final ParticleEnergyCoreFX particle = new ParticleEnergyCoreFX(world, pos, targetPos);
            particle.toCore = (args.length >= 1 && args[0] == 1);
            particle.startRotation = ((args.length >= 2) ? args[1] : 0);
            particle.isLargeStabilizer = (args.length >= 3 && args[2] == 1);
            particle.func_70541_f(particle.isLargeStabilizer ? 2.0f : 1.0f);
            return (Particle)particle;
        }
    }
}
