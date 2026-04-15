// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model.animation;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.Entity;

public class AniHug
{
    public static void setRotationAngles(final float par1, final float par2, final float par3, final float par4, final float par5, final float par6, final Entity entity, final ModelBiped base) {
        final float f6 = MathHelper.func_76126_a(base.field_78095_p * 3.141593f);
        final float f7 = MathHelper.func_76126_a((1.0f - (1.0f - base.field_78095_p) * (1.0f - base.field_78095_p)) * 3.141593f);
        base.field_178723_h.field_78808_h = 0.0f;
        base.field_178724_i.field_78808_h = 0.0f;
        base.field_178723_h.field_78796_g = -(0.1f - f6 * 0.6f);
        base.field_178724_i.field_78796_g = 0.1f;
        base.field_178723_h.field_78795_f = -1.570796f;
        base.field_178724_i.field_78795_f = -1.570796f;
        final ModelRenderer field_178723_h = base.field_178723_h;
        field_178723_h.field_78795_f -= f6 * 1.2f - f7 * 0.4f;
        final ModelRenderer field_178723_h2 = base.field_178723_h;
        field_178723_h2.field_78808_h += MathHelper.func_76134_b(par3 * 0.09f) * 0.05f + 0.05f;
        final ModelRenderer field_178724_i = base.field_178724_i;
        field_178724_i.field_78808_h -= MathHelper.func_76134_b(par3 * 0.09f) * 0.05f + 0.05f;
        final ModelRenderer field_178723_h3 = base.field_178723_h;
        field_178723_h3.field_78795_f += MathHelper.func_76126_a(par3 * 0.067f) * 0.05f;
        final ModelRenderer field_178724_i2 = base.field_178724_i;
        field_178724_i2.field_78795_f -= MathHelper.func_76126_a(par3 * 0.067f) * 0.05f;
    }
}
