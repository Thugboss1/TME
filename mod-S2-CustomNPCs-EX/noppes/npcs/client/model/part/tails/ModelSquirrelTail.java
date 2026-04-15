// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model.part.tails;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;

public class ModelSquirrelTail extends ModelRenderer
{
    private ModelBiped base;
    
    public ModelSquirrelTail(final ModelBiped base) {
        super((ModelBase)base);
        this.base = base;
        final ModelRenderer Shape1 = new ModelRenderer((ModelBase)base, 0, 0);
        Shape1.func_78789_a(-1.0f, -1.0f, -1.0f, 2, 2, 3);
        Shape1.func_78793_a(0.0f, -1.0f, 3.0f);
        this.setRotation(Shape1, 0.0f, 0.0f, 0.0f);
        this.func_78792_a(Shape1);
        final ModelRenderer Shape2 = new ModelRenderer((ModelBase)base, 0, 9);
        Shape2.func_78789_a(-2.0f, -5.0f, -1.0f, 4, 5, 3);
        Shape2.func_78793_a(0.0f, 0.0f, 1.0f);
        this.setRotation(Shape2, -0.37f, 0.0f, 0.0f);
        Shape1.func_78792_a(Shape2);
        final ModelRenderer Shape3 = new ModelRenderer((ModelBase)base, 0, 18);
        Shape3.func_78789_a(-2.466667f, -6.0f, -1.0f, 5, 7, 3);
        Shape3.func_78793_a(0.0f, -5.0f, 0.0f);
        this.setRotation(Shape3, 0.3f, 0.0f, 0.0f);
        Shape2.func_78792_a(Shape3);
        final ModelRenderer Shape4 = new ModelRenderer((ModelBase)base, 25, 0);
        Shape4.func_78789_a(-3.0f, -0.6f, -1.0f, 6, 5, 3);
        Shape4.func_78793_a(0.0f, -5.0f, 1.0f);
        this.setRotation(Shape4, 2.5f, 0.0f, 0.0f);
        Shape3.func_78792_a(Shape4);
        final ModelRenderer Shape5 = new ModelRenderer((ModelBase)base, 25, 10);
        Shape5.func_78789_a(-3.0f, -2.0f, -1.0f, 6, 3, 5);
        Shape5.func_78793_a(0.0f, 3.5f, 0.0f);
        this.setRotation(Shape5, -2.5f, 0.0f, 0.0f);
        Shape4.func_78792_a(Shape5);
    }
    
    public void setRotationAngles(final float par1, final float par2, final float par3, final float par4, final float par5, final float par6, final Entity entity) {
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
