// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.model;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelVoid extends ModelBase
{
    ModelRenderer Shape1;
    
    public ModelVoid() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        (this.Shape1 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 16, 16, 16);
        this.Shape1.func_78793_a(-12.0f, 3.0f, -6.0f);
        this.Shape1.func_78787_b(64, 64);
        this.Shape1.field_78809_i = true;
        this.setRotation(this.Shape1, 0.7853982f, 0.7853982f, 0.7853982f);
    }
    
    public void render() {
        final float f5 = 0.175f;
        this.Shape1.func_78785_a(f5);
    }
    
    protected void setRotation(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}
