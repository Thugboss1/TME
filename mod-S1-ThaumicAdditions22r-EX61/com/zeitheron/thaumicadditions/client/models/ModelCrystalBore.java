// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.models;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelCrystalBore extends ModelBase
{
    public ModelRenderer shape1;
    public ModelRenderer shape2;
    public ModelRenderer rotational;
    public ModelRenderer shape4;
    public ModelRenderer shape5;
    public ModelRenderer shape6;
    
    public ModelCrystalBore() {
        this.field_78090_t = 128;
        this.field_78089_u = 64;
        (this.shape4 = new ModelRenderer((ModelBase)this, 91, 11)).func_78793_a(1.5f, -4.0f, 1.5f);
        this.shape4.func_78790_a(0.0f, 0.0f, 0.0f, 5, 4, 5, 0.0f);
        (this.shape6 = new ModelRenderer((ModelBase)this, 12, 0)).func_78793_a(1.0f, -3.0f, 1.0f);
        this.shape6.func_78790_a(0.0f, 0.0f, 0.0f, 1, 3, 1, 0.0f);
        (this.rotational = new ModelRenderer((ModelBase)this, 84, 0)).func_78793_a(-4.0f, 15.0f, -4.0f);
        this.rotational.func_78790_a(0.0f, 0.0f, 0.0f, 8, 3, 8, 0.0f);
        (this.shape1 = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(-8.0f, 22.0f, -8.0f);
        this.shape1.func_78790_a(0.0f, 0.0f, 0.0f, 16, 2, 16, 0.0f);
        (this.shape5 = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(1.0f, -2.0f, 1.0f);
        this.shape5.func_78790_a(0.0f, 0.0f, 0.0f, 3, 2, 3, 0.0f);
        (this.shape2 = new ModelRenderer((ModelBase)this, 48, 0)).func_78793_a(-6.0f, 18.0f, -6.0f);
        this.shape2.func_78790_a(0.0f, 0.0f, 0.0f, 12, 4, 12, 0.0f);
        this.rotational.func_78792_a(this.shape4);
        this.shape5.func_78792_a(this.shape6);
        this.shape4.func_78792_a(this.shape5);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float scale) {
        this.rotational.func_78785_a(scale);
        this.shape1.func_78785_a(scale);
        this.shape2.func_78785_a(scale);
    }
    
    public void render(final float angle) {
        this.shape1.func_78785_a(0.0625f);
        this.shape2.func_78785_a(0.0625f);
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(angle, 0.0f, 1.0f, 0.0f);
        this.rotational.func_78785_a(0.0625f);
        GlStateManager.func_179121_F();
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}
