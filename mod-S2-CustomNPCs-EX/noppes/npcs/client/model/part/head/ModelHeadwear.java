// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model.part.head;

import net.minecraft.client.model.ModelRenderer;
import noppes.npcs.client.model.Model2DRenderer;
import noppes.npcs.constants.EnumParts;
import net.minecraft.client.model.ModelBase;
import noppes.npcs.client.model.ModelScaleRenderer;

public class ModelHeadwear extends ModelScaleRenderer
{
    public ModelHeadwear(final ModelBase base) {
        super(base, EnumParts.HEAD);
        final Model2DRenderer right = new Model2DRenderer(base, 32.0f, 8.0f, 8, 8);
        right.func_78793_a(-4.641f, 0.8f, 4.64f);
        right.setScale(0.58f);
        right.setThickness(0.65f);
        this.setRotation(right, 0.0f, 1.5707964f, 0.0f);
        this.func_78792_a((ModelRenderer)right);
        final Model2DRenderer left = new Model2DRenderer(base, 48.0f, 8.0f, 8, 8);
        left.func_78793_a(4.639f, 0.8f, -4.64f);
        left.setScale(0.58f);
        left.setThickness(0.65f);
        this.setRotation(left, 0.0f, -1.5707964f, 0.0f);
        this.func_78792_a((ModelRenderer)left);
        final Model2DRenderer front = new Model2DRenderer(base, 40.0f, 8.0f, 8, 8);
        front.func_78793_a(-4.64f, 0.801f, -4.641f);
        front.setScale(0.58f);
        front.setThickness(0.65f);
        this.setRotation(front, 0.0f, 0.0f, 0.0f);
        this.func_78792_a((ModelRenderer)front);
        final Model2DRenderer back = new Model2DRenderer(base, 56.0f, 8.0f, 8, 8);
        back.func_78793_a(4.64f, 0.801f, 4.639f);
        back.setScale(0.58f);
        back.setThickness(0.65f);
        this.setRotation(back, 0.0f, 3.1415927f, 0.0f);
        this.func_78792_a((ModelRenderer)back);
        final Model2DRenderer top = new Model2DRenderer(base, 40.0f, 0.0f, 8, 8);
        top.func_78793_a(-4.64f, -8.5f, -4.64f);
        top.setScale(0.5799f);
        top.setThickness(0.65f);
        this.setRotation(top, -1.5707964f, 0.0f, 0.0f);
        this.func_78792_a((ModelRenderer)top);
        final Model2DRenderer bottom = new Model2DRenderer(base, 48.0f, 0.0f, 8, 8);
        bottom.func_78793_a(-4.64f, 0.0f, -4.64f);
        bottom.setScale(0.5799f);
        bottom.setThickness(0.65f);
        this.setRotation(bottom, -1.5707964f, 0.0f, 0.0f);
        this.func_78792_a((ModelRenderer)bottom);
    }
    
    @Override
    public void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
