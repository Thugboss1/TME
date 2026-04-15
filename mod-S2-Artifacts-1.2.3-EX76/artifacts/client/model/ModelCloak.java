// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.client.model;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelCloak extends ModelBase
{
    public ModelRenderer collar;
    public ModelRenderer sideL;
    public ModelRenderer sideR;
    
    public ModelCloak() {
        this.field_78090_t = 64;
        this.field_78089_u = 64;
        final float scaleFactor = 0.01f;
        (this.collar = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, -3.0f, -4.5f);
        this.collar.func_78790_a(-5.5f, 0.0f, -1.5f, 11, 5, 11, scaleFactor);
        this.setRotateAngle(this.collar, 0.08726646f, 0.0f, 0.0f);
        this.sideL = new ModelRenderer((ModelBase)this, 0, 16);
        this.sideL.field_78809_i = true;
        this.sideL.func_78793_a(0.0f, 0.0f, 0.0f);
        this.sideL.func_78790_a(-0.5f, -0.5f, -5.5f, 11, 21, 10, scaleFactor);
        this.setRotateAngle(this.sideL, 0.08726646f, -0.08726646f, -0.17453292f);
        (this.sideR = new ModelRenderer((ModelBase)this, 0, 16)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.sideR.func_78790_a(-10.5f, -0.5f, -5.5f, 11, 21, 10, scaleFactor);
        this.setRotateAngle(this.sideR, 0.08726646f, 0.08726646f, 0.17453292f);
    }
    
    public void render(final float scale) {
        this.collar.func_78785_a(scale);
        this.sideL.func_78785_a(scale);
        this.sideR.func_78785_a(scale);
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}
