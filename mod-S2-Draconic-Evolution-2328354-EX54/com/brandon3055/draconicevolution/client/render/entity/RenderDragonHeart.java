// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.entity;

import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.entity.Entity;
import codechicken.lib.render.RenderUtils;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import com.brandon3055.draconicevolution.entity.EntityDragonHeart;
import net.minecraft.client.renderer.entity.Render;

public class RenderDragonHeart extends Render<EntityDragonHeart>
{
    public RenderDragonHeart(final RenderManager renderManager) {
        super(renderManager);
    }
    
    public void doRender(final EntityDragonHeart entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(x, y + Math.cos((ClientEventHandler.elapsedTicks + partialTicks) / 20.0) * 0.1 - 0.5, z);
        GlStateManager.func_179114_b((entity.rotation + entity.rotationInc * partialTicks) * 70.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179152_a(2.0f, 2.0f, 2.0f);
        RenderUtils.renderItemUniform(entity.renderStack);
        final float sine = (float)Math.abs(Math.cos(ClientEventHandler.elapsedTicks / 100.0) - 0.4000000059604645);
        this.func_180548_c((Entity)entity);
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 200.0f, 200.0f);
        GlStateManager.func_179129_p();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179147_l();
        GlStateManager.func_179140_f();
        GlStateManager.func_179131_c(2.0f - sine * 1.3f, 1.0f - sine / 1.5f, 1.0f - sine / 1.8f, 1.0f - sine / 1.6f);
        final Tessellator tess = Tessellator.func_178181_a();
        final BufferBuilder buffer = tess.func_178180_c();
        GlStateManager.func_179152_a(0.55f, 0.55f, 0.55f);
        GlStateManager.func_179137_b(-0.5, 0.47, 0.061);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(0.0, 1.0, 0.0).func_187315_a(0.0, 0.0).func_181675_d();
        buffer.func_181662_b(0.0, 0.0, 0.0).func_187315_a(0.0, 1.0).func_181675_d();
        buffer.func_181662_b(1.0, 0.0, 0.0).func_187315_a(1.0, 1.0).func_181675_d();
        buffer.func_181662_b(1.0, 1.0, 0.0).func_187315_a(1.0, 0.0).func_181675_d();
        tess.func_78381_a();
        GlStateManager.func_179137_b(0.0, 0.0, -0.12);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        buffer.func_181662_b(0.0, 1.0, 0.0).func_187315_a(0.0, 0.0).func_181675_d();
        buffer.func_181662_b(0.0, 0.0, 0.0).func_187315_a(0.0, 1.0).func_181675_d();
        buffer.func_181662_b(1.0, 0.0, 0.0).func_187315_a(1.0, 1.0).func_181675_d();
        buffer.func_181662_b(1.0, 1.0, 0.0).func_187315_a(1.0, 0.0).func_181675_d();
        tess.func_78381_a();
        GlStateManager.func_179084_k();
        GlStateManager.func_179145_e();
        GlStateManager.func_179121_F();
    }
    
    protected ResourceLocation getEntityTexture(final EntityDragonHeart entity) {
        return ResourceHelperDE.getResource("textures/items/components/dragon_heart.png");
    }
}
