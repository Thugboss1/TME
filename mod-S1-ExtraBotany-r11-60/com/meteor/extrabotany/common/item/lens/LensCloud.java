// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.lens;

import java.util.Iterator;
import vazkii.botania.api.brew.Brew;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.EntityAreaEffectCloud;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;
import vazkii.botania.api.mana.BurstProperties;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.lens.Lens;

public class LensCloud extends Lens
{
    public void apply(final ItemStack stack, final BurstProperties props) {
        props.motionModifier *= 0.75f;
        props.maxMana *= 5;
        props.manaLossPerTick *= 4.0f;
    }
    
    public void updateBurst(final IManaBurst burst, final EntityThrowable entity, final ItemStack stack) {
        if (entity.field_70170_p.field_72995_K) {
            return;
        }
        final AxisAlignedBB axis = new AxisAlignedBB(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, entity.field_70142_S, entity.field_70137_T, entity.field_70136_U).func_186662_g(1.0);
        final List<EntityLivingBase> entities = entity.field_70170_p.func_72872_a((Class)EntityLivingBase.class, axis);
        final int mana = burst.getMana();
        if (stack.func_77973_b() instanceof ItemLens) {
            final ItemLens lens = (ItemLens)stack.func_77973_b();
            final Brew brew = lens.getBrew(stack);
            for (final EntityLivingBase living : entities) {
                if (mana >= 400) {
                    burst.setMana(mana - 400);
                    if (burst.isFake() || entity.field_70170_p.field_72995_K) {
                        continue;
                    }
                    final EntityAreaEffectCloud cloud = new EntityAreaEffectCloud(entity.field_70170_p, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v);
                    cloud.func_184483_a(3.0f);
                    cloud.func_184495_b(-0.5f);
                    cloud.func_184485_d(10);
                    cloud.func_184487_c(-cloud.func_184490_j() / cloud.func_184489_o());
                    for (final PotionEffect effect : brew.getPotionEffects(stack)) {
                        final PotionEffect newEffect = new PotionEffect(effect.func_188419_a(), effect.func_76459_b() / 4, Math.max(0, effect.func_76458_c()), true, true);
                        cloud.func_184496_a(newEffect);
                    }
                    entity.field_70170_p.func_72838_d((Entity)cloud);
                }
            }
        }
    }
}
