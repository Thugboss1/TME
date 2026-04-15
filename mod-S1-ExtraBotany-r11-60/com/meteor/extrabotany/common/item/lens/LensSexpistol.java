// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.lens;

import java.util.Iterator;
import java.util.List;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;
import vazkii.botania.common.item.lens.Lens;

public class LensSexpistol extends Lens
{
    private static final String TAG_HOME_ID = "homeID";
    
    public void updateBurst(final IManaBurst burst, final EntityThrowable entity, final ItemStack stack) {
        final AxisAlignedBB axis = new AxisAlignedBB(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, entity.field_70142_S, entity.field_70137_T, entity.field_70136_U).func_186662_g(3.0);
        final List<EntityLivingBase> entities = entity.field_70170_p.func_72872_a((Class)EntityLivingBase.class, axis);
        final int homeID = entity.getEntityData().func_74762_e("homeID");
        final Iterator<EntityLivingBase> iterator = entities.iterator();
        if (iterator.hasNext()) {
            final EntityLivingBase living = iterator.next();
            entity.getEntityData().func_74768_a("homeID", living.func_145782_y());
        }
        final Entity result = entity.field_70170_p.func_73045_a(homeID);
        if (result != null && result.func_70032_d((Entity)entity) < 3.0f && !burst.isFake()) {
            final Vector3 vecEntity = Vector3.fromEntityCenter(result);
            final Vector3 vecThis = Vector3.fromEntityCenter((Entity)entity);
            final Vector3 vecMotion = vecEntity.subtract(vecThis);
            final Vector3 vecCurrentMotion = new Vector3(entity.field_70159_w, entity.field_70181_x, entity.field_70179_y);
            vecMotion.normalize().multiply(vecCurrentMotion.mag());
            burst.setMotion(vecMotion.x, vecMotion.y, vecMotion.z);
        }
    }
}
