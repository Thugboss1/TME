// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.model;

import mekanism.client.render.MekanismRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelAtomicDisassembler extends ModelBase
{
    ModelRenderer Shape1;
    ModelRenderer Shape2;
    ModelRenderer Shape5;
    ModelRenderer Shape6;
    ModelRenderer Shape7;
    ModelRenderer Shape9;
    ModelRenderer Shape16;
    ModelRenderer Shape10;
    ModelRenderer Shape3;
    ModelRenderer Shape11;
    ModelRenderer Shape4;
    ModelRenderer Shape12;
    ModelRenderer Shape13;
    ModelRenderer Shape14;
    ModelRenderer Shape15;
    ModelRenderer Shape8;
    
    public ModelAtomicDisassembler() {
        this.field_78090_t = 64;
        this.field_78089_u = 32;
        (this.Shape1 = new ModelRenderer((ModelBase)this, 0, 10)).func_78789_a(0.0f, -1.0f, -3.0f, 1, 16, 1);
        this.Shape1.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Shape1.func_78787_b(64, 32);
        this.Shape1.field_78809_i = true;
        this.setRotation(this.Shape1, 0.0f, 0.0f, 0.0f);
        (this.Shape2 = new ModelRenderer((ModelBase)this, 34, 9)).func_78789_a(-0.5f, -3.5f, -3.5f, 2, 5, 2);
        this.Shape2.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Shape2.func_78787_b(64, 32);
        this.Shape2.field_78809_i = true;
        this.setRotation(this.Shape2, 0.0f, 0.0f, 0.0f);
        (this.Shape5 = new ModelRenderer((ModelBase)this, 42, 0)).func_78789_a(0.0f, -4.0f, -4.0f, 1, 2, 10);
        this.Shape5.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Shape5.func_78787_b(64, 32);
        this.Shape5.field_78809_i = true;
        this.setRotation(this.Shape5, 0.0f, 0.0f, 0.0f);
        (this.Shape6 = new ModelRenderer((ModelBase)this, 24, 0)).func_78789_a(-5.0f, -5.7f, -5.5f, 3, 3, 6);
        this.Shape6.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Shape6.func_78787_b(64, 32);
        this.Shape6.field_78809_i = true;
        this.setRotation(this.Shape6, 0.0f, 0.0f, 0.7853982f);
        (this.Shape7 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-0.5f, -6.0f, -7.0f, 2, 2, 8);
        this.Shape7.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Shape7.func_78787_b(64, 32);
        this.Shape7.field_78809_i = true;
        this.setRotation(this.Shape7, 0.0f, 0.0f, 0.0f);
        (this.Shape9 = new ModelRenderer((ModelBase)this, 60, 0)).func_78789_a(0.0f, -0.5333334f, -9.6f, 1, 3, 1);
        this.Shape9.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Shape9.func_78787_b(64, 32);
        this.Shape9.field_78809_i = true;
        this.setRotation(this.Shape9, -0.7853982f, 0.0f, 0.0f);
        (this.Shape16 = new ModelRenderer((ModelBase)this, 58, 0)).func_78789_a(0.0f, -9.58f, -4.0f, 1, 5, 2);
        this.Shape16.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Shape16.func_78787_b(64, 32);
        this.Shape16.field_78809_i = true;
        this.setRotation(this.Shape16, 0.7853982f, 0.0f, 0.0f);
        (this.Shape10 = new ModelRenderer((ModelBase)this, 12, 0)).func_78789_a(-0.5f, -8.2f, -2.5f, 2, 1, 1);
        this.Shape10.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Shape10.func_78787_b(64, 32);
        this.Shape10.field_78809_i = true;
        this.setRotation(this.Shape10, 0.7853982f, 0.0f, 0.0f);
        (this.Shape3 = new ModelRenderer((ModelBase)this, 56, 0)).func_78789_a(0.0f, -2.44f, -6.07f, 1, 2, 3);
        this.Shape3.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Shape3.func_78787_b(64, 32);
        this.Shape3.field_78809_i = true;
        this.setRotation(this.Shape3, 0.0f, 0.0f, 0.0f);
        (this.Shape11 = new ModelRenderer((ModelBase)this, 42, 14)).func_78789_a(-0.5f, -0.5f, 3.5f, 2, 1, 1);
        this.Shape11.func_78793_a(0.0f, -4.0f, 0.0f);
        this.Shape11.func_78787_b(64, 32);
        this.Shape11.field_78809_i = true;
        this.setRotation(this.Shape11, 0.0f, 0.0f, 0.0f);
        (this.Shape4 = new ModelRenderer((ModelBase)this, 30, 16)).func_78789_a(-0.5f, -3.5f, -1.5f, 2, 1, 4);
        this.Shape4.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Shape4.func_78787_b(64, 32);
        this.Shape4.field_78809_i = true;
        this.setRotation(this.Shape4, 0.0f, 0.0f, 0.0f);
        (this.Shape12 = new ModelRenderer((ModelBase)this, 42, 12)).func_78789_a(-0.5f, -4.5f, 1.5f, 2, 1, 1);
        this.Shape12.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Shape12.func_78787_b(64, 32);
        this.Shape12.field_78809_i = true;
        this.setRotation(this.Shape12, 0.0f, 0.0f, 0.0f);
        (this.Shape13 = new ModelRenderer((ModelBase)this, 4, 10)).func_78789_a(0.0f, -5.3f, 0.0f, 1, 1, 7);
        this.Shape13.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Shape13.func_78787_b(64, 32);
        this.Shape13.field_78809_i = true;
        this.setRotation(this.Shape13, 0.0f, 0.0f, 0.0f);
        (this.Shape14 = new ModelRenderer((ModelBase)this, 60, 0)).func_78789_a(0.0f, -4.0f, 6.0f, 1, 1, 1);
        this.Shape14.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Shape14.func_78787_b(64, 32);
        this.Shape14.field_78809_i = true;
        this.setRotation(this.Shape14, 0.0f, 0.0f, 0.0f);
        (this.Shape15 = new ModelRenderer((ModelBase)this, 26, 9)).func_78789_a(-0.5f, 15.0f, -3.5f, 2, 4, 2);
        this.Shape15.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Shape15.func_78787_b(64, 32);
        this.Shape15.field_78809_i = true;
        this.setRotation(this.Shape15, 0.0f, 0.0f, 0.0f);
        (this.Shape8 = new ModelRenderer((ModelBase)this, 37, 0)).func_78789_a(0.0f, -2.0f, -2.0f, 1, 4, 1);
        this.Shape8.func_78793_a(0.0f, 0.0f, 0.0f);
        this.Shape8.func_78787_b(64, 32);
        this.Shape8.field_78809_i = true;
        this.setRotation(this.Shape8, 0.0f, 0.0f, 0.0f);
    }
    
    public void render(final float size) {
        GlStateManager.func_179094_E();
        final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow();
        this.Shape3.func_78785_a(size);
        this.Shape5.func_78785_a(size);
        this.Shape9.func_78785_a(size);
        this.Shape16.func_78785_a(size);
        this.Shape14.func_78785_a(size);
        MekanismRenderer.disableGlow(glowInfo);
        GlStateManager.func_179121_F();
        this.Shape1.func_78785_a(size);
        this.Shape2.func_78785_a(size);
        this.Shape6.func_78785_a(size);
        this.Shape7.func_78785_a(size);
        this.Shape13.func_78785_a(size);
        this.Shape10.func_78785_a(size);
        this.Shape11.func_78785_a(size);
        this.Shape4.func_78785_a(size);
        this.Shape12.func_78785_a(size);
        this.Shape15.func_78785_a(size);
        this.Shape8.func_78785_a(size);
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
