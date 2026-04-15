// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.potion;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;

public class PotionGravity extends XUPotion
{
    public PotionGravity() {
        super("Gravity", true, 2105376);
    }
    
    public boolean func_76397_a(final int p_76397_1_, final int p_76397_2_) {
        return true;
    }
    
    public void func_76394_a(@Nonnull final EntityLivingBase entity, final int p_76394_2_) {
        if (entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            if (player.field_71075_bZ.field_75100_b) {
                player.field_71075_bZ.field_75100_b = false;
                player.func_71016_p();
            }
            if (entity.field_70181_x > 0.0) {
                entity.field_70181_x *= 1.0;
            }
        }
        double dist = 5.0;
        final Vec3d vec3d = entity.func_174791_d();
        final Vec3d vec3d2 = vec3d.func_72441_c(0.0, -dist, 0.0);
        final RayTraceResult result = entity.field_70170_p.func_147447_a(vec3d, vec3d2, false, false, false);
        if (result != null && result.field_72313_a != RayTraceResult.Type.MISS) {
            final Vec3d hitVec = result.field_72307_f;
            dist = hitVec.func_72438_d(vec3d);
        }
        if (!entity.field_70122_E) {
            entity.field_70181_x -= 0.04 * dist;
        }
    }
}
