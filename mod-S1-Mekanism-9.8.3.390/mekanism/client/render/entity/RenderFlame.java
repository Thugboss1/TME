// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.entity.EntityFlame;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderFlame extends Render<EntityFlame>
{
    public RenderFlame(final RenderManager renderManager) {
        super(renderManager);
    }
    
    public void doRender(@Nonnull final EntityFlame entity, final double x, final double y, final double z, final float f, final float partialTick) {
        if (entity.field_70173_aa < 1) {
            return;
        }
        final float alpha = (entity.field_70173_aa + partialTick) / 80.0f;
        final float size = (float)Math.pow(2.0f * alpha, 2.0);
        GlStateManager.func_179094_E();
        final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow();
        GlStateManager.func_179103_j(7425);
        GlStateManager.func_179118_c();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f - alpha);
        this.func_110776_a(this.getEntityTexture(entity));
        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
        GlStateManager.func_179114_b(entity.field_70126_B + (entity.field_70177_z - entity.field_70126_B) * partialTick - 90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * partialTick, 0.0f, 0.0f, 1.0f);
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder worldrenderer = tessellator.func_178180_c();
        final int i = 0;
        final float f2 = 0.0f;
        final float f3 = 0.5f;
        final float f4 = i * 10 / 32.0f;
        final float f5 = (5 + i * 10) / 32.0f;
        final float scale = 0.05625f * (0.8f + size);
        GlStateManager.func_179091_B();
        GlStateManager.func_179114_b(45.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179152_a(scale, scale, scale);
        GlStateManager.func_179109_b(-4.0f, 0.0f, 0.0f);
        for (int j = 0; j < 4; ++j) {
            GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_187432_a(0.0f, 0.0f, scale);
            worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
            worldrenderer.func_181662_b(-8.0, -2.0, 0.0).func_187315_a((double)f2, (double)f4).func_181675_d();
            worldrenderer.func_181662_b(8.0, -2.0, 0.0).func_187315_a((double)f3, (double)f4).func_181675_d();
            worldrenderer.func_181662_b(8.0, 2.0, 0.0).func_187315_a((double)f3, (double)f5).func_181675_d();
            worldrenderer.func_181662_b(-8.0, 2.0, 0.0).func_187315_a((double)f2, (double)f5).func_181675_d();
            tessellator.func_78381_a();
        }
        GlStateManager.func_179101_C();
        MekanismRenderer.resetColor();
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        MekanismRenderer.disableGlow(glowInfo);
        GlStateManager.func_179121_F();
    }
    
    protected ResourceLocation getEntityTexture(@Nonnull final EntityFlame entity) {
        return new ResourceLocation("mekanism", "render/Flame.png");
    }
}
