// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.client.render;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import blusunrize.immersiveengineering.client.ClientUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.renderer.entity.Render;

public class EntityRenderRevolvershot extends Render
{
    public EntityRenderRevolvershot(final RenderManager renderManager) {
        super(renderManager);
    }
    
    public void func_76986_a(final Entity entity, final double x, final double y, final double z, final float f0, final float f1) {
        GlStateManager.func_179094_E();
        this.func_180548_c(entity);
        GlStateManager.func_179137_b(x, y, z);
        GlStateManager.func_179091_B();
        final Tessellator tessellator = ClientUtils.tes();
        final BufferBuilder worldrenderer = ClientUtils.tes().func_178180_c();
        GlStateManager.func_179129_p();
        GlStateManager.func_179114_b(entity.field_70126_B + (entity.field_70177_z - entity.field_70126_B) * f1 - 90.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * f1, 0.0f, 0.0f, 1.0f);
        GlStateManager.func_179152_a(0.25f, 0.25f, 0.25f);
        worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        worldrenderer.func_181662_b(0.0, 0.0, -0.25).func_187315_a(0.15625, 0.3125).func_181675_d();
        worldrenderer.func_181662_b(0.0, 0.0, 0.25).func_187315_a(0.0, 0.3125).func_181675_d();
        worldrenderer.func_181662_b(0.0, 0.5, 0.25).func_187315_a(0.0, 0.15625).func_181675_d();
        worldrenderer.func_181662_b(0.0, 0.5, -0.25).func_187315_a(0.15625, 0.15625).func_181675_d();
        tessellator.func_78381_a();
        worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        worldrenderer.func_181662_b(0.375, 0.125, 0.0).func_187315_a(0.25, 0.15625).func_181675_d();
        worldrenderer.func_181662_b(0.0, 0.125, 0.0).func_187315_a(0.0, 0.15625).func_181675_d();
        worldrenderer.func_181662_b(0.0, 0.375, 0.0).func_187315_a(0.0, 0.0).func_181675_d();
        worldrenderer.func_181662_b(0.375, 0.375, 0.0).func_187315_a(0.25, 0.0).func_181675_d();
        tessellator.func_78381_a();
        worldrenderer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        worldrenderer.func_181662_b(0.375, 0.25, -0.25).func_187315_a(0.25, 0.15625).func_181675_d();
        worldrenderer.func_181662_b(0.0, 0.25, -0.25).func_187315_a(0.0, 0.15625).func_181675_d();
        worldrenderer.func_181662_b(0.0, 0.25, 0.25).func_187315_a(0.0, 0.0).func_181675_d();
        worldrenderer.func_181662_b(0.375, 0.25, 0.25).func_187315_a(0.25, 0.0).func_181675_d();
        tessellator.func_78381_a();
        GlStateManager.func_179089_o();
        GlStateManager.func_179101_C();
        GlStateManager.func_179121_F();
    }
    
    protected ResourceLocation func_110775_a(final Entity p_110775_1_) {
        return new ResourceLocation("immersiveengineering:textures/models/bullet.png");
    }
}
