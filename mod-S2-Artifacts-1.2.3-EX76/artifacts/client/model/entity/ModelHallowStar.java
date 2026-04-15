// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.client.model.entity;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class ModelHallowStar extends ModelBase
{
    public ModelRenderer box1;
    public ModelRenderer box2;
    
    public ModelHallowStar() {
        this.field_78090_t = 32;
        this.field_78089_u = 32;
        this.box1 = new ModelRenderer((ModelBase)this, 0, 0);
        this.box2 = new ModelRenderer((ModelBase)this, 0, 16);
        this.box1.func_78789_a(-1.5f, -4.0f, -4.0f, 2, 8, 8);
        this.box2.func_78789_a(-0.5f, -4.0f, -4.0f, 2, 8, 8);
        this.box1.field_78795_f = 0.7853982f;
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float ageInTicks, final float f3, final float f4, final float scale) {
        GlStateManager.func_179114_b(ageInTicks / 2.5f, 0.7071f, 0.0f, 0.7071f);
        GlStateManager.func_179114_b(ageInTicks, 0.0f, 1.0f, 0.0f);
        this.box1.func_78785_a(scale);
        this.box2.func_78785_a(scale);
    }
}
