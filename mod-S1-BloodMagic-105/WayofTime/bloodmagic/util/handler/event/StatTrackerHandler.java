// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util.handler.event;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import WayofTime.bloodmagic.livingArmour.tracker.StatTrackerExperience;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeExperience;
import net.minecraftforge.event.entity.player.PlayerPickupXpEvent;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import WayofTime.bloodmagic.livingArmour.tracker.StatTrackerCriticalStrike;
import net.minecraft.init.MobEffects;
import WayofTime.bloodmagic.livingArmour.tracker.StatTrackerSprintAttack;
import WayofTime.bloodmagic.livingArmour.tracker.StatTrackerGraveDigger;
import net.minecraft.item.ItemSpade;
import WayofTime.bloodmagic.livingArmour.tracker.StatTrackerNightSight;
import WayofTime.bloodmagic.livingArmour.tracker.StatTrackerMeleeDamage;
import WayofTime.bloodmagic.item.armour.ItemSentientArmour;
import WayofTime.bloodmagic.livingArmour.tracker.StatTrackerArrowProtect;
import WayofTime.bloodmagic.livingArmour.tracker.StatTrackerFallProtect;
import net.minecraft.util.DamageSource;
import WayofTime.bloodmagic.livingArmour.tracker.StatTrackerPhysicalProtect;
import WayofTime.bloodmagic.util.Utils;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.livingArmour.tracker.StatTrackerSolarPowered;
import WayofTime.bloodmagic.livingArmour.tracker.StatTrackerHealthboost;
import net.minecraftforge.event.entity.living.LivingHealEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeDigging;
import WayofTime.bloodmagic.livingArmour.tracker.StatTrackerDigging;
import WayofTime.bloodmagic.item.armour.ItemLivingArmour;
import net.minecraft.inventory.EntityEquipmentSlot;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import net.minecraftforge.event.world.BlockEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "bloodmagic")
public class StatTrackerHandler
{
    private static float lastPlayerSwingStrength;
    
