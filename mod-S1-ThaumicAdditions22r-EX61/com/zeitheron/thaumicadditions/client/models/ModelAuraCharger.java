// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.models;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelAuraCharger extends ModelBase
{
    public ModelRenderer shape1;
    public ModelRenderer shape2;
    public ModelRenderer shape3;
    public ModelRenderer shape4;
    public ModelRenderer shape5;
    public ModelRenderer shape3_1;
    public ModelRenderer shape4_1;
    public ModelRenderer shape5_1;
    
    public ModelAuraCharger() {
        this.field_78090_t = 32;
        this.field_78089_u = 32;
        (this.shape2 = new ModelRenderer((ModelBase)this, 12, 0)).func_78793_a(-2.0f, 18.0f, -2.0f);
        this.shape2.func_78790_a(0.0f, 0.0f, 0.0f, 4, 2, 4, 0.0f);
        (this.shape5 = new ModelRenderer((ModelBase)this, 9, 0)).func_78793_a(-4.0f, -2.0f, 1.0f);
        this.shape5.func_78790_a(0.0f, 0.0f, 0.0f, 2, 1, 1, 0.0f);
        (this.shape5_1 = new ModelRenderer((ModelBase)this, 24, 0)).func_78793_a(6.0f, -2.0f, 2.0f);
        this.shape5_1.func_78790_a(0.0f, 0.0f, 0.0f, 2, 1, 1, 0.0f);
        (this.shape1 = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(-1.5f, 20.0f, -1.5f);
        this.shape1.func_78790_a(0.0f, 0.0f, 0.0f, 3, 4, 3, 0.0f);
        (this.shape3 = new ModelRenderer((ModelBase)this, 10, 6)).func_78793_a(-2.0f, 0.0f, 1.0f);
        this.shape3.func_78790_a(0.0f, 0.0f, 0.0f, 2, 1, 2, 0.0f);
        (this.shape4 = new ModelRenderer((ModelBase)this, 18, 6)).func_78793_a(-4.0f, -1.0f, 1.0f);
        this.shape4.func_78790_a(0.0f, 0.0f, 0.0f, 3, 1, 2, 0.0f);
        (this.shape3_1 = new ModelRenderer((ModelBase)this, 0, 7)).func_78793_a(4.0f, 0.0f, 1.0f);
        this.shape3_1.func_78790_a(0.0f, 0.0f, 0.0f, 2, 1, 2, 0.0f);
        (this.shape4_1 = new ModelRenderer((ModelBase)this, 6, 9)).func_78793_a(5.0f, -1.0f, 1.0f);
        this.shape4_1.func_78790_a(0.0f, 0.0f, 0.0f, 3, 1, 2, 0.0f);
        this.shape2.func_78792_a(this.shape5);
        this.shape2.func_78792_a(this.shape5_1);
        this.shape2.func_78792_a(this.shape3);
        this.shape2.func_78792_a(this.shape4);
        this.shape2.func_78792_a(this.shape3_1);
        this.shape2.func_78792_a(this.shape4_1);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        this.shape2.func_78785_a(f5);
        this.shape1.func_78785_a(f5);
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}
