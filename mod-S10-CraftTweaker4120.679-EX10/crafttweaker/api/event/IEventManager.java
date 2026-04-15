// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.util.IEventHandler;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.events.IEventManager")
@ZenRegister
public interface IEventManager
{
    @ZenMethod
    IEventHandle onPlayerLoggedOut(final IEventHandler<PlayerLoggedOutEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerLoggedIn(final IEventHandler<PlayerLoggedInEvent> p0);
    
    @ZenMethod
    void clear();
    
    @ZenMethod
    IEventHandle onPlayerCrafted(final IEventHandler<PlayerCraftedEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerSmelted(final IEventHandler<PlayerSmeltedEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerChangedDimension(final IEventHandler<PlayerChangedDimensionEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerRespawn(final IEventHandler<PlayerRespawnEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerAttackEntity(final IEventHandler<PlayerAttackEntityEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerAdvancement(final IEventHandler<PlayerAdvancementEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerBonemeal(final IEventHandler<PlayerBonemealEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerInteractEntity(final IEventHandler<PlayerInteractEntityEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerPickupItem(final IEventHandler<PlayerPickupItemEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerFillBucket(final IEventHandler<PlayerFillBucketEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerDeathDrops(final IEventHandler<PlayerDeathDropsEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerInteract(final IEventHandler<PlayerInteractEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerOpenContainer(final IEventHandler<PlayerOpenContainerEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerPickupXp(final IEventHandler<PlayerPickupXpEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerSleepInBed(final IEventHandler<PlayerSleepInBedEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerWakeUp(final IEventHandler<PlayerWakeUpEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerUseHoe(final IEventHandler<PlayerUseHoeEvent> p0);
    
    @ZenMethod
    IEventHandle onEntityLivingUseItem(final IEventHandler<EntityLivingUseItemEvent> p0);
    
    @ZenMethod
    IEventHandle onEntityLivingUseItemStart(final IEventHandler<EntityLivingUseItemEvent.Start> p0);
    
    @ZenMethod
    IEventHandle onEntityLivingUseItemStop(final IEventHandler<EntityLivingUseItemEvent.Stop> p0);
    
    @ZenMethod
    IEventHandle onEntityLivingUseItemTick(final IEventHandler<EntityLivingUseItemEvent.Tick> p0);
    
    @ZenMethod
    IEventHandle onEntityLivingUseItemFinish(final IEventHandler<EntityLivingUseItemEvent.Finish> p0);
    
    @ZenMethod
    IEventHandle onEntityStruckByLightning(final IEventHandler<EntityStruckByLightningEvent> p0);
    
    @ZenMethod
    IEventHandle onEnderTeleport(final IEventHandler<EnderTeleportEvent> p0);
    
    @ZenMethod
    IEventHandle onEntityLivingAttacked(final IEventHandler<EntityLivingAttackedEvent> p0);
    
    @ZenMethod
    IEventHandle onEntityLivingDeath(final IEventHandler<EntityLivingDeathEvent> p0);
    
    @ZenMethod
    IEventHandle onEntityLivingFall(final IEventHandler<EntityLivingFallEvent> p0);
    
    @ZenMethod
    IEventHandle onEntityLivingHurt(final IEventHandler<EntityLivingHurtEvent> p0);
    
    @ZenMethod
    IEventHandle onEntityLivingJump(final IEventHandler<EntityLivingJumpEvent> p0);
    
    @ZenMethod
    IEventHandle onEntityLivingDeathDrops(final IEventHandler<EntityLivingDeathDropsEvent> p0);
    
    @ZenMethod
    IEventHandle onItemExpire(final IEventHandler<ItemExpireEvent> p0);
    
    @ZenMethod
    IEventHandle onItemToss(final IEventHandler<ItemTossEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerAnvilRepair(final IEventHandler<PlayerAnvilRepairEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerAnvilUpdate(final IEventHandler<PlayerAnvilUpdateEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerSetSpawn(final IEventHandler<PlayerSetSpawnEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerDestroyItem(final IEventHandler<PlayerDestroyItemEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerBrewedPotion(final IEventHandler<PlayerBrewedPotionEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerTick(final IEventHandler<PlayerTickEvent> p0);
    
    @ZenMethod
    IEventHandle onClientTick(final IEventHandler<ClientTickEvent> p0);
    
    @ZenMethod
    IEventHandle onServerTick(final IEventHandler<ServerTickEvent> p0);
    
    @ZenMethod
    IEventHandle onRenderTick(final IEventHandler<RenderTickEvent> p0);
    
    @ZenMethod
    IEventHandle onWorldTick(final IEventHandler<WorldTickEvent> p0);
    
    @ZenMethod
    IEventHandle onBlockBreak(final IEventHandler<BlockBreakEvent> p0);
    
    @ZenMethod
    IEventHandle onBlockHarvestDrops(final IEventHandler<BlockHarvestDropsEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerBreakSpeed(final IEventHandler<PlayerBreakSpeedEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerRightClickBlock(final IEventHandler<PlayerRightClickBlockEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerInteractBlock(final IEventHandler<PlayerRightClickBlockEvent> p0);
    
    @ZenMethod
    IEventHandle onCommand(final IEventHandler<CommandEvent> p0);
    
    @ZenMethod
    IEventHandle onCheckSpawn(final IEventHandler<EntityLivingSpawnEvent.EntityLivingExtendedSpawnEvent> p0);
    
    @ZenMethod
    IEventHandle onSpecialSpawn(final IEventHandler<EntityLivingSpawnEvent.EntityLivingExtendedSpawnEvent> p0);
    
    @ZenMethod
    IEventHandle onAllowDespawn(final IEventHandler<EntityLivingSpawnEvent> p0);
    
    @ZenMethod
    IEventHandle onAnimalTame(final IEventHandler<AnimalTameEvent> p0);
    
    @ZenMethod
    IEventHandle onFarmlandTrample(final IEventHandler<BlockFarmlandTrampleEvent> p0);
    
    @ZenMethod
    IEventHandle onCriticalHit(final IEventHandler<CriticalHitEvent> p0);
    
    @ZenMethod
    IEventHandle onEnchantmentLevelSet(final IEventHandler<EnchantmentLevelSetEvent> p0);
    
    @ZenMethod
    IEventHandle onEntityMount(final IEventHandler<EntityMountEvent> p0);
    
    @ZenMethod
    IEventHandle onExplosionStart(final IEventHandler<ExplosionStartEvent> p0);
    
    @ZenMethod
    IEventHandle onExplosionDetonate(final IEventHandler<ExplosionDetonateEvent> p0);
    
    @ZenMethod
    IEventHandle onItemFished(final IEventHandler<ItemFishedEvent> p0);
    
    @ZenMethod
    IEventHandle onCropGrowPre(final IEventHandler<CropGrowPreEvent> p0);
    
    @ZenMethod
    IEventHandle onCropGrowPost(final IEventHandler<CropGrowPostEvent> p0);
    
    @ZenMethod
    IEventHandle onBlockPlace(final IEventHandler<BlockPlaceEvent> p0);
    
    @ZenMethod
    IEventHandle onMobGriefing(final IEventHandler<MobGriefingEvent> p0);
    
    @ZenMethod
    IEventHandle onEntityTravelToDimension(final IEventHandler<EntityTravelToDimensionEvent> p0);
    
    @ZenMethod
    IEventHandle onLivingDestroyBlock(final IEventHandler<LivingDestroyBlockEvent> p0);
    
    @ZenMethod
    IEventHandle onLivingExperienceDrop(final IEventHandler<LivingExperienceDropEvent> p0);
    
    @ZenMethod
    IEventHandle onLivingKnockBack(final IEventHandler<LivingKnockBackEvent> p0);
    
    @ZenMethod
    IEventHandle onLootingLevel(final IEventHandler<LootingLevelEvent> p0);
    
    @ZenMethod
    IEventHandle onMinecartCollision(final IEventHandler<MinecartCollisionEvent> p0);
    
    @ZenMethod
    IEventHandle onMinecartInteract(final IEventHandler<MinecartInteractEvent> p0);
    
    @ZenMethod
    IEventHandle onMinecartUpdate(final IEventHandler<MinecartUpdateEvent> p0);
    
    @ZenMethod
    IEventHandle onNoteBlock(final IEventHandler<INoteBlockEvent> p0);
    
    @ZenMethod
    IEventHandle onNoteBlockChange(final IEventHandler<NoteBlockChangeEvent> p0);
    
    @ZenMethod
    IEventHandle onNoteBlockPlay(final IEventHandler<NoteBlockPlayEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerCloseContainer(final IEventHandler<PlayerCloseContainerEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerItemPickup(final IEventHandler<PlayerItemPickupEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerVisibility(final IEventHandler<PlayerVisibilityEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerLeftClickBlock(final IEventHandler<PlayerLeftClickBlockEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerRightClickItem(final IEventHandler<PlayerRightClickItemEvent> p0);
    
    @ZenMethod
    IEventHandle onSleepingLocationCheck(final IEventHandler<SleepingLocationCheckEvent> p0);
    
    @ZenMethod
    IEventHandle onSleepingTimeCheck(final IEventHandler<SleepingTimeCheckEvent> p0);
    
    @ZenMethod
    IEventHandle onPotionBrewPre(final IEventHandler<PotionBrewPreEvent> p0);
    
    @ZenMethod
    IEventHandle onPotionBrewPost(final IEventHandler<PotionBrewPostEvent> p0);
    
    @ZenMethod
    IEventHandle onProjectileImpactArrow(final IEventHandler<ProjectileImpactArrowEvent> p0);
    
    @ZenMethod
    IEventHandle onProjectileImpactFireball(final IEventHandler<ProjectileImpactFireballEvent> p0);
    
    @ZenMethod
    IEventHandle onProjectileImpactThrowable(final IEventHandler<ProjectileImpactThrowableEvent> p0);
    
    @ZenMethod
    IEventHandle onArrowLoose(final IEventHandler<ArrowLooseEvent> p0);
    
    @ZenMethod
    IEventHandle onArrowNock(final IEventHandler<ArrowNockEvent> p0);
    
    @ZenMethod
    IEventHandle onEntityJoinWorld(final IEventHandler<EntityJoinWorldEvent> p0);
    
    @ZenMethod
    IEventHandle onEntityLivingEquipmentChange(final IEventHandler<EntityLivingEquipmentChangeEvent> p0);
    
    @ZenMethod
    IEventHandle onEntityLivingDamage(final IEventHandler<EntityLivingDamageEvent> p0);
    
    @ZenMethod
    IEventHandle onEntityLivingHeal(final IEventHandler<EntityLivingHealEvent> p0);
    
    @ZenMethod
    IEventHandle onEntityLivingUpdate(final IEventHandler<EntityLivingUpdateEvent> p0);
    
    @ZenMethod
    IEventHandle onPotionEffectAdded(final IEventHandler<PotionEffectAddedEvent> p0);
    
    @ZenMethod
    IEventHandle onPlayerClone(final IEventHandler<PlayerCloneEvent> p0);
    
    @ZenMethod
    IEventHandle onBlockNeighborNotify(final IEventHandler<BlockNeighborNotifyEvent> p0);
    
    @ZenMethod
    IEventHandle onPortalSpawn(final IEventHandler<PortalSpawnEvent> p0);
}
