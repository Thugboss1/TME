// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render.entity;

import net.minecraft.client.model.IMultipassModel;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.GlStateManager;
import com.meteor.extrabotany.client.model.ModelBoatCopy;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.client.model.ModelBase;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.meteor.extrabotany.common.entity.EntityFlyingBoat;
import net.minecraft.client.renderer.entity.Render;

@SideOnly(Side.CLIENT)
public class RenderFlyingBoat extends Render<EntityFlyingBoat>
{
    private static final ResourceLocation[] BOAT_TEXTURES;
    protected ModelBase modelBoat;
    
    public RenderFlyingBoat(final RenderManager renderManagerIn) {
        super(renderManagerIn);
        this.modelBoat = new ModelBoatCopy();
        this.field_76989_e = 0.5f;
    }
    
    public void doRender(final EntityFlyingBoat entity, final double x, final double y, final double z, final float entityYaw, final float partialTicks) {
        GlStateManager.func_179094_E();
        this.setupTranslation(x, y, z);
        this.setupRotation(entity, entityYaw, partialTicks);
        this.func_180548_c((Entity)entity);
        if (this.field_188301_f) {
            GlStateManager.func_179142_g();
            GlStateManager.func_187431_e(this.func_188298_c((Entity)entity));
        }
        this.modelBoat.func_78088_a((Entity)entity, partialTicks, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f);
        if (this.field_188301_f) {
            GlStateManager.func_187417_n();
            GlStateManager.func_179119_h();
        }
        GlStateManager.func_179121_F();
        super.func_76986_a((Entity)entity, x, y, z, entityYaw, partialTicks);
    }
    
    public void setupRotation(final EntityFlyingBoat p_188311_1_, final float p_188311_2_, final float p_188311_3_) {
        GlStateManager.func_179114_b(180.0f - p_188311_2_, 0.0f, 1.0f, 0.0f);
        final float f = p_188311_1_.getTimeSinceHit() - p_188311_3_;
        float f2 = p_188311_1_.getDamageTaken() - p_188311_3_;
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f > 0.0f) {
            GlStateManager.func_179114_b(MathHelper.func_76126_a(f) * f * f2 / 10.0f * p_188311_1_.getForwardDirection(), 1.0f, 0.0f, 0.0f);
        }
        GlStateManager.func_179152_a(-1.0f, -1.0f, 1.0f);
    }
    
    public void setupTranslation(final double p_188309_1_, final double p_188309_3_, final double p_188309_5_) {
        GlStateManager.func_179109_b((float)p_188309_1_, (float)p_188309_3_ + 0.375f, (float)p_188309_5_);
    }
    
    protected ResourceLocation getEntityTexture(final EntityFlyingBoat entity) {
        return RenderFlyingBoat.BOAT_TEXTURES[entity.getRaftType().getMetadata()];
    }
    
    public boolean func_188295_H_() {
        return true;
    }
    
    public void renderMultipass(final EntityFlyingBoat p_188300_1_, final double p_188300_2_, final double p_188300_4_, final double p_188300_6_, final float p_188300_8_, final float p_188300_9_) {
        GlStateManager.func_179094_E();
        this.setupTranslation(p_188300_2_, p_188300_4_, p_188300_6_);
        this.setupRotation(p_188300_1_, p_188300_8_, p_188300_9_);
        this.func_180548_c((Entity)p_188300_1_);
        ((IMultipassModel)this.modelBoat).func_187054_b((Entity)p_188300_1_, p_188300_9_, 0.0f, -0.1f, 0.0f, 0.0f, 0.0625f);
        GlStateManager.func_179121_F();
    }
    
    static {
        BOAT_TEXTURES = new ResourceLocation[] { new ResourceLocation("extrabotany", "textures/entity/boat/boat_flying_manasteel.png"), new ResourceLocation("extrabotany", "textures/entity/boat/boat_flying.png"), new ResourceLocation("extrabotany", "textures/entity/boat/boat_flying_terrasteel.png") };
    }
}
