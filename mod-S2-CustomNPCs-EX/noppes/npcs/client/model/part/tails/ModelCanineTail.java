// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model.part.tails;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;

public class ModelCanineTail extends ModelRenderer
{
    ModelRenderer Base_1;
    ModelRenderer BaseB_1;
    ModelRenderer Mid_1;
    ModelRenderer Mid_2;
    ModelRenderer MidB_1;
    ModelRenderer End_1;
    
    public ModelCanineTail(final ModelBiped base) {
        super((ModelBase)base);
        (this.Base_1 = new ModelRenderer((ModelBase)base, 56, 16)).func_78789_a(-1.0f, 0.0f, -3.0f, 2, 3, 2);
        this.Base_1.func_78793_a(0.0f, 1.0f, -1.2f);
        this.setRotation(this.Base_1, -0.4490659f, 3.141593f, 0.0f);
        this.func_78792_a(this.Base_1);
        (this.BaseB_1 = new ModelRenderer((ModelBase)base, 56, 16)).func_78789_a(-0.5f, 0.0f, -1.5f, 1, 3, 1);
        this.Base_1.func_78792_a(this.BaseB_1);
        (this.Mid_1 = new ModelRenderer((ModelBase)base, 56, 20)).func_78789_a(-1.0f, 3.0f, -2.8f, 2, 2, 2);
        this.setRotation(this.Mid_1, -0.16f, 0.0f, 0.0f);
        this.Base_1.func_78792_a(this.Mid_1);
        (this.Mid_2 = new ModelRenderer((ModelBase)base, 56, 22)).func_78789_a(-1.5f, 5.0f, -1.5f, 3, 6, 2);
        this.Mid_2.func_78793_a(0.0f, 0.0f, -1.5f);
        this.setRotation(this.Mid_2, -0.0f, 0.0f, 0.0f);
        this.Mid_1.func_78792_a(this.Mid_2);
        final ModelRenderer Mid_2b = new ModelRenderer((ModelBase)base, 56, 23);
        Mid_2b.func_78789_a(-1.5f, 5.0f, -1.5f, 3, 6, 1);
        this.setRotation(Mid_2b, -0.0f, 3.1415927f, 0.0f);
        this.Mid_2.func_78792_a(Mid_2b);
        (this.MidB_1 = new ModelRenderer((ModelBase)base, 56, 20)).func_78789_a(-0.5f, 3.0f, -1.0f, 1, 2, 1);
        this.Mid_1.func_78792_a(this.MidB_1);
        (this.End_1 = new ModelRenderer((ModelBase)base, 56, 29)).func_78789_a(-1.0f, 10.7f, -1.0f, 2, 1, 2);
        this.Mid_2.func_78792_a(this.End_1);
    }
    
    private void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
    
    public void setRotationAngles(final float f, final float f1, final float f2, final float f3, final float f4, final float f5, final Entity entity) {
        this.Base_1.field_78795_f = -0.5490659f - f1 * 0.7f;
        this.Base_1.field_78796_g = 3.141593f + this.field_78796_g * 0.1f;
        this.Mid_1.field_78796_g = this.field_78796_g * 0.2f;
        this.Mid_2.field_78796_g = this.field_78796_g * 0.2f;
    }
}
