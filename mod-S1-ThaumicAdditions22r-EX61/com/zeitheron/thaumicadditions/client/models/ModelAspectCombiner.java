// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.models;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelAspectCombiner extends ModelBase
{
    public ModelRenderer shape1;
    public ModelRenderer shape2;
    public ModelRenderer shape4;
    public ModelRenderer shape4_1;
    public ModelRenderer shape7;
    
    public ModelAspectCombiner() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        (this.shape2 = new ModelRenderer((ModelBase)this, 24, 0)).func_78793_a(-2.5f, 10.0f, -2.5f);
        this.shape2.func_78790_a(0.0f, 0.0f, 0.0f, 5, 3, 5, 0.0f);
        (this.shape1 = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(-3.0f, 8.0f, -3.0f);
        this.shape1.func_78790_a(0.0f, 0.0f, 0.0f, 6, 2, 6, 0.0f);
        (this.shape4 = new ModelRenderer((ModelBase)this, 44, 0)).func_78793_a(-8.0f, 14.0f, -2.0f);
        this.shape4.func_78790_a(0.0f, 0.0f, 0.0f, 5, 4, 4, 0.0f);
        (this.shape4_1 = new ModelRenderer((ModelBase)this, 0, 8)).func_78793_a(3.0f, 14.0f, -2.0f);
        this.shape4_1.func_78790_a(0.0f, 0.0f, 0.0f, 5, 4, 4, 0.0f);
        (this.shape7 = new ModelRenderer((ModelBase)this, 18, 8)).func_78793_a(-3.0f, 13.0f, -3.0f);
        this.shape7.func_78790_a(0.0f, 0.0f, 0.0f, 6, 6, 6, 0.0f);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        this.shape1.func_78785_a(f5);
        this.shape4.func_78785_a(f5);
        this.shape4_1.func_78785_a(f5);
        this.shape7.func_78785_a(f5);
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}
