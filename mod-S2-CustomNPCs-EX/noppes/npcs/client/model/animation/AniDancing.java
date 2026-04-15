// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model.animation;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.Entity;

public class AniDancing
{
    public static void setRotationAngles(final float par1, final float par2, final float par3, final float par4, final float par5, final float par6, final Entity entity, final ModelBiped model) {
        float dancing = entity.field_70173_aa / 4.0f;
        final float dancing2 = (entity.field_70173_aa + 1) / 4.0f;
        dancing += (dancing2 - dancing) * Minecraft.func_71410_x().func_184121_ak();
        final float x = (float)Math.sin(dancing);
        final float y = (float)Math.abs(Math.cos(dancing));
        final ModelRenderer field_178720_f = model.field_178720_f;
        final ModelRenderer field_78116_c = model.field_78116_c;
        final float n = x * 0.75f;
        field_78116_c.field_78800_c = n;
        field_178720_f.field_78800_c = n;
        final ModelRenderer field_178720_f2 = model.field_178720_f;
        final ModelRenderer field_78116_c2 = model.field_78116_c;
        final float n2 = y * 1.25f - 0.02f;
        field_78116_c2.field_78797_d = n2;
        field_178720_f2.field_78797_d = n2;
        final ModelRenderer field_178720_f3 = model.field_178720_f;
        final ModelRenderer field_78116_c3 = model.field_78116_c;
        final float n3 = -y * 0.75f;
        field_78116_c3.field_78798_e = n3;
        field_178720_f3.field_78798_e = n3;
        final ModelRenderer field_178724_i = model.field_178724_i;
        field_178724_i.field_78800_c += x * 0.25f;
        final ModelRenderer field_178724_i2 = model.field_178724_i;
        field_178724_i2.field_78797_d += y * 1.25f;
        final ModelRenderer field_178723_h = model.field_178723_h;
        field_178723_h.field_78800_c += x * 0.25f;
        final ModelRenderer field_178723_h2 = model.field_178723_h;
        field_178723_h2.field_78797_d += y * 1.25f;
        model.field_78115_e.field_78800_c = x * 0.25f;
    }
}
