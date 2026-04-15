// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.model;

import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelPixie extends ModelBase
{
    public ModelRenderer body;
    public ModelRenderer leftWingT;
    public ModelRenderer leftWingB;
    public ModelRenderer rightWingT;
    public ModelRenderer rightWingB;
    
    public ModelPixie() {
        this.field_78090_t = 32;
        this.field_78089_u = 32;
        (this.body = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.body.func_78790_a(-2.5f, 0.0f, -2.5f, 5, 5, 5, 0.0f);
        (this.leftWingT = new ModelRenderer((ModelBase)this, 0, 4)).func_78793_a(2.5f, 18.0f, 0.5f);
        this.leftWingT.func_78790_a(0.0f, -5.0f, 0.0f, 0, 5, 6, 0.0f);
        this.setRotateAngle(this.leftWingT, 0.2617994f, 0.5235988f, 0.2617994f);
        (this.leftWingB = new ModelRenderer((ModelBase)this, 0, 11)).func_78793_a(2.5f, 18.0f, 0.5f);
        this.leftWingB.func_78790_a(0.0f, 0.0f, 0.0f, 0, 3, 4, 0.0f);
        this.setRotateAngle(this.leftWingB, -0.2617994f, 0.2617994f, -0.2617994f);
        (this.rightWingT = new ModelRenderer((ModelBase)this, 0, 4)).func_78793_a(-2.5f, 18.0f, 0.5f);
        this.rightWingT.func_78790_a(0.0f, -5.0f, 0.0f, 0, 5, 6, 0.0f);
        this.setRotateAngle(this.rightWingT, 0.2617994f, -0.5235988f, -0.2617994f);
        (this.rightWingB = new ModelRenderer((ModelBase)this, 0, 11)).func_78793_a(-2.5f, 18.0f, 0.5f);
        this.rightWingB.func_78790_a(0.0f, 0.0f, 0.0f, 0, 3, 4, 0.0f);
        this.setRotateAngle(this.rightWingB, -0.2617994f, -0.2617994f, 0.2617994f);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        super.func_78088_a(entity, f, f1, f2, f3, f4, f5);
        this.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        this.body.func_78785_a(f5);
        this.leftWingT.func_78785_a(f5);
        this.leftWingB.func_78785_a(f5);
        this.rightWingT.func_78785_a(f5);
        this.rightWingB.func_78785_a(f5);
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
    
    public void func_78087_a(final float f, final float f1, final float f2, final float f3, final float f4, final float f5, final Entity entity) {
        super.func_78087_a(f, f1, f2, f3, f4, f5, entity);
        this.rightWingT.field_78796_g = -(MathHelper.func_76134_b(f2 * 1.7f) * 3.1415927f * 0.5f);
        this.leftWingT.field_78796_g = MathHelper.func_76134_b(f2 * 1.7f) * 3.1415927f * 0.5f;
        this.rightWingB.field_78796_g = -(MathHelper.func_76134_b(f2 * 1.7f) * 3.1415927f * 0.25f);
        this.leftWingB.field_78796_g = MathHelper.func_76134_b(f2 * 1.7f) * 3.1415927f * 0.25f;
    }
}
