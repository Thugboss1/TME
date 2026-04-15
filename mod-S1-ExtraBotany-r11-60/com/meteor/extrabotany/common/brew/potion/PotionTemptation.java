// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.brew.potion;

import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.math.AxisAlignedBB;
import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;

public class PotionTemptation extends PotionMod
{
    public PotionTemptation() {
        super("temptation", false, 0, 7);
    }
    
    public void func_76394_a(@Nonnull final EntityLivingBase living, final int amplified) {
        final float range = (float)(7 + 2 * amplified);
        final AxisAlignedBB axis = new AxisAlignedBB(living.field_70165_t - range, living.field_70163_u - range, living.field_70161_v - range, living.field_70165_t + range, living.field_70163_u + range, living.field_70161_v + range);
        final List<EntityLiving> entities = living.field_70170_p.func_72872_a((Class)EntityLiving.class, axis);
        for (final EntityLiving entity : entities) {
            if (entity == living) {
                continue;
            }
            entity.func_70661_as().func_75492_a(living.field_70165_t, living.field_70163_u, living.field_70161_v, 1.2000000476837158);
        }
    }
}
