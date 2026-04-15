// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.model;

import net.minecraft.util.math.MathHelper;
import com.meteor.extrabotany.common.entity.gaia.EntityVoidHerrscher;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBiped;

public class ModelVoidHerrscher extends ModelBiped
{
    ModelRenderer winga;
    ModelRenderer wingb;
    public ModelRenderer bipedLeftArmwear;
    public ModelRenderer bipedRightArmwear;
    public ModelRenderer bipedLeftLegwear;
    public ModelRenderer bipedRightLegwear;
    public ModelRenderer bipedBodyWear;
    private final ModelRenderer bipedCape;
    private final ModelRenderer bipedDeadmau5Head;
    ModelRenderer Shield1;
    ModelRenderer Shield2;
    ModelRenderer Shield3;
    
    public ModelVoidHerrscher(final float modelSize) {
        super(modelSize, 0.0f, 128, 128);
        (this.bipedDeadmau5Head = new ModelRenderer((ModelBase)this, 24, 0)).func_78790_a(-3.0f, -6.0f, -1.0f, 6, 6, 1, modelSize);
        (this.bipedCape = new ModelRenderer((ModelBase)this, 0, 0)).func_78787_b(64, 32);
        this.bipedCape.func_78790_a(-5.0f, 0.0f, -1.0f, 10, 16, 1, modelSize);
        (this.field_178724_i = new ModelRenderer((ModelBase)this, 32, 48)).func_78790_a(-1.0f, -2.0f, -2.0f, 4, 12, 4, modelSize);
        this.field_178724_i.func_78793_a(5.0f, 2.0f, 0.0f);
        (this.bipedLeftArmwear = new ModelRenderer((ModelBase)this, 48, 48)).func_78790_a(-1.0f, -2.0f, -2.0f, 4, 12, 4, modelSize + 0.25f);
        this.bipedLeftArmwear.func_78793_a(5.0f, 2.0f, 0.0f);
        (this.bipedRightArmwear = new ModelRenderer((ModelBase)this, 40, 32)).func_78790_a(-3.0f, -2.0f, -2.0f, 4, 12, 4, modelSize + 0.25f);
        this.bipedRightArmwear.func_78793_a(-5.0f, 2.0f, 10.0f);
        (this.field_178722_k = new ModelRenderer((ModelBase)this, 16, 48)).func_78790_a(-2.0f, 0.0f, -2.0f, 4, 12, 4, modelSize);
        this.field_178722_k.func_78793_a(1.9f, 12.0f, 0.0f);
        (this.bipedLeftLegwear = new ModelRenderer((ModelBase)this, 0, 48)).func_78790_a(-2.0f, 0.0f, -2.0f, 4, 12, 4, modelSize + 0.25f);
        this.bipedLeftLegwear.func_78793_a(1.9f, 12.0f, 0.0f);
        (this.bipedRightLegwear = new ModelRenderer((ModelBase)this, 0, 32)).func_78790_a(-2.0f, 0.0f, -2.0f, 4, 12, 4, modelSize + 0.25f);
        this.bipedRightLegwear.func_78793_a(-1.9f, 12.0f, 0.0f);
        (this.bipedBodyWear = new ModelRenderer((ModelBase)this, 16, 32)).func_78790_a(-4.0f, 0.0f, -2.0f, 8, 12, 4, modelSize + 0.25f);
        this.bipedBodyWear.func_78793_a(0.0f, 0.0f, 0.0f);
        (this.winga = new ModelRenderer((ModelBase)this, 0, 64)).func_78789_a(0.0f, 0.0f, 0.0f, 26, 32, 0);
        this.winga.func_78793_a(-30.0f, -11.0f, 5.0f);
        this.winga.func_78787_b(128, 128);
        this.winga.field_78809_i = true;
        this.setRotation(this.winga, 0.0f, 0.0f, -0.1745329f);
        (this.wingb = new ModelRenderer((ModelBase)this, 52, 64)).func_78789_a(0.0f, 0.0f, 0.0f, 26, 32, 0);
        this.wingb.func_78793_a(4.0f, -15.8f, 5.0f);
        this.wingb.func_78787_b(128, 128);
        this.wingb.field_78809_i = true;
        this.setRotation(this.wingb, 0.0f, 0.0f, 0.1745329f);
        (this.Shield1 = new ModelRenderer((ModelBase)this, 0, 113)).func_78789_a(-6.0f, -1.0f, 9.0f, 12, 11, 0);
        this.Shield1.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Shield1.func_78787_b(128, 128);
        this.Shield1.field_78809_i = true;
        this.setRotation(this.Shield1, 0.0f, 0.0f, 0.0f);
        (this.Shield2 = new ModelRenderer((ModelBase)this, 0, 113)).func_78789_a(-6.0f, -1.0f, 9.0f, 12, 11, 0);
        this.Shield2.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Shield2.func_78787_b(128, 128);
        this.Shield2.field_78809_i = true;
        this.setRotation(this.Shield2, 0.0f, 2.094395f, 0.0f);
        (this.Shield3 = new ModelRenderer((ModelBase)this, 0, 113)).func_78789_a(-6.0f, -1.0f, 9.0f, 12, 11, 0);
        this.Shield3.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Shield3.func_78787_b(128, 128);
        this.Shield3.field_78809_i = true;
        this.setRotation(this.Shield1, 0.0f, -2.094395f, 0.0f);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float scale) {
        super.func_78088_a(entity, f, f1, f2, f3, f4, scale);
        GlStateManager.func_179094_E();
        if (entity.func_70093_af()) {
            GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
        }
        this.bipedLeftLegwear.func_78785_a(scale);
        this.bipedRightLegwear.func_78785_a(scale);
        this.bipedLeftArmwear.func_78785_a(scale);
        this.bipedRightArmwear.func_78785_a(scale);
        this.bipedBodyWear.func_78785_a(scale);
        GlStateManager.func_179121_F();
        this.func_78087_a(f, f1, f2, f3, f4, scale, entity);
        if (((EntityVoidHerrscher)entity).getRankII()) {
            this.winga.func_78785_a(scale);
            this.wingb.func_78785_a(scale);
        }
        if (((EntityVoidHerrscher)entity).getShields() > 2) {
            this.Shield3.func_78785_a(scale);
        }
        if (((EntityVoidHerrscher)entity).getShields() > 1) {
            this.Shield2.func_78785_a(scale);
        }
        if (((EntityVoidHerrscher)entity).getShields() > 0) {
            this.Shield1.func_78785_a(scale);
        }
    }
    
