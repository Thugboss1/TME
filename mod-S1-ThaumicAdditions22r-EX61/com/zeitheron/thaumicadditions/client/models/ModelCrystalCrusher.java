// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.client.models;

import org.lwjgl.opengl.GL11;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelCrystalCrusher extends ModelBase
{
    public ModelRenderer shape1;
    public ModelRenderer shape3;
    public ModelRenderer shape2;
    
    public ModelCrystalCrusher() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        (this.shape2 = new ModelRenderer((ModelBase)this, 0, 17)).func_78793_a(-6.0f, -3.0f, -6.0f);
        this.shape2.func_78790_a(0.0f, 0.0f, 0.0f, 14, 3, 14, 0.0f);
        (this.shape1 = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(-7.0f, 21.0f, -7.0f);
        this.shape1.func_78790_a(0.0f, 0.0f, 0.0f, 14, 3, 14, 0.0f);
        (this.shape3 = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(-1.0f, 19.0f, -1.0f);
        this.shape3.func_78790_a(0.0f, 0.0f, 0.0f, 2, 2, 2, 0.0f);
        this.shape3.func_78792_a(this.shape2);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        this.shape1.func_78785_a(f5);
        GL11.glTranslatef(0.0f, 0.0625f, 0.0f);
        this.shape3.func_78785_a(f5);
        GL11.glTranslatef(0.0f, -0.0625f, 0.0f);
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}
