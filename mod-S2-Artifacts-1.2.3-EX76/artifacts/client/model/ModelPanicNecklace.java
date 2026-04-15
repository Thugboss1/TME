// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelPanicNecklace extends ModelBase
{
    public ModelRenderer bipedBody;
    public ModelRenderer gem2;
    public ModelRenderer gem1;
    public ModelRenderer gem3;
    public ModelRenderer gem4;
    
    public ModelPanicNecklace() {
        this.field_78090_t = 64;
        this.field_78089_u = 32;
        (this.bipedBody = new ModelRenderer((ModelBase)this, 0, 0)).func_78790_a(-8.5f, 0.0f, -4.0f, 17, 24, 8, 0.0f);
        this.gem1 = new ModelRenderer((ModelBase)this, 50, 0);
        this.gem2 = new ModelRenderer((ModelBase)this, 56, 0);
        this.gem3 = new ModelRenderer((ModelBase)this, 50, 3);
        this.gem4 = new ModelRenderer((ModelBase)this, 58, 4);
        this.gem1.func_78790_a(0.0f, 0.0f, 0.0f, 2, 2, 1, 0.0f);
        this.gem2.func_78790_a(3.0f, 0.0f, 0.0f, 2, 2, 1, 0.0f);
        this.gem3.func_78790_a(1.0f, 1.0f, 0.0f, 3, 2, 1, 0.0f);
        this.gem4.func_78790_a(2.0f, 3.0f, 0.0f, 1, 1, 1, 0.0f);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float f5) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, -0.02f, 0.0f);
        GlStateManager.func_179152_a(1.1666666f, 1.1666666f, 1.1666666f);
        GlStateManager.func_179152_a(0.5f, 0.5f, 0.5f);
        this.bipedBody.func_78785_a(f5);
        GlStateManager.func_179137_b(-0.15625, 0.375, -0.28125);
        this.gem4.func_78785_a(f5);
        this.gem3.func_78785_a(f5);
        this.gem2.func_78785_a(f5);
        this.gem1.func_78785_a(f5);
        GlStateManager.func_179121_F();
    }
}
