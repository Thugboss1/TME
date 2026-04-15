// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelGreenHat extends ModelBase
{
    ModelRenderer Shape1;
    ModelRenderer Shape2;
    
    public ModelGreenHat() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        (this.Shape1 = new ModelRenderer((ModelBase)this, 0, 17)).func_78789_a(0.0f, 0.0f, 0.0f, 12, 4, 12);
        this.Shape1.func_78793_a(-6.0f, -9.0f, -6.0f);
        this.Shape1.func_78787_b(64, 64);
        this.Shape1.field_78809_i = true;
        this.setRotation(this.Shape1, 0.0f, 0.0f, 0.0f);
        (this.Shape2 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 8, 9, 8);
        this.Shape2.func_78793_a(-4.0f, -18.0f, -4.0f);
        this.Shape2.func_78787_b(64, 64);
        this.Shape2.field_78809_i = true;
        this.setRotation(this.Shape2, 0.0f, 0.0f, 0.0f);
    }
    
    public void render(final Entity entity, final float f, final float f1, final float f5) {
        super.func_78088_a(entity, f, f1, (float)entity.field_70173_aa, entity.field_70177_z, entity.field_70125_A, f5);
        this.func_78087_a(f, f1, (float)entity.field_70173_aa, entity.field_70177_z, entity.field_70125_A, f5, entity);
        this.Shape1.func_78785_a(f5);
        this.Shape2.func_78785_a(f5);
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
    
    public void func_78087_a(final float f, final float f1, final float f2, final float f3, final float f4, final float f5, final Entity entity) {
        super.func_78087_a(f, f1, f2, f3, f4, f5, entity);
    }
}
