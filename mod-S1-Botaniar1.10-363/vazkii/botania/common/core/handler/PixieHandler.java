// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.handler;

import net.minecraft.init.MobEffects;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.items.IItemHandler;
import java.util.Iterator;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.potion.PotionEffect;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.common.item.equipment.armor.elementium.ItemElementiumHelm;
import vazkii.botania.common.entity.EntityPixie;
import baubles.api.BaublesApi;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.core.helper.PlayerHelper;
import vazkii.botania.api.item.IPixieSpawner;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraft.potion.Potion;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "botania")
public final class PixieHandler
{
    private static final Potion[] potions;
    
    private PixieHandler() {
    }
    
    @SubscribeEvent
    public static void onDamageTaken(final LivingHurtEvent event) {
        if (!event.getEntityLiving().field_70170_p.field_72995_K && event.getEntityLiving() instanceof EntityPlayer && event.getSource().func_76346_g() instanceof EntityLivingBase) {
            final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
            final ItemStack stack = PlayerHelper.getFirstHeldItemClass(player, IPixieSpawner.class);
            float chance = getChance(stack);
            for (final ItemStack element : player.field_71071_by.field_70460_b) {
                chance += getChance(element);
            }
            final IItemHandler baubles = (IItemHandler)BaublesApi.getBaublesHandler(player);
            for (int i = 0; i < baubles.getSlots(); ++i) {
                chance += getChance(baubles.getStackInSlot(i));
            }
            if (Math.random() < chance) {
                final EntityPixie pixie = new EntityPixie(player.field_70170_p);
                pixie.func_70107_b(player.field_70165_t, player.field_70163_u + 2.0, player.field_70161_v);
                if (((ItemElementiumHelm)ModItems.elementiumHelm).hasArmorSet(player)) {
                    pixie.setApplyPotionEffect(new PotionEffect(PixieHandler.potions[event.getEntityLiving().field_70170_p.field_73012_v.nextInt(PixieHandler.potions.length)], 40, 0));
                }
                float dmg = 4.0f;
                if (!stack.func_190926_b() && stack.func_77973_b() == ModItems.elementiumSword) {
                    dmg += 2.0f;
                }
                pixie.setProps((EntityLivingBase)event.getSource().func_76346_g(), (EntityLivingBase)player, 0, dmg);
                pixie.func_180482_a(player.field_70170_p.func_175649_E(new BlockPos((Entity)pixie)), (IEntityLivingData)null);
                player.field_70170_p.func_72838_d((Entity)pixie);
            }
        }
    }
    
    private static float getChance(final ItemStack stack) {
        if (stack.func_190926_b() || !(stack.func_77973_b() instanceof IPixieSpawner)) {
            return 0.0f;
        }
        return ((IPixieSpawner)stack.func_77973_b()).getPixieChance(stack);
    }
    
    static {
        potions = new Potion[] { MobEffects.field_76440_q, MobEffects.field_82731_v, MobEffects.field_76421_d, MobEffects.field_76437_t };
    }
}
