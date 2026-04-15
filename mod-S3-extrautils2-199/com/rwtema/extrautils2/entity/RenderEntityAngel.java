// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.math.MathHelper;
import java.util.Random;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.entity.RenderGhast;

public class RenderEntityAngel extends RenderGhast
{
    private static final ResourceLocation GHAST_TEXTURES;
    private static final ResourceLocation GHAST_SHOOTING_TEXTURES;
    
    public RenderEntityAngel(final RenderManager renderManagerIn) {
        super(renderManagerIn);
    }
    
    protected ResourceLocation func_110775_a(final EntityGhast entity) {
        return entity.func_110182_bF() ? RenderEntityAngel.GHAST_SHOOTING_TEXTURES : RenderEntityAngel.GHAST_TEXTURES;
    }
    
    static {
        GHAST_TEXTURES = new ResourceLocation("textures/entity/ghast/ghast.png");
        GHAST_SHOOTING_TEXTURES = new ResourceLocation("textures/entity/ghast/ghast_shooting.png");
    }
    
    public static class ModelAngel extends ModelBase
    {
        ModelRenderer body;
        ModelRenderer[] tentacles;
        
        public ModelAngel() {
            this.tentacles = new ModelRenderer[9];
            final int i = -16;
            (this.body = new ModelRenderer((ModelBase)this, 0, 0).func_78787_b(128, 64)).func_78789_a(-16.0f, -16.0f, -16.0f, 32, 32, 32);
            final ModelRenderer body = this.body;
            body.field_78797_d += 16.0f;
            final Random random = new Random(1660L);
            for (int j = 0; j < this.tentacles.length; ++j) {
                this.tentacles[j] = new ModelRenderer((ModelBase)this, 0, 0).func_78787_b(128, 64);
                final float f = ((j % 3 - j / 3 % 2 * 0.5f + 0.25f) / 2.0f * 2.0f - 1.0f) * 5.0f;
                final float f2 = (j / 3 / 2.0f * 2.0f - 1.0f) * 5.0f;
                final int k = random.nextInt(7) + 8;
                this.tentacles[j].func_78789_a(-2.0f, 0.0f, -2.0f, 4, k * 2, 4);
                this.tentacles[j].field_78800_c = f * 2.0f;
                this.tentacles[j].field_78798_e = f2 * 2.0f;
                this.tentacles[j].field_78797_d = 30.0f;
            }
        }
        
        public void func_78087_a(final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scaleFactor, final Entity entityIn) {
            for (int i = 0; i < this.tentacles.length; ++i) {
                this.tentacles[i].field_78795_f = 0.2f * MathHelper.func_76126_a(ageInTicks * 0.3f + i) + 0.4f;
            }
        }
        
        public void func_78088_a(final Entity entityIn, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
            this.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scale, entityIn);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(0.0f, 0.6f, 0.0f);
            this.body.func_78785_a(scale);
            for (final ModelRenderer modelrenderer : this.tentacles) {
                modelrenderer.func_78785_a(scale);
            }
            GlStateManager.func_179121_F();
        }
    }
}
