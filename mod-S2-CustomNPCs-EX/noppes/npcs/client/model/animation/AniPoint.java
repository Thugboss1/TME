// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model.animation;

import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.Entity;

public class AniPoint
{
    public static void setRotationAngles(final float par1, final float par2, final float par3, final float par4, final float par5, final float par6, final Entity entity, final ModelBiped base) {
        base.field_178723_h.field_78795_f = -1.570796f;
        base.field_178723_h.field_78796_g = par4 / 57.295776f;
        base.field_178723_h.field_78808_h = 0.0f;
    }
}
