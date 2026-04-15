// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.client.model;

import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelUltimatePendant extends ModelBase
{
    public ModelRenderer bipedBody;
    public ModelRenderer gem;
    
    public ModelUltimatePendant() {
        this.field_78090_t = 64;
        this.field_78089_u = 32;
        (this.bipedBody = new ModelRenderer((ModelBase)this, 0, 0)).func_78790_a(-8.5f, 0.0f, -4.0f, 17, 24, 8, 0.0f);
        (this.gem = new ModelRenderer((ModelBase)this, 50, 0)).func_78790_a(1.0f, -1.0f, 0.0f, 3, 3, 1, 0.0f);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float ageInTicks, final float f3, final float f4, final float scale) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, -0.02f, 0.0f);
        GlStateManager.func_179152_a(1.1666666f, 1.1666666f, 1.1666666f);
        GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
        this.bipedBody.func_78785_a(scale);
        GlStateManager.func_179137_b(-0.15625, 0.375, -0.28125);
        final float lastLightmapX = OpenGlHelper.lastBrightnessX;
        final float lastLightmapY = OpenGlHelper.lastBrightnessY;
        float light = 2.0f * (ageInTicks % 100.0f);
        if (ageInTicks % 200.0f < 100.0f) {
            light = 200.0f - light;
        }
        light += 40.0f;
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, light, light);
        this.gem.func_78785_a(scale);
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, lastLightmapX, lastLightmapY);
        GlStateManager.func_179121_F();
    }
}
