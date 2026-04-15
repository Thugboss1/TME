// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.lens;

import java.util.Iterator;
import java.util.List;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;

public class LensDamage extends Lens
{
    @Override
    public void updateBurst(final IManaBurst burst, final EntityThrowable entity, final ItemStack stack) {
        if (entity.field_70170_p.field_72995_K) {
            return;
        }
        final AxisAlignedBB axis = new AxisAlignedBB(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, entity.field_70142_S, entity.field_70137_T, entity.field_70136_U).func_186662_g(1.0);
        final List<EntityLivingBase> entities = entity.field_70170_p.func_72872_a((Class)EntityLivingBase.class, axis);
        for (final EntityLivingBase living : entities) {
            if (living instanceof EntityPlayer) {
                continue;
            }
            if (living.field_70737_aN != 0) {
                continue;
            }
            final int mana = burst.getMana();
            if (mana < 16) {
                continue;
            }
            burst.setMana(mana - 16);
            if (!burst.isFake()) {
                living.func_70097_a(DamageSource.field_76376_m, 8.0f);
                break;
            }
            break;
        }
    }
}
