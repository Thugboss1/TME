// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model.animation;

import net.minecraft.client.Minecraft;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.Entity;

public class AniWaving
{
    public static void setRotationAngles(final float par1, final float par2, final float par3, final float par4, final float par5, final float par6, final Entity entity, final ModelBiped base) {
        float f = MathHelper.func_76126_a(entity.field_70173_aa * 0.27f);
        final float f2 = MathHelper.func_76126_a((entity.field_70173_aa + 1) * 0.27f);
        f += (f2 - f) * Minecraft.func_71410_x().func_184121_ak();
        base.field_178723_h.field_78795_f = -0.1f;
        base.field_178723_h.field_78796_g = 0.0f;
        base.field_178723_h.field_78808_h = (float)(2.141592653589793 - f * 0.5f);
    }
}
