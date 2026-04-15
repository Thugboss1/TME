// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;

public class LensBounce extends Lens
{
    @Override
    public boolean collideBurst(final IManaBurst burst, final EntityThrowable entity, final RayTraceResult pos, final boolean isManaBlock, boolean dead, final ItemStack stack) {
        if (!isManaBlock && pos.field_72308_g == null && pos.func_178782_a() != null) {
            final BlockPos coords = burst.getBurstSourceBlockPos();
            if (!coords.equals((Object)pos.func_178782_a())) {
                final Vector3 currentMovementVec = new Vector3(entity.field_70159_w, entity.field_70181_x, entity.field_70179_y);
                final EnumFacing dir = pos.field_178784_b;
                final Vector3 normalVector = new Vector3(dir.func_82601_c(), dir.func_96559_d(), dir.func_82599_e()).normalize();
                final Vector3 movementVec = normalVector.multiply(-2.0 * currentMovementVec.dotProduct(normalVector)).add(currentMovementVec);
                burst.setMotion(movementVec.x, movementVec.y, movementVec.z);
                dead = false;
            }
        }
        return dead;
    }
}
