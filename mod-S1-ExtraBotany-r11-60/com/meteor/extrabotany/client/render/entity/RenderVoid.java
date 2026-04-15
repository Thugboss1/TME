// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import com.meteor.extrabotany.client.model.ModelVoid;
import com.meteor.extrabotany.common.entity.gaia.EntityVoid;
import net.minecraft.client.renderer.entity.Render;

public class RenderVoid extends Render<EntityVoid>
{
    private final ModelVoid model;
    
    public RenderVoid(final RenderManager renderManagerIn) {
        super(renderManagerIn);
        this.model = new ModelVoid();
    }
    
    public void doRender(final EntityVoid entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179137_b(x + 0.5, y + 2.0, z - 0.5);
        final ResourceLocation r = new ResourceLocation("extrabotany:textures/model/void.png");
        Minecraft.func_71410_x().field_71446_o.func_110577_a(r);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179141_d();
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        GlStateManager.func_179131_c(1.0f, 0.55f, 0.02f, 0.3f);
        this.model.render();
        GlStateManager.func_179084_k();
        GlStateManager.func_179118_c();
        GlStateManager.func_179121_F();
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        GlStateManager.func_179091_B();
        GlStateManager.func_179121_F();
        super.func_76986_a((Entity)entity, x, y, z, entityYaw, partialTicks);
    }
    
    protected ResourceLocation getEntityTexture(final EntityVoid entity) {
        return new ResourceLocation("extrabotany:textures/model/void.png");
    }
}
