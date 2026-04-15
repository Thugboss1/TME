// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.lens;

import java.util.Iterator;
import vazkii.botania.api.brew.Brew;
import java.util.List;
import vazkii.botania.common.item.ModItems;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;
import vazkii.botania.api.mana.BurstProperties;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.lens.Lens;

public class LensPotion extends Lens
{
    public void apply(final ItemStack stack, final BurstProperties props) {
        props.motionModifier *= 0.9f;
        props.maxMana *= 4;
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
                if (mana >= 40) {
                    burst.setMana(mana - 40);
                    if (burst.isFake() || entity.field_70170_p.field_72995_K) {
                        continue;
                    }
                    for (final PotionEffect effect : brew.getPotionEffects(stack)) {
                        final PotionEffect newEffect = new PotionEffect(effect.func_188419_a(), effect.func_76459_b() / 3, effect.func_76458_c(), true, true);
                        if (effect.func_188419_a().func_76403_b()) {
                            effect.func_188419_a().func_180793_a((Entity)living, (Entity)living, living, newEffect.func_76458_c(), 1.0);
                        }
                        else {
                            living.func_70690_d(newEffect);
                        }
                    }
                    if (living instanceof EntityPlayer) {
                        ((EntityPlayer)living).func_184811_cZ().func_185145_a(ModItems.manaGun, 20);
                    }
                    burst.setFake(true);
                }
            }
        }
    }
}
