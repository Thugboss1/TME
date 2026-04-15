// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render.entity.gaia;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.model.ModelSkeletonHead;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.meteor.extrabotany.common.entity.gaia.EntitySkullMinion;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderSkullMinion extends Render<EntitySkullMinion>
{
    private static final ResourceLocation SKULL_TEXTURES;
    private static final ResourceLocation SKULL_TEXTURES2;
    private static final ResourceLocation SKULL_TEXTURES3;
    private static final ResourceLocation SKULL_TEXTURES4;
    private static final ModelSkeletonHead skeletonHeadModel;
    
    public RenderSkullMinion(final RenderManager renderManagerIn) {
        super(renderManagerIn);
    }
    
    private float getRenderYaw(final float p_82400_1_, final float p_82400_2_, final float p_82400_3_) {
        float f;
        for (f = p_82400_2_ - p_82400_1_; f < -180.0f; f += 360.0f) {}
        while (f >= 180.0f) {
            f -= 360.0f;
        }
        return p_82400_1_ + p_82400_3_ * f;
    }
    
    public void doRender(final EntitySkullMinion entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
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
        RenderSkullMinion.skeletonHeadModel.func_78088_a((Entity)entity, 0.0f, 0.0f, 0.0f, f, f2, 0.0625f);
        if (this.field_188301_f) {
            GlStateManager.func_187417_n();
            GlStateManager.func_179119_h();
        }
        GlStateManager.func_179121_F();
        super.func_76986_a((Entity)entity, x, y, z, entityYaw, partialTicks);
    }
    
    protected ResourceLocation getEntityTexture(final EntitySkullMinion entity) {
        switch (entity.getType()) {
            case 0: {
                return RenderSkullMinion.SKULL_TEXTURES;
            }
            case 1: {
                return RenderSkullMinion.SKULL_TEXTURES2;
            }
            case 2: {
                return RenderSkullMinion.SKULL_TEXTURES3;
            }
            case 3: {
                return RenderSkullMinion.SKULL_TEXTURES4;
            }
            default: {
                return RenderSkullMinion.SKULL_TEXTURES;
            }
        }
    }
    
    static {
        SKULL_TEXTURES = new ResourceLocation("extrabotany:textures/entity/skullminion1.png");
        SKULL_TEXTURES2 = new ResourceLocation("extrabotany:textures/entity/skullminion2.png");
        SKULL_TEXTURES3 = new ResourceLocation("extrabotany:textures/entity/skullminion3.png");
        SKULL_TEXTURES4 = new ResourceLocation("extrabotany:textures/entity/skullminion4.png");
        skeletonHeadModel = new ModelSkeletonHead();
    }
}
