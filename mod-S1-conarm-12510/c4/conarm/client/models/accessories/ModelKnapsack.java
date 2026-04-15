// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.client.models.accessories;

import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelKnapsack extends ModelBase
{
    public ModelRenderer knapsack;
    
    public ModelKnapsack() {
        this.field_78090_t = 32;
        this.field_78089_u = 32;
        (this.knapsack = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.knapsack.func_78790_a(-3.5f, 0.0f, 4.0f, 7, 9, 5, 0.5f);
    }
    
    public void func_78088_a(@Nonnull final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        if (entity.func_70093_af()) {
            GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
            this.setRotateAngle(this.knapsack, 0.5f, 0.0f, 0.0f);
        }
        else {
            this.setRotateAngle(this.knapsack, 0.0f, 0.0f, 0.0f);
        }
        this.knapsack.func_78785_a(f5);
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}
