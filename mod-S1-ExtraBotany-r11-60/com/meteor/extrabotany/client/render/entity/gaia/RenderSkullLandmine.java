// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render.entity.gaia;

import com.meteor.extrabotany.client.ClientProxy;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.model.ModelSkeletonHead;
import net.minecraft.util.ResourceLocation;
import com.meteor.extrabotany.common.entity.gaia.EntitySkullLandmine;
import net.minecraft.client.renderer.entity.Render;

public class RenderSkullLandmine extends Render<EntitySkullLandmine>
{
    private static final ResourceLocation SKULL_TEXTURES;
    private static final ResourceLocation SKULL_TEXTURES2;
    private static final ResourceLocation SKULL_TEXTURES3;
    private final ModelSkeletonHead skeletonHeadModel;
    
    public RenderSkullLandmine(final RenderManager renderManagerIn) {
        super(renderManagerIn);
        this.skeletonHeadModel = new ModelSkeletonHead();
    }
    
    private float getRenderYaw(final float p_82400_1_, final float p_82400_2_, final float p_82400_3_) {
        float f;
        for (f = p_82400_2_ - p_82400_1_; f < -180.0f; f += 360.0f) {}
        while (f >= 180.0f) {
            f -= 360.0f;
        }
        return p_82400_1_ + p_82400_3_ * f;
    }
    
    public void doRender(final EntitySkullLandmine entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179129_p();
        final float f = this.getRenderYaw(entity.field_70126_B, entity.field_70177_z, partialTicks);
        final float f2 = entity.field_70127_C + (entity.field_70125_A - entity.field_70127_C) * partialTicks;
        GlStateManager.func_179109_b((float)x, (float)y, (float)z);
        final float f3 = 0.0625f;
        GlStateManager.func_179091_B();
        GlStateManager.func_179152_a(-1.0f, -1.0f, 1.0f);
        GlStateManager.func_179141_d();
        this.func_180548_c((Entity)entity);
        if (this.field_188301_f) {
            GlStateManager.func_179142_g();
            GlStateManager.func_187431_e(this.func_188298_c((Entity)entity));
        }
        this.skeletonHeadModel.func_78088_a((Entity)entity, 0.0f, 0.0f, 0.0f, f, f2, 0.0625f);
        if (this.field_188301_f) {
            GlStateManager.func_187417_n();
            GlStateManager.func_179119_h();
        }
        GlStateManager.func_179121_F();
        super.func_76986_a((Entity)entity, x, y, z, entityYaw, partialTicks);
    }
    
    protected ResourceLocation getEntityTexture(final EntitySkullLandmine entity) {
        return (entity.getType() == 2) ? (ClientProxy.halloween ? new ResourceLocation("extrabotany:textures/entity/skullmissile_pumpkin.png") : RenderSkullLandmine.SKULL_TEXTURES3) : ((entity.getType() == 1) ? RenderSkullLandmine.SKULL_TEXTURES2 : RenderSkullLandmine.SKULL_TEXTURES);
    }
    
    static {
        SKULL_TEXTURES = new ResourceLocation("extrabotany:textures/entity/skulllandmine.png");
        SKULL_TEXTURES2 = new ResourceLocation("extrabotany:textures/entity/skulllandmine2.png");
        SKULL_TEXTURES3 = new ResourceLocation("extrabotany:textures/entity/skulllandmine3.png");
    }
}
