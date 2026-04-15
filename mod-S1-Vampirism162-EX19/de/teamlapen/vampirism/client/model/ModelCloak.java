// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.model;

import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBiped;

public class ModelCloak extends ModelBiped
{
    ModelRenderer cloakback;
    ModelRenderer leftlong;
    ModelRenderer rightmedium;
    ModelRenderer leftmedium;
    ModelRenderer rightshort;
    ModelRenderer leftshort;
    ModelRenderer rightlong;
    ModelRenderer shoulderright;
    ModelRenderer shoulderleft;
    
    public ModelCloak() {
        super(0.0f, 0.0f, 64, 64);
        (this.cloakback = new ModelRenderer((ModelBase)this, 0, 48)).func_78789_a(-4.0f, 0.0f, 0.0f, 8, 15, 1);
        this.cloakback.func_78793_a(0.0f, 0.2f, 2.0f);
        this.cloakback.field_78809_i = true;
        this.setRotation(this.cloakback, 0.0872665f, 0.0f, 0.0f);
        (this.leftlong = new ModelRenderer((ModelBase)this, 18, 48)).func_78789_a(4.0f, 0.0f, 0.0f, 1, 15, 1);
        this.leftlong.func_78793_a(0.0f, 0.2f, 2.0f);
        this.leftlong.field_78809_i = true;
        this.setRotation(this.leftlong, 0.0872665f, 0.0f, 0.0f);
        (this.rightmedium = new ModelRenderer((ModelBase)this, 22, 50)).func_78789_a(-5.0f, 0.0f, -1.0f, 1, 13, 1);
        this.rightmedium.func_78793_a(0.0f, 0.2f, 2.0f);
        this.setRotation(this.rightmedium, 0.0872665f, 0.0f, 0.0f);
        (this.leftmedium = new ModelRenderer((ModelBase)this, 22, 50)).func_78789_a(4.0f, 0.0f, -1.0f, 1, 13, 1);
        this.leftmedium.func_78793_a(0.0f, 0.2f, 2.0f);
        this.leftmedium.field_78809_i = true;
        this.setRotation(this.leftmedium, 0.0872665f, 0.0f, 0.0f);
        (this.rightshort = new ModelRenderer((ModelBase)this, 26, 52)).func_78789_a(-5.0f, 0.0f, -2.0f, 1, 11, 1);
        this.rightshort.func_78793_a(0.0f, 0.2f, 2.0f);
        this.setRotation(this.rightshort, 0.0872665f, 0.0f, 0.0f);
        (this.leftshort = new ModelRenderer((ModelBase)this, 26, 52)).func_78789_a(4.0f, 0.0f, -2.0f, 1, 11, 1);
        this.leftshort.func_78793_a(0.0f, 0.2f, 2.0f);
        this.leftshort.field_78809_i = true;
        this.setRotation(this.leftshort, 0.0872665f, 0.0f, 0.0f);
        (this.rightlong = new ModelRenderer((ModelBase)this, 18, 48)).func_78789_a(-5.0f, 0.0f, 0.0f, 1, 15, 1);
        this.rightlong.func_78793_a(0.0f, 0.2f, 2.0f);
        this.setRotation(this.rightlong, 0.0872665f, 0.0f, 0.0f);
        (this.shoulderright = new ModelRenderer((ModelBase)this, 30, 60)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 1, 3);
        this.shoulderright.func_78793_a(-5.0f, 0.0f, 0.0f);
        this.setRotation(this.shoulderright, 0.0f, 0.0f, 0.0f);
        (this.shoulderleft = new ModelRenderer((ModelBase)this, 30, 60)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 1, 3);
        this.shoulderleft.func_78793_a(4.0f, 0.0f, 0.0f);
        this.shoulderleft.field_78809_i = true;
        this.setRotation(this.shoulderleft, 0.0f, 0.0f, 0.0f);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
        this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        this.cloakback.func_78785_a(f5);
        this.leftlong.func_78785_a(f5);
        this.rightmedium.func_78785_a(f5);
        this.leftmedium.func_78785_a(f5);
        this.rightshort.func_78785_a(f5);
        this.leftshort.func_78785_a(f5);
        this.rightlong.func_78785_a(f5);
        this.shoulderright.func_78785_a(f5);
        this.shoulderleft.func_78785_a(f5);
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
    
    public void func_78087_a(final float f, final float f1, final float f2, final float f3, final float f4, final float f5, final Entity entityIn) {
        final boolean flag = entityIn instanceof EntityLivingBase && ((EntityLivingBase)entityIn).func_184599_cB() > 4;
        float f6 = 1.0f;
        if (flag) {
            f6 = (float)(entityIn.field_70159_w * entityIn.field_70159_w + entityIn.field_70181_x * entityIn.field_70181_x + entityIn.field_70179_y * entityIn.field_70179_y);
            f6 /= 0.2f;
            f6 *= f6 * f6;
        }
        if (f6 < 1.0f) {
            f6 = 1.0f;
        }
        float rotation = MathHelper.func_76134_b(f * 0.6662f) * 1.4f * f1 / f6;
        if (rotation < 0.0f) {
            rotation *= -1.0f;
        }
        this.cloakback.field_78795_f = 0.0872665f + rotation / 3.0f;
        this.leftlong.field_78795_f = 0.0872665f + rotation / 3.0f;
        this.rightlong.field_78795_f = 0.0872665f + rotation / 3.0f;
        this.leftmedium.field_78795_f = 0.0872665f + rotation / 3.0f;
        this.rightmedium.field_78795_f = 0.0872665f + rotation / 3.0f;
        this.rightshort.field_78795_f = 0.0872665f + rotation / 3.0f;
        this.leftshort.field_78795_f = 0.0872665f + rotation / 3.0f;
        if (this.field_78117_n) {
            final ModelRenderer cloakback = this.cloakback;
            cloakback.field_78795_f += 0.5f;
            final ModelRenderer leftlong = this.leftlong;
            leftlong.field_78795_f += 0.5f;
            final ModelRenderer rightlong = this.rightlong;
            rightlong.field_78795_f += 0.5f;
            final ModelRenderer leftmedium = this.leftmedium;
            leftmedium.field_78795_f += 0.5f;
            final ModelRenderer rightmedium = this.rightmedium;
            rightmedium.field_78795_f += 0.5f;
            final ModelRenderer leftshort = this.leftshort;
            leftshort.field_78795_f += 0.5f;
            final ModelRenderer rightshort = this.rightshort;
            rightshort.field_78795_f += 0.5f;
        }
    }
}
