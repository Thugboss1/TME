// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.handlers;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import com.brandon3055.draconicevolution.capabilities.IShieldState;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import com.brandon3055.draconicevolution.capabilities.ShieldStateProvider;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import com.brandon3055.draconicevolution.entity.EntityGuardianCrystal;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraft.block.material.Material;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.init.Items;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraft.util.math.RayTraceResult;
import codechicken.lib.raytracer.RayTracer;
import com.brandon3055.draconicevolution.api.ICrystalBinder;
import net.minecraft.util.EnumHand;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.entity.item.ItemTossEvent;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import com.brandon3055.draconicevolution.magic.EnchantmentReaper;
import com.brandon3055.draconicevolution.api.IReaperItem;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import com.brandon3055.draconicevolution.achievements.Achievements;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.end.DragonFightManager;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import net.minecraft.world.gen.feature.WorldGenEndPodium;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraft.entity.Entity;
import com.brandon3055.draconicevolution.entity.EntityDragonHeart;
import com.brandon3055.brandonscore.registry.ModFeatureParser;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.entity.EntityList;
import com.brandon3055.draconicevolution.entity.EntityChaosGuardian;
import net.minecraft.entity.boss.EntityDragon;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.ArrayList;
import com.brandon3055.draconicevolution.network.CrystalUpdateBatcher;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.LinkedList;
import java.util.UUID;
import java.util.List;
import java.util.Random;
import net.minecraft.entity.EntityLiving;
import java.util.WeakHashMap;

public class DEEventHandler
{
    private static WeakHashMap<EntityLiving, Long> deSpawnedMobs;
    private static Random random;
    public static int serverTicks;
    List<UUID> deadDragons;
    
    public DEEventHandler() {
        this.deadDragons = new LinkedList<UUID>();
    }
    
