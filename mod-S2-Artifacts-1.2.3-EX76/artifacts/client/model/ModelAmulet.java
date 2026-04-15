// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.client.model;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelAmulet extends ModelBase
{
    public ModelRenderer boxChain;
    public ModelRenderer boxGem;
    
    public ModelAmulet() {
        this.field_78090_t = 32;
        this.field_78089_u = 16;
        this.boxChain = new ModelRenderer((ModelBase)this, 0, 0);
        this.boxGem = new ModelRenderer((ModelBase)this, 24, 0);
        this.boxChain.func_78790_a(-4.0f, 0.0f, -2.0f, 8, 12, 4, 0.0f);
        this.boxGem.func_78790_a(-0.5f, 3.0f, -4.5f, 1, 1, 1, 0.0f);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float scale) {
        GlStateManager.func_179137_b(0.0, -0.02, 0.0);
        GlStateManager.func_179152_a(1.1666666f, 1.1666666f, 1.1666666f);
        this.boxChain.func_78785_a(scale);
        GlStateManager.func_179152_a(1.0f, 1.0f, 0.5f);
        this.boxGem.func_78785_a(scale);
    }
}
