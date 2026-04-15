// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.particle.def;

import net.minecraft.client.renderer.BufferBuilder;
import com.zeitheron.hammercore.utils.math.vec.Vector3;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.Tessellator;
import com.zeitheron.hammercore.utils.math.MathHelper;
import net.minecraft.world.World;
import java.util.Random;
import net.minecraft.util.math.Vec3d;
import java.util.ArrayList;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.hammercore.client.particle.api.SimpleParticle;

public class ParticleZap extends SimpleParticle
{
    private double tX;
    private double tY;
    private double tZ;
    private static final ResourceLocation DEFAULT_BEAM_TEXTURE;
    public ResourceLocation beamTexture;
    ArrayList<Vec3d> points;
    ArrayList<Float> pointsWidth;
    float dr;
    long seed;
    Random rr;
    public float length;
    
    public ParticleZap(final World par1World, final double x, final double y, final double z, final double tx, final double ty, final double tz, final float red, final float green, final float blue) {
        super(par1World, x, y, z);
        this.tX = 0.0;
        this.tY = 0.0;
        this.tZ = 0.0;
        this.beamTexture = ParticleZap.DEFAULT_BEAM_TEXTURE;
        this.points = new ArrayList<Vec3d>();
        this.pointsWidth = new ArrayList<Float>();
        this.dr = 0.0f;
        this.seed = 0L;
        this.rr = new Random(this.seed);
        this.length = 1.0f;
        this.field_70552_h = red;
        this.field_70553_i = green;
        this.field_70551_j = blue;
        this.func_187115_a(0.02f, 0.02f);
        this.field_187129_i = 0.0;
        this.field_187130_j = 0.0;
        this.field_187131_k = 0.0;
        this.tX = tx - x;
        this.tY = ty - y;
        this.tZ = tz - z;
        this.field_70547_e = 3;
        final Vec3d vs = new Vec3d(0.0, 0.0, 0.0);
        final Vec3d ve = new Vec3d(this.tX, this.tY, this.tZ);
        this.length = (float)(ve.func_72433_c() * 3.141592653589793);
        final int steps = (int)this.length;
        this.points.add(vs);
        this.pointsWidth.add(1.0f);
        this.dr = (float)(this.field_187136_p.nextInt(50) * 3.141592653589793);
        final float ampl = 0.1f;
        for (int a = 1; a < steps - 1; ++a) {
            final float dist = a * (this.length / steps) + this.dr;
            double dx = this.tX / steps * a + MathHelper.sin(dist / 4.0f) * ampl;
            double dy = this.tY / steps * a + MathHelper.sin(dist / 3.0f) * ampl;
            double dz = this.tZ / steps * a + MathHelper.sin(dist / 2.0f) * ampl;
            dx += (this.field_187136_p.nextFloat() - this.field_187136_p.nextFloat()) * 0.1f;
            dy += (this.field_187136_p.nextFloat() - this.field_187136_p.nextFloat()) * 0.1f;
            dz += (this.field_187136_p.nextFloat() - this.field_187136_p.nextFloat()) * 0.1f;
            final Vec3d vp = new Vec3d(dx, dy, dz);
            this.points.add(vp);
            this.pointsWidth.add(1.0f);
        }
        this.pointsWidth.add(1.0f);
        this.points.add(ve);
        this.seed = this.field_187136_p.nextInt(1000);
    }
    
    @Override
    public void func_187114_a(final int age) {
        this.field_70547_e = age;
    }
    
