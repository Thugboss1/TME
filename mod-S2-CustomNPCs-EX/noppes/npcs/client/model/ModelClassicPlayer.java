// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;

public class ModelClassicPlayer extends ModelPlayerAlt
{
    public ModelClassicPlayer(final float scale) {
        super(scale, false);
    }
    
    @Override
    public void func_78087_a(final float par1, final float par2, final float par3, final float par4, final float par5, final float par6, final Entity entity) {
        super.func_78087_a(par1, par2, par3, par4, par5, par6, entity);
        float j = 2.0f;
        if (entity.func_70051_ag()) {
            j = 1.0f;
        }
        final ModelRenderer field_178723_h = this.field_178723_h;
        field_178723_h.field_78795_f += MathHelper.func_76134_b(par1 * 0.6662f + 3.1415927f) * j * par2;
        final ModelRenderer field_178724_i = this.field_178724_i;
        field_178724_i.field_78795_f += MathHelper.func_76134_b(par1 * 0.6662f) * j * par2;
        final ModelRenderer field_178724_i2 = this.field_178724_i;
        field_178724_i2.field_78808_h += (MathHelper.func_76134_b(par1 * 0.2812f) - 1.0f) * par2;
        final ModelRenderer field_178723_h2 = this.field_178723_h;
        field_178723_h2.field_78808_h += (MathHelper.func_76134_b(par1 * 0.2312f) + 1.0f) * par2;
        this.field_178734_a.field_78795_f = this.field_178724_i.field_78795_f;
        this.field_178734_a.field_78796_g = this.field_178724_i.field_78796_g;
        this.field_178734_a.field_78808_h = this.field_178724_i.field_78808_h;
        this.field_178732_b.field_78795_f = this.field_178723_h.field_78795_f;
        this.field_178732_b.field_78796_g = this.field_178723_h.field_78796_g;
        this.field_178732_b.field_78808_h = this.field_178723_h.field_78808_h;
    }
}
