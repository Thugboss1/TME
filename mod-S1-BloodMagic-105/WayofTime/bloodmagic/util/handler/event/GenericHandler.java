// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util.handler.event;

import java.util.ArrayList;
import WayofTime.bloodmagic.potion.PotionEventHandlers;
import java.util.HashMap;
import net.minecraftforge.event.world.WorldEvent;
import WayofTime.bloodmagic.ritual.types.RitualVeilOfEvil;
import WayofTime.bloodmagic.ritual.types.RitualWardOfSacrosanctity;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraft.entity.item.EntityXPOrb;
import WayofTime.bloodmagic.item.ItemExperienceBook;
import net.minecraftforge.fml.common.Loader;
import net.minecraft.init.Enchantments;
import net.minecraftforge.event.entity.player.PlayerPickupXpEvent;
import WayofTime.bloodmagic.ritual.RitualManager;
import net.minecraft.util.DamageSource;
import net.minecraft.enchantment.EnchantmentHelper;
import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import WayofTime.bloodmagic.livingArmour.upgrade.LivingArmourUpgradeSelfSacrifice;
import WayofTime.bloodmagic.livingArmour.tracker.StatTrackerSelfSacrifice;
import WayofTime.bloodmagic.event.SacrificeKnifeUsedEvent;
import WayofTime.bloodmagic.orb.BloodOrb;
import WayofTime.bloodmagic.core.data.SoulNetwork;
import WayofTime.bloodmagic.core.data.Binding;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import WayofTime.bloodmagic.orb.IBloodOrb;
import WayofTime.bloodmagic.util.helper.BindableHelper;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import WayofTime.bloodmagic.event.ItemBindEvent;
import WayofTime.bloodmagic.iface.IBindable;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import WayofTime.bloodmagic.event.TeleposeEvent;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import WayofTime.bloodmagic.item.ItemAltarMaker;
import WayofTime.bloodmagic.block.BlockAltar;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.soul.DemonWillHolder;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import WayofTime.bloodmagic.network.BloodMagicPacketHandler;
import WayofTime.bloodmagic.network.DemonAuraPacketProcessor;
import WayofTime.bloodmagic.demonAura.WorldDemonWillHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.Random;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.potion.BMPotionUtils;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.init.MobEffects;
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.monster.EntityMob;
import net.minecraftforge.event.entity.living.LivingEvent;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import WayofTime.bloodmagic.livingArmour.downgrade.LivingArmourUpgradeBattleHungry;
import WayofTime.bloodmagic.item.armour.ItemLivingArmour;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import WayofTime.bloodmagic.util.helper.ItemHelper;
import WayofTime.bloodmagic.ConfigHandler;
import WayofTime.bloodmagic.item.gear.ItemPackSacrifice;
import net.minecraft.inventory.EntityEquipmentSlot;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.Explosion;
import WayofTime.bloodmagic.entity.mob.EntitySentientSpecter;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraftforge.event.world.ExplosionEvent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.item.EntityItem;
import WayofTime.bloodmagic.iface.ISentientTool;
import net.minecraftforge.event.entity.item.ItemTossEvent;
import net.minecraft.util.EnumHand;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import WayofTime.bloodmagic.core.RegistrarBloodMagic;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import java.util.Set;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.ai.EntityAITarget;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import java.util.Map;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "bloodmagic")
public class GenericHandler
{
    public static Map<World, Map<EntityPlayer, Double>> bounceMapMap;
    public static Map<World, Map<EntityPlayer, Integer>> filledHandMapMap;
    private static Map<World, Map<EntityAnimal, EntityAITarget>> targetTaskMapMap;
    private static Map<World, Map<EntityAnimal, EntityAIBase>> attackTaskMapMap;
    public static Map<World, Map<IMasterRitualStone, AreaDescriptor>> preventSpawnMap;
    public static Map<World, Map<IMasterRitualStone, AreaDescriptor>> forceSpawnMap;
    public static Set<IMasterRitualStone> featherRitualSet;
    
