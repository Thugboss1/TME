// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.render.effects;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.world.World;
import java.util.Random;
import net.minecraft.client.particle.Particle;

public class LightningFX extends Particle
{
    private static final Random RANDOM_GENERATOR;
    private static final int STEPS = 5;
    private static final int BRIGHTNESS = 208;
    private final double[][] precomputedSteps;
    private final double[] vertices;
    private final double[] verticesWithUV;
    private boolean hasData;
    
    public LightningFX(final World w, final double x, final double y, final double z, final double r, final double g, final double b) {
        this(w, x, y, z, r, g, b, 6);
        this.regen();
    }
    
    protected LightningFX(final World w, final double x, final double y, final double z, final double r, final double g, final double b, final int maxAge) {
        super(w, x, y, z, r, g, b);
        this.vertices = new double[3];
        this.verticesWithUV = new double[3];
        this.hasData = false;
        this.precomputedSteps = new double[5][3];
        this.field_187129_i = 0.0;
        this.field_187130_j = 0.0;
        this.field_187131_k = 0.0;
        this.field_70547_e = maxAge;
    }
    
    protected void regen() {
        double lastDirectionX = (LightningFX.RANDOM_GENERATOR.nextDouble() - 0.5) * 0.9;
        double lastDirectionY = (LightningFX.RANDOM_GENERATOR.nextDouble() - 0.5) * 0.9;
        double lastDirectionZ = (LightningFX.RANDOM_GENERATOR.nextDouble() - 0.5) * 0.9;
        for (int s = 0; s < 5; ++s) {
            lastDirectionX = (this.precomputedSteps[s][0] = (lastDirectionX + (LightningFX.RANDOM_GENERATOR.nextDouble() - 0.5) * 0.9) / 2.0);
            lastDirectionY = (this.precomputedSteps[s][1] = (lastDirectionY + (LightningFX.RANDOM_GENERATOR.nextDouble() - 0.5) * 0.9) / 2.0);
            lastDirectionZ = (this.precomputedSteps[s][2] = (lastDirectionZ + (LightningFX.RANDOM_GENERATOR.nextDouble() - 0.5) * 0.9) / 2.0);
        }
    }
    
