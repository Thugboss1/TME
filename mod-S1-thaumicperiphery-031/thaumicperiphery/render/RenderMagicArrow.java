// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery.render;

import net.minecraft.client.renderer.entity.Render;
import net.minecraftforge.fml.client.registry.IRenderFactory;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.particle.Particle;
import thaumcraft.client.fx.ParticleEngine;
import thaumcraft.client.fx.particles.FXGeneric;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import thaumicperiphery.entities.EntityMagicArrow;
import net.minecraft.client.renderer.entity.RenderArrow;

public class RenderMagicArrow extends RenderArrow<EntityMagicArrow>
{
    public static final ResourceLocation TEXTURE;
    
    public RenderMagicArrow(final RenderManager renderManager) {
        super(renderManager);
    }
    
    protected ResourceLocation getEntityTexture(final EntityMagicArrow entity) {
        return RenderMagicArrow.TEXTURE;
    }
    
    public void doRender(final EntityMagicArrow entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        this.func_180548_c((Entity)entity);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 0.25f);
        GlStateManager.func_179147_l();
        GlStateManager.func_179094_E();
        GlStateManager.func_179140_f();
        GlStateManager.func_179137_b(x, y, z);
        GlStateManager.func_179114_b(entity.field_70126_B + (entity.field_70177_z - entity.field_70126_B) * partialTicks - 90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * partialTicks, 0.0f, 0.0f, 1.0f);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder bufferbuilder = tessellator.func_178180_c();
        final int i = 0;
        final float f = 0.0f;
        final float f2 = 0.5f;
        final float f3 = 0.0f;
        final float f4 = 0.15625f;
        final float f5 = 0.0f;
        final float f6 = 0.15625f;
        final float f7 = 0.15625f;
        final float f8 = 0.3125f;
        final float f9 = 0.05625f;
        GlStateManager.func_179091_B();
        final float f10 = entity.field_70249_b - partialTicks;
        if (f10 > 0.0f) {
            final float f11 = -MathHelper.func_76126_a(f10 * 3.0f) * f10;
            GlStateManager.func_179114_b(f11, 0.0f, 0.0f, 1.0f);
        }
        GlStateManager.func_179114_b(45.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179152_a(0.05625f, 0.05625f, 0.05625f);
        GlStateManager.func_179109_b(-4.0f, 0.0f, 0.0f);
        if (this.field_188301_f) {
            GlStateManager.func_179142_g();
            GlStateManager.func_187431_e(this.func_188298_c((Entity)entity));
        }
        GlStateManager.func_187432_a(0.05625f, 0.0f, 0.0f);
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        bufferbuilder.func_181662_b(-7.0, -2.0, -2.0).func_187315_a(0.0, 0.15625).func_181675_d();
        bufferbuilder.func_181662_b(-7.0, -2.0, 2.0).func_187315_a(0.15625, 0.15625).func_181675_d();
        bufferbuilder.func_181662_b(-7.0, 2.0, 2.0).func_187315_a(0.15625, 0.3125).func_181675_d();
        bufferbuilder.func_181662_b(-7.0, 2.0, -2.0).func_187315_a(0.0, 0.3125).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_187432_a(-0.05625f, 0.0f, 0.0f);
        bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        bufferbuilder.func_181662_b(-7.0, 2.0, -2.0).func_187315_a(0.0, 0.15625).func_181675_d();
        bufferbuilder.func_181662_b(-7.0, 2.0, 2.0).func_187315_a(0.15625, 0.15625).func_181675_d();
        bufferbuilder.func_181662_b(-7.0, -2.0, 2.0).func_187315_a(0.15625, 0.3125).func_181675_d();
        bufferbuilder.func_181662_b(-7.0, -2.0, -2.0).func_187315_a(0.0, 0.3125).func_181675_d();
        tessellator.func_78381_a();
        for (int j = 0; j < 4; ++j) {
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_187432_a(0.0f, 0.0f, 0.05625f);
            bufferbuilder.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            bufferbuilder.func_181662_b(-8.0, -2.0, 0.0).func_187315_a(0.0, 0.0).func_181675_d();
            bufferbuilder.func_181662_b(8.0, -2.0, 0.0).func_187315_a(0.5, 0.0).func_181675_d();
            bufferbuilder.func_181662_b(8.0, 2.0, 0.0).func_187315_a(0.5, 0.15625).func_181675_d();
            bufferbuilder.func_181662_b(-8.0, 2.0, 0.0).func_187315_a(0.0, 0.15625).func_181675_d();
            tessellator.func_78381_a();
        }
        if (this.field_188301_f) {
            GlStateManager.func_187417_n();
            GlStateManager.func_179119_h();
        }
        GlStateManager.func_179101_C();
        GlStateManager.func_179145_e();
        GlStateManager.func_179121_F();
        GlStateManager.func_179084_k();
        final FXGeneric fb = new FXGeneric(entity.field_70170_p, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, entity.field_70170_p.field_73012_v.nextGaussian() * 0.01, entity.field_70170_p.field_73012_v.nextFloat() * 0.075, entity.field_70170_p.field_73012_v.nextGaussian() * 0.01);
        fb.func_187114_a(10 + entity.field_70170_p.field_73012_v.nextInt(10));
        if (entity.func_70241_g()) {
            fb.func_70538_b(1.0f, 0.2f, 0.6f);
        }
        else {
            fb.func_70538_b(1.0f, 0.2f, 0.8f);
        }
        fb.func_82338_g(0.5f);
        fb.setGridSize(64);
        fb.setParticles(264, 8, 1);
        fb.setScale(new float[] { 2.0f, 1.0f });
        fb.setLayer(0);
        fb.setSlowDown(1.0);
        fb.setGravity(0.1f);
        fb.setWind(0.001);
        ParticleEngine.addEffect(entity.field_70170_p, (Particle)fb);
    }
    
    static {
        TEXTURE = new ResourceLocation("thaumicperiphery", "textures/model/magic_arrow.png");
    }
    
    public static class Factory implements IRenderFactory<EntityMagicArrow>
    {
        public Render<EntityMagicArrow> createRenderFor(final RenderManager manager) {
            return (Render<EntityMagicArrow>)new RenderMagicArrow(manager);
        }
    }
}