    @SubscribeEvent
    public void serverTick(final TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            CrystalUpdateBatcher.tickEnd();
            ++DEEventHandler.serverTicks;
            if (!DEEventHandler.deSpawnedMobs.isEmpty()) {
                final List<EntityLiving> toRemove = new ArrayList<EntityLiving>();
                final long time = System.currentTimeMillis();
                DEEventHandler.deSpawnedMobs.forEach((entity, aLong) -> {
                    if (time - aLong > 30000L) {
                        entity.field_82179_bU = false;
                        toRemove.add(entity);
                    }
                    return;
                });
                toRemove.forEach(entity -> {
                    final Long n = DEEventHandler.deSpawnedMobs.remove(entity);
                });
            }
        }
    }
    
    public static void onMobSpawnedBySpawner(final EntityLiving entity) {
        DEEventHandler.deSpawnedMobs.put(entity, System.currentTimeMillis());
    }
    
    @SubscribeEvent
    public void onDropEvent(final LivingDropsEvent event) {
        this.handleDragonDrops(event);
        this.handleSoulDrops(event);
    }
    
    private void handleDragonDrops(final LivingDropsEvent event) {
        if (this.deadDragons.contains(event.getEntity().func_110124_au())) {
            LogHelper.dev((Object)"WTF Is Going On!?!?!? The dragon is already dead how can it die again!?!?!");
            LogHelper.dev((Object)"Whoever is screwing with the dragon you need to fix your shit!");
            LogHelper.dev((Object)("Offending Entity: " + event.getEntity() + " Class: " + event.getEntity().getClass()));
            final StackTraceElement[] trace = Thread.currentThread().getStackTrace();
            LogHelper.dev((Object)"****************************************");
            for (int i = 2; i < trace.length; ++i) {
                LogHelper.dev("*  at %s", trace[i].toString());
            }
            LogHelper.dev((Object)"****************************************");
            event.setCanceled(true);
            return;
        }
        if (!event.getEntity().field_70170_p.field_72995_K && (event.getEntity() instanceof EntityDragon || event.getEntity() instanceof EntityChaosGuardian || (EntityList.func_75621_b(event.getEntity()) != null && !EntityList.func_75621_b(event.getEntity()).isEmpty() && EntityList.func_75621_b(event.getEntity()).equals("HardcoreEnderExpansion.Dragon")))) {
            this.deadDragons.add(event.getEntity().func_110124_au());
            if (ModFeatureParser.isEnabled((Object)DEFeatures.dragonHeart)) {
                final EntityDragonHeart heart = new EntityDragonHeart(event.getEntity().field_70170_p, event.getEntity().field_70165_t, event.getEntity().field_70163_u, event.getEntity().field_70161_v);
                event.getEntity().field_70170_p.func_72838_d((Entity)heart);
            }
            if (event.getEntity() instanceof EntityDragon) {
                final DragonFightManager manager = ((EntityDragon)event.getEntity()).func_184664_cU();
                if (DEConfig.dragonEggSpawnOverride && manager != null && manager.func_186102_d()) {
                    event.getEntity().field_70170_p.func_175656_a(event.getEntity().field_70170_p.func_175645_m(WorldGenEndPodium.field_186139_a).func_177982_a(0, 0, -4), Blocks.field_150380_bt.func_176223_P());
                }
            }
            if (ModFeatureParser.isEnabled((Object)DEFeatures.draconiumDust) && DEConfig.dragonDustLootModifier > 0) {
                final double count = DEConfig.dragonDustLootModifier * 0.9 + event.getEntity().field_70170_p.field_73012_v.nextDouble() * (DEConfig.dragonDustLootModifier * 0.2);
                for (int j = 0; j < (int)count; ++j) {
                    final float mm = 0.3f;
                    final EntityItem item = new EntityItem(event.getEntity().field_70170_p, event.getEntity().field_70165_t - 2.0 + event.getEntity().field_70170_p.field_73012_v.nextInt(4), event.getEntity().field_70163_u - 2.0 + event.getEntity().field_70170_p.field_73012_v.nextInt(4), event.getEntity().field_70161_v - 2.0 + event.getEntity().field_70170_p.field_73012_v.nextInt(4), new ItemStack(DEFeatures.draconiumDust));
                    item.field_70159_w = mm * (event.getEntity().field_70170_p.field_73012_v.nextInt(100) / 100.0f - 0.5f);
                    item.field_70181_x = mm * (event.getEntity().field_70170_p.field_73012_v.nextInt(100) / 100.0f - 0.5f);
                    item.field_70179_y = mm * (event.getEntity().field_70170_p.field_73012_v.nextInt(100) / 100.0f - 0.5f);
                    event.getEntity().field_70170_p.func_72838_d((Entity)item);
                }
            }
        }
    }
    
    private void handleSoulDrops(final LivingDropsEvent event) {
        if (event.getEntity().field_70170_p.field_72995_K || (!event.getSource().field_76373_n.equals("player") && !event.getSource().field_76373_n.equals("arrow")) || !this.isValidEntity(event.getEntityLiving())) {
            return;
        }
        final EntityLivingBase entity = event.getEntityLiving();
        final Entity attacker = event.getSource().func_76346_g();
        if (attacker == null || !(attacker instanceof EntityPlayer)) {
            return;
        }
        final int dropChanceModifier = this.getDropChanceFromItem(((EntityPlayer)attacker).func_184614_ca());
        if (dropChanceModifier == 0) {
            return;
        }
        final World world = entity.field_70170_p;
        final int rand = DEEventHandler.random.nextInt(Math.max(DEConfig.soulDropChance / dropChanceModifier, 1));
        final int rand2 = DEEventHandler.random.nextInt(Math.max(DEConfig.passiveSoulDropChance / dropChanceModifier, 1));
        final boolean isAnimal = entity instanceof EntityAnimal;
        if ((rand == 0 && !isAnimal) || (rand2 == 0 && isAnimal)) {
            final ItemStack soul = DEFeatures.mobSoul.getSoulFromEntity((Entity)entity, false);
            world.func_72838_d((Entity)new EntityItem(world, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, soul));
            Achievements.triggerAchievement((EntityPlayer)attacker, "draconicevolution.soul");
        }
    }
    
    private int getDropChanceFromItem(final ItemStack stack) {
        int chance = 0;
        if (stack.func_190926_b()) {
            return 0;
        }
        if (stack.func_77973_b() instanceof IReaperItem) {
            chance = ((IReaperItem)stack.func_77973_b()).getReaperLevel(stack);
        }
        chance += EnchantmentHelper.func_77506_a((Enchantment)EnchantmentReaper.instance, stack);
        return chance;
    }
    
    private boolean isValidEntity(final EntityLivingBase entity) {
        if (!entity.func_184222_aU() && !DEConfig.allowBossSouls) {
            return false;
        }
        for (int i = 0; i < DEConfig.spawnerList.length; ++i) {
            if (DEConfig.spawnerList[i].equals(entity.func_70005_c_()) && DEConfig.spawnerListWhiteList) {
                return true;
            }
            if (DEConfig.spawnerList[i].equals(entity.func_70005_c_()) && !DEConfig.spawnerListWhiteList) {
                return false;
            }
        }
        return !DEConfig.spawnerListWhiteList;
    }
    
    @SubscribeEvent
    public void itemToss(final ItemTossEvent event) {
        final EntityItem item = event.getEntityItem();
        final EntityPlayer player = event.getPlayer();
        if (DEConfig.forceDroppedItemOwner && player != null && (item.func_145800_j() == null || item.func_145800_j().isEmpty())) {
            item.func_145799_b(player.func_70005_c_());
        }
    }
    
    @SubscribeEvent
    public void rightClickBlock(final PlayerInteractEvent.RightClickBlock event) {
        if (event.isCanceled()) {
            return;
        }
        final EntityPlayer player = event.getEntityPlayer();
        final ItemStack stack = event.getItemStack();
        final ItemStack other = player.func_184586_b((event.getHand() == EnumHand.OFF_HAND) ? EnumHand.MAIN_HAND : EnumHand.OFF_HAND);
        if (stack.func_77973_b() instanceof ICrystalBinder && other.func_77973_b() instanceof ICrystalBinder) {
            if (event.getHand() == EnumHand.OFF_HAND) {
                event.setCanceled(true);
                return;
            }
        }
        else {
            if (event.getHand() == EnumHand.OFF_HAND && other.func_77973_b() instanceof ICrystalBinder) {
                event.setCanceled(true);
                return;
            }
            if (event.getHand() == EnumHand.MAIN_HAND && other.func_77973_b() instanceof ICrystalBinder) {
                event.setCanceled(true);
                return;
            }
        }
        if (stack.func_190926_b() || !(stack.func_77973_b() instanceof ICrystalBinder)) {
            return;
        }
        if (BinderHandler.onBinderUse(event.getEntityPlayer(), event.getHand(), event.getWorld(), event.getPos(), stack, event.getFace())) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public void rightClickItem(final PlayerInteractEvent.RightClickItem event) {
        if (event.getWorld().field_72995_K || event.isCanceled() || !event.getEntityPlayer().func_70093_af() || !(event.getItemStack().func_77973_b() instanceof ICrystalBinder)) {
            return;
        }
        final RayTraceResult traceResult = RayTracer.retrace(event.getEntityPlayer());
        if (traceResult != null && traceResult.field_72313_a == RayTraceResult.Type.BLOCK) {
            return;
        }
        if (BinderHandler.clearBinder(event.getEntityPlayer(), event.getItemStack())) {
            event.setCanceled(true);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void itemTooltipEvent(final ItemTooltipEvent event) {
        if (DEConfig.expensiveDragonRitual && !event.getItemStack().func_190926_b() && event.getItemStack().func_77973_b() == Items.field_185158_cP) {
            event.getToolTip().add(TextFormatting.DARK_GRAY + "Recipe tweaked by Draconic Evolution.");
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public void getBreakSpeed(final PlayerEvent.BreakSpeed event) {
        if (event.getEntityPlayer() != null) {
            float newDigSpeed = event.getOriginalSpeed();
            final CustomArmorHandler.ArmorSummery summery = new CustomArmorHandler.ArmorSummery().getSummery(event.getEntityPlayer());
            if (summery == null) {
                return;
            }
            if (event.getEntityPlayer().func_70055_a(Material.field_151586_h) && ((ItemStack)summery.armorStacks.get(3)).func_77973_b() == DEFeatures.draconicHelm) {
                newDigSpeed *= 5.0f;
            }
            if (!event.getEntityPlayer().field_70122_E && ((ItemStack)summery.armorStacks.get(2)).func_77973_b() == DEFeatures.draconicChest) {
                newDigSpeed *= 5.0f;
            }
            if (newDigSpeed != event.getOriginalSpeed()) {
                event.setNewSpeed(newDigSpeed);
            }
        }
    }
    
    @SubscribeEvent
    public void login(final net.minecraftforge.fml.common.gameevent.PlayerEvent.PlayerLoggedInEvent event) {
        if (!event.player.field_70122_E) {
            final CustomArmorHandler.ArmorSummery summery = new CustomArmorHandler.ArmorSummery().getSummery(event.player);
            if (summery != null && summery.flight[0]) {
                event.player.field_71075_bZ.field_75100_b = true;
                event.player.func_71016_p();
            }
        }
    }
    
    @SubscribeEvent
    public void entityInteract(final PlayerInteractEvent.EntityInteract event) {
        if (event.getTarget() instanceof EntityGuardianCrystal) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent(priority = EventPriority.NORMAL)
    public void onEntityConstructing(final AttachCapabilitiesEvent<Entity> e) {
        final Entity obj = (Entity)e.getObject();
        if (obj instanceof EntityPlayer && !(obj instanceof FakePlayer)) {
            final EntityPlayer player = (EntityPlayer)obj;
            e.addCapability(ResourceHelperDE.getResource("toggle_shield"), (ICapabilityProvider)new ShieldStateProvider());
        }
    }
    
    @SubscribeEvent
    public void onPlayerClone(final PlayerEvent.Clone event) {
        final EntityPlayer player = event.getEntityPlayer();
        final IShieldState newCap = (IShieldState)player.getCapability((Capability)ShieldStateProvider.PLAYER_CAP, (EnumFacing)null);
        final IShieldState oldCap = (IShieldState)event.getOriginal().getCapability((Capability)ShieldStateProvider.PLAYER_CAP, (EnumFacing)null);
        newCap.setShieldState(oldCap.getShieldState());
    }
    
    static {
        DEEventHandler.deSpawnedMobs = new WeakHashMap<EntityLiving, Long>();
        DEEventHandler.random = new Random();
        DEEventHandler.serverTicks = 0;
    }
}
