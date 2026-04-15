// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.client.models.accessories;

import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import javax.annotation.Nonnull;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelGoggles extends ModelBase
{
    public ModelRenderer goggles;
    
    public ModelGoggles() {
        this.field_78090_t = 64;
        this.field_78089_u = 32;
        (this.goggles = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.goggles.func_78790_a(-5.0f, -5.5f, -5.4f, 10, 4, 10, 0.7f);
    }
    
    public void func_78088_a(@Nonnull final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        if (entity.func_70093_af()) {
            GlStateManager.func_179109_b(0.0f, 0.2f, 0.0f);
        }
        final Render<?> render = (Render<?>)Minecraft.func_71410_x().func_175598_ae().func_78713_a(entity);
        if (render instanceof RenderLivingBase) {
            final ModelBase model = ((RenderLivingBase)render).func_177087_b();
            if (model instanceof ModelBiped) {
                ModelBiped.func_178685_a(((ModelBiped)model).field_78116_c, this.goggles);
            }
        }
        this.goggles.func_78785_a(f5);
    }
    
    public void setRotateAngle(final ModelRenderer modelRenderer, final float x, final float y, final float z) {
        modelRenderer.field_78795_f = x;
        modelRenderer.field_78796_g = y;
        modelRenderer.field_78808_h = z;
    }
}
