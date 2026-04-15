// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.client.fx;

import net.minecraft.client.particle.ParticleManager;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import thaumcraft.common.lib.utils.Utils;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import java.util.ArrayList;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.particle.Particle;

public class FXArcCustom extends Particle
{
    protected static final ResourceLocation BEAM;
    protected double tx;
    protected double ty;
    protected double tz;
    protected ArrayList<Vec3d> points;
    protected float length;
    protected float field_187134_n;
    
    public FXArcCustom(final World world, final double x1, final double y1, final double z1, final double x2, final double y2, final double z2, final float red, final float green, final float blue, final double upwardsVelocity, final double gravity, final double noise, final float thickness) {
        super(world, x1, y1, z1, 0.0, 0.0, 0.0);
        this.points = new ArrayList<Vec3d>();
        this.field_70552_h = red;
        this.field_70553_i = green;
        this.field_70551_j = blue;
        this.func_187115_a(0.2f, 0.2f);
        this.tx = x2 - x1;
        this.ty = y2 - y1;
        this.tz = z2 - z1;
        this.field_187134_n = thickness;
        this.field_70547_e = 3;
        final Vec3d origin = Vec3d.field_186680_a;
        final Vec3d target = new Vec3d(this.tx, this.ty, this.tz);
        Vec3d current = origin;
        this.length = (float)target.func_72433_c();
        Vec3d velocity = Utils.calculateVelocity(origin, target, upwardsVelocity, gravity);
        final double l = Utils.distanceSquared3d(origin, velocity);
        this.points.add(origin);
        for (int vertexCount = 0; Utils.distanceSquared3d(target, current) > l && vertexCount < 50; ++vertexCount) {
            current = current.func_72441_c(velocity.field_72450_a, velocity.field_72448_b, velocity.field_72449_c);
            if (noise > 0.0) {
                current = current.func_72441_c((this.field_187136_p.nextDouble() - this.field_187136_p.nextDouble()) * noise, (this.field_187136_p.nextDouble() - this.field_187136_p.nextDouble()) * noise, (this.field_187136_p.nextDouble() - this.field_187136_p.nextDouble()) * noise);
            }
            this.points.add(current);
            velocity = velocity.func_178786_a(0.0, gravity / 1.9, 0.0);
        }
        this.points.add(target);
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
        }
    }
    
    public void func_180434_a(final BufferBuilder buffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        final Tessellator t = Tessellator.func_178181_a();
        t.func_78381_a();
        GlStateManager.func_179094_E();
        final double lerpX = this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - FXArcCustom.field_70556_an;
        final double lerpY = this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - FXArcCustom.field_70554_ao;
        final double lerpZ = this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - FXArcCustom.field_70555_ap;
        GlStateManager.func_179137_b(lerpX, lerpY, lerpZ);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(FXArcCustom.BEAM);
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE);
        GlStateManager.func_179129_p();
        final float alpha = 1.0f - (this.field_70546_d + partialTicks) / this.field_70547_e;
        buffer.func_181668_a(5, DefaultVertexFormats.field_181709_i);
        for (int i = 0; i < this.points.size(); ++i) {
            final Vec3d v = this.points.get(i);
            final float pos = i / this.length;
            buffer.func_181662_b(v.field_72450_a, v.field_72448_b - this.field_187134_n, v.field_72449_c).func_187315_a((double)pos, 1.0).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, alpha).func_181675_d();
            buffer.func_181662_b(v.field_72450_a, v.field_72448_b + this.field_187134_n, v.field_72449_c).func_187315_a((double)pos, 0.0).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, alpha).func_181675_d();
        }
        t.func_78381_a();
        buffer.func_181668_a(5, DefaultVertexFormats.field_181709_i);
        for (int i = 0; i < this.points.size(); ++i) {
            final Vec3d v = this.points.get(i);
            final float pos = i / this.length;
            buffer.func_181662_b(v.field_72450_a - this.field_187134_n, v.field_72448_b, v.field_72449_c - this.field_187134_n).func_187315_a((double)pos, 1.0).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, alpha).func_181675_d();
            buffer.func_181662_b(v.field_72450_a + this.field_187134_n, v.field_72448_b, v.field_72449_c + this.field_187134_n).func_187315_a((double)pos, 0.0).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, alpha).func_181675_d();
        }
        t.func_78381_a();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179089_o();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179084_k();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179121_F();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(ParticleManager.field_110737_b);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181704_d);
    }
    
    static {
        BEAM = new ResourceLocation("thaumcraft", "textures/misc/beamh.png");
    }
}