    public void func_78087_a(final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scaleFactor, final Entity entityIn) {
        super.func_78087_a(limbSwing, limbSwingAmount, ageInTicks, netHeadYaw, headPitch, scaleFactor, entityIn);
        func_178685_a(this.field_178722_k, this.bipedLeftLegwear);
        func_178685_a(this.field_178721_j, this.bipedRightLegwear);
        func_178685_a(this.field_178724_i, this.bipedLeftArmwear);
        func_178685_a(this.field_178723_h, this.bipedRightArmwear);
        func_178685_a(this.field_78115_e, this.bipedBodyWear);
        if (entityIn.func_70093_af()) {
            this.bipedCape.field_78797_d = 2.0f;
        }
        else {
            this.bipedCape.field_78797_d = 0.0f;
        }
        this.Shield1.field_78796_g = (float)(MathHelper.func_76126_a(ageInTicks * 0.1f) + 6.283185307179586 / ((EntityVoidHerrscher)entityIn).getShields() * 1.0);
        this.Shield2.field_78796_g = (float)(MathHelper.func_76126_a(ageInTicks * 0.1f) + 6.283185307179586 / ((EntityVoidHerrscher)entityIn).getShields() * 2.0);
        this.Shield3.field_78796_g = (float)(MathHelper.func_76126_a(ageInTicks * 0.1f) + 6.283185307179586 / ((EntityVoidHerrscher)entityIn).getShields() * 3.0);
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
