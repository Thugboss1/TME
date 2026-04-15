// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model.animation;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.Minecraft;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.Entity;

public class AniBow
{
    public static void setRotationAngles(final float par1, final float par2, final float par3, final float par4, final float par5, final float par6, final Entity entity, final ModelBiped model) {
        float ticks = (entity.field_70173_aa - ((EntityNPCInterface)entity).animationStart) / 10.0f;
        if (ticks > 1.0f) {
            ticks = 1.0f;
        }
        float ticks2 = (entity.field_70173_aa + 1 - ((EntityNPCInterface)entity).animationStart) / 10.0f;
        if (ticks2 > 1.0f) {
            ticks2 = 1.0f;
        }
        ticks += (ticks2 - ticks) * Minecraft.func_71410_x().func_184121_ak();
        model.field_78115_e.field_78795_f = ticks;
        model.field_78116_c.field_78795_f = ticks;
        model.field_178724_i.field_78795_f = ticks;
        model.field_178723_h.field_78795_f = ticks;
        model.field_78115_e.field_78798_e = -ticks * 10.0f;
        model.field_78115_e.field_78797_d = ticks * 6.0f;
        model.field_78116_c.field_78798_e = -ticks * 10.0f;
        model.field_78116_c.field_78797_d = ticks * 6.0f;
        model.field_178724_i.field_78798_e = -ticks * 10.0f;
        final ModelRenderer field_178724_i = model.field_178724_i;
        field_178724_i.field_78797_d += ticks * 6.0f;
        model.field_178723_h.field_78798_e = -ticks * 10.0f;
        final ModelRenderer field_178723_h = model.field_178723_h;
        field_178723_h.field_78797_d += ticks * 6.0f;
    }
}
