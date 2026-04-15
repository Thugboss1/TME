// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.client.models.accessories;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelCloak extends ModelBase
{
    public ModelRenderer right;
    public ModelRenderer left;
    public ModelRenderer hood;
    public ModelRenderer anchor;
    
    public ModelCloak() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        this.anchor = new ModelRenderer((ModelBase)this, 0, 0);
        (this.hood = new ModelRenderer((ModelBase)this, 0, 22)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.hood.func_78790_a(-5.0f, -3.5f, -3.0f, 10, 5, 13, 0.45f);
        this.setRotateAngle(this.hood, 0.13962634f, 0.0f, 0.0f);
        this.right = new ModelRenderer((ModelBase)this, 0, 0);
        this.right.field_78809_i = true;
        this.right.func_78793_a(5.0f, 0.0f, 0.0f);
        this.right.func_78790_a(-5.0f, -3.5f, -4.0f, 10, 12, 10, 0.45f);
        this.setRotateAngle(this.right, 0.0f, -0.13962634f, -0.06981317f);
        (this.left = new ModelRenderer((ModelBase)this, 0, 40)).func_78793_a(-5.0f, 0.0f, 0.0f);
        this.left.func_78790_a(-5.0f, -3.5f, -4.0f, 10, 7, 10, 0.45f);
        this.setRotateAngle(this.left, 0.0f, 0.13962634f, 0.06981317f);
        this.anchor.func_78792_a(this.hood);
        this.anchor.func_78792_a(this.right);
        this.anchor.func_78792_a(this.left);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        if (entity.func_70093_af()) {
            GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
            this.setRotateAngle(this.anchor, 0.5f, 0.0f, 0.0f);
        }
        else {
            this.setRotateAngle(this.anchor, 0.0f, 0.0f, 0.0f);
        }
        this.anchor.func_78785_a(f5);
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}
