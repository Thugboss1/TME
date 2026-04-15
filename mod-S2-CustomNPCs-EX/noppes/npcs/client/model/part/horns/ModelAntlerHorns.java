// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model.part.horns;

import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;

public class ModelAntlerHorns extends ModelRenderer
{
    public ModelAntlerHorns(final ModelBiped base) {
        super((ModelBase)base);
        final ModelRenderer right_base_horn = new ModelRenderer((ModelBase)base, 58, 20);
        right_base_horn.func_78789_a(0.0f, -5.0f, 0.0f, 1, 6, 1);
        right_base_horn.func_78793_a(-2.5f, -6.0f, -1.0f);
        this.setRotation(right_base_horn, 0.0f, 0.0f, -0.2f);
        this.func_78792_a(right_base_horn);
        final ModelRenderer right_horn1 = new ModelRenderer((ModelBase)base, 58, 20);
        right_horn1.func_78789_a(0.0f, -5.0f, 0.0f, 1, 5, 1);
        right_horn1.func_78793_a(0.0f, -4.0f, 0.0f);
        this.setRotation(right_horn1, 1.0f, 0.0f, -1.0f);
        right_base_horn.func_78792_a(right_horn1);
        final ModelRenderer right_horn2 = new ModelRenderer((ModelBase)base, 58, 20);
        right_horn2.func_78789_a(0.0f, -4.0f, 0.0f, 1, 5, 1);
        right_horn2.func_78793_a(-0.0f, -6.0f, -0.0f);
        this.setRotation(right_horn2, -0.5f, -0.5f, 0.0f);
        right_base_horn.func_78792_a(right_horn2);
        final ModelRenderer things1 = new ModelRenderer((ModelBase)base, 58, 20);
        things1.func_78789_a(0.0f, -5.0f, 0.0f, 1, 5, 1);
        things1.func_78793_a(0.0f, -3.0f, 1.0f);
        this.setRotation(things1, 2.0f, 0.5f, 0.5f);
        right_horn2.func_78792_a(things1);
        final ModelRenderer things2 = new ModelRenderer((ModelBase)base, 58, 20);
        things2.func_78789_a(0.0f, -5.0f, 0.0f, 1, 5, 1);
        things2.func_78793_a(0.0f, -3.0f, 1.0f);
        this.setRotation(things2, 2.0f, -0.5f, -0.5f);
        right_horn2.func_78792_a(things2);
        final ModelRenderer left_base_horn = new ModelRenderer((ModelBase)base, 58, 20);
        left_base_horn.func_78789_a(0.0f, -5.0f, 0.0f, 1, 6, 1);
        left_base_horn.func_78793_a(1.5f, -6.0f, -1.0f);
        this.setRotation(left_base_horn, 0.0f, 0.0f, 0.2f);
        this.func_78792_a(left_base_horn);
        final ModelRenderer left_horn1 = new ModelRenderer((ModelBase)base, 58, 20);
        left_horn1.func_78789_a(0.0f, -5.0f, 0.0f, 1, 5, 1);
        left_horn1.func_78793_a(0.0f, -5.0f, 0.0f);
        this.setRotation(left_horn1, 1.0f, 0.0f, 1.0f);
        left_base_horn.func_78792_a(left_horn1);
        final ModelRenderer left_horn2 = new ModelRenderer((ModelBase)base, 58, 20);
        left_horn2.func_78789_a(0.0f, -4.0f, 0.0f, 1, 5, 1);
        left_horn2.func_78793_a(0.0f, -6.0f, 1.0f);
        this.setRotation(left_horn2, -0.5f, 0.5f, 0.0f);
        left_base_horn.func_78792_a(left_horn2);
        final ModelRenderer things3 = new ModelRenderer((ModelBase)base, 58, 20);
        things3.func_78789_a(0.0f, -5.0f, 0.0f, 1, 5, 1);
        things3.func_78793_a(0.0f, -3.0f, 1.0f);
        this.setRotation(things3, 2.0f, -0.5f, -0.5f);
        left_horn2.func_78792_a(things3);
        final ModelRenderer things4 = new ModelRenderer((ModelBase)base, 58, 20);
        things4.func_78789_a(0.0f, -5.0f, 0.0f, 1, 5, 1);
        things4.func_78793_a(0.0f, -3.0f, 1.0f);
        this.setRotation(things4, 2.0f, 0.5f, 0.5f);
        left_horn2.func_78792_a(things4);
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
