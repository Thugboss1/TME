// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.client.renderers.models.entity;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelFlyingCarpet extends ModelBase
{
    public ModelRenderer CarpetBase;
    
    public ModelFlyingCarpet() {
        this.field_78090_t = 128;
        this.field_78089_u = 64;
        (this.CarpetBase = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 3.0f, 1.0f);
        this.CarpetBase.func_78790_a(-14.0f, -9.0f, -3.0f, 28, 16, 1, 0.0f);
        this.setRotateAngle(this.CarpetBase, 1.5707964f, 0.0f, 0.0f);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        this.CarpetBase.func_78785_a(f5);
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}
