// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelBellows extends ModelBase
{
    final ModelRenderer top;
    final ModelRenderer base;
    final ModelRenderer pipe;
    final ModelRenderer funnel;
    
    public ModelBellows() {
        this.field_78090_t = 64;
        this.field_78089_u = 32;
        (this.top = new ModelRenderer((ModelBase)this, 0, 0)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.top.func_78790_a(-4.0f, -2.0f, -4.0f, 8, 1, 8, 0.0f);
        (this.base = new ModelRenderer((ModelBase)this, 0, 9)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.base.func_78790_a(-5.0f, 6.0f, -5.0f, 10, 2, 10, 0.0f);
        (this.pipe = new ModelRenderer((ModelBase)this, 0, 21)).func_78793_a(0.0f, 16.0f, 0.0f);
        this.pipe.func_78790_a(-1.0f, 6.0f, -8.0f, 2, 2, 3, 0.0f);
        (this.funnel = new ModelRenderer((ModelBase)this, 40, 0)).func_78793_a(0.0f, 0.0f, 0.0f);
        this.funnel.func_78790_a(0.0f, 0.0f, 0.0f, 6, 7, 6, 0.0f);
    }
    
    public void render(final float fract) {
        final float f5 = 0.0625f;
        this.base.func_78785_a(f5);
        this.pipe.func_78785_a(f5);
        final float mov = (1.0f - fract) * 0.5f;
        GlStateManager.func_179109_b(0.0f, mov, 0.0f);
        this.top.func_78785_a(f5);
        GlStateManager.func_179109_b(0.0f, -mov, 0.0f);
        GlStateManager.func_179114_b(180.0f, 1.0f, 0.0f, 0.0f);
        GlStateManager.func_179109_b(-0.19f, -1.375f, -0.19f);
        GlStateManager.func_179152_a(1.0f, fract, 1.0f);
        this.funnel.func_78785_a(f5);
        GlStateManager.func_179152_a(1.0f, 1.0f / fract, 1.0f);
    }
}
