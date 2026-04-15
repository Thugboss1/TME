// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.model;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelFreeRunners extends ModelBase
{
    ModelRenderer SpringL;
    ModelRenderer SpringR;
    ModelRenderer BraceL;
    ModelRenderer BraceR;
    ModelRenderer SupportL;
    ModelRenderer SupportR;
    
    public ModelFreeRunners() {
        this.field_78090_t = 64;
        this.field_78089_u = 32;
        (this.SpringL = new ModelRenderer((ModelBase)this, 8, 0)).func_78789_a(1.5f, 18.0f, 0.0f, 1, 6, 1);
        this.SpringL.func_78793_a(0.0f, 0.0f, 0.0f);
        this.SpringL.func_78787_b(64, 32);
        this.SpringL.field_78809_i = true;
        this.setRotation(this.SpringL, 0.1047198f, 0.0f, 0.0f);
        (this.SpringR = new ModelRenderer((ModelBase)this, 8, 0)).func_78789_a(-2.5f, 18.0f, 0.0f, 1, 6, 1);
        this.SpringR.func_78793_a(0.0f, 0.0f, 0.0f);
        this.SpringR.func_78787_b(64, 32);
        this.SpringR.field_78809_i = true;
        this.setRotation(this.SpringR, 0.1047198f, 0.0f, 0.0f);
        this.SpringR.field_78809_i = false;
        (this.BraceL = new ModelRenderer((ModelBase)this, 12, 0)).func_78789_a(0.2f, 18.0f, -0.8f, 4, 2, 3);
        this.BraceL.func_78793_a(0.0f, 0.0f, 0.0f);
        this.BraceL.func_78787_b(64, 32);
        this.BraceL.field_78809_i = true;
        this.setRotation(this.BraceL, 0.0f, 0.0f, 0.0f);
        (this.BraceR = new ModelRenderer((ModelBase)this, 12, 0)).func_78789_a(-4.2f, 18.0f, -0.8f, 4, 2, 3);
        this.BraceR.func_78793_a(0.0f, 0.0f, 0.0f);
        this.BraceR.func_78787_b(64, 32);
        this.BraceR.field_78809_i = true;
        this.setRotation(this.BraceR, 0.0f, 0.0f, 0.0f);
        (this.SupportL = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(1.0f, 16.5f, -4.2f, 2, 4, 2);
        this.SupportL.func_78793_a(0.0f, 0.0f, 0.0f);
        this.SupportL.func_78787_b(64, 32);
        this.SupportL.field_78809_i = true;
        this.setRotation(this.SupportL, 0.296706f, 0.0f, 0.0f);
        (this.SupportR = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-3.0f, 16.5f, -4.2f, 2, 4, 2);
        this.SupportR.func_78793_a(0.0f, 0.0f, 0.0f);
        this.SupportR.func_78787_b(64, 32);
        this.SupportR.field_78809_i = true;
        this.setRotation(this.SupportR, 0.296706f, 0.0f, 0.0f);
        this.SupportR.field_78809_i = false;
    }
    
    public void render(final float size) {
        this.SpringL.func_78785_a(size);
        this.SpringR.func_78785_a(size);
        this.BraceL.func_78785_a(size);
        this.BraceR.func_78785_a(size);
        this.SupportL.func_78785_a(size);
        this.SupportR.func_78785_a(size);
    }
    
    public void renderLeft(final float size) {
        this.SpringL.func_78785_a(size);
        this.BraceL.func_78785_a(size);
        this.SupportL.func_78785_a(size);
    }
    
    public void renderRight(final float size) {
        this.SpringR.func_78785_a(size);
        this.BraceR.func_78785_a(size);
        this.SupportR.func_78785_a(size);
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
