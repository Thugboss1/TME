// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.block;

import net.minecraft.entity.Entity;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.model.ModelBase;

public class KineticGeneratorRotor extends ModelBase
{
    ModelRenderer rotor1;
    ModelRenderer rotor2;
    ModelRenderer rotor3;
    ModelRenderer rotor4;
    
    public KineticGeneratorRotor(final int radius) {
        this.field_78090_t = 32;
        this.field_78089_u = 256;
        (this.rotor1 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, -4.0f, 1, radius * 8, 8);
        this.rotor1.func_78793_a(-8.0f, 0.0f, 0.0f);
        this.rotor1.func_78787_b(32, 256);
        this.rotor1.field_78809_i = true;
        setRotation(this.rotor1, 0.0f, -0.5f, 0.0f);
        (this.rotor2 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, -4.0f, 1, radius * 8, 8);
        this.rotor2.func_78793_a(-8.0f, 0.0f, 0.0f);
        this.rotor2.func_78787_b(32, 256);
        this.rotor2.field_78809_i = true;
        setRotation(this.rotor2, 3.1f, 0.5f, 0.0f);
        (this.rotor3 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, -4.0f, 1, radius * 8, 8);
        this.rotor3.func_78793_a(-8.0f, 0.0f, 0.0f);
        this.rotor3.func_78787_b(32, 256);
        this.rotor3.field_78809_i = true;
        setRotation(this.rotor3, 4.7f, 0.0f, 0.5f);
        (this.rotor4 = new ModelRenderer((ModelBase)this, 0, 0)).func_78789_a(0.0f, 0.0f, -4.0f, 1, radius * 8, 8);
        this.rotor4.func_78793_a(-8.0f, 0.0f, 0.0f);
        this.rotor4.func_78787_b(32, 256);
        this.rotor4.field_78809_i = true;
        setRotation(this.rotor4, 1.5f, 0.0f, -0.5f);
    }
    
    public void func_78088_a(final Entity entity, final float f, final float f1, final float f2, final float f3, final float f4, final float scale) {
        this.rotor1.func_78785_a(scale);
        this.rotor2.func_78785_a(scale);
        this.rotor3.func_78785_a(scale);
        this.rotor4.func_78785_a(scale);
    }
    
    private static void setRotation(final ModelRenderer model, final float x, final float y, final float z) {
        model.field_78795_f = x;
        model.field_78796_g = y;
        model.field_78808_h = z;
    }
}
