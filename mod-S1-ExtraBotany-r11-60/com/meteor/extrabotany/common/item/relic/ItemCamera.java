// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.relic;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.meteor.extrabotany.api.entity.IEntityWithShield;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import java.util.Iterator;
import net.minecraft.util.EnumActionResult;
import net.minecraft.entity.IProjectile;
import com.meteor.extrabotany.api.entity.IBossProjectile;
import com.meteor.extrabotany.common.entity.EntitySubspace;
import net.minecraft.entity.Entity;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLiving;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.common.MinecraftForge;
import vazkii.botania.api.mana.IManaUsingItem;

public class ItemCamera extends ItemModRelic implements IManaUsingItem
{
    int range;
    
    public ItemCamera() {
        super("camera");
        this.range = 20;
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (this.isRightPlayer(player, stack) && ManaItemHandler.requestManaExactForTool(stack, player, 1500, true) && !world.field_72995_K) {
            for (final EntityLiving living : player.func_130014_f_().func_72872_a((Class)EntityLiving.class, new AxisAlignedBB(player.func_180425_c().func_177982_a(-this.range, -this.range, -this.range), player.func_180425_c().func_177982_a(this.range + 1, this.range + 1, this.range + 1)))) {
                if (living.func_174827_a((EntityPlayerMP)player)) {
                    living.func_70690_d(new PotionEffect(MobEffects.field_76421_d, 100, 5));
                    int time = 200;
                    if (!living.func_184222_aU()) {
                        time = 40;
                    }
                    if (living.getEntityData().func_74762_e("freezeTimes") > 10) {
                        time = 0;
                    }
                    living.getEntityData().func_74768_a("freezeTime", time);
                    living.getEntityData().func_74768_a("freezeTimes", living.getEntityData().func_74762_e("freezeTimes") + 1);
                }
            }
            for (final Entity e : player.func_130014_f_().func_72872_a((Class)Entity.class, new AxisAlignedBB(player.func_180425_c().func_177982_a(-this.range, -this.range, -this.range), player.func_180425_c().func_177982_a(this.range + 1, this.range + 1, this.range + 1)))) {
                if (e instanceof EntitySubspace) {
                    continue;
                }
                if (e instanceof IBossProjectile && ((IBossProjectile)e).isBoss(e)) {
                    continue;
                }
                if (!(e instanceof IProjectile)) {
                    continue;
                }
                e.func_70106_y();
            }
            player.func_184811_cZ().func_185145_a(stack.func_77973_b(), 200);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    @SubscribeEvent
    public void onEntityDamaged(final LivingHurtEvent event) {
        if (event.getEntityLiving() instanceof IEntityWithShield) {
            final EntityLiving living = (EntityLiving)event.getEntityLiving();
            final IEntityWithShield e = (IEntityWithShield)event.getEntityLiving();
            if (e.getShield() > 0) {
                e.setShield(e.getShield() - 1);
                event.setAmount(0.0f);
            }
        }
    }
    
    public boolean usesMana(final ItemStack arg0) {
        return true;
    }
}
