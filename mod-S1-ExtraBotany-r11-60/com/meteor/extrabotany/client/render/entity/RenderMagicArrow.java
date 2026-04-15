// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render.entity;

import net.minecraft.entity.Entity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import com.meteor.extrabotany.client.model.ModelDragonCopy;
import com.meteor.extrabotany.common.entity.EntityMagicArrow;
import net.minecraft.client.renderer.entity.Render;

public class RenderMagicArrow extends Render<EntityMagicArrow>
{
    private static final ModelDragonCopy model;
    private static final ResourceLocation DRAGON_TEXTURES;
    
    public RenderMagicArrow(final RenderManager renderManager) {
        super(renderManager);
    }
    
    public void doRender(@Nonnull final EntityMagicArrow arrow, final double d0, final double d1, final double d2, final float par8, final float par9) {
        if (arrow.field_71093_bK == 1) {
            GlStateManager.func_179094_E();
            GlStateManager.func_179091_B();
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            GlStateManager.func_179137_b(d0, d1, d2);
            GlStateManager.func_179109_b(0.5f, 1.5f, 0.5f);
            GlStateManager.func_179109_b(0.0f, -1.0f, 0.0f);
            GlStateManager.func_179109_b(0.0f, 1.0f, 0.0f);
            Minecraft.func_71410_x().field_71446_o.func_110577_a(RenderMagicArrow.DRAGON_TEXTURES);
            GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
            RenderMagicArrow.model.render(arrow, arrow.field_70177_z, arrow.field_70125_A, 0.05f);
            GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
            GlStateManager.func_179152_a(1.0f, -1.0f, -1.0f);
            GlStateManager.func_179091_B();
            GlStateManager.func_179121_F();
        }
    }
    
    protected ResourceLocation getEntityTexture(final EntityMagicArrow entity) {
        return RenderMagicArrow.DRAGON_TEXTURES;
    }
    
    static {
        model = new ModelDragonCopy(0.0f);
        DRAGON_TEXTURES = new ResourceLocation("textures/entity/enderdragon/dragon.png");
    }
}
