// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.model;

import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.Minecraft;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import com.brandon3055.draconicevolution.client.render.entity.ModelBoxFace;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelContributorWings extends ModelBase
{
    public ModelRenderer rightBaseStem;
    public ModelRenderer leftBaseStem;
    public ModelRenderer rightOuterStem;
    public ModelRenderer rightWingInner;
    public ModelRenderer rightWingOuter;
    public ModelRenderer leftOuterStem;
    public ModelRenderer leftWingInner;
    public ModelRenderer leftWingOuter;
    public RenderPlayer renderPlayer;
    
    public ModelContributorWings() {
        this.renderPlayer = null;
        this.field_78090_t = 32;
        this.field_78089_u = 32;
        this.leftWingOuter = new ModelRenderer((ModelBase)this, 0, 18);
        this.leftWingOuter.field_78809_i = true;
        this.leftWingOuter.func_78793_a(0.5f, 0.0f, 0.0f);
        this.leftWingOuter.field_78804_l.add(new ModelBoxFace(this.leftWingOuter, this.leftWingOuter.field_78803_o, this.leftWingOuter.field_78813_p, -0.5f, 0.5f, 0.0f, 15, 14, 0, 5));
        (this.rightOuterStem = new ModelRenderer((ModelBase)this, 0, 2)).func_78793_a(-12.5f, 0.0f, 0.0f);
        this.rightOuterStem.func_78790_a(-15.0f, -0.5f, -0.5f, 15, 1, 1, 0.0f);
        this.setRotateAngle(this.rightOuterStem, 0.0f, -0.61086524f, 0.0f);
        (this.leftWingInner = new ModelRenderer((ModelBase)this, 0, 4)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.leftWingInner.field_78804_l.add(new ModelBoxFace(this.leftWingInner, this.leftWingInner.field_78803_o, this.leftWingInner.field_78813_p, -0.5f, 0.5f, 0.0f, 13, 14, 0, 4));
        this.rightWingInner = new ModelRenderer((ModelBase)this, 0, 4);
        this.rightWingInner.field_78809_i = true;
        this.rightWingInner.func_78793_a(0.0f, 0.0f, 0.0f);
        this.rightWingInner.field_78804_l.add(new ModelBoxFace(this.rightWingInner, this.rightWingInner.field_78803_o, this.rightWingInner.field_78813_p, -12.5f, 0.5f, 0.0f, 13, 14, 0, 4));
        (this.rightWingOuter = new ModelRenderer((ModelBase)this, 0, 18)).func_78793_a(-0.5f, 0.0f, 0.0f);
        this.rightWingOuter.field_78804_l.add(new ModelBoxFace(this.rightWingOuter, this.rightWingOuter.field_78803_o, this.rightWingOuter.field_78813_p, -14.5f, 0.5f, 0.0f, 15, 14, 0, 5));
        (this.leftBaseStem = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.5f, 1.0f, 2.0f);
        this.leftBaseStem.func_78790_a(-0.5f, -0.5f, -0.5f, 13, 1, 1, 0.0f);
        this.setRotateAngle(this.leftBaseStem, 0.0f, -0.34906584f, 0.0f);
        (this.leftOuterStem = new ModelRenderer((ModelBase)this, 0, 2)).func_78793_a(12.5f, 0.0f, 0.0f);
        this.leftOuterStem.func_78790_a(0.0f, -0.5f, -0.5f, 15, 1, 1, 0.0f);
        this.setRotateAngle(this.leftOuterStem, 0.0f, 0.61086524f, 0.0f);
        (this.rightBaseStem = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(-0.5f, 1.0f, 2.0f);
        this.rightBaseStem.func_78790_a(-12.5f, -0.5f, -0.5f, 13, 1, 1, 0.0f);
        this.setRotateAngle(this.rightBaseStem, 0.0f, 0.34906584f, 0.0f);
        this.leftOuterStem.func_78792_a(this.leftWingOuter);
        this.rightBaseStem.func_78792_a(this.rightOuterStem);
        this.leftBaseStem.func_78792_a(this.leftWingInner);
        this.rightBaseStem.func_78792_a(this.rightWingInner);
        this.rightOuterStem.func_78792_a(this.rightWingOuter);
        this.leftBaseStem.func_78792_a(this.leftOuterStem);
    }
    
    public void func_78088_a(final Entity entity, final float limbSwing, final float limbSwingAmount, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        GlStateManager.func_179101_C();
        GlStateManager.func_179129_p();
        final float baseRot = 0.45906585f;
        final float outerRot = 0.61086524f;
        float animation = (float)Math.sin((ClientEventHandler.elapsedTicks + Minecraft.func_71410_x().func_184121_ak()) / 40.0f) * 0.5f;
        if (entity instanceof EntityLivingBase && ((EntityLivingBase)entity).func_184613_cA()) {
            float f4 = 1.0f;
            if (entity.field_70181_x < 0.0) {
                final Vec3d vec3d = new Vec3d(entity.field_70159_w, entity.field_70181_x, entity.field_70179_y).func_72432_b();
                f4 = 1.0f - (float)Math.pow(-vec3d.field_72448_b, 1.5);
            }
            float f5 = 0.0f;
            f5 = f4 * 1.5707964f + (1.0f - f4) * f5;
            animation = -3.0f + f5 * 2.0f;
        }
        if (entity.func_70093_af()) {
            this.leftBaseStem.field_78795_f = 0.5f;
            this.rightBaseStem.field_78795_f = 0.5f;
        }
        else {
            this.leftBaseStem.field_78795_f = 0.0f;
            this.rightBaseStem.field_78795_f = 0.0f;
        }
        this.leftBaseStem.field_78796_g = -baseRot + animation * 0.15f;
        this.leftOuterStem.field_78796_g = outerRot + animation * 0.3f;
        this.rightBaseStem.field_78796_g = baseRot - animation * 0.15f;
        this.rightOuterStem.field_78796_g = -outerRot - animation * 0.3f;
        this.leftBaseStem.func_78785_a(scale);
        this.rightBaseStem.func_78785_a(scale);
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}
