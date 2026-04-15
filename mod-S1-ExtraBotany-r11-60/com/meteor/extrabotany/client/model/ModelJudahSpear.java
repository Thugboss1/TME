// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.model;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelJudahSpear extends ModelBase
{
    ModelRenderer main;
    ModelRenderer arrowa1;
    ModelRenderer arrowa2;
    ModelRenderer arrowa3;
    ModelRenderer arrowa4;
    ModelRenderer arrowb1;
    ModelRenderer arrowb2;
    ModelRenderer arrowb3;
    ModelRenderer arrowb4;
    
    public ModelJudahSpear() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        (this.main = new ModelRenderer((ModelBase)this, 4, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 24, 1);
        this.main.func_78793_a(0.0f, -4.0f, 0.0f);
        this.main.func_78787_b(64, 32);
        this.main.field_78809_i = true;
        this.setRotation(this.main, 0.0f, 0.0f, 0.0f);
        (this.arrowa1 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 3, 1);
        this.arrowa1.func_78793_a(0.0f, 18.3f, -1.0f);
        this.arrowa1.func_78787_b(64, 32);
        this.arrowa1.field_78809_i = true;
        this.setRotation(this.arrowa1, 0.3490659f, 0.0f, 0.0f);
        (this.arrowa2 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 3, 1);
        this.arrowa2.func_78793_a(0.0f, 18.0f, 1.0f);
        this.arrowa2.func_78787_b(64, 32);
        this.arrowa2.field_78809_i = true;
        this.setRotation(this.arrowa2, -0.3490659f, 0.0f, 0.0f);
        (this.arrowa3 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 3, 1);
        this.arrowa3.func_78793_a(1.0f, 18.0f, 0.0f);
        this.arrowa3.func_78787_b(64, 32);
        this.arrowa3.field_78809_i = true;
        this.setRotation(this.arrowa3, 0.0f, 0.0f, 0.3490659f);
        (this.arrowa4 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 3, 1);
        this.arrowa4.func_78793_a(-1.0f, 18.4f, 0.0f);
        this.arrowa4.func_78787_b(64, 32);
        this.arrowa4.field_78809_i = true;
        this.setRotation(this.arrowa4, 0.0f, 0.0f, -0.3490659f);
        (this.arrowb1 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 3, 1);
        this.arrowb1.func_78793_a(-1.0f, 18.3f, -0.3f);
        this.arrowb1.func_78787_b(64, 32);
        this.arrowb1.field_78809_i = true;
        this.setRotation(this.arrowb1, 0.4363323f, 0.7853982f, 0.0f);
        (this.arrowb2 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 3, 1);
        this.arrowb2.func_78793_a(1.3f, 18.3f, -1.0f);
        this.arrowb2.func_78787_b(64, 32);
        this.arrowb2.field_78809_i = true;
        this.setRotation(this.arrowb2, 0.4363323f, -0.7853982f, 0.0f);
        (this.arrowb3 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 3, 1);
        this.arrowb3.func_78793_a(-1.0f, 18.3f, 1.3f);
        this.arrowb3.func_78787_b(64, 32);
        this.arrowb3.field_78809_i = true;
        this.setRotation(this.arrowb3, 0.0f, 0.7853982f, -0.4363323f);
        (this.arrowb4 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 3, 1);
        this.arrowb4.func_78793_a(1.3f, 17.9f, 0.7f);
        this.arrowb4.func_78787_b(64, 32);
        this.arrowb4.field_78809_i = true;
        this.setRotation(this.arrowb4, 0.0f, -0.7853982f, 0.4363323f);
    }
    
    public void render() {
        final float f5 = 0.0625f;
        this.main.func_78785_a(f5);
        this.arrowa1.func_78785_a(f5);
        this.arrowa2.func_78785_a(f5);
        this.arrowa3.func_78785_a(f5);
        this.arrowa4.func_78785_a(f5);
        this.arrowb1.func_78785_a(f5);
        this.arrowb2.func_78785_a(f5);
        this.arrowb3.func_78785_a(f5);
        this.arrowb4.func_78785_a(f5);
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