    protected int getSteps() {
        return 5;
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
        }
        this.field_187130_j -= 0.04 * this.field_70545_g;
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        this.field_187129_i *= 0.9800000190734863;
        this.field_187130_j *= 0.9800000190734863;
        this.field_187131_k *= 0.9800000190734863;
    }
    
    public void func_180434_a(final BufferBuilder tess, final Entity p_180434_2_, final float l, final float rX, final float rY, final float rZ, final float rYZ, final float rXY) {
        final float j = 1.0f;
        float red = this.field_70552_h * 1.0f * 0.9f;
        float green = this.field_70553_i * 1.0f * 0.95f;
        float blue = this.field_70551_j * 1.0f;
        final float alpha = this.field_82339_as;
        if (this.field_70546_d == 3) {
            this.regen();
        }
        double f6 = this.field_94054_b / 16.0;
        final double f7 = f6 + 0.03243749961256981;
        double f8 = this.field_94055_c / 16.0;
        final double f9 = f8 + 0.03243749961256981;
        f6 = f7;
        f8 = f9;
        double scale = 0.02;
        final double[] a = new double[3];
        final double[] b = new double[3];
        double ox = 0.0;
        double oy = 0.0;
        double oz = 0.0;
        final EntityPlayer p = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        double offX = -rZ;
        double offY = MathHelper.func_76134_b((float)(1.5707963267948966 + p.field_70125_A * 0.017453292f));
        double offZ = rX;
        for (int layer = 0; layer < 2; ++layer) {
            if (layer == 0) {
                scale = 0.04;
                offX *= 0.001;
                offY *= 0.001;
                offZ *= 0.001;
                red = this.field_70552_h * 1.0f * 0.4f;
                green = this.field_70553_i * 1.0f * 0.25f;
                blue = this.field_70551_j * 1.0f * 0.45f;
            }
            else {
                offX = 0.0;
                offY = 0.0;
                offZ = 0.0;
                scale = 0.02;
                red = this.field_70552_h * 1.0f * 0.9f;
                green = this.field_70553_i * 1.0f * 0.65f;
                blue = this.field_70551_j * 1.0f * 0.85f;
            }
            for (int cycle = 0; cycle < 3; ++cycle) {
                this.clear();
                double x = this.field_187123_c + (this.field_187126_f - this.field_187123_c) * l - LightningFX.field_70556_an - offX;
                double y = this.field_187124_d + (this.field_187127_g - this.field_187124_d) * l - LightningFX.field_70554_ao - offY;
                double z = this.field_187125_e + (this.field_187128_h - this.field_187125_e) * l - LightningFX.field_70555_ap - offZ;
                for (int s = 0; s < 5; ++s) {
                    final double xN = x + this.precomputedSteps[s][0];
                    final double yN = y + this.precomputedSteps[s][1];
                    final double zN = z + this.precomputedSteps[s][2];
                    final double xD = xN - x;
                    final double yD = yN - y;
                    final double zD = zN - z;
                    if (cycle == 0) {
                        ox = yD * 0.0 - 1.0 * zD;
                        oy = zD * 0.0 - 0.0 * xD;
                        oz = xD * 1.0 - 0.0 * yD;
                    }
                    if (cycle == 1) {
                        ox = yD * 1.0 - 0.0 * zD;
                        oy = zD * 0.0 - 1.0 * xD;
                        oz = xD * 0.0 - 0.0 * yD;
                    }
                    if (cycle == 2) {
                        ox = yD * 0.0 - 0.0 * zD;
                        oy = zD * 1.0 - 0.0 * xD;
                        oz = xD * 0.0 - 1.0 * yD;
                    }
                    final double ss = Math.sqrt(ox * ox + oy * oy + oz * oz) / ((5.0 - s) / 5.0 * scale);
                    ox /= ss;
                    oy /= ss;
                    oz /= ss;
                    a[0] = x + ox;
                    a[1] = y + oy;
                    a[2] = z + oz;
                    b[0] = x;
                    b[1] = y;
                    b[2] = z;
                    this.draw(red, green, blue, tess, a, b, f6, f8);
                    x = xN;
                    y = yN;
                    z = zN;
                }
            }
        }
    }
    
    private void clear() {
        this.hasData = false;
    }
    
    private void draw(final float red, final float green, final float blue, final BufferBuilder tess, final double[] a, final double[] b, final double f6, final double f8) {
        if (this.hasData) {
            tess.func_181662_b(a[0], a[1], a[2]).func_187315_a(f6, f8).func_181666_a(red, green, blue, this.field_82339_as).func_187314_a(208, 208).func_181675_d();
            tess.func_181662_b(this.vertices[0], this.vertices[1], this.vertices[2]).func_187315_a(f6, f8).func_181666_a(red, green, blue, this.field_82339_as).func_187314_a(208, 208).func_181675_d();
            tess.func_181662_b(this.verticesWithUV[0], this.verticesWithUV[1], this.verticesWithUV[2]).func_187315_a(f6, f8).func_181666_a(red, green, blue, this.field_82339_as).func_187314_a(208, 208).func_181675_d();
            tess.func_181662_b(b[0], b[1], b[2]).func_187315_a(f6, f8).func_181666_a(red, green, blue, this.field_82339_as).func_187314_a(208, 208).func_181675_d();
        }
        this.hasData = true;
        for (int x = 0; x < 3; ++x) {
            this.vertices[x] = a[x];
            this.verticesWithUV[x] = b[x];
        }
    }
    
    protected double[][] getPrecomputedSteps() {
        return this.precomputedSteps;
    }
    
    static {
        RANDOM_GENERATOR = new Random();
    }
}
