// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.client.models.accessories;

import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelBelt extends ModelBase
{
    public ModelRenderer anchor;
    public ModelRenderer belt;
    public ModelRenderer buckle;
    
    public ModelBelt() {
        this.field_78089_u = 32;
        this.field_78090_t = 32;
        this.anchor = new ModelRenderer((ModelBase)this, 0, 0);
        (this.belt = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 9.5f, 0.0f);
        this.belt.func_78790_a(-4.5f, 0.0f, -2.5f, 9, 2, 5, 0.7f);
        (this.buckle = new ModelRenderer((ModelBase)this, 0, 7)).func_78793_a(0.0f, 9.5f, 0.0f);
        this.buckle.func_78790_a(-2.0f, -1.0f, -3.3f, 4, 4, 1, 0.4f);
        this.anchor.func_78792_a(this.belt);
        this.anchor.func_78792_a(this.buckle);
    }
    
    public void func_78088_a(@Nonnull final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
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
