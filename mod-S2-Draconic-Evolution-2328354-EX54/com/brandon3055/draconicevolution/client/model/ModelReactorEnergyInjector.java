// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.model;

import org.lwjgl.opengl.GL11;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelReactorEnergyInjector extends ModelBase
{
    public ModelRenderer BasePlate;
    public ModelRenderer shape14;
    public ModelRenderer coreSupports;
    public ModelRenderer element1;
    public ModelRenderer support1;
    public ModelRenderer element7;
    public ModelRenderer element6;
    public ModelRenderer element5;
    public ModelRenderer element8;
    public ModelRenderer element2;
    public ModelRenderer element3;
    public ModelRenderer element4;
    public ModelRenderer support2;
    public ModelRenderer support3;
    public ModelRenderer support4;
    public ModelRenderer connector1;
    public ModelRenderer connector2;
    public ModelRenderer connector3;
    public ModelRenderer connector4;
    public ModelRenderer connector5;
    public ModelRenderer connector6;
    public ModelRenderer connector7;
    public ModelRenderer support8;
    public ModelRenderer connector8;
    public ModelRenderer support5;
    public ModelRenderer support6;
    public ModelRenderer support7;
    
    public ModelReactorEnergyInjector() {
        this.field_78090_t = 64;
        this.field_78089_u = 32;
        (this.connector5 = new ModelRenderer((ModelBase)this, 4, 19)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.connector5.func_78790_a(-3.5f, 3.5f, -0.5f, 1, 1, 1, 0.0f);
        (this.support4 = new ModelRenderer((ModelBase)this, 6, 21)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.support4.func_78790_a(3.5f, 0.0f, -1.5f, 1, 7, 3, 0.0f);
        (this.support6 = new ModelRenderer((ModelBase)this, 2, 26)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.support6.func_78790_a(4.5f, 3.0f, -0.5f, 1, 4, 1, 0.0f);
        (this.element2 = new ModelRenderer((ModelBase)this, 0, 12)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.element2.func_78790_a(-1.0f, 2.5f, 2.0f, 2, 3, 1, 0.0f);
        this.setRotateAngle(this.element2, 0.0f, 1.5707964f, 0.0f);
        (this.element4 = new ModelRenderer((ModelBase)this, 0, 12)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.element4.func_78790_a(-1.0f, 2.5f, 2.0f, 2, 3, 1, 0.0f);
        this.setRotateAngle(this.element4, 0.0f, 3.1415927f, 0.0f);
        (this.element6 = new ModelRenderer((ModelBase)this, 0, 1)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.element6.func_78790_a(-1.0f, -3.0f, 1.9f, 2, 5, 1, 0.0f);
        this.setRotateAngle(this.element6, 0.0f, -1.5707964f, 0.0f);
        (this.connector2 = new ModelRenderer((ModelBase)this, 8, 19)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.connector2.func_78790_a(-4.5f, -1.0f, -0.5f, 2, 1, 1, 0.0f);
        (this.element5 = new ModelRenderer((ModelBase)this, 0, 1)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.element5.func_78790_a(-1.0f, -3.0f, 1.9f, 2, 5, 1, 0.0f);
        this.setRotateAngle(this.element5, 0.0f, 1.5707964f, 0.0f);
        (this.support7 = new ModelRenderer((ModelBase)this, 2, 26)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.support7.func_78790_a(-0.5f, 3.0f, -5.5f, 1, 4, 1, 0.0f);
        (this.connector8 = new ModelRenderer((ModelBase)this, 4, 19)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.connector8.func_78790_a(-0.5f, 3.5f, 2.5f, 1, 1, 1, 0.0f);
        (this.element7 = new ModelRenderer((ModelBase)this, 0, 1)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.element7.func_78790_a(-1.0f, -3.0f, 1.9f, 2, 5, 1, 0.0f);
        (this.support1 = new ModelRenderer((ModelBase)this, 42, 23)).func_78793_a(0.0f, -1.0f, 0.0f);
        this.support1.func_78790_a(-1.5f, 0.0f, 3.5f, 3, 7, 1, 0.0f);
        (this.connector7 = new ModelRenderer((ModelBase)this, 4, 19)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.connector7.func_78790_a(-0.5f, 3.5f, -3.5f, 1, 1, 1, 0.0f);
        (this.support5 = new ModelRenderer((ModelBase)this, 2, 26)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.support5.func_78790_a(-5.5f, 3.0f, -0.5f, 1, 4, 1, 0.0f);
        (this.support8 = new ModelRenderer((ModelBase)this, 2, 26)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.support8.func_78790_a(-0.5f, 3.0f, 4.5f, 1, 4, 1, 0.0f);
        (this.shape14 = new ModelRenderer((ModelBase)this, 0, 17)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.shape14.func_78790_a(-7.0f, 6.0f, -7.0f, 14, 1, 14, 0.0f);
        (this.BasePlate = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.BasePlate.func_78790_a(-8.0f, 7.0f, -8.0f, 16, 1, 16, 0.0f);
        (this.element8 = new ModelRenderer((ModelBase)this, 0, 1)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.element8.func_78790_a(-1.0f, -3.0f, 1.9f, 2, 5, 1, 0.0f);
        this.setRotateAngle(this.element8, 0.0f, 3.1415927f, 0.0f);
        (this.element1 = new ModelRenderer((ModelBase)this, 0, 12)).func_78793_a(0.0f, -1.0f, 0.0f);
        this.element1.func_78790_a(-1.0f, 2.5f, 2.0f, 2, 3, 1, 0.0f);
        (this.connector4 = new ModelRenderer((ModelBase)this, 3, 21)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.connector4.func_78790_a(-0.5f, -1.0f, -4.5f, 1, 1, 2, 0.0f);
        (this.connector6 = new ModelRenderer((ModelBase)this, 4, 19)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.connector6.func_78790_a(2.5f, 3.5f, -0.5f, 1, 1, 1, 0.0f);
        (this.support2 = new ModelRenderer((ModelBase)this, 42, 23)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.support2.func_78790_a(-1.5f, 0.0f, -4.5f, 3, 7, 1, 0.0f);
        (this.support3 = new ModelRenderer((ModelBase)this, 6, 21)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.support3.func_78790_a(-4.5f, 0.0f, -1.5f, 1, 7, 3, 0.0f);
        (this.connector3 = new ModelRenderer((ModelBase)this, 3, 21)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.connector3.func_78790_a(-0.5f, -1.0f, 2.5f, 1, 1, 2, 0.0f);
        (this.element3 = new ModelRenderer((ModelBase)this, 0, 12)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.element3.func_78790_a(-1.0f, 2.5f, 2.0f, 2, 3, 1, 0.0f);
        this.setRotateAngle(this.element3, 0.0f, -1.5707964f, 0.0f);
        (this.connector1 = new ModelRenderer((ModelBase)this, 8, 19)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.connector1.func_78790_a(2.5f, -1.0f, -0.5f, 2, 1, 1, 0.0f);
        (this.coreSupports = new ModelRenderer((ModelBase)this, 42, 17)).func_78793_a(0.0f, -1.0f, 0.0f);
        this.coreSupports.func_78790_a(-2.5f, 6.0f, -2.5f, 5, 1, 5, 0.0f);
        this.support1.func_78792_a(this.connector5);
        this.support1.func_78792_a(this.support4);
        this.support1.func_78792_a(this.support6);
        this.element1.func_78792_a(this.element2);
        this.element1.func_78792_a(this.element4);
        this.element1.func_78792_a(this.element6);
        this.support1.func_78792_a(this.connector2);
        this.element1.func_78792_a(this.element5);
        this.support1.func_78792_a(this.support7);
        this.support1.func_78792_a(this.connector8);
        this.element1.func_78792_a(this.element7);
        this.support1.func_78792_a(this.connector7);
        this.support1.func_78792_a(this.support5);
        this.support1.func_78792_a(this.support8);
        this.BasePlate.func_78792_a(this.shape14);
        this.element1.func_78792_a(this.element8);
        this.support1.func_78792_a(this.connector4);
        this.support1.func_78792_a(this.connector6);
        this.support1.func_78792_a(this.support2);
        this.support1.func_78792_a(this.support3);
        this.support1.func_78792_a(this.connector3);
        this.element1.func_78792_a(this.element3);
        this.support1.func_78792_a(this.connector1);
    }
    
    public void func_78088_a(final Entity entity, final float brightness, final float invRender, final float f2, final float f3, final float f4, final float f5) {
        GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
        this.support1.func_78785_a(f5);
        this.BasePlate.func_78785_a(f5);
        final float lastBrightnessX = OpenGlHelper.lastBrightnessX;
        final float lastBrightnessY = OpenGlHelper.lastBrightnessY;
        final float b = brightness * 200.0f;
        final float colour = Math.min(2.0f, brightness * 2.0f + 0.5f);
        if (brightness > 0.0f && invRender == 0.0f) {
            GL11.glDisable(2896);
        }
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, Math.min(200.0f, lastBrightnessX + b), Math.min(200.0f, lastBrightnessY + b));
        GL11.glColor4f(colour, colour, colour, 1.0f);
        this.element1.func_78785_a(f5);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, lastBrightnessX, lastBrightnessY);
        if (brightness > 0.0f && invRender == 0.0f) {
            GL11.glEnable(2896);
        }
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}
