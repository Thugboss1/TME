// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render.entity.gaia;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import com.meteor.extrabotany.client.model.ModelSubspaceSpear;
import com.meteor.extrabotany.common.entity.gaia.EntitySubspaceLance;
import net.minecraft.client.renderer.entity.Render;

public class RenderSubspaceLance extends Render<EntitySubspaceLance>
{
    private static final ModelSubspaceSpear model;
    private static final ResourceLocation SPEAR_TEXTURES;
    
    public RenderSubspaceLance(final RenderManager renderManager) {
        super(renderManager);
    }
    
    public void doRender(@Nonnull final EntitySubspaceLance weapon, final double d0, final double d1, final double d2, final float par8, final float par9) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179091_B();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0f, 240.0f);
        GlStateManager.func_179140_f();
        GlStateManager.func_179137_b(d0, d1, d2);
        GlStateManager.func_179109_b(0.5f, 1.5f, 0.5f);
        GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
        GlStateManager.func_179109_b(0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(weapon.getRotation(), 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179114_b(weapon.getPitch(), 1.0f, 0.0f, 0.0f);
        Minecraft.func_71410_x().field_71446_o.func_110577_a(RenderSubspaceLance.SPEAR_TEXTURES);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        RenderSubspaceLance.model.render(0.07f);
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
        GlStateManager.func_179091_B();
        GlStateManager.func_179145_e();
        GlStateManager.func_179121_F();
    }
    
    @Nonnull
    protected ResourceLocation getEntityTexture(@Nonnull final EntitySubspaceLance entity) {
        return TextureMap.field_110575_b;
    }
    
    static {
        model = new ModelSubspaceSpear();
        SPEAR_TEXTURES = new ResourceLocation("extrabotany", "textures/entity/spearsubspace.png");
    }
}
