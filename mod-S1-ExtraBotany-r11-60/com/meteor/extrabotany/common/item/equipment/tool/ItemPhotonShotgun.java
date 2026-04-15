// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.tool;

import java.util.Iterator;
import java.util.List;
import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.util.math.RayTraceResult;
import vazkii.botania.api.internal.IManaBurst;
import vazkii.botania.api.mana.BurstProperties;
import vazkii.botania.common.entity.EntityManaBurst;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import vazkii.botania.api.mana.ILensEffect;
import com.meteor.extrabotany.common.item.ItemMod;

public class ItemPhotonShotgun extends ItemMod implements ILensEffect
{
    public ItemPhotonShotgun() {
        super("photonshotgun");
        this.func_77625_d(1);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!world.field_72995_K) {
            for (int i = 0; i < 12; ++i) {
                final EntityManaBurst burst = getBurst(player, player.func_184614_ca());
                burst.func_184538_a((Entity)player, (float)(player.field_70125_A - 8.0f + Math.random() * 16.0), (float)(player.field_70177_z - 8.0f + Math.random() * 16.0), 0.0f, 3.2f, 0.0f);
                player.field_70170_p.func_72838_d((Entity)burst);
            }
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    public static EntityManaBurst getBurst(final EntityPlayer player, final ItemStack stack) {
        final EntityManaBurst burst = new EntityManaBurst(player, EnumHand.MAIN_HAND);
        final float motionModifier = 10.0f;
        burst.setColor(16119285);
        burst.setMana(120);
        burst.setStartingMana(120);
        burst.setMinManaLoss(40);
        burst.setManaLossPerTick(10.0f);
        burst.setGravity(0.0f);
        burst.setMotion(burst.field_70159_w * motionModifier, burst.field_70181_x * motionModifier, burst.field_70179_y * motionModifier);
        final ItemStack lens = stack.func_77946_l();
        burst.setSourceLens(lens);
        return burst;
    }
    
    public void apply(final ItemStack stack, final BurstProperties props) {
    }
    
    public boolean collideBurst(final IManaBurst burst, final RayTraceResult arg1, final boolean arg2, final boolean dead, final ItemStack arg4) {
        return dead;
    }
    
    public boolean doParticles(final IManaBurst burst, final ItemStack stack) {
        return true;
    }
    
    public void updateBurst(final IManaBurst burst, final ItemStack stack) {
        final EntityThrowable entity = (EntityThrowable)burst;
        final AxisAlignedBB axis1 = new AxisAlignedBB(entity.field_70165_t - 0.699999988079071, entity.field_70163_u - 0.699999988079071, entity.field_70161_v - 0.699999988079071, entity.field_70142_S + 0.699999988079071, entity.field_70137_T + 0.699999988079071, entity.field_70136_U + 0.699999988079071);
        final List<EntityLivingBase> entities = entity.field_70170_p.func_72872_a((Class)EntityLivingBase.class, axis1);
        for (final EntityLivingBase living : entities) {
            if (living instanceof EntityPlayer) {
                continue;
            }
            living.func_70097_a(DamageSource.field_76377_j, 5.0f);
            ExtraBotanyAPI.dealTrueDamage(living, living, 0.5f);
        }
    }
}
