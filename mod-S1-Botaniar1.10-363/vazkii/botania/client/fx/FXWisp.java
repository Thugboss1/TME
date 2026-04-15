// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.fx;

import java.util.ArrayDeque;
import net.minecraft.client.renderer.BufferBuilder;
import java.util.Iterator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.world.World;
import java.util.Queue;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.particle.Particle;

public class FXWisp extends Particle
{
    private static final ResourceLocation vanillaParticles;
    public static final ResourceLocation particles;
    private static final Queue<FXWisp> queuedRenders;
    private static final Queue<FXWisp> queuedDepthIgnoringRenders;
    private float f;
    private float f1;
    private float f2;
    private float f3;
    private float f4;
    private float f5;
    private boolean depthTest;
    public boolean distanceLimit;
    private final float moteParticleScale;
    private final int moteHalfLife;
    public boolean tinkle;
    public int blendmode;
    
    public FXWisp(final World world, final double d, final double d1, final double d2, final float size, final float red, final float green, final float blue, final boolean distanceLimit, final boolean depthTest, final float maxAgeMul) {
        super(world, d, d1, d2, 0.0, 0.0, 0.0);
        this.depthTest = true;
        this.distanceLimit = true;
        this.tinkle = false;
        this.blendmode = 1;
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
        this.moteParticleScale = this.field_70544_f;
        this.field_70547_e = (int)(28.0 / (Math.random() * 0.3 + 0.7) * maxAgeMul);
        this.depthTest = depthTest;
        this.moteHalfLife = this.field_70547_e / 2;
        this.func_187115_a(0.01f, 0.01f);
        final Entity renderentity = FMLClientHandler.instance().getClient().func_175606_aa();
        if (distanceLimit) {
            int visibleDistance = 50;
            if (!FMLClientHandler.instance().getClient().field_71474_y.field_74347_j) {
                visibleDistance = 25;
            }
            if (renderentity == null || renderentity.func_70011_f(this.field_187126_f, this.field_187127_g, this.field_187128_h) > visibleDistance) {
                this.field_70547_e = 0;
            }
        }
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
    }
    
    public static void dispatchQueuedRenders(final Tessellator tessellator) {
        ParticleRenderDispatcher.wispFxCount = 0;
        ParticleRenderDispatcher.depthIgnoringWispFxCount = 0;
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.75f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(ConfigHandler.matrixMode ? FXWisp.vanillaParticles : FXWisp.particles);
        if (!FXWisp.queuedRenders.isEmpty()) {
            tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181711_k);
            for (final FXWisp wisp : FXWisp.queuedRenders) {
                wisp.renderQueued(tessellator, true);
            }
            tessellator.func_78381_a();
        }
        if (!FXWisp.queuedDepthIgnoringRenders.isEmpty()) {
            GlStateManager.func_179097_i();
            tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181711_k);
            for (final FXWisp wisp : FXWisp.queuedDepthIgnoringRenders) {
                wisp.renderQueued(tessellator, false);
            }
            tessellator.func_78381_a();
            GlStateManager.func_179126_j();
        }
        FXWisp.queuedRenders.clear();
        FXWisp.queuedDepthIgnoringRenders.clear();
    }
    
    private void renderQueued(final Tessellator tessellator, final boolean depthEnabled) {
        if (depthEnabled) {
            ++ParticleRenderDispatcher.wispFxCount;
        }
        else {
            ++ParticleRenderDispatcher.depthIgnoringWispFxCount;
        }
        float agescale = this.field_70546_d / (float)this.moteHalfLife;
        if (agescale > 1.0f) {
            agescale = 2.0f - agescale;
        }
        this.field_70544_f = this.moteParticleScale * agescale;
        final float f10 = 0.5f * this.field_70544_f;
        final float f11 = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * this.f - FXWisp.field_70556_an);
        final float f12 = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * this.f - FXWisp.field_70554_ao);
        final float f13 = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * this.f - FXWisp.field_70555_ap);
        final int combined = 15728880;
        final int k3 = combined >> 16 & 0xFFFF;
        final int l3 = combined & 0xFFFF;
        tessellator.func_178180_c().func_181662_b((double)(f11 - this.f1 * f10 - this.f4 * f10), (double)(f12 - this.f2 * f10), (double)(f13 - this.f3 * f10 - this.f5 * f10)).func_187315_a(0.0, 1.0).func_187314_a(k3, l3).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 0.5f).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(f11 - this.f1 * f10 + this.f4 * f10), (double)(f12 + this.f2 * f10), (double)(f13 - this.f3 * f10 + this.f5 * f10)).func_187315_a(1.0, 1.0).func_187314_a(k3, l3).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 0.5f).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(f11 + this.f1 * f10 + this.f4 * f10), (double)(f12 + this.f2 * f10), (double)(f13 + this.f3 * f10 + this.f5 * f10)).func_187315_a(1.0, 0.0).func_187314_a(k3, l3).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 0.5f).func_181675_d();
        tessellator.func_178180_c().func_181662_b((double)(f11 + this.f1 * f10 - this.f4 * f10), (double)(f12 - this.f2 * f10), (double)(f13 + this.f3 * f10 - this.f5 * f10)).func_187315_a(0.0, 0.0).func_187314_a(k3, l3).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, 0.5f).func_181675_d();
    }
    
    public void func_180434_a(final BufferBuilder wr, final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        this.f = f;
        this.f1 = f1;
        this.f2 = f2;
        this.f3 = f3;
        this.f4 = f4;
        this.f5 = f5;
        if (this.depthTest) {
            FXWisp.queuedRenders.add(this);
        }
        else {
            FXWisp.queuedDepthIgnoringRenders.add(this);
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
        this.func_187110_a(this.field_187129_i, this.field_187130_j, this.field_187131_k);
        this.field_187129_i *= 0.9800000190734863;
        this.field_187130_j *= 0.9800000190734863;
        this.field_187131_k *= 0.9800000190734863;
    }
    
    protected void func_187115_a(final float width, final float height) {
        super.func_187115_a(width, height);
        this.func_187109_b(this.field_187126_f, this.field_187127_g, this.field_187128_h);
    }
    
    public void setGravity(final float value) {
        this.field_70545_g = value;
    }
    
    public void setSpeed(final float mx, final float my, final float mz) {
        this.field_187129_i = mx;
        this.field_187130_j = my;
        this.field_187131_k = mz;
    }
    
    static {
        vanillaParticles = new ResourceLocation("textures/particle/particles.png");
        particles = new ResourceLocation("botania:textures/misc/wisp_large.png");
        queuedRenders = new ArrayDeque<FXWisp>();
        queuedDepthIgnoringRenders = new ArrayDeque<FXWisp>();
    }
}
