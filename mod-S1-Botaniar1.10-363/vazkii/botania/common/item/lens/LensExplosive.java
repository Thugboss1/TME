// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;

public class LensExplosive extends Lens
{
    @Override
    public boolean collideBurst(final IManaBurst burst, final EntityThrowable entity, final RayTraceResult pos, final boolean isManaBlock, boolean dead, final ItemStack stack) {
        if (!entity.field_70170_p.field_72995_K && !burst.isFake()) {
            final BlockPos coords = burst.getBurstSourceBlockPos();
            if (pos.field_72308_g == null && !isManaBlock && (pos.func_178782_a() == null || !coords.equals((Object)pos.func_178782_a()))) {
                entity.field_70170_p.func_72876_a((Entity)entity, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, burst.getMana() / 50.0f, true);
            }
        }
        else {
            dead = false;
        }
        return dead;
    }
}
