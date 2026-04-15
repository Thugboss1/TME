// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model.part.head;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;

public class ModelDuckBeak extends ModelRenderer
{
    ModelRenderer Top3;
    ModelRenderer Top2;
    ModelRenderer Bottom;
    ModelRenderer Left;
    ModelRenderer Right;
    ModelRenderer Middle;
    ModelRenderer Top;
    
    public ModelDuckBeak(final ModelBiped base) {
        super((ModelBase)base);
        (this.Top3 = new ModelRenderer((ModelBase)base, 14, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 2, 1, 3);
        this.Top3.func_78793_a(-1.0f, -2.0f, -5.0f);
        this.setRotation(this.Top3, 0.3346075f, 0.0f, 0.0f);
        this.func_78792_a(this.Top3);
        (this.Top2 = new ModelRenderer((ModelBase)base, 0, 0)).func_78789_a(0.0f, 0.0f, -0.4f, 4, 1, 3);
        this.Top2.func_78793_a(-2.0f, -3.0f, -2.0f);
        this.setRotation(this.Top2, 0.3346075f, 0.0f, 0.0f);
        this.func_78792_a(this.Top2);
        (this.Bottom = new ModelRenderer((ModelBase)base, 24, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 2, 1, 5);
        this.Bottom.func_78793_a(-1.0f, -1.0f, -5.0f);
        this.func_78792_a(this.Bottom);
        this.Left = new ModelRenderer((ModelBase)base, 0, 4);
        this.Left.field_78809_i = true;
        this.Left.func_78789_a(0.0f, 0.0f, 0.0f, 1, 3, 2);
        this.Left.func_78793_a(0.98f, -3.0f, -2.0f);
        this.func_78792_a(this.Left);
        (this.Right = new ModelRenderer((ModelBase)base, 0, 4)).func_78789_a(0.0f, 0.0f, 0.0f, 1, 3, 2);
        this.Right.func_78793_a(-1.98f, -3.0f, -2.0f);
        this.func_78792_a(this.Right);
        (this.Middle = new ModelRenderer((ModelBase)base, 3, 0)).func_78789_a(0.0f, 0.0f, 0.0f, 2, 1, 3);
        this.Middle.func_78793_a(-1.0f, -2.0f, -5.0f);
        this.func_78792_a(this.Middle);
        (this.Top = new ModelRenderer((ModelBase)base, 6, 4)).func_78789_a(0.0f, 0.0f, 0.0f, 2, 2, 1);
        this.Top.func_78793_a(-1.0f, -4.4f, -1.0f);
        this.func_78792_a(this.Top);
    }
    
    public void func_78785_a(final float f) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, 0.0f, -1.0f * f);
        GlStateManager.func_179152_a(0.82f, 0.82f, 0.7f);
        super.func_78785_a(f);
        GlStateManager.func_179121_F();
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