    @SubscribeEvent
    public static void onEntityFall(final LivingFallEvent event) {
        if (event.getEntityLiving() instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)event.getEntityLiving();
            if (player.func_70644_a(RegistrarBloodMagic.BOUNCE) && !player.func_70093_af() && event.getDistance() > 2.0f) {
                event.setDamageMultiplier(0.0f);
                if (player.func_130014_f_().field_72995_K) {
                    final EntityPlayer entityPlayer = player;
                    entityPlayer.field_70181_x *= -0.9;
                    player.field_70143_R = 0.0f;
                    GenericHandler.bounceMapMap.get(player.func_130014_f_()).put(player, player.field_70181_x);
                }
                else {
                    player.field_70143_R = 0.0f;
                    event.setCanceled(true);
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void playerTickPost(final TickEvent.PlayerTickEvent event) {
        final World world = event.player.func_130014_f_();
        final Map<EntityPlayer, Double> bounceMap = GenericHandler.bounceMapMap.get(world);
        if (event.phase == TickEvent.Phase.END && bounceMap.containsKey(event.player)) {
            event.player.field_70181_x = bounceMap.remove(event.player);
        }
        final Map<EntityPlayer, Integer> filledHandMap = GenericHandler.filledHandMapMap.get(world);
        if (event.phase == TickEvent.Phase.END && filledHandMap.containsKey(event.player)) {
            final int value = filledHandMap.get(event.player) - 1;
            if (value <= 0) {
                filledHandMap.remove(event.player);
            }
            else {
                filledHandMap.put(event.player, value);
            }
        }
    }
    
    @SubscribeEvent
    public static void onPlayerClick(final PlayerInteractEvent event) {
        if (event.isCancelable() && event.getEntityPlayer().func_70644_a(RegistrarBloodMagic.CONSTRICT)) {
            final EntityPlayer player = event.getEntityPlayer();
            final int level = player.func_70660_b(RegistrarBloodMagic.CONSTRICT).func_76458_c();
            if (event.getHand() == EnumHand.OFF_HAND || level > 1) {
                event.setCanceled(true);
            }
        }
    }
    
    @SubscribeEvent
    public static void onPlayerDropItem(final ItemTossEvent event) {
        final EntityItem itemEntity = event.getEntityItem();
        if (itemEntity != null) {
            final ItemStack stack = itemEntity.func_92059_d();
            final Item item = stack.func_77973_b();
            if (stack.func_77942_o() && item instanceof ISentientTool && ((ISentientTool)item).spawnSentientEntityOnDrop(stack, event.getPlayer())) {
                event.setCanceled(true);
            }
        }
    }
    
    @SubscribeEvent
    public static void onExplosion(final ExplosionEvent.Start event) {
        final World world = event.getWorld();
        final Explosion exp = event.getExplosion();
        final Vec3d position = exp.getPosition();
        final double radius = 3.0;
        final AxisAlignedBB bb = new AxisAlignedBB(position.field_72450_a - radius, position.field_72448_b - radius, position.field_72449_c - radius, position.field_72450_a + radius, position.field_72448_b + radius, position.field_72449_c + radius);
        final List<EntitySentientSpecter> specterList = world.func_72872_a((Class)EntitySentientSpecter.class, bb);
        if (!specterList.isEmpty()) {
            for (final EntitySentientSpecter specter : specterList) {
                if (specter.absorbExplosion(exp)) {
                    event.setCanceled(true);
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onEntityHurt(final LivingHurtEvent event) {
        if (event.getEntity().func_130014_f_().field_72995_K) {
            return;
        }
        if (event.getSource().func_76346_g() instanceof EntityPlayer && !PlayerHelper.isFakePlayer((EntityPlayer)event.getSource().func_76346_g())) {
            final EntityPlayer player = (EntityPlayer)event.getSource().func_76346_g();
            if (!player.func_184582_a(EntityEquipmentSlot.CHEST).func_190926_b() && player.func_184582_a(EntityEquipmentSlot.CHEST).func_77973_b() instanceof ItemPackSacrifice) {
                final ItemPackSacrifice pack = (ItemPackSacrifice)player.func_184582_a(EntityEquipmentSlot.CHEST).func_77973_b();
                final int storedLP = pack.getStoredLP(player.func_184582_a(EntityEquipmentSlot.CHEST));
                pack.getClass();
                final boolean shouldSyphon = storedLP < 10000;
                final float damageDone = (event.getEntityLiving().func_110143_aJ() < event.getAmount()) ? (event.getAmount() - event.getEntityLiving().func_110143_aJ()) : event.getAmount();
                final int totalLP = Math.round(damageDone * ConfigHandler.values.coatOfArmsConversion);
                if (shouldSyphon) {
                    final ItemStack func_184582_a = player.func_184582_a(EntityEquipmentSlot.CHEST);
                    final int toAdd = totalLP;
                    pack.getClass();
                    ItemHelper.LPContainer.addLPToItem(func_184582_a, toAdd, 10000);
                }
            }
            if (LivingArmour.hasFullSet(player)) {
                final ItemStack chestStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
                final LivingArmour armour = ItemLivingArmour.getLivingArmour(chestStack);
                if (armour != null) {
                    final LivingArmourUpgrade upgrade = ItemLivingArmour.getUpgrade("bloodmagic.upgrade.battleHunger", chestStack);
                    if (upgrade instanceof LivingArmourUpgradeBattleHungry) {
                        ((LivingArmourUpgradeBattleHungry)upgrade).resetTimer();
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onLivingUpdate(final LivingEvent.LivingUpdateEvent event) {
        if (!event.getEntityLiving().func_130014_f_().field_72995_K) {
            final EntityLivingBase entity = event.getEntityLiving();
            if (entity instanceof EntityPlayer && entity.field_70173_aa % 50 == 0) {
                sendPlayerDemonWillAura((EntityPlayer)entity);
            }
            final World world = entity.func_130014_f_();
            final Map<EntityAnimal, EntityAITarget> targetTaskMap = GenericHandler.targetTaskMapMap.get(world);
            final Map<EntityAnimal, EntityAIBase> attackTaskMap = GenericHandler.attackTaskMapMap.get(world);
            if (event.getEntityLiving() instanceof EntityAnimal) {
                final EntityAnimal animal = (EntityAnimal)event.getEntityLiving();
                if (animal.func_70644_a(RegistrarBloodMagic.SACRIFICIAL_LAMB)) {
                    if (!targetTaskMap.containsKey(animal)) {
                        final EntityAITarget task = (EntityAITarget)new EntityAINearestAttackableTarget((EntityCreature)animal, (Class)EntityMob.class, false);
                        final EntityAIBase attackTask = (EntityAIBase)new EntityAIAttackMelee((EntityCreature)animal, 1.0, false);
                        animal.field_70715_bh.func_75776_a(1, (EntityAIBase)task);
                        animal.field_70714_bg.func_75776_a(1, attackTask);
                        targetTaskMap.put(animal, task);
                        attackTaskMap.put(animal, attackTask);
                    }
                    if (animal.func_70638_az() != null && animal.func_70068_e((Entity)animal.func_70638_az()) < 4.0) {
                        animal.func_130014_f_().func_72876_a((Entity)null, animal.field_70165_t, animal.field_70163_u + animal.field_70131_O / 16.0f, animal.field_70161_v, 2.0f + animal.func_70660_b(RegistrarBloodMagic.SACRIFICIAL_LAMB).func_76458_c() * 1.5f, false);
                        targetTaskMap.remove(animal);
                        attackTaskMap.remove(animal);
                    }
                }
                else {
                    if (targetTaskMap != null) {
                        targetTaskMap.remove(animal);
                    }
                    if (attackTaskMap != null) {
                        attackTaskMap.remove(animal);
                    }
                }
            }
        }
        final EntityLivingBase entity = event.getEntityLiving();
        if (entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            if (player.func_70093_af() && player.func_70644_a(RegistrarBloodMagic.CLING) && Utils.isPlayerBesideSolidBlockFace(player) && !player.field_70122_E) {
                if (player.func_130014_f_().field_72995_K) {
                    player.field_70181_x = 0.0;
                    final EntityPlayer entityPlayer = player;
                    entityPlayer.field_70159_w *= 0.8;
                    final EntityPlayer entityPlayer2 = player;
                    entityPlayer2.field_70179_y *= 0.8;
                }
                else {
                    player.field_70143_R = 0.0f;
                }
            }
        }
        if (entity.func_70644_a(MobEffects.field_76439_r)) {
            final int duration = entity.func_70660_b(MobEffects.field_76439_r).func_76459_b();
            if (duration == 30000) {
                entity.func_184589_d(MobEffects.field_76439_r);
            }
        }
        if (entity.func_70644_a(RegistrarBloodMagic.FIRE_FUSE)) {
            final Random random = entity.func_130014_f_().field_73012_v;
            entity.func_130014_f_().func_175688_a(EnumParticleTypes.FLAME, entity.field_70165_t + random.nextDouble() * 0.3, entity.field_70163_u + random.nextDouble() * 0.3, entity.field_70161_v + random.nextDouble() * 0.3, 0.0, 0.06, 0.0, new int[0]);
            final int r = entity.func_70660_b(RegistrarBloodMagic.FIRE_FUSE).func_76458_c();
            final int radius = r + 1;
            if (entity.func_70660_b(RegistrarBloodMagic.FIRE_FUSE).func_76459_b() <= 3) {
                entity.func_130014_f_().func_72876_a((Entity)null, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, (float)radius, false);
            }
        }
        if (entity.func_70644_a(RegistrarBloodMagic.PLANT_LEECH)) {
            final int amplifier = entity.func_70660_b(RegistrarBloodMagic.PLANT_LEECH).func_76458_c();
            final int timeRemaining = entity.func_70660_b(RegistrarBloodMagic.PLANT_LEECH).func_76459_b();
            if (timeRemaining % 10 == 0) {
                BMPotionUtils.damageMobAndGrowSurroundingPlants(entity, 2 + amplifier, 1, 1.5 / (amplifier + 3), 25 * (1 + amplifier));
            }
        }
    }
    
    public static void sendPlayerDemonWillAura(final EntityPlayer player) {
        if (player instanceof EntityPlayerMP) {
            final BlockPos pos = player.func_180425_c();
            final DemonWillHolder holder = WorldDemonWillHandler.getWillHolder(player.func_130014_f_().field_73011_w.getDimension(), pos.func_177958_n() >> 4, pos.func_177952_p() >> 4);
            if (holder != null) {
                BloodMagicPacketHandler.sendTo((IMessage)new DemonAuraPacketProcessor(holder), (EntityPlayerMP)player);
            }
            else {
                BloodMagicPacketHandler.sendTo((IMessage)new DemonAuraPacketProcessor(new DemonWillHolder()), (EntityPlayerMP)player);
            }
        }
    }
    
    @SubscribeEvent
    public static void harvestEvent(final PlayerEvent.HarvestCheck event) {
        final IBlockState state = event.getTargetBlock();
        final Block block = state.func_177230_c();
        if (block instanceof BlockAltar && event.getEntityPlayer() != null && event.getEntityPlayer() instanceof EntityPlayerMP && !event.getEntityPlayer().func_184614_ca().func_190926_b() && event.getEntityPlayer().func_184614_ca().func_77973_b() instanceof ItemAltarMaker) {
            final ItemAltarMaker altarMaker = (ItemAltarMaker)event.getEntityPlayer().func_184614_ca().func_77973_b();
            event.getEntityPlayer().func_146105_b((ITextComponent)new TextComponentTranslation("chat.bloodmagic.altarMaker.destroy", new Object[] { altarMaker.destroyAltar(event.getEntityPlayer()) }), true);
        }
    }
    
    @SubscribeEvent
    public static void onTelepose(final TeleposeEvent event) {
        if (BloodMagicAPI.INSTANCE.getBlacklist().getTeleposer().contains(event.initialState) || BloodMagicAPI.INSTANCE.getBlacklist().getTeleposer().contains(event.finalState)) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public static void onTeleposeEntity(final TeleposeEvent.Ent event) {
        final EntityEntry entry = EntityRegistry.getEntry((Class)event.entity.getClass());
        if (entry != null && BloodMagicAPI.INSTANCE.getBlacklist().getTeleposerEntities().contains(entry.getRegistryName())) {
            event.setCanceled(true);
        }
    }
    
    @SubscribeEvent
    public static void onTeleposeEntityPost(final TeleposeEvent.Ent.Post event) {
        event.entity.field_71088_bW = 5;
    }
    
    @SubscribeEvent
    public static void onInteract(final PlayerInteractEvent.RightClickItem event) {
        if (event.getWorld().field_72995_K) {
            return;
        }
        final EntityPlayer player = event.getEntityPlayer();
        if (PlayerHelper.isFakePlayer(player)) {
            return;
        }
        final ItemStack held = event.getItemStack();
        if (!held.func_190926_b() && held.func_77973_b() instanceof IBindable) {
            final IBindable bindable = (IBindable)held.func_77973_b();
            final Binding binding = bindable.getBinding(held);
            if (binding == null) {
                if (bindable.onBind(player, held)) {
                    final ItemBindEvent toPost = new ItemBindEvent(player, held);
                    if (MinecraftForge.EVENT_BUS.post((Event)toPost)) {
                        return;
                    }
                    BindableHelper.applyBinding(held, player);
                }
            }
            else if (binding.getOwnerId().equals(player.func_146103_bH().getId()) && !binding.getOwnerName().equals(player.func_146103_bH().getName())) {
                binding.setOwnerName(player.func_146103_bH().getName());
                BindableHelper.applyBinding(held, binding);
            }
        }
        if (!held.func_190926_b() && held.func_77973_b() instanceof IBloodOrb) {
            final IBloodOrb bloodOrb = (IBloodOrb)held.func_77973_b();
            final SoulNetwork network = NetworkHelper.getSoulNetwork(player);
            final BloodOrb orb = bloodOrb.getOrb(held);
            if (orb == null) {
                return;
            }
            if (orb.getTier() > network.getOrbTier()) {
                network.setOrbTier(orb.getTier());
            }
        }
    }
    
    @SubscribeEvent
    public static void selfSacrificeEvent(final SacrificeKnifeUsedEvent event) {
        final EntityPlayer player = event.player;
        if (LivingArmour.hasFullSet(player)) {
            final ItemStack chestStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
            final LivingArmour armour = ItemLivingArmour.getLivingArmour(chestStack);
            if (armour != null) {
                StatTrackerSelfSacrifice.incrementCounter(armour, event.healthDrained / 2);
                final LivingArmourUpgrade upgrade = ItemLivingArmour.getUpgrade("bloodmagic.upgrade.selfSacrifice", chestStack);
                if (upgrade instanceof LivingArmourUpgradeSelfSacrifice) {
                    final double modifier = ((LivingArmourUpgradeSelfSacrifice)upgrade).getSacrificeModifier();
                    event.lpAdded *= (int)(1.0 + modifier);
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onLivingDrops(final LivingDropsEvent event) {
        final EntityLivingBase attackedEntity = event.getEntityLiving();
        final DamageSource source = event.getSource();
        final Entity entity = source.func_76346_g();
        if (entity != null && entity instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entity;
            final ItemStack heldStack = player.func_184614_ca();
            if (!heldStack.func_190926_b() && heldStack.func_77973_b() == RegistrarBloodMagicItems.BOUND_SWORD && !(attackedEntity instanceof EntityAnimal)) {
                for (int i = 0; i <= EnchantmentHelper.func_185283_h((EntityLivingBase)player); ++i) {
                    if (attackedEntity.func_130014_f_().field_73012_v.nextDouble() < 0.2) {
                        event.getDrops().add(new EntityItem(attackedEntity.func_130014_f_(), attackedEntity.field_70165_t, attackedEntity.field_70163_u, attackedEntity.field_70161_v, new ItemStack(RegistrarBloodMagicItems.BLOOD_SHARD, 1, 0)));
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onRitualDeath(final LivingDropsEvent event) {
        if (!ConfigHandler.values.wellOfSufferingDrops && event.getSource().equals(RitualManager.RITUAL_DAMAGE)) {
            event.getDrops().clear();
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onExperiencePickup(final PlayerPickupXpEvent event) {
        final EntityPlayer player = event.getEntityPlayer();
        final ItemStack itemstack = EnchantmentHelper.func_92099_a(Enchantments.field_185296_A, (EntityLivingBase)player);
        if (!Loader.isModLoaded("unmending") && !itemstack.func_190926_b() && itemstack.func_77951_h()) {
            final int i = Math.min(xpToDurability(event.getOrb().field_70530_e), itemstack.func_77952_i());
            final EntityXPOrb orb = event.getOrb();
            orb.field_70530_e -= durabilityToXp(i);
            itemstack.func_77964_b(itemstack.func_77952_i() - i);
        }
        if (!player.func_130014_f_().field_72995_K) {
            for (final ItemStack stack : player.field_71071_by.field_70462_a) {
                if (stack.func_77973_b() instanceof ItemExperienceBook) {
                    ItemExperienceBook.addExperience(stack, event.getOrb().field_70530_e);
                    event.getOrb().field_70530_e = 0;
                    break;
                }
            }
        }
    }
    
    private static int xpToDurability(final int xp) {
        return xp * 2;
    }
    
    private static int durabilityToXp(final int durability) {
        return durability / 2;
    }
    
    @SubscribeEvent
    public static void onLivingSpawnEvent(final LivingSpawnEvent.CheckSpawn event) {
        final World world = event.getWorld();
        if (!(event.getEntityLiving() instanceof EntityMob)) {
            return;
        }
        Label_0243: {
            if (GenericHandler.preventSpawnMap.containsKey(world)) {
                final Map<IMasterRitualStone, AreaDescriptor> pMap = GenericHandler.preventSpawnMap.get(world);
                if (pMap != null) {
                    for (final Map.Entry<IMasterRitualStone, AreaDescriptor> entry : pMap.entrySet()) {
                        final IMasterRitualStone masterRitualStone = entry.getKey();
                        final AreaDescriptor blockRange = entry.getValue();
                        if (masterRitualStone != null && masterRitualStone.isActive() && masterRitualStone.getCurrentRitual() instanceof RitualWardOfSacrosanctity) {
                            if (!blockRange.offset(masterRitualStone.getBlockPos()).isWithinArea(new BlockPos((double)event.getX(), (double)event.getY(), (double)event.getZ()))) {
                                continue;
                            }
                            switch (event.getResult()) {
                                case ALLOW: {
                                    event.setResult(Event.Result.DEFAULT);
                                    break Label_0243;
                                }
                                case DEFAULT: {
                                    event.setResult(Event.Result.DENY);
                                    break Label_0243;
                                }
                                default: {
                                    break Label_0243;
                                }
                            }
                        }
                        else {
                            pMap.remove(masterRitualStone);
                        }
                    }
                }
            }
        }
        if (GenericHandler.forceSpawnMap.containsKey(world)) {
            final Map<IMasterRitualStone, AreaDescriptor> fMap = GenericHandler.forceSpawnMap.get(world);
            if (fMap != null) {
                for (final Map.Entry<IMasterRitualStone, AreaDescriptor> entry : fMap.entrySet()) {
                    final IMasterRitualStone masterRitualStone = entry.getKey();
                    final AreaDescriptor blockRange = entry.getValue();
                    if (masterRitualStone != null && masterRitualStone.isActive() && masterRitualStone.getCurrentRitual() instanceof RitualVeilOfEvil) {
                        if (blockRange.offset(masterRitualStone.getBlockPos()).isWithinArea(new BlockPos((double)event.getX(), (double)event.getY(), (double)event.getZ()))) {
                            switch (event.getResult()) {
                                case DEFAULT: {
                                    event.setResult(Event.Result.ALLOW);
                                    break;
                                }
                                case DENY: {
                                    event.setResult(Event.Result.DEFAULT);
                                    break;
                                }
                            }
                            break;
                        }
                        continue;
                    }
                    else {
                        fMap.remove(masterRitualStone);
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public static void onWorldLoad(final WorldEvent.Load event) {
        final World world = event.getWorld();
        GenericHandler.bounceMapMap.computeIfAbsent(world, k -> new HashMap());
        GenericHandler.filledHandMapMap.computeIfAbsent(world, k -> new HashMap());
        GenericHandler.attackTaskMapMap.computeIfAbsent(world, k -> new HashMap());
        GenericHandler.targetTaskMapMap.computeIfAbsent(world, k -> new HashMap());
        GenericHandler.forceSpawnMap.computeIfAbsent(world, k -> new HashMap());
        GenericHandler.preventSpawnMap.computeIfAbsent(world, k -> new HashMap());
        PotionEventHandlers.flightListMap.computeIfAbsent(world, k -> new ArrayList());
        PotionEventHandlers.noGravityListMap.computeIfAbsent(world, k -> new ArrayList());
    }
    
    @SubscribeEvent
    public static void onWorldUnload(final WorldEvent.Unload event) {
        final World world = event.getWorld();
        GenericHandler.bounceMapMap.remove(world);
        GenericHandler.filledHandMapMap.remove(world);
        GenericHandler.attackTaskMapMap.remove(world);
        GenericHandler.targetTaskMapMap.remove(world);
        PotionEventHandlers.flightListMap.remove(world);
        PotionEventHandlers.noGravityListMap.remove(world);
    }
    
    static {
        GenericHandler.bounceMapMap = new HashMap<World, Map<EntityPlayer, Double>>();
        GenericHandler.filledHandMapMap = new HashMap<World, Map<EntityPlayer, Integer>>();
        GenericHandler.targetTaskMapMap = new HashMap<World, Map<EntityAnimal, EntityAITarget>>();
        GenericHandler.attackTaskMapMap = new HashMap<World, Map<EntityAnimal, EntityAIBase>>();
        GenericHandler.preventSpawnMap = new HashMap<World, Map<IMasterRitualStone, AreaDescriptor>>();
        GenericHandler.forceSpawnMap = new HashMap<World, Map<IMasterRitualStone, AreaDescriptor>>();
    }
}
