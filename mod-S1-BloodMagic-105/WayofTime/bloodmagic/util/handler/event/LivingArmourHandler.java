// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util.handler.event;

import net.minecraftforge.event.entity.ProjectileImpactEvent;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeFallProtect;
import WayofTime.bloodmagic.livingArmour.tracker.StatTrackerFallProtect;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraft.world.World;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.init.Enchantments;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemArrow;
import net.minecraft.init.Items;
import WayofTime.bloodmagic.item.soul.ItemSentientBow;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeArrowShot;
import WayofTime.bloodmagic.livingArmour.tracker.StatTrackerArrowShot;
import net.minecraftforge.event.entity.player.ArrowLooseEvent;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeSpeed;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeStepAssist;
import WayofTime.bloodmagic.core.RegistrarBloodMagic;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeJump;
import WayofTime.bloodmagic.livingArmour.tracker.StatTrackerJump;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.Event;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeGrimReaperSprint;
import WayofTime.bloodmagic.livingArmour.tracker.StatTrackerGrimReaperSprint;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import WayofTime.bloodmagic.livingArmour.downgrade.LivingArmourUpgradeQuenched;
import net.minecraft.item.ItemSplashPotion;
import net.minecraft.item.EnumAction;
import WayofTime.bloodmagic.livingArmour.downgrade.LivingArmourUpgradeCrippledArm;
import net.minecraft.util.EnumHand;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.entity.Entity;
import WayofTime.bloodmagic.livingArmour.downgrade.LivingArmourUpgradeStormTrooper;
import net.minecraft.entity.projectile.EntityThrowable;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import java.util.Iterator;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.livingArmour.downgrade.LivingArmourUpgradeSlowHeal;
import WayofTime.bloodmagic.item.armour.ItemLivingArmour;
import net.minecraft.inventory.EntityEquipmentSlot;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingHealEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "bloodmagic")
public class LivingArmourHandler
{
    @SubscribeEvent
    public static void onEntityHealed(final LivingHealEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntity();
            if (LivingArmour.hasFullSet(player)) {
                final ItemStack chestStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
                final LivingArmour armour = ItemLivingArmour.getLivingArmour(chestStack);
                if (armour != null) {
                    double modifier = 1.0;
                    final LivingArmourUpgrade upgrade = ItemLivingArmour.getUpgrade("bloodmagic.upgrade.slowHeal", chestStack);
                    if (upgrade instanceof LivingArmourUpgradeSlowHeal) {
                        modifier *= ((LivingArmourUpgradeSlowHeal)upgrade).getHealingModifier();
                    }
                    if (modifier != 1.0) {
                        event.setAmount((float)(event.getAmount() * modifier));
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onMiningSpeedCheck(final PlayerEvent.BreakSpeed event) {
        final EntityPlayer player = event.getEntityPlayer();
        if (LivingArmour.hasFullSet(player)) {
            final ItemStack chestStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
            final LivingArmour armour = ItemLivingArmour.getLivingArmour(chestStack);
            if (armour != null) {
                double modifier = 1.0;
                for (final LivingArmourUpgrade upgrade : armour.upgradeMap.values()) {
                    modifier *= upgrade.getMiningSpeedModifier(player);
                }
                if (modifier != 1.0) {
                    event.setNewSpeed((float)(event.getOriginalSpeed() * modifier));
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onEntityJoinedWorld(final EntityJoinWorldEvent event) {
        Entity owner = null;
        if (event.getEntity() instanceof EntityArrow) {
            owner = ((EntityArrow)event.getEntity()).field_70250_c;
        }
        else if (event.getEntity() instanceof EntityThrowable) {
            owner = (Entity)((EntityThrowable)event.getEntity()).func_85052_h();
        }
        if (owner instanceof EntityPlayer) {
            final Entity projectile = event.getEntity();
            final EntityPlayer player = (EntityPlayer)owner;
            if (LivingArmour.hasFullSet(player)) {
                final ItemStack chestStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
                final LivingArmour armour = ItemLivingArmour.getLivingArmour(chestStack);
                if (armour != null) {
                    final LivingArmourUpgrade upgrade = ItemLivingArmour.getUpgrade("bloodmagic.upgrade.stormTrooper", chestStack);
                    if (upgrade instanceof LivingArmourUpgradeStormTrooper) {
                        final float velocityModifier = (float)(((LivingArmourUpgradeStormTrooper)upgrade).getArrowJiggle(player) * Math.sqrt(projectile.field_70159_w * projectile.field_70159_w + projectile.field_70181_x * projectile.field_70181_x + projectile.field_70179_y * projectile.field_70179_y));
                        final Entity entity = projectile;
                        entity.field_70159_w += 2.0 * (event.getWorld().field_73012_v.nextDouble() - 0.5) * velocityModifier;
                        final Entity entity2 = projectile;
                        entity2.field_70181_x += 2.0 * (event.getWorld().field_73012_v.nextDouble() - 0.5) * velocityModifier;
                        final Entity entity3 = projectile;
                        entity3.field_70179_y += 2.0 * (event.getWorld().field_73012_v.nextDouble() - 0.5) * velocityModifier;
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onPlayerClick(final PlayerInteractEvent event) {
        if (event.isCancelable()) {
            final EntityPlayer player = event.getEntityPlayer();
            if (LivingArmour.hasFullSet(player)) {
                final ItemStack chestStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
                final LivingArmour armour = ItemLivingArmour.getLivingArmour(chestStack);
                if (armour != null) {
                    if (event.getHand() == EnumHand.OFF_HAND) {
                        final LivingArmourUpgrade upgrade = ItemLivingArmour.getUpgrade("bloodmagic.upgrade.crippledArm", chestStack);
                        if (upgrade instanceof LivingArmourUpgradeCrippledArm) {
                            event.setCanceled(true);
                        }
                    }
                    if (event.getItemStack().func_77975_n() == EnumAction.DRINK) {
                        final ItemStack drinkStack = event.getItemStack();
                        if (!(drinkStack.func_77973_b() instanceof ItemSplashPotion)) {
                            final LivingArmourUpgrade upgrade2 = ItemLivingArmour.getUpgrade("bloodmagic.upgrade.quenched", chestStack);
                            if (upgrade2 instanceof LivingArmourUpgradeQuenched) {
                                event.setCanceled(true);
                            }
                        }
                    }
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onEntityDeath(final LivingDeathEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
            if (LivingArmour.hasFullSet(player)) {
                final ItemStack chestStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
                final LivingArmour armour = ItemLivingArmour.getLivingArmour(chestStack);
                if (armour != null) {
                    StatTrackerGrimReaperSprint.incrementCounter(armour);
                    final LivingArmourUpgrade upgrade = ItemLivingArmour.getUpgrade("bloodmagic.upgrade.grimReaper", chestStack);
                    if (upgrade instanceof LivingArmourUpgradeGrimReaperSprint && ((LivingArmourUpgradeGrimReaperSprint)upgrade).canSavePlayer(player)) {
                        ((LivingArmourUpgradeGrimReaperSprint)upgrade).applyEffectOnRebirth(player);
                        event.setCanceled(true);
                        event.setResult(Event.Result.DENY);
                    }
                    armour.writeDirtyToNBT(ItemLivingArmour.getArmourTag(chestStack));
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onJumpEvent(final LivingEvent.LivingJumpEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
            if (LivingArmour.hasFullSet(player)) {
                final ItemStack chestStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
                final LivingArmour armour = ItemLivingArmour.getLivingArmour(chestStack);
                if (armour != null) {
                    StatTrackerJump.incrementCounter(armour);
                    if (!player.func_70093_af()) {
                        final LivingArmourUpgrade upgrade = ItemLivingArmour.getUpgradeFromNBT("bloodmagic.upgrade.jump", chestStack);
                        if (upgrade instanceof LivingArmourUpgradeJump) {
                            final EntityPlayer entityPlayer = player;
                            entityPlayer.field_70181_x += ((LivingArmourUpgradeJump)upgrade).getJumpModifier();
                        }
                    }
                }
            }
        }
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onEntityUpdate(final LivingEvent.LivingUpdateEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
            boolean hasAssist = false;
            if (event.getEntityLiving().func_70644_a(RegistrarBloodMagic.BOOST)) {
                hasAssist = true;
                player.field_70138_W = 1.0031416f;
            }
            else if (LivingArmour.hasFullSet(player)) {
                final ItemStack chestStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
                final LivingArmour armour = ItemLivingArmour.getLivingArmourFromStack(chestStack);
                if (armour != null) {
                    final LivingArmourUpgrade upgrade = ItemLivingArmour.getUpgrade("bloodmagic.upgrade.stepAssist", chestStack);
                    if (upgrade instanceof LivingArmourUpgradeStepAssist) {
                        if (!player.func_70093_af()) {
                            player.field_70138_W = ((LivingArmourUpgradeStepAssist)upgrade).getStepAssist();
                            hasAssist = true;
                        }
                        else {
                            player.field_70138_W = 0.6f;
                        }
                    }
                }
            }
            if (!hasAssist && player.field_70138_W == 1.0031416f) {
                player.field_70138_W = 0.6f;
            }
            float percentIncrease = 0.0f;
            if (LivingArmour.hasFullSet(player)) {
                final ItemStack chestStack2 = player.func_184582_a(EntityEquipmentSlot.CHEST);
                final LivingArmour armour2 = ItemLivingArmour.getLivingArmourFromStack(chestStack2);
                if (armour2 != null) {
                    final LivingArmourUpgrade upgrade2 = ItemLivingArmour.getUpgradeFromNBT("bloodmagic.upgrade.movement", chestStack2);
                    if (upgrade2 instanceof LivingArmourUpgradeSpeed) {
                        percentIncrease += (float)((LivingArmourUpgradeSpeed)upgrade2).getSpeedModifier();
                    }
                }
            }
            if (percentIncrease != 0.0f && (player.field_70122_E || player.field_71075_bZ.field_75100_b) && (Math.abs(player.field_191988_bg) > 0.0f || Math.abs(player.field_70702_br) > 0.0f)) {
                player.func_191986_a(player.field_70702_br * percentIncrease, player.field_71075_bZ.field_75100_b ? (player.field_70701_bs * percentIncrease) : 0.0f, player.field_191988_bg * percentIncrease);
            }
        }
    }
    
    @SubscribeEvent
    public static void onArrowFire(final ArrowLooseEvent event) {
        final World world = event.getEntityPlayer().func_130014_f_();
        final ItemStack stack = event.getBow();
        final EntityPlayer player = event.getEntityPlayer();
        boolean sentientShot = false;
        if (world.field_72995_K) {
            return;
        }
        if (LivingArmour.hasFullSet(player)) {
            final ItemStack chestStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
            final LivingArmour armour = ItemLivingArmour.getLivingArmour(chestStack);
            if (armour != null) {
                StatTrackerArrowShot.incrementCounter(armour);
                final LivingArmourUpgrade upgrade = ItemLivingArmour.getUpgrade("bloodmagic.upgrade.arrowShot", chestStack);
                if (upgrade instanceof LivingArmourUpgradeArrowShot) {
                    final int charge = event.getCharge();
                    float velocity = charge / 20.0f;
                    velocity = (velocity * velocity + velocity * 2.0f) / 3.0f;
                    if (velocity < 0.1) {
                        return;
                    }
                    if (velocity > 1.0f) {
                        velocity = 1.0f;
                    }
                    if (event.getBow().func_77973_b() instanceof ItemSentientBow) {
                        sentientShot = true;
                    }
                    for (int extraArrows = ((LivingArmourUpgradeArrowShot)upgrade).getExtraArrows(), n = 0; n < extraArrows; ++n) {
                        final ItemStack arrowStack = new ItemStack(Items.field_151032_g);
                        final ItemArrow itemarrow = (ItemArrow)((stack.func_77973_b() instanceof ItemArrow) ? arrowStack.func_77973_b() : Items.field_151032_g);
                        EntityArrow entityarrow;
                        if (sentientShot) {
                            final ItemSentientBow sentientBow = (ItemSentientBow)stack.func_77973_b();
                            entityarrow = (EntityArrow)sentientBow.getDuplicateArrow(stack, world, player, 1 / extraArrows);
                        }
                        else {
                            entityarrow = itemarrow.func_185052_a(world, arrowStack, (EntityLivingBase)player);
                        }
                        entityarrow.func_184547_a((Entity)player, player.field_70125_A, player.field_70177_z, 0.0f, velocity * 3.0f, 1.0f);
                        entityarrow.func_184211_a("arrow_shot");
                        final float velocityModifier = 0.6f * velocity;
                        final EntityArrow entityArrow = entityarrow;
                        entityArrow.field_70159_w += (event.getWorld().field_73012_v.nextDouble() - 0.5) * velocityModifier;
                        final EntityArrow entityArrow2 = entityarrow;
                        entityArrow2.field_70181_x += (event.getWorld().field_73012_v.nextDouble() - 0.5) * velocityModifier;
                        final EntityArrow entityArrow3 = entityarrow;
                        entityArrow3.field_70179_y += (event.getWorld().field_73012_v.nextDouble() - 0.5) * velocityModifier;
                        if (velocity == 1.0f) {
                            entityarrow.func_70243_d(true);
                        }
                        final int powerLevel = EnchantmentHelper.func_77506_a(Enchantments.field_185309_u, stack);
                        if (powerLevel > 0) {
                            entityarrow.func_70239_b(entityarrow.func_70242_d() + powerLevel * 0.5 + 0.5);
                        }
                        final int punchLevel = EnchantmentHelper.func_77506_a(Enchantments.field_185310_v, stack);
                        if (punchLevel > 0) {
                            entityarrow.func_70240_a(punchLevel);
                        }
                        if (EnchantmentHelper.func_77506_a(Enchantments.field_185311_w, stack) > 0) {
                            entityarrow.func_70015_d(100);
                        }
                        entityarrow.field_70251_a = EntityArrow.PickupStatus.CREATIVE_ONLY;
                        world.func_72838_d((Entity)entityarrow);
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onPlayerFall(final LivingFallEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
            if (LivingArmour.hasFullSet(player)) {
                final ItemStack chestStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
                final LivingArmour armour = ItemLivingArmour.getLivingArmour(chestStack);
                if (armour != null) {
                    StatTrackerFallProtect.incrementCounter(armour, event.getDamageMultiplier() * (event.getDistance() - 3.0f));
                    final LivingArmourUpgrade upgrade = ItemLivingArmour.getUpgrade("bloodmagic.upgrade.fallProtect", chestStack);
                    if (upgrade instanceof LivingArmourUpgradeFallProtect) {
                        final LivingArmourUpgradeFallProtect fallUpgrade = (LivingArmourUpgradeFallProtect)upgrade;
                        event.setDamageMultiplier(event.getDamageMultiplier() * fallUpgrade.getDamageMultiplier());
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onProjectileImpact(final ProjectileImpactEvent.Arrow event) {
        if (event.getArrow().func_184197_b("arrow_shot")) {
            final Entity entity = event.getRayTraceResult().field_72308_g;
            if (entity != null) {
                entity.field_70172_ad = 0;
            }
        }
    }
}
