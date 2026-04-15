// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.model.animation;

import net.minecraft.client.Minecraft;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.entity.Entity;

public class AniYes
{
    public static void setRotationAngles(final float par1, final float par2, final float par3, final float par4, final float par5, final float par6, final Entity entity, final ModelBiped model) {
        float ticks = (entity.field_70173_aa - ((EntityNPCInterface)entity).animationStart) / 8.0f;
        final float ticks2 = (entity.field_70173_aa + 1 - ((EntityNPCInterface)entity).animationStart) / 8.0f;
        ticks += (ticks2 - ticks) * Minecraft.func_71410_x().func_184121_ak();
        ticks %= 2.0f;
        float ani = ticks - 0.5f;
        if (ticks > 1.0f) {
            ani = 1.5f - ticks;
        }
        model.field_78116_c.field_78795_f = ani;
    }
}
