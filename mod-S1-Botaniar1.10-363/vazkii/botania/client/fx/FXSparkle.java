// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.fx;

import java.util.ArrayDeque;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import java.util.Iterator;
import vazkii.botania.client.core.helper.ShaderHelper;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.world.World;
import java.util.Queue;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.particle.Particle;

public class FXSparkle extends Particle
{
    private static final ResourceLocation vanillaParticles;
    public static final ResourceLocation particles;
    private static final Queue<FXSparkle> queuedRenders;
    private static final Queue<FXSparkle> queuedCorruptRenders;
    private float f;
    private float f1;
    private float f2;
    private float f3;
    private float f4;
    private float f5;
    public boolean corrupt;
    public boolean fake;
    private int multiplier;
    private final boolean shrink = true;
    public final int particle = 16;
    public boolean tinkle;
    public final boolean slowdown = true;
    public int currentColor;
    
    public FXSparkle(final World world, final double x, final double y, final double z, final float size, final float red, final float green, final float blue, final int m) {
        super(world, x, y, z, 0.0, 0.0, 0.0);
        this.corrupt = false;
        this.fake = false;
        this.multiplier = 2;
        this.tinkle = false;
        this.currentColor = 0;
        this.field_70552_h = red;
        this.field_70553_i = green;
        this.field_70551_j = blue;
        this.field_82339_as = 0.5f;
        this.field_70545_g = 0.0f;
        final double field_187129_i = 0.0;
        this.field_187131_k = field_187129_i;
        this.field_187130_j = field_187129_i;
        this.field_187129_i = field_187129_i;
        this.field_70544_f *= size;
        this.field_70547_e = 3 * m;
        this.multiplier = m;
        this.func_187115_a(0.01f, 0.01f);
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
    }
    
