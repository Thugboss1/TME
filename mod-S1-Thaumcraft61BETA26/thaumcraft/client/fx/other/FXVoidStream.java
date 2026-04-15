// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.client.fx.other;

import java.util.Iterator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import thaumcraft.client.fx.ParticleEngine;
import thaumcraft.client.lib.ender.ShaderHelper;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.opengl.ARBShaderObjects;
import net.minecraft.client.Minecraft;
import net.minecraft.world.World;
import thaumcraft.codechicken.lib.vec.Quat;
import java.util.ArrayList;
import com.sasmaster.glelwjgl.java.CoreGLE;
import net.minecraft.util.ResourceLocation;
import thaumcraft.client.lib.ender.ShaderCallback;
import net.minecraft.client.particle.Particle;

public class FXVoidStream extends Particle
{
    private double targetX;
    private double targetY;
    private double targetZ;
    private double startX;
    private double startY;
    private double startZ;
    private int seed;
    public int length;
    private final ShaderCallback shaderCallback;
    private static final ResourceLocation starsTexture;
    CoreGLE gle;
    int layer;
    double[][] points;
    float[][] colours;
    double[] radii;
    int growing;
    ArrayList<Quat> vecs;
    
    public FXVoidStream(final World w, final double par2, final double par4, final double par6, final double tx, final double ty, final double tz, final int seed, final float scale) {
        super(w, par2, par4, par6, 0.0, 0.0, 0.0);
        this.seed = 0;
        this.length = 20;
        this.gle = new CoreGLE();
        this.layer = 1;
        this.growing = -1;
        this.vecs = new ArrayList<Quat>();
        this.shaderCallback = new ShaderCallback() {
            @Override
            public void call(final int shader) {
                final Minecraft mc = Minecraft.func_71410_x();
                final int x = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"yaw");
                ARBShaderObjects.glUniform1fARB(x, (float)(mc.field_71439_g.field_70177_z * 2.0f * 3.141592653589793 / 360.0));
                final int z = ARBShaderObjects.glGetUniformLocationARB(shader, (CharSequence)"pitch");
                ARBShaderObjects.glUniform1fARB(z, -(float)(mc.field_71439_g.field_70125_A * 2.0f * 3.141592653589793 / 360.0));
            }
        };
        this.field_70544_f = (float)(scale * (1.0 + this.field_187136_p.nextGaussian() * 0.15000000596046448));
        this.length = 40;
        this.seed = seed;
        this.targetX = tx;
        this.targetY = ty;
        this.targetZ = tz;
        final double dx = tx - this.field_187126_f;
        final double dy = ty - this.field_187127_g;
        final double dz = tz - this.field_187128_h;
        int base = (int)(MathHelper.func_76133_a(dx * dx + dy * dy + dz * dz) * 21.0f);
        if (base < 1) {
            base = 1;
        }
        this.field_70547_e = base * 2;
        this.field_187129_i = MathHelper.func_76126_a(seed / 4.0f) * 0.025f;
        this.field_187130_j = MathHelper.func_76126_a(seed / 3.0f) * 0.025f;
        this.field_187131_k = MathHelper.func_76126_a(seed / 2.0f) * 0.025f;
        this.field_70545_g = 0.2f;
        this.vecs.add(new Quat(0.0, 0.0, 0.0, 0.001));
        this.vecs.add(new Quat(0.0, 0.0, 0.0, 0.001));
        this.startX = this.field_187126_f;
        this.startY = this.field_187127_g;
        this.startZ = this.field_187128_h;
    }
    
    public void func_180434_a(final BufferBuilder wr, final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        Tessellator.func_178181_a().func_78381_a();
        GL11.glPushMatrix();
        final double ePX = this.startX - FXVoidStream.field_70556_an;
        final double ePY = this.startY - FXVoidStream.field_70554_ao;
        final double ePZ = this.startZ - FXVoidStream.field_70555_ap;
        GL11.glTranslated(ePX, ePY, ePZ);
        for (int q = 0; q <= 1; ++q) {
            if (q < 1) {
                GlStateManager.func_179132_a(false);
            }
            GL11.glBlendFunc(770, (q < 1) ? 1 : 771);
            if (this.points != null && this.points.length > 2) {
                Minecraft.func_71410_x().field_71446_o.func_110577_a(FXVoidStream.starsTexture);
                ShaderHelper.useShader(ShaderHelper.endShader, this.shaderCallback);
                final double[] r2 = new double[this.radii.length];
                int ri = 0;
                final float m = (1.5f - q) / 1.0f;
                for (final double d : this.radii) {
                    r2[ri] = this.radii[ri] * m;
                    ++ri;
                }
                this.gle.set_POLYCYL_TESS(3);
                this.gle.set__ROUND_TESS_PIECES(1);
                this.gle.gleSetJoinStyle(1042);
                this.gle.glePolyCone(this.points.length, this.points, this.colours, r2, 0.075f, (this.growing < 0) ? 0.0f : (0.075f * (this.field_70546_d - this.growing + f)));
                ShaderHelper.releaseShader();
            }
            if (q < 1) {
                GlStateManager.func_179132_a(true);
            }
        }
        GlStateManager.func_179132_a(false);
        GL11.glBlendFunc(770, 771);
        GL11.glPopMatrix();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(ParticleEngine.particleTexture);
        wr.func_181668_a(7, DefaultVertexFormats.field_181704_d);
    }
    
    public void setFXLayer(final int l) {
        this.layer = l;
    }
    
    public int func_70537_b() {
        return this.layer;
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e || this.length < 1) {
            this.func_187112_i();
            return;
        }
        this.field_187130_j += 0.01 * this.field_70545_g;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        this.field_187129_i *= 0.985;
        this.field_187130_j *= 0.985;
        this.field_187131_k *= 0.985;
        this.field_187129_i = MathHelper.func_76131_a((float)this.field_187129_i, -0.04f, 0.04f);
        this.field_187130_j = MathHelper.func_76131_a((float)this.field_187130_j, -0.04f, 0.04f);
        this.field_187131_k = MathHelper.func_76131_a((float)this.field_187131_k, -0.04f, 0.04f);
        double dx = this.targetX - this.field_187126_f;
        double dy = this.targetY - this.field_187127_g;
        double dz = this.targetZ - this.field_187128_h;
        final double d13 = 0.01;
        final double d14 = MathHelper.func_76133_a(dx * dx + dy * dy + dz * dz);
        dx /= d14;
        dy /= d14;
        dz /= d14;
        this.field_187129_i += dx * (d13 / Math.min(1.0, d14)) + this.field_187136_p.nextGaussian() * 0.014999999664723873;
        this.field_187130_j += dy * (d13 / Math.min(1.0, d14)) + this.field_187136_p.nextGaussian() * 0.014999999664723873;
        this.field_187131_k += dz * (d13 / Math.min(1.0, d14)) + this.field_187136_p.nextGaussian() * 0.014999999664723873;
        float scale = this.field_70544_f * (0.75f + MathHelper.func_76126_a((this.seed + this.field_70546_d) / 2.0f) * 0.25f);
        if (d14 < 0.5) {
            final float f = MathHelper.func_76126_a((float)(d14 * 1.5707963267948966));
            scale *= f;
            this.field_70544_f *= f;
        }
        if (this.field_70544_f > 0.001) {
            this.vecs.add(new Quat(scale, this.field_187126_f - this.startX, this.field_187127_g - this.startY, this.field_187128_h - this.startZ));
        }
        else {
            if (this.growing < 0) {
                this.growing = this.field_70546_d;
            }
            --this.length;
        }
        if (this.vecs.size() > this.length) {
            this.vecs.remove(0);
        }
        this.points = new double[this.vecs.size()][3];
        this.colours = new float[this.vecs.size()][4];
        this.radii = new double[this.vecs.size()];
        int c = this.vecs.size();
        for (final Quat v : this.vecs) {
            --c;
            final float variance = 1.0f + MathHelper.func_76126_a((c + this.field_70546_d) / 3.0f) * 0.2f;
            final float xx = MathHelper.func_76126_a((c + this.field_70546_d) / 6.0f) * 0.01f;
            final float yy = MathHelper.func_76126_a((c + this.field_70546_d) / 7.0f) * 0.01f;
            final float zz = MathHelper.func_76126_a((c + this.field_70546_d) / 8.0f) * 0.01f;
            this.points[c][0] = v.x + xx;
            this.points[c][1] = v.y + yy;
            this.points[c][2] = v.z + zz;
            this.radii[c] = v.s * variance;
            if (c > this.vecs.size() - 10) {
                final double[] radii = this.radii;
                final int n = c;
                radii[n] *= MathHelper.func_76134_b((float)((c - (this.vecs.size() - 12)) / 10.0f * 1.5707963267948966));
            }
            if (c == 0) {
                this.radii[c] = 0.0;
            }
            else if (c == 1) {
                this.radii[c] = 0.0;
            }
            else if (c == 2) {
                this.radii[c] = (this.field_70544_f * 0.5 + this.radii[c]) / 2.0;
            }
            else if (c == 3) {
                this.radii[c] = (this.field_70544_f + this.radii[c]) / 2.0;
            }
            else if (c == 4) {
                this.radii[c] = (this.field_70544_f + this.radii[c] * 2.0) / 3.0;
            }
            this.colours[c][0] = 1.0f;
            this.colours[c][1] = 1.0f;
            this.colours[c][2] = 1.0f;
            this.colours[c][3] = 1.0f;
        }
        if (this.vecs.size() > 2 && this.field_187136_p.nextBoolean()) {
            int q = this.field_187136_p.nextInt(3);
            if (this.field_187136_p.nextBoolean()) {
                q = this.vecs.size() - 2;
            }
        }
    }
    
    public void setGravity(final float value) {
        this.field_70545_g = value;
    }
    
    static {
        starsTexture = new ResourceLocation("textures/entity/end_portal.png");
    }
}
