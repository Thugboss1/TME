// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.model;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.model.ModelBase;

@SideOnly(Side.CLIENT)
public class ModelBoatNew extends ModelBase
{
    ModelRenderer bu1;
    ModelRenderer bu2;
    ModelRenderer bu3;
    ModelRenderer Shape1;
    ModelRenderer Shape2;
    ModelRenderer Shape10;
    ModelRenderer Shape3;
    ModelRenderer Shape4;
    ModelRenderer Shape11;
    ModelRenderer Shape5;
    ModelRenderer Shape6;
    ModelRenderer Shape12;
    ModelRenderer Shape7;
    ModelRenderer Shape13;
    ModelRenderer Shape8;
    
    public ModelBoatNew() {
        this.field_78090_t = 128;
        this.field_78089_u = 32;
        (this.bu1 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-11.0f, 0.0f, 0.0f, 22, 1, 11);
        this.bu1.func_78793_a(0.0f, 23.0f, 0.0f);
        this.bu1.func_78787_b(64, 32);
        this.bu1.field_78809_i = true;
        this.setRotation(this.bu1, 0.4363323f, -0.0174533f, 0.0f);
        (this.bu2 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(-11.0f, 0.0f, 0.0f, 22, 1, 11);
        this.bu2.func_78793_a(0.0f, 24.0f, 0.0f);
        this.bu2.func_78787_b(64, 32);
        this.bu2.field_78809_i = true;
        this.setRotation(this.bu2, 2.70526f, 0.0174533f, 0.0f);
        (this.bu3 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 9, 1, 8);
        this.bu3.func_78793_a(-16.0f, 22.0f, -0.5f);
        this.bu3.func_78787_b(64, 32);
        this.bu3.field_78809_i = true;
        this.setRotation(this.bu3, 0.4712389f, -0.4712389f, 0.0f);
        (this.Shape1 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, -1.0f, 0.0f, 9, 1, 8);
        this.Shape1.func_78793_a(-16.0f, 22.0f, 1.0f);
        this.Shape1.func_78787_b(64, 32);
        this.Shape1.field_78809_i = true;
        this.setRotation(this.Shape1, 2.670354f, 0.4833219f, 0.0f);
        (this.Shape2 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 6, 1, 5);
        this.Shape2.func_78793_a(-22.0f, 19.0f, -0.5f);
        this.Shape2.func_78787_b(64, 32);
        this.Shape2.field_78809_i = true;
        this.setRotation(this.Shape2, 3.141593f, -0.3839724f, 0.6457718f);
        (this.Shape10 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, -1.0f, 0.0f, 6, 1, 5);
        this.Shape10.func_78793_a(-22.0f, 19.0f, 1.3f);
        this.Shape10.func_78787_b(64, 32);
        this.Shape10.field_78809_i = true;
        this.setRotation(this.Shape10, 0.0f, 0.3839724f, 0.6283185f);
        (this.Shape3 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, -2.0f, 4, 1, 4);
        this.Shape3.func_78793_a(-15.0f, 21.9f, 0.0f);
        this.Shape3.func_78787_b(64, 32);
        this.Shape3.field_78809_i = true;
        this.setRotation(this.Shape3, 0.0f, 0.0f, 0.122173f);
        (this.Shape4 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 3, 11);
        this.Shape4.func_78793_a(11.0f, 21.0f, -1.0f);
        this.Shape4.func_78787_b(64, 32);
        this.Shape4.field_78809_i = true;
        this.setRotation(this.Shape4, 0.4363323f, 0.0f, 0.0f);
        (this.Shape11 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, -11.0f, 1, 3, 11);
        this.Shape11.func_78793_a(11.0f, 21.0f, 1.0f);
        this.Shape11.func_78787_b(64, 32);
        this.Shape11.field_78809_i = true;
        this.setRotation(this.Shape11, -0.4363323f, 0.0f, 0.0f);
        (this.Shape5 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, -6.0f, 1, 4, 12);
        this.Shape5.func_78793_a(11.0f, 17.0f, 0.0f);
        this.Shape5.func_78787_b(64, 32);
        this.Shape5.field_78809_i = true;
        this.setRotation(this.Shape5, 0.0f, 0.0f, 0.0f);
        (this.Shape6 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 23, 2, 1);
        this.Shape6.func_78793_a(-11.0f, 17.0f, -10.0f);
        this.Shape6.func_78787_b(64, 32);
        this.Shape6.field_78809_i = true;
        this.setRotation(this.Shape6, 0.0f, 0.0f, 0.0f);
        (this.Shape12 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 23, 2, 1);
        this.Shape12.func_78793_a(-11.0f, 17.0f, 9.0f);
        this.Shape12.func_78787_b(64, 32);
        this.Shape12.field_78809_i = true;
        this.setRotation(this.Shape12, 0.0f, 0.0f, 0.0f);
        (this.Shape7 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, -2.0f, 0.0f, 15, 2, 2);
        this.Shape7.func_78793_a(0.0f, 22.0f, -8.0f);
        this.Shape7.func_78787_b(64, 32);
        this.Shape7.field_78809_i = true;
        this.setRotation(this.Shape7, -0.2617994f, 0.0f, 0.0f);
        (this.Shape13 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, -2.0f, 15, 2, 2);
        this.Shape13.func_78793_a(0.0f, 20.0f, 8.0f);
        this.Shape13.func_78787_b(64, 32);
        this.Shape13.field_78809_i = true;
        this.setRotation(this.Shape13, 0.2617994f, 0.0f, 0.0f);
        (this.Shape8 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, -3.0f, -1.0f, 1, 2, 2);
        this.Shape8.func_78793_a(-20.0f, 21.0f, 0.4f);
        this.Shape8.func_78787_b(64, 32);
        this.Shape8.field_78809_i = true;
        this.setRotation(this.Shape8, 0.0f, 0.0f, -0.6806784f);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
        this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        this.bu1.func_78785_a(f5);
        this.bu2.func_78785_a(f5);
        this.bu3.func_78785_a(f5);
        this.Shape1.func_78785_a(f5);
        this.Shape2.func_78785_a(f5);
        this.Shape10.func_78785_a(f5);
        this.Shape3.func_78785_a(f5);
        this.Shape4.func_78785_a(f5);
        this.Shape11.func_78785_a(f5);
        this.Shape5.func_78785_a(f5);
        this.Shape6.func_78785_a(f5);
        this.Shape12.func_78785_a(f5);
        this.Shape7.func_78785_a(f5);
        this.Shape13.func_78785_a(f5);
        this.Shape8.func_78785_a(f5);
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
    
    public void func_78087_a(final float f, final float f1, final float f2, final float f3, final float f4, final float f5, final Entity e) {
        super.func_78087_a(f, f1, f2, f3, f4, f5, e);
    }
}
