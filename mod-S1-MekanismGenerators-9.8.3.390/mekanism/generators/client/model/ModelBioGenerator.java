// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelBioGenerator extends ModelBase
{
    ModelRenderer base;
    ModelRenderer sideRight;
    ModelRenderer back;
    ModelRenderer bar;
    ModelRenderer glass;
    ModelRenderer sideLeft;
    
    public ModelBioGenerator() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        (this.base = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 16, 7, 16);
        this.base.func_78793_a(-8.0f, 17.0f, -8.0f);
        this.base.func_78787_b(64, 64);
        this.base.field_78809_i = true;
        this.setRotation(this.base, 0.0f, 0.0f, 0.0f);
        this.sideRight = new ModelRenderer((ModelBase)this, 0, 40);
        this.sideRight.field_78809_i = true;
        this.sideRight.func_78789_a(0.0f, 0.0f, 0.0f, 3, 9, 8);
        this.sideRight.func_78793_a(5.0f, 8.0f, -8.0f);
        this.sideRight.func_78787_b(64, 64);
        this.setRotation(this.sideRight, 0.0f, 0.0f, 0.0f);
        (this.back = new ModelRenderer((ModelBase)this, 0, 23)).func_78789_a(0.0f, 0.0f, 0.0f, 16, 9, 8);
        this.back.func_78793_a(-8.0f, 8.0f, 0.0f);
        this.back.func_78787_b(64, 64);
        this.back.field_78809_i = true;
        this.setRotation(this.back, 0.0f, 0.0f, 0.0f);
        (this.bar = new ModelRenderer((ModelBase)this, 0, 57)).func_78789_a(0.0f, 0.0f, 0.0f, 10, 1, 1);
        this.bar.func_78793_a(-5.0f, 8.5f, -7.5f);
        this.bar.func_78787_b(64, 64);
        this.bar.field_78809_i = true;
        this.setRotation(this.bar, 0.0f, 0.0f, 0.0f);
        (this.glass = new ModelRenderer((ModelBase)this, 22, 40)).func_78789_a(0.0f, 0.0f, 0.0f, 12, 8, 7);
        this.glass.func_78793_a(-6.0f, 9.0f, -7.0f);
        this.glass.func_78787_b(64, 64);
        this.glass.field_78809_i = true;
        this.setRotation(this.glass, 0.0f, 0.0f, 0.0f);
        (this.sideLeft = new ModelRenderer((ModelBase)this, 0, 40)).func_78789_a(0.0f, 0.0f, 0.0f, 3, 9, 8);
        this.sideLeft.func_78793_a(-8.0f, 8.0f, -8.0f);
        this.sideLeft.func_78787_b(64, 64);
        this.sideLeft.field_78809_i = true;
        this.setRotation(this.sideLeft, 0.0f, 0.0f, 0.0f);
    }
    
    public void render(final float size) {
        this.base.func_78785_a(size);
        this.sideRight.func_78785_a(size);
        this.sideLeft.func_78785_a(size);
        this.back.func_78785_a(size);
        this.bar.func_78785_a(size);
        GlStateManager.func_179103_j(7425);
        GlStateManager.func_179118_c();
        GlStateManager.func_179147_l();
        GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
        this.glass.func_78785_a(size);
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