    @Deprecated
    public void setTexture(final ResourceLocation beam) {
        this.beamTexture = beam;
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
        }
        this.points.clear();
        this.pointsWidth.clear();
        final Vec3d vs = new Vec3d(0.0, 0.0, 0.0);
        final Vec3d ve = new Vec3d(this.tX, this.tY, this.tZ);
        final int steps = (int)this.length;
        this.points.add(vs);
        this.pointsWidth.add(1.0f);
        final float ampl = 0.15f * this.field_70546_d;
        for (int a = 1; a < steps - 1; ++a) {
            final float dist = a * (this.length / steps) + this.dr;
            double dx = this.tX / steps * a + MathHelper.sin(dist / 4.0f) * ampl;
            double dy = this.tY / steps * a + MathHelper.sin(dist / 3.0f) * ampl;
            double dz = this.tZ / steps * a + MathHelper.sin(dist / 2.0f) * ampl;
            dx += (this.field_187136_p.nextFloat() - this.field_187136_p.nextFloat()) * 0.1f;
            dy += (this.field_187136_p.nextFloat() - this.field_187136_p.nextFloat()) * 0.1f;
            dz += (this.field_187136_p.nextFloat() - this.field_187136_p.nextFloat()) * 0.1f;
            final Vec3d vp = new Vec3d(dx, dy, dz);
            this.points.add(vp);
            this.pointsWidth.add((this.rr.nextInt(4) == 0) ? (1.0f - this.field_70546_d * 0.25f) : 1.0f);
        }
        this.pointsWidth.add(1.0f);
        this.points.add(ve);
    }
    
    public void setRGB(final float r, final float g, final float b) {
        this.field_70552_h = r;
        this.field_70553_i = g;
        this.field_70551_j = b;
    }
    
    @Override
    public void doRenderParticle(final double x, final double y, final double z, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        final BufferBuilder wr = Tessellator.func_178181_a().func_178180_c();
        GL11.glPushMatrix();
        final double ePX = this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - ParticleZap.field_70556_an;
        final double ePY = this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - ParticleZap.field_70554_ao;
        final double ePZ = this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - ParticleZap.field_70555_ap;
        GL11.glTranslated(ePX, ePY, ePZ);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(this.beamTexture);
        GL11.glDepthMask(false);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 1);
        GL11.glDisable(2884);
        final int i = 220;
        final int j = i >> 16 & 0xFFFF;
        final int k = i & 0xFFFF;
        wr.func_181668_a(5, DefaultVertexFormats.field_181704_d);
        final float f9 = 0.0f;
        final float f10 = 1.0f;
        for (int c = 0; c < this.points.size(); ++c) {
            final float size = 0.15f * this.pointsWidth.get(c);
            final float f11 = c / this.length;
            final Vec3d vc = this.points.get(c);
            final Vec3d vp = (c == 0) ? this.points.get(c) : this.points.get(c - 1);
            final Vec3d vn = (c == this.points.size() - 1) ? this.points.get(c) : this.points.get(c + 1);
            final Vec3d v1 = vp.func_178788_d(vc);
            final Vec3d v2 = vc.func_178788_d(vn);
            Vec3d v3 = v1.func_178787_e(v2).func_72432_b();
            v3 = v3.func_178789_a(1.5707964f);
            final Vector3 vf = new Vector3(v3).multiply(size);
            wr.func_181662_b(vc.field_72450_a + vf.x, vc.field_72448_b + vf.y, vc.field_72449_c + vf.z).func_187315_a((double)f11, (double)f10).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 0.8f / Math.max(1, this.field_70546_d)).func_187314_a(j, k).func_181675_d();
            wr.func_181662_b(vc.field_72450_a - vf.x, vc.field_72448_b - vf.y, vc.field_72449_c - vf.z).func_187315_a((double)f11, (double)f9).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 0.8f / Math.max(1, this.field_70546_d)).func_187314_a(j, k).func_181675_d();
        }
        Tessellator.func_178181_a().func_78381_a();
        wr.func_181668_a(5, DefaultVertexFormats.field_181704_d);
        for (int c = 0; c < this.points.size(); ++c) {
            final float size = 0.15f * this.pointsWidth.get(c);
            final float f11 = c / this.length;
            final Vec3d vc = this.points.get(c);
            final Vec3d vp = (c == 0) ? this.points.get(c) : this.points.get(c - 1);
            final Vec3d vn = (c == this.points.size() - 1) ? this.points.get(c) : this.points.get(c + 1);
            final Vec3d v1 = vp.func_178788_d(vc);
            final Vec3d v2 = vc.func_178788_d(vn);
            Vec3d v3 = v1.func_178787_e(v2).func_72432_b();
            v3 = v3.func_178785_b(1.5707964f);
            final Vector3 vf = new Vector3(v3).multiply(size);
            wr.func_181662_b(vc.field_72450_a + vf.x, vc.field_72448_b + vf.y, vc.field_72449_c + vf.z).func_187315_a((double)f11, (double)f10).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 0.8f / Math.max(1, this.field_70546_d)).func_187314_a(j, k).func_181675_d();
            wr.func_181662_b(vc.field_72450_a - vf.x, vc.field_72448_b - vf.y, vc.field_72449_c - vf.z).func_187315_a((double)f11, (double)f9).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 0.8f / Math.max(1, this.field_70546_d)).func_187314_a(j, k).func_181675_d();
        }
        Tessellator.func_178181_a().func_78381_a();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        GL11.glEnable(2884);
        GL11.glBlendFunc(770, 771);
        GL11.glDepthMask(true);
        GL11.glPopMatrix();
    }
    
    static {
        DEFAULT_BEAM_TEXTURE = new ResourceLocation("hammercore", "textures/misc/beaml.png");
    }
}
