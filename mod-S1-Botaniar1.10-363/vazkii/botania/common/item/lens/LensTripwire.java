// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import java.util.List;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;
import net.minecraft.entity.Entity;
import vazkii.botania.api.mana.IManaSpreader;
import net.minecraft.item.ItemStack;

public class LensTripwire extends Lens
{
    private static final String TAG_TRIPPED = "botania:triwireLensTripped";
    
    @Override
    public boolean allowBurstShooting(final ItemStack stack, final IManaSpreader spreader, final boolean redstone) {
        final IManaBurst burst = spreader.runBurstSimulation();
        final Entity e = (Entity)burst;
        return e.getEntityData().func_74767_n("botania:triwireLensTripped");
    }
    
    @Override
    public void updateBurst(final IManaBurst burst, final EntityThrowable entity, final ItemStack stack) {
        if (burst.isFake()) {
            if (entity.field_70170_p.field_72995_K) {
                return;
            }
            final AxisAlignedBB axis = new AxisAlignedBB(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, entity.field_70142_S, entity.field_70137_T, entity.field_70136_U).func_186662_g(0.25);
            final List<EntityLivingBase> entities = entity.field_70170_p.func_72872_a((Class)EntityLivingBase.class, axis);
            if (!entities.isEmpty()) {
                final Entity e = (Entity)burst;
                e.getEntityData().func_74757_a("botania:triwireLensTripped", true);
            }
        }
    }
}