    public static void dispatchQueuedRenders(final Tessellator tessellator) {
        ParticleRenderDispatcher.sparkleFxCount = 0;
        ParticleRenderDispatcher.fakeSparkleFxCount = 0;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.75f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(ConfigHandler.matrixMode ? FXSparkle.vanillaParticles : FXSparkle.particles);
        tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181709_i);
        for (final FXSparkle sparkle : FXSparkle.queuedRenders) {
            sparkle.renderQueued(tessellator);
        }
        tessellator.func_78381_a();
        ShaderHelper.useShader(ShaderHelper.filmGrain);
        tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181709_i);
        for (final FXSparkle sparkle : FXSparkle.queuedCorruptRenders) {
            sparkle.renderQueued(tessellator);
        }
        tessellator.func_78381_a();
        ShaderHelper.releaseShader();
        FXSparkle.queuedRenders.clear();
        FXSparkle.queuedCorruptRenders.clear();
    }
    
    private void renderQueued(final Tessellator tessellator) {
        if (this.fake) {
            ++ParticleRenderDispatcher.fakeSparkleFxCount;
        }
        else {
            ++ParticleRenderDispatcher.sparkleFxCount;
        }
        final int part = 16 + this.field_70546_d / this.multiplier;
        final float var8 = part % 8 / 8.0f;
        final float var9 = var8 + 0.124875f;
        final float var10 = part / 8 / 8.0f;
        final float var11 = var10 + 0.124875f;
        float var12 = 0.1f * this.field_70544_f;
        var12 *= (this.field_70547_e - this.field_70546_d + 1) / (float)this.field_70547_e;
        final float var13 = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * this.f - FXSparkle.field_70556_an);
        final float var14 = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * this.f - FXSparkle.field_70554_ao);
        final float var15 = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * this.f - FXSparkle.field_70555_ap);
        final float var16 = 1.0f;
        tessellator.func_178180_c().func_181662_b((double)(var13 - this.f1 * var12 - this.f4 * var12), (double)(var14 - this.f2 * var12), (double)(var15 - this.f3 * var12 - this.f5 * var12)).func_187315_a((double)var9, (double)var11).func_181666_a(this.field_70552_h * var16, this.field_70553_i * var16, this.field_70551_j * var16, 1.0f).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(var13 - this.f1 * var12 + this.f4 * var12), (double)(var14 + this.f2 * var12), (double)(var15 - this.f3 * var12 + this.f5 * var12)).func_187315_a((double)var9, (double)var10).func_181666_a(this.field_70552_h * var16, this.field_70553_i * var16, this.field_70551_j * var16, 1.0f).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(var13 + this.f1 * var12 + this.f4 * var12), (double)(var14 + this.f2 * var12), (double)(var15 + this.f3 * var12 + this.f5 * var12)).func_187315_a((double)var8, (double)var10).func_181666_a(this.field_70552_h * var16, this.field_70553_i * var16, this.field_70551_j * var16, 1.0f).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(var13 + this.f1 * var12 - this.f4 * var12), (double)(var14 - this.f2 * var12), (double)(var15 + this.f3 * var12 - this.f5 * var12)).func_187315_a((double)var8, (double)var11).func_181666_a(this.field_70552_h * var16, this.field_70553_i * var16, this.field_70551_j * var16, 1.0f).func_181675_d();
    }
    
    public void setCanCollide(final boolean canCollide) {
        this.field_190017_n = canCollide;
    }
    
    public void func_180434_a(final BufferBuilder worldRendererIn, final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        this.f = f;
        this.f1 = f1;
        this.f2 = f2;
        this.f3 = f3;
        this.f4 = f4;
        this.f5 = f5;
        if (this.corrupt) {
            FXSparkle.queuedCorruptRenders.add(this);
        }
        else {
            FXSparkle.queuedRenders.add(this);
        }
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ >= this.field_70547_e) {
            this.func_187112_i();
        }
        this.field_187130_j -= 0.04 * this.field_70545_g;
        if (this.field_190017_n && !this.fake) {
            this.wiggleAround(this.field_187126_f, (this.func_187116_l().field_72338_b + this.func_187116_l().field_72337_e) / 2.0, this.field_187128_h);
        }
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        this.field_187129_i *= 0.9080000019073486;
        this.field_187130_j *= 0.9080000019073486;
        this.field_187131_k *= 0.9080000019073486;
        if (this.field_187132_l) {
            this.field_187129_i *= 0.699999988079071;
            this.field_187131_k *= 0.699999988079071;
        }
        if (this.fake && this.field_70546_d > 1) {
            this.func_187112_i();
        }
    }
    
    protected void func_187115_a(final float width, final float height) {
        super.func_187115_a(width, height);
        this.func_187109_b(this.field_187126_f, this.field_187127_g, this.field_187128_h);
    }
    
    public void setGravity(final float value) {
        this.field_70545_g = value;
    }
    
    private boolean wiggleAround(final double x, final double y, final double z) {
        final BlockPos blockpos = new BlockPos(x, y, z);
        final double d0 = x - blockpos.func_177958_n();
        final double d2 = y - blockpos.func_177956_o();
        final double d3 = z - blockpos.func_177952_p();
        if (!this.field_187122_b.func_175623_d(blockpos)) {
            EnumFacing enumfacing = EnumFacing.UP;
            double d4 = Double.MAX_VALUE;
            if (!this.field_187122_b.func_175665_u(blockpos.func_177976_e()) && d0 < d4) {
                d4 = d0;
                enumfacing = EnumFacing.WEST;
            }
            if (!this.field_187122_b.func_175665_u(blockpos.func_177974_f()) && 1.0 - d0 < d4) {
                d4 = 1.0 - d0;
                enumfacing = EnumFacing.EAST;
            }
            if (!this.field_187122_b.func_175665_u(blockpos.func_177978_c()) && d3 < d4) {
                d4 = d3;
                enumfacing = EnumFacing.NORTH;
            }
            if (!this.field_187122_b.func_175665_u(blockpos.func_177968_d()) && 1.0 - d3 < d4) {
                d4 = 1.0 - d3;
                enumfacing = EnumFacing.SOUTH;
            }
            if (!this.field_187122_b.func_175665_u(blockpos.func_177984_a()) && 1.0 - d2 < d4) {
                d4 = 1.0 - d2;
                enumfacing = EnumFacing.UP;
            }
            final float f = this.field_187136_p.nextFloat() * 0.05f + 0.025f;
            final float f2 = (float)enumfacing.func_176743_c().func_179524_a();
            final float secondary = (this.field_187136_p.nextFloat() - this.field_187136_p.nextFloat()) * 0.1f;
            final float secondary2 = (this.field_187136_p.nextFloat() - this.field_187136_p.nextFloat()) * 0.1f;
            if (enumfacing.func_176740_k() == EnumFacing.Axis.X) {
                this.field_187129_i = f2 * f;
                this.field_187130_j = secondary;
                this.field_187131_k = secondary2;
            }
            else if (enumfacing.func_176740_k() == EnumFacing.Axis.Y) {
                this.field_187130_j = f2 * f;
                this.field_187129_i = secondary;
                this.field_187131_k = secondary2;
            }
            else if (enumfacing.func_176740_k() == EnumFacing.Axis.Z) {
                this.field_187131_k = f2 * f;
                this.field_187129_i = secondary;
                this.field_187130_j = secondary2;
            }
            return true;
        }
        return false;
    }
    
    static {
        vanillaParticles = new ResourceLocation("textures/particle/particles.png");
        particles = new ResourceLocation("botania:textures/misc/particles.png");
        queuedRenders = new ArrayDeque<FXSparkle>();
        queuedCorruptRenders = new ArrayDeque<FXSparkle>();
    }
}
