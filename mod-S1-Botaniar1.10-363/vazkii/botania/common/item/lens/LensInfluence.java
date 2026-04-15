// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import java.util.Iterator;
import java.util.List;
import vazkii.botania.common.item.ModItems;
import com.google.common.base.Predicates;
import net.minecraft.entity.item.EntityFallingBlock;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.entity.Entity;
import java.util.Collection;
import net.minecraft.entity.item.EntityXPOrb;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;

public class LensInfluence extends Lens
{
    @Override
    public void updateBurst(final IManaBurst burst, final EntityThrowable entity, final ItemStack stack) {
        if (!burst.isFake()) {
            final double range = 3.5;
            final AxisAlignedBB bounds = new AxisAlignedBB(entity.field_70165_t - range, entity.field_70163_u - range, entity.field_70161_v - range, entity.field_70165_t + range, entity.field_70163_u + range, entity.field_70161_v + range);
            final List<Entity> movables = entity.field_70170_p.func_72872_a((Class)EntityItem.class, bounds);
            movables.addAll(entity.field_70170_p.func_72872_a((Class)EntityXPOrb.class, bounds));
            movables.addAll(entity.field_70170_p.func_72872_a((Class)EntityArrow.class, bounds));
            movables.addAll(entity.field_70170_p.func_72872_a((Class)EntityFallingBlock.class, bounds));
            movables.addAll(entity.field_70170_p.func_175647_a((Class)EntityThrowable.class, bounds, Predicates.instanceOf((Class)IManaBurst.class)));
            for (final Entity movable : movables) {
                if (movable == burst) {
                    continue;
                }
                if (movable instanceof IManaBurst) {
                    final IManaBurst otherBurst = (IManaBurst)movable;
                    final ItemStack lens = otherBurst.getSourceLens();
                    if (lens != null && lens.func_77973_b() == ModItems.lens && lens.func_77952_i() == 12) {
                        continue;
                    }
                    ((IManaBurst)movable).setMotion(entity.field_70159_w, entity.field_70181_x, entity.field_70179_y);
                }
                else {
                    movable.field_70159_w = entity.field_70159_w;
                    movable.field_70181_x = entity.field_70181_x;
                    movable.field_70179_y = entity.field_70179_y;
                }
            }
        }
    }
}
