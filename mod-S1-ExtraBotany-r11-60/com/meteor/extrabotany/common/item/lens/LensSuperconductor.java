// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.lens;

import java.util.Iterator;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.projectile.EntityThrowable;
import vazkii.botania.api.internal.IManaBurst;
import vazkii.botania.api.mana.BurstProperties;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.lens.Lens;

public class LensSuperconductor extends Lens
{
    public void apply(final ItemStack stack, final BurstProperties props) {
        props.maxMana *= (int)8.0f;
        props.motionModifier *= 1.5f;
        props.manaLossPerTick *= 16.0f;
        props.ticksBeforeManaLoss *= (int)0.8f;
    }
    
    public void updateBurst(final IManaBurst burst, final EntityThrowable entity, final ItemStack stack) {
        if (entity.field_70170_p.field_72995_K) {
            return;
        }
        final World world = entity.field_70170_p;
        final int mana = burst.getMana();
        final IBlockState state = world.func_180495_p(burst.getBurstSourceBlockPos().func_177982_a(0, -1, 0));
        final AxisAlignedBB axis = new AxisAlignedBB(entity.field_70165_t - 0.5, entity.field_70163_u - 0.5, entity.field_70161_v - 0.5, entity.field_70142_S + 0.5, entity.field_70137_T + 0.5, entity.field_70136_U + 0.5).func_186662_g(1.0);
        final List<EntityLivingBase> entities = entity.field_70170_p.func_72872_a((Class)EntityLivingBase.class, axis);
        for (final EntityLivingBase items : entities) {
            if (!burst.isFake()) {
                items.func_70097_a(DamageSource.field_76376_m.func_76348_h().func_151518_m().func_76351_m(), (items instanceof EntityPlayer) ? 25.0f : 8.0f);
            }
        }
    }
}