    @SubscribeEvent
    public static void blockBreakEvent(final BlockEvent.BreakEvent event) {
        final EntityPlayer player = event.getPlayer();
        if (player != null && LivingArmour.hasFullSet(player)) {
            final ItemStack chestStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
            if (chestStack.func_77973_b() instanceof ItemLivingArmour) {
                final LivingArmour armour = ItemLivingArmour.getLivingArmour(chestStack);
                if (armour != null) {
                    StatTrackerDigging.incrementCounter(armour);
                    LivingArmourUpgradeDigging.hasDug(armour);
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onEntityHealed(final LivingHealEvent event) {
        final EntityLivingBase healedEntity = event.getEntityLiving();
        if (!(healedEntity instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)healedEntity;
        if (LivingArmour.hasFullSet(player)) {
            final ItemStack chestStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
            final LivingArmour armour = ItemLivingArmour.getLivingArmour(chestStack);
            if (armour != null) {
                StatTrackerHealthboost.incrementCounter(armour, event.getAmount());
                if (player.func_130014_f_().func_175678_i(player.func_180425_c()) && player.func_130014_f_().field_73011_w.isDaytime()) {
                    StatTrackerSolarPowered.incrementCounter(armour, event.getAmount());
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onLivingAttack(final AttackEntityEvent event) {
        StatTrackerHandler.lastPlayerSwingStrength = event.getEntityPlayer().func_184825_o(0.0f);
    }
    
    @SubscribeEvent
    public static void entityHurt(final LivingHurtEvent event) {
        final DamageSource source = event.getSource();
        final Entity sourceEntity = event.getSource().func_76346_g();
        final EntityLivingBase attackedEntity = event.getEntityLiving();
        if (attackedEntity instanceof EntityPlayer) {
            final EntityPlayer attackedPlayer = (EntityPlayer)attackedEntity;
            if (LivingArmour.hasFullSet(attackedPlayer)) {
                final float amount = Math.min(Utils.getModifiedDamage((EntityLivingBase)attackedPlayer, event.getSource(), event.getAmount()), attackedPlayer.func_110143_aJ());
                final ItemStack chestStack = attackedPlayer.func_184582_a(EntityEquipmentSlot.CHEST);
                final LivingArmour armour = ItemLivingArmour.getLivingArmour(chestStack);
                if (armour != null) {
                    if (sourceEntity != null && !source.func_82725_o() && !source.func_76352_a()) {
                        StatTrackerPhysicalProtect.incrementCounter(armour, amount);
                    }
                    if (source.equals(DamageSource.field_76379_h)) {
                        StatTrackerFallProtect.incrementCounter(armour, amount);
                    }
                    if (source.func_76352_a()) {
                        StatTrackerArrowProtect.incrementCounter(armour, amount);
                    }
                }
            }
            else {
                final ItemStack chestStack2 = attackedPlayer.func_184582_a(EntityEquipmentSlot.CHEST);
                if (chestStack2.func_77973_b() instanceof ItemSentientArmour) {
                    final ItemSentientArmour armour2 = (ItemSentientArmour)chestStack2.func_77973_b();
                    armour2.onPlayerAttacked(chestStack2, source, attackedPlayer);
                }
            }
        }
        if (sourceEntity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)sourceEntity;
            if (LivingArmour.hasFullSet(player)) {
                final ItemStack chestStack2 = player.func_184582_a(EntityEquipmentSlot.CHEST);
                final LivingArmour armour3 = ItemLivingArmour.getLivingArmour(chestStack2);
                if (armour3 != null) {
                    final ItemStack mainWeapon = player.func_184582_a(EntityEquipmentSlot.MAINHAND);
                    event.setAmount((float)(event.getAmount() + StatTrackerHandler.lastPlayerSwingStrength * armour3.getAdditionalDamageOnHit(event.getAmount(), player, attackedEntity, mainWeapon)));
                    final float amount2 = Math.min(Utils.getModifiedDamage(attackedEntity, event.getSource(), event.getAmount()), attackedEntity.func_110143_aJ());
                    if (!source.func_76352_a()) {
                        StatTrackerMeleeDamage.incrementCounter(armour3, amount2);
                        if (player.func_130014_f_().func_175699_k(player.func_180425_c()) <= 9) {
                            StatTrackerNightSight.incrementCounter(armour3, amount2);
                        }
                        if (mainWeapon.func_77973_b() instanceof ItemSpade) {
                            StatTrackerGraveDigger.incrementCounter(armour3, amount2);
                        }
                        if (player.func_70051_ag()) {
                            StatTrackerSprintAttack.incrementCounter(armour3, amount2);
                        }
                        final boolean isCritical = StatTrackerHandler.lastPlayerSwingStrength > 0.9 && player.field_70143_R > 0.0f && !player.field_70122_E && !player.func_70617_f_() && !player.func_70090_H() && !player.func_70644_a(MobEffects.field_76440_q) && !player.func_184218_aH() && !player.func_70051_ag();
                        if (isCritical) {
                            StatTrackerCriticalStrike.incrementCounter(armour3, amount2);
                        }
                        final double kb = armour3.getKnockbackOnHit(player, attackedEntity, mainWeapon);
                        if (kb > 0.0) {
                            attackedEntity.func_70653_a((Entity)player, (float)kb * 0.5f, (double)MathHelper.func_76126_a(player.field_70177_z * 0.017453292f), (double)(-MathHelper.func_76134_b(player.field_70177_z * 0.017453292f)));
                        }
                    }
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public static void onExperiencePickup(final PlayerPickupXpEvent event) {
        final EntityPlayer player = event.getEntityPlayer();
        if (LivingArmour.hasFullSet(player)) {
            final ItemStack chestStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
            final LivingArmour armour = ItemLivingArmour.getLivingArmour(chestStack);
            if (armour != null) {
                final LivingArmourUpgrade upgrade = ItemLivingArmour.getUpgrade("bloodmagic.upgrade.experienced", chestStack);
                if (upgrade instanceof LivingArmourUpgradeExperience) {
                    final double modifier = ((LivingArmourUpgradeExperience)upgrade).getExperienceModifier();
                    final double exp = event.getOrb().field_70530_e * (1.0 + modifier);
                    event.getOrb().field_70530_e = (int)Math.floor(exp) + ((Math.random() < exp % 1.0) ? 1 : 0);
                }
                StatTrackerExperience.incrementCounter(armour, event.getOrb().field_70530_e);
            }
        }
    }
    
    static {
        StatTrackerHandler.lastPlayerSwingStrength = 0.0f;
    }
}
