// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.event;

import crafttweaker.util.IEventHandler;
import crafttweaker.util.EventList;

public class MTEventManager implements IEventManager
{
    private final EventList<PlayerCraftedEvent> elPlayerCrafted;
    private final EventList<PlayerInteractEvent> elPlayerInteract;
    private final EventList<PlayerOpenContainerEvent> elPlayerOpenContainer;
    private final EventList<PlayerPickupXpEvent> elPlayerPickupXp;
    private final EventList<PlayerSleepInBedEvent> elPlayerSleepInBed;
    private final EventList<PlayerWakeUpEvent> elPlayerWakeUp;
    private final EventList<PlayerUseHoeEvent> elPlayerUseHoe;
    private final EventList<EntityLivingUseItemEvent.Start> elEntityLivingUseItemStart;
    private final EventList<EntityLivingUseItemEvent.Stop> elEntityLivingUseItemStop;
    private final EventList<EntityLivingUseItemEvent.Tick> elEntityLivingUseItemTick;
    private final EventList<EntityLivingUseItemEvent.Finish> elEntityLivingUseItemFinish;
    private final EventList<EntityLivingUseItemEvent> elEntityLivingUseItem;
    private final EventList<PlayerPickupItemEvent> elPlayerPickupItem;
    private final EventList<PlayerFillBucketEvent> elPlayerFillBucket;
    private final EventList<PlayerDeathDropsEvent> elPlayerDeathDrops;
    private final EventList<PlayerRespawnEvent> elPlayerRespawn;
    private final EventList<PlayerAttackEntityEvent> elPlayerAttackEntity;
    private final EventList<PlayerBonemealEvent> elPlayerBonemeal;
    private final EventList<PlayerInteractEntityEvent> elPlayerInteractEntity;
    private final EventList<PlayerSmeltedEvent> elPlayerSmelted;
    private final EventList<PlayerChangedDimensionEvent> elPlayerChangedDimension;
    private final EventList<PlayerLoggedInEvent> elPlayerLoggedIn;
    private final EventList<PlayerLoggedOutEvent> elPlayerLoggedOut;
    private final EventList<EntityStruckByLightningEvent> elEntityStruckByLightning;
    private final EventList<EnderTeleportEvent> elEnderTeleport;
    private final EventList<EntityLivingAttackedEvent> elEntityLivingAttacked;
    private final EventList<EntityLivingDeathEvent> elEntityLivingDeath;
    private final EventList<EntityLivingFallEvent> elEntityLivingFall;
    private final EventList<EntityLivingHurtEvent> elEntityLivingHurt;
    private final EventList<EntityLivingJumpEvent> elEntityLivingJump;
    private final EventList<EntityLivingDeathDropsEvent> elEntityLivingDeathDrops;
    private final EventList<ItemExpireEvent> elItemExpire;
    private final EventList<ItemTossEvent> elItemToss;
    private final EventList<PlayerAnvilRepairEvent> elPlayerAnvilRepair;
    private final EventList<PlayerAnvilUpdateEvent> elPlayerAnvilUpdate;
    private final EventList<PlayerSetSpawnEvent> elPlayerSetSpawn;
    private final EventList<PlayerDestroyItemEvent> elPlayerDestroyItem;
    private final EventList<PlayerBrewedPotionEvent> elPlayerBrewedPotion;
    private final EventList<PlayerTickEvent> elPlayerTick;
    private final EventList<ClientTickEvent> elClientTick;
    private final EventList<ServerTickEvent> elServerTick;
    private final EventList<RenderTickEvent> elRenderTick;
    private final EventList<WorldTickEvent> elWorldTick;
    private final EventList<BlockBreakEvent> elBlockBreak;
    private final EventList<BlockHarvestDropsEvent> elBlockHarvestDrops;
    private final EventList<PlayerBreakSpeedEvent> elPlayerBreakSpeed;
    private final EventList<PlayerRightClickBlockEvent> elPlayerRightClickBlock;
    private final EventList<BlockNeighborNotifyEvent> elBlockNeighborNotify;
    private final EventList<PortalSpawnEvent> elPortalSpawn;
    private final EventList<CommandEvent> elCommand;
    private final EventList<PlayerAdvancementEvent> elPlayerAdvancement;
    private final EventList<EntityLivingSpawnEvent.EntityLivingExtendedSpawnEvent> elCheckSpawn;
    private final EventList<EntityLivingSpawnEvent.EntityLivingExtendedSpawnEvent> elSpecialSpawn;
    private final EventList<EntityLivingSpawnEvent> elAllowDespawn;
    private final EventList<AnimalTameEvent> elAnimalTame;
    private final EventList<BlockFarmlandTrampleEvent> elFarmlandTrample;
    private final EventList<CriticalHitEvent> elCriticalHit;
    private final EventList<EnchantmentLevelSetEvent> elEnchantmentLevelSet;
    private final EventList<EntityMountEvent> elEntityMountEvent;
    private final EventList<ExplosionStartEvent> elExplosionStartEvent;
    private final EventList<ExplosionDetonateEvent> elExplosionDetonateEvent;
    private final EventList<ItemFishedEvent> elItemFishedEvent;
    private final EventList<CropGrowPreEvent> elCropGrowPre;
    private final EventList<CropGrowPostEvent> elCropGrowPost;
    private final EventList<BlockPlaceEvent> elBlockPlace;
    private final EventList<MobGriefingEvent> elMobGriefing;
    private final EventList<EntityTravelToDimensionEvent> elEntityTravelToDimension;
    private final EventList<LivingDestroyBlockEvent> elLivingDestroyBlock;
    private final EventList<LivingExperienceDropEvent> elLivingExperienceDrop;
    private final EventList<LivingKnockBackEvent> elLivingKnockBack;
    private final EventList<LootingLevelEvent> elLootingLevel;
    private final EventList<MinecartCollisionEvent> elMinecartCollision;
    private final EventList<MinecartInteractEvent> elMinecartInteract;
    private final EventList<MinecartUpdateEvent> elMinecartUpdate;
    private final EventList<INoteBlockEvent> elNoteBlock;
    private final EventList<NoteBlockChangeEvent> elNoteBlockChange;
    private final EventList<NoteBlockPlayEvent> elNoteBlockPlay;
    private final EventList<PlayerCloseContainerEvent> elPlayerCloseContainer;
    private final EventList<PlayerItemPickupEvent> elPlayerItemPickup;
    private final EventList<PlayerVisibilityEvent> elPlayerVisibility;
    private final EventList<PlayerLeftClickBlockEvent> elPlayerLeftClickBlock;
    private final EventList<PlayerRightClickItemEvent> elPlayerRightClickItem;
    private final EventList<SleepingLocationCheckEvent> elSleepingLocationCheck;
    private final EventList<SleepingTimeCheckEvent> elSleepingTimeCheck;
    private final EventList<PotionBrewPreEvent> elPotionBrewPre;
    private final EventList<PotionBrewPostEvent> elPotionBrewPost;
    private final EventList<ProjectileImpactArrowEvent> elProjectileImpactArrow;
    private final EventList<ProjectileImpactFireballEvent> elProjectileImpactFireball;
    private final EventList<ProjectileImpactThrowableEvent> elProjectileImpactThrowable;
    private final EventList<ArrowLooseEvent> elArrowLoose;
    private final EventList<ArrowNockEvent> elArrowNock;
    private final EventList<EntityJoinWorldEvent> elEntityJoinWorld;
    private final EventList<EntityLivingEquipmentChangeEvent> elEntityLivingEquipmentChange;
    private final EventList<EntityLivingDamageEvent> elEntityLivingDamage;
    private final EventList<EntityLivingHealEvent> elEntityLivingHeal;
    private final EventList<EntityLivingUpdateEvent> elEntityLivingUpdateEvent;
    private final EventList<PotionEffectAddedEvent> elPotionEffectAdded;
    private final EventList<PlayerCloneEvent> elPlayerCloneEvent;
    
    public MTEventManager() {
        this.elPlayerCrafted = new EventList<PlayerCraftedEvent>();
        this.elPlayerInteract = new EventList<PlayerInteractEvent>();
        this.elPlayerOpenContainer = new EventList<PlayerOpenContainerEvent>();
        this.elPlayerPickupXp = new EventList<PlayerPickupXpEvent>();
        this.elPlayerSleepInBed = new EventList<PlayerSleepInBedEvent>();
        this.elPlayerWakeUp = new EventList<PlayerWakeUpEvent>();
        this.elPlayerUseHoe = new EventList<PlayerUseHoeEvent>();
        this.elEntityLivingUseItemStart = new EventList<EntityLivingUseItemEvent.Start>();
        this.elEntityLivingUseItemStop = new EventList<EntityLivingUseItemEvent.Stop>();
        this.elEntityLivingUseItemTick = new EventList<EntityLivingUseItemEvent.Tick>();
        this.elEntityLivingUseItemFinish = new EventList<EntityLivingUseItemEvent.Finish>();
        this.elEntityLivingUseItem = new EventList<EntityLivingUseItemEvent>();
        this.elPlayerPickupItem = new EventList<PlayerPickupItemEvent>();
        this.elPlayerFillBucket = new EventList<PlayerFillBucketEvent>();
        this.elPlayerDeathDrops = new EventList<PlayerDeathDropsEvent>();
        this.elPlayerRespawn = new EventList<PlayerRespawnEvent>();
        this.elPlayerAttackEntity = new EventList<PlayerAttackEntityEvent>();
        this.elPlayerBonemeal = new EventList<PlayerBonemealEvent>();
        this.elPlayerInteractEntity = new EventList<PlayerInteractEntityEvent>();
        this.elPlayerSmelted = new EventList<PlayerSmeltedEvent>();
        this.elPlayerChangedDimension = new EventList<PlayerChangedDimensionEvent>();
        this.elPlayerLoggedIn = new EventList<PlayerLoggedInEvent>();
        this.elPlayerLoggedOut = new EventList<PlayerLoggedOutEvent>();
        this.elEntityStruckByLightning = new EventList<EntityStruckByLightningEvent>();
        this.elEnderTeleport = new EventList<EnderTeleportEvent>();
        this.elEntityLivingAttacked = new EventList<EntityLivingAttackedEvent>();
        this.elEntityLivingDeath = new EventList<EntityLivingDeathEvent>();
        this.elEntityLivingFall = new EventList<EntityLivingFallEvent>();
        this.elEntityLivingHurt = new EventList<EntityLivingHurtEvent>();
        this.elEntityLivingJump = new EventList<EntityLivingJumpEvent>();
        this.elEntityLivingDeathDrops = new EventList<EntityLivingDeathDropsEvent>();
        this.elItemExpire = new EventList<ItemExpireEvent>();
        this.elItemToss = new EventList<ItemTossEvent>();
        this.elPlayerAnvilRepair = new EventList<PlayerAnvilRepairEvent>();
        this.elPlayerAnvilUpdate = new EventList<PlayerAnvilUpdateEvent>();
        this.elPlayerSetSpawn = new EventList<PlayerSetSpawnEvent>();
        this.elPlayerDestroyItem = new EventList<PlayerDestroyItemEvent>();
        this.elPlayerBrewedPotion = new EventList<PlayerBrewedPotionEvent>();
        this.elPlayerTick = new EventList<PlayerTickEvent>();
        this.elClientTick = new EventList<ClientTickEvent>();
        this.elServerTick = new EventList<ServerTickEvent>();
        this.elRenderTick = new EventList<RenderTickEvent>();
        this.elWorldTick = new EventList<WorldTickEvent>();
        this.elBlockBreak = new EventList<BlockBreakEvent>();
        this.elBlockHarvestDrops = new EventList<BlockHarvestDropsEvent>();
        this.elPlayerBreakSpeed = new EventList<PlayerBreakSpeedEvent>();
        this.elPlayerRightClickBlock = new EventList<PlayerRightClickBlockEvent>();
        this.elBlockNeighborNotify = new EventList<BlockNeighborNotifyEvent>();
        this.elPortalSpawn = new EventList<PortalSpawnEvent>();
        this.elCommand = new EventList<CommandEvent>();
        this.elPlayerAdvancement = new EventList<PlayerAdvancementEvent>();
        this.elCheckSpawn = new EventList<EntityLivingSpawnEvent.EntityLivingExtendedSpawnEvent>();
        this.elSpecialSpawn = new EventList<EntityLivingSpawnEvent.EntityLivingExtendedSpawnEvent>();
        this.elAllowDespawn = new EventList<EntityLivingSpawnEvent>();
        this.elAnimalTame = new EventList<AnimalTameEvent>();
        this.elFarmlandTrample = new EventList<BlockFarmlandTrampleEvent>();
        this.elCriticalHit = new EventList<CriticalHitEvent>();
        this.elEnchantmentLevelSet = new EventList<EnchantmentLevelSetEvent>();
        this.elEntityMountEvent = new EventList<EntityMountEvent>();
        this.elExplosionStartEvent = new EventList<ExplosionStartEvent>();
        this.elExplosionDetonateEvent = new EventList<ExplosionDetonateEvent>();
        this.elItemFishedEvent = new EventList<ItemFishedEvent>();
        this.elCropGrowPre = new EventList<CropGrowPreEvent>();
        this.elCropGrowPost = new EventList<CropGrowPostEvent>();
        this.elBlockPlace = new EventList<BlockPlaceEvent>();
        this.elMobGriefing = new EventList<MobGriefingEvent>();
        this.elEntityTravelToDimension = new EventList<EntityTravelToDimensionEvent>();
        this.elLivingDestroyBlock = new EventList<LivingDestroyBlockEvent>();
        this.elLivingExperienceDrop = new EventList<LivingExperienceDropEvent>();
        this.elLivingKnockBack = new EventList<LivingKnockBackEvent>();
        this.elLootingLevel = new EventList<LootingLevelEvent>();
        this.elMinecartCollision = new EventList<MinecartCollisionEvent>();
        this.elMinecartInteract = new EventList<MinecartInteractEvent>();
        this.elMinecartUpdate = new EventList<MinecartUpdateEvent>();
        this.elNoteBlock = new EventList<INoteBlockEvent>();
        this.elNoteBlockChange = new EventList<NoteBlockChangeEvent>();
        this.elNoteBlockPlay = new EventList<NoteBlockPlayEvent>();
        this.elPlayerCloseContainer = new EventList<PlayerCloseContainerEvent>();
        this.elPlayerItemPickup = new EventList<PlayerItemPickupEvent>();
        this.elPlayerVisibility = new EventList<PlayerVisibilityEvent>();
        this.elPlayerLeftClickBlock = new EventList<PlayerLeftClickBlockEvent>();
        this.elPlayerRightClickItem = new EventList<PlayerRightClickItemEvent>();
        this.elSleepingLocationCheck = new EventList<SleepingLocationCheckEvent>();
        this.elSleepingTimeCheck = new EventList<SleepingTimeCheckEvent>();
        this.elPotionBrewPre = new EventList<PotionBrewPreEvent>();
        this.elPotionBrewPost = new EventList<PotionBrewPostEvent>();
        this.elProjectileImpactArrow = new EventList<ProjectileImpactArrowEvent>();
        this.elProjectileImpactFireball = new EventList<ProjectileImpactFireballEvent>();
        this.elProjectileImpactThrowable = new EventList<ProjectileImpactThrowableEvent>();
        this.elArrowLoose = new EventList<ArrowLooseEvent>();
        this.elArrowNock = new EventList<ArrowNockEvent>();
        this.elEntityJoinWorld = new EventList<EntityJoinWorldEvent>();
        this.elEntityLivingEquipmentChange = new EventList<EntityLivingEquipmentChangeEvent>();
        this.elEntityLivingDamage = new EventList<EntityLivingDamageEvent>();
        this.elEntityLivingHeal = new EventList<EntityLivingHealEvent>();
        this.elEntityLivingUpdateEvent = new EventList<EntityLivingUpdateEvent>();
        this.elPotionEffectAdded = new EventList<PotionEffectAddedEvent>();
        this.elPlayerCloneEvent = new EventList<PlayerCloneEvent>();
    }
    
    @Override
    public void clear() {
        this.elPlayerCrafted.clear();
        this.elPlayerCrafted.clear();
        this.elPlayerInteract.clear();
        this.elPlayerOpenContainer.clear();
        this.elPlayerPickupXp.clear();
        this.elPlayerSleepInBed.clear();
        this.elPlayerWakeUp.clear();
        this.elPlayerUseHoe.clear();
        this.elEntityLivingUseItemStart.clear();
        this.elEntityLivingUseItemStop.clear();
        this.elEntityLivingUseItemTick.clear();
        this.elEntityLivingUseItemFinish.clear();
        this.elEntityLivingUseItem.clear();
        this.elPlayerPickupItem.clear();
        this.elPlayerFillBucket.clear();
        this.elPlayerDeathDrops.clear();
        this.elPlayerRespawn.clear();
        this.elPlayerAttackEntity.clear();
        this.elPlayerBonemeal.clear();
        this.elPlayerInteractEntity.clear();
        this.elPlayerSmelted.clear();
        this.elPlayerChangedDimension.clear();
        this.elPlayerLoggedIn.clear();
        this.elPlayerLoggedOut.clear();
        this.elEntityStruckByLightning.clear();
        this.elEnderTeleport.clear();
        this.elEntityLivingAttacked.clear();
        this.elEntityLivingDeath.clear();
        this.elEntityLivingFall.clear();
        this.elEntityLivingHurt.clear();
        this.elEntityLivingJump.clear();
        this.elEntityLivingDeathDrops.clear();
        this.elItemExpire.clear();
        this.elItemToss.clear();
        this.elPlayerAnvilRepair.clear();
        this.elPlayerSetSpawn.clear();
        this.elPlayerDestroyItem.clear();
        this.elPlayerBrewedPotion.clear();
        this.elPlayerTick.clear();
        this.elClientTick.clear();
        this.elServerTick.clear();
        this.elRenderTick.clear();
        this.elWorldTick.clear();
        this.elBlockBreak.clear();
        this.elBlockHarvestDrops.clear();
        this.elPlayerBreakSpeed.clear();
        this.elPlayerRightClickBlock.clear();
        this.elAnimalTame.clear();
        this.elFarmlandTrample.clear();
        this.elEnchantmentLevelSet.clear();
        this.elEntityMountEvent.clear();
        this.elExplosionStartEvent.clear();
        this.elExplosionDetonateEvent.clear();
        this.elItemFishedEvent.clear();
        this.elCropGrowPost.clear();
        this.elCropGrowPre.clear();
        this.elBlockPlace.clear();
        this.elMobGriefing.clear();
        this.elEntityTravelToDimension.clear();
        this.elLivingDestroyBlock.clear();
        this.elLivingExperienceDrop.clear();
        this.elLivingKnockBack.clear();
        this.elMinecartCollision.clear();
        this.elMinecartInteract.clear();
        this.elMinecartUpdate.clear();
        this.elPlayerCloseContainer.clear();
        this.elPlayerItemPickup.clear();
        this.elPlayerVisibility.clear();
        this.elPlayerLeftClickBlock.clear();
        this.elPlayerRightClickItem.clear();
        this.elSleepingLocationCheck.clear();
        this.elSleepingTimeCheck.clear();
        this.elPotionBrewPre.clear();
        this.elPotionBrewPost.clear();
        this.elProjectileImpactArrow.clear();
        this.elProjectileImpactFireball.clear();
        this.elProjectileImpactThrowable.clear();
        this.elAllowDespawn.clear();
        this.elCheckSpawn.clear();
        this.elCommand.clear();
        this.elCriticalHit.clear();
        this.elLootingLevel.clear();
        this.elPlayerAdvancement.clear();
        this.elSpecialSpawn.clear();
        this.elArrowLoose.clear();
        this.elArrowNock.clear();
        this.elEntityJoinWorld.clear();
        this.elEntityLivingEquipmentChange.clear();
        this.elEntityLivingDamage.clear();
        this.elEntityLivingHeal.clear();
        this.elEntityLivingUpdateEvent.clear();
        this.elPotionEffectAdded.clear();
        this.elPlayerCloneEvent.clear();
        this.elBlockNeighborNotify.clear();
        this.elPortalSpawn.clear();
        this.elNoteBlock.clear();
        this.elNoteBlockChange.clear();
        this.elNoteBlockPlay.clear();
    }
    
    @Override
    public IEventHandle onPlayerCrafted(final IEventHandler<PlayerCraftedEvent> ev) {
        return this.elPlayerCrafted.add(ev);
    }
    
    public boolean hasPlayerCrafted() {
        return this.elPlayerCrafted.hasHandlers();
    }
    
    public void publishPlayerCrafted(final PlayerCraftedEvent event) {
        this.elPlayerCrafted.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerSmelted(final IEventHandler<PlayerSmeltedEvent> ev) {
        return this.elPlayerSmelted.add(ev);
    }
    
    public boolean hasPlayerSmelted() {
        return this.elPlayerSmelted.hasHandlers();
    }
    
    public void publishPlayerSmelted(final PlayerSmeltedEvent event) {
        this.elPlayerSmelted.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerChangedDimension(final IEventHandler<PlayerChangedDimensionEvent> ev) {
        return this.elPlayerChangedDimension.add(ev);
    }
    
    public boolean hasPlayerChangedDimension() {
        return this.elPlayerChangedDimension.hasHandlers();
    }
    
    public void publishPlayerChangedDimension(final PlayerChangedDimensionEvent event) {
        this.elPlayerChangedDimension.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerLoggedIn(final IEventHandler<PlayerLoggedInEvent> ev) {
        return this.elPlayerLoggedIn.add(ev);
    }
    
    public boolean hasPlayerLoggedIn() {
        return this.elPlayerLoggedIn.hasHandlers();
    }
    
    public void publishPlayerLoggedIn(final PlayerLoggedInEvent event) {
        this.elPlayerLoggedIn.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerLoggedOut(final IEventHandler<PlayerLoggedOutEvent> ev) {
        return this.elPlayerLoggedOut.add(ev);
    }
    
    public boolean hasPlayerLoggedOut() {
        return this.elPlayerLoggedOut.hasHandlers();
    }
    
    public void publishPlayerLoggedOut(final PlayerLoggedOutEvent event) {
        this.elPlayerLoggedOut.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerRespawn(final IEventHandler<PlayerRespawnEvent> ev) {
        return this.elPlayerRespawn.add(ev);
    }
    
    public boolean hasPlayerRespawn() {
        return this.elPlayerRespawn.hasHandlers();
    }
    
    public void publishPlayerRespawn(final PlayerRespawnEvent event) {
        this.elPlayerRespawn.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerAttackEntity(final IEventHandler<PlayerAttackEntityEvent> ev) {
        return this.elPlayerAttackEntity.add(ev);
    }
    
    public boolean hasPlayerAttackEntity() {
        return this.elPlayerAttackEntity.hasHandlers();
    }
    
    public void publishPlayerAttackEntity(final PlayerAttackEntityEvent event) {
        this.elPlayerAttackEntity.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerBonemeal(final IEventHandler<PlayerBonemealEvent> ev) {
        return this.elPlayerBonemeal.add(ev);
    }
    
    public boolean hasPlayerBonemeal() {
        return this.elPlayerBonemeal.hasHandlers();
    }
    
    public void publishPlayerBonemeal(final PlayerBonemealEvent event) {
        this.elPlayerBonemeal.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerInteractEntity(final IEventHandler<PlayerInteractEntityEvent> ev) {
        return this.elPlayerInteractEntity.add(ev);
    }
    
    public boolean hasPlayerInteractEntity() {
        return this.elPlayerInteractEntity.hasHandlers();
    }
    
    public void publishPlayerInteractEntity(final PlayerInteractEntityEvent event) {
        this.elPlayerInteractEntity.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerPickupItem(final IEventHandler<PlayerPickupItemEvent> ev) {
        return this.elPlayerPickupItem.add(ev);
    }
    
    public boolean hasPlayerPickupItem() {
        return this.elPlayerPickupItem.hasHandlers();
    }
    
    public void publishPlayerPickupItem(final PlayerPickupItemEvent event) {
        this.elPlayerPickupItem.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerFillBucket(final IEventHandler<PlayerFillBucketEvent> ev) {
        return this.elPlayerFillBucket.add(ev);
    }
    
    public boolean hasPlayerFillBucket() {
        return this.elPlayerFillBucket.hasHandlers();
    }
    
    public void publishPlayerFillBucket(final PlayerFillBucketEvent event) {
        this.elPlayerFillBucket.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerDeathDrops(final IEventHandler<PlayerDeathDropsEvent> ev) {
        return this.elPlayerDeathDrops.add(ev);
    }
    
    public boolean hasPlayerDeathDrops() {
        return this.elPlayerDeathDrops.hasHandlers();
    }
    
    public void publishPlayerDeathDrops(final PlayerDeathDropsEvent event) {
        this.elPlayerDeathDrops.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerInteract(final IEventHandler<PlayerInteractEvent> ev) {
        return this.elPlayerInteract.add(ev);
    }
    
    public boolean hasPlayerInteract() {
        return this.elPlayerInteract.hasHandlers();
    }
    
    public void publishPlayerInteract(final PlayerInteractEvent event) {
        this.elPlayerInteract.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerOpenContainer(final IEventHandler<PlayerOpenContainerEvent> ev) {
        return this.elPlayerOpenContainer.add(ev);
    }
    
    public boolean hasPlayerOpenContainer() {
        return this.elPlayerOpenContainer.hasHandlers();
    }
    
    public void publishPlayerOpenContainer(final PlayerOpenContainerEvent event) {
        this.elPlayerOpenContainer.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerPickupXp(final IEventHandler<PlayerPickupXpEvent> ev) {
        return this.elPlayerPickupXp.add(ev);
    }
    
    public boolean hasPlayerPickupXp() {
        return this.elPlayerPickupXp.hasHandlers();
    }
    
    public void publishPlayerPickupXp(final PlayerPickupXpEvent event) {
        this.elPlayerPickupXp.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerSleepInBed(final IEventHandler<PlayerSleepInBedEvent> ev) {
        return this.elPlayerSleepInBed.add(ev);
    }
    
    public boolean hasPlayerSleepInBed() {
        return this.elPlayerSleepInBed.hasHandlers();
    }
    
    public void publishPlayerSleepInBed(final PlayerSleepInBedEvent event) {
        this.elPlayerSleepInBed.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerWakeUp(final IEventHandler<PlayerWakeUpEvent> ev) {
        return this.elPlayerWakeUp.add(ev);
    }
    
    public boolean hasPlayerWakeUp() {
        return this.elPlayerWakeUp.hasHandlers();
    }
    
    public void publishPlayerWakeUp(final PlayerWakeUpEvent event) {
        this.elPlayerWakeUp.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerUseHoe(final IEventHandler<PlayerUseHoeEvent> ev) {
        return this.elPlayerUseHoe.add(ev);
    }
    
    public boolean hasPlayerUseHoe() {
        return this.elPlayerUseHoe.hasHandlers();
    }
    
    public void publishPlayerUseHoe(final PlayerUseHoeEvent event) {
        this.elPlayerUseHoe.publish(event);
    }
    
    @Override
    public IEventHandle onEntityLivingUseItem(final IEventHandler<EntityLivingUseItemEvent> ev) {
        return this.elEntityLivingUseItem.add(ev);
    }
    
    public boolean hasEntityLivingUseItem() {
        return this.elEntityLivingUseItem.hasHandlers();
    }
    
    public void publishEntityLivingUseItem(final EntityLivingUseItemEvent event) {
        this.elEntityLivingUseItem.publish(event);
    }
    
    @Override
    public IEventHandle onEntityLivingUseItemStart(final IEventHandler<EntityLivingUseItemEvent.Start> ev) {
        return this.elEntityLivingUseItemStart.add(ev);
    }
    
    public boolean hasEntityLivingUseItemStart() {
        return this.elEntityLivingUseItemStart.hasHandlers();
    }
    
    public void publishEntityLivingUseItemStart(final EntityLivingUseItemEvent.Start event) {
        this.elEntityLivingUseItemStart.publish(event);
    }
    
    @Override
    public IEventHandle onEntityLivingUseItemStop(final IEventHandler<EntityLivingUseItemEvent.Stop> ev) {
        return this.elEntityLivingUseItemStop.add(ev);
    }
    
    public boolean hasEntityLivingUseItemStop() {
        return this.elEntityLivingUseItemStop.hasHandlers();
    }
    
    public void publishEntityLivingUseItemStop(final EntityLivingUseItemEvent.Stop event) {
        this.elEntityLivingUseItemStop.publish(event);
    }
    
    @Override
    public IEventHandle onEntityLivingUseItemTick(final IEventHandler<EntityLivingUseItemEvent.Tick> ev) {
        return this.elEntityLivingUseItemTick.add(ev);
    }
    
    public boolean hasEntityLivingUseItemTick() {
        return this.elEntityLivingUseItemTick.hasHandlers();
    }
    
    public void publishEntityLivingUseItemTick(final EntityLivingUseItemEvent.Tick event) {
        this.elEntityLivingUseItemTick.publish(event);
    }
    
    @Override
    public IEventHandle onEntityLivingUseItemFinish(final IEventHandler<EntityLivingUseItemEvent.Finish> ev) {
        return this.elEntityLivingUseItemFinish.add(ev);
    }
    
    public boolean hasEntityLivingUseItemFinish() {
        return this.elEntityLivingUseItemFinish.hasHandlers();
    }
    
    public void publishEntityLivingUseItemFinish(final EntityLivingUseItemEvent.Finish event) {
        this.elEntityLivingUseItemFinish.publish(event);
    }
    
    @Override
    public IEventHandle onEntityStruckByLightning(final IEventHandler<EntityStruckByLightningEvent> ev) {
        return this.elEntityStruckByLightning.add(ev);
    }
    
    public boolean hasEntityStruckByLightning() {
        return this.elEntityStruckByLightning.hasHandlers();
    }
    
    public void publishEntityStruckByLightning(final EntityStruckByLightningEvent event) {
        this.elEntityStruckByLightning.publish(event);
    }
    
    @Override
    public IEventHandle onEnderTeleport(final IEventHandler<EnderTeleportEvent> ev) {
        return this.elEnderTeleport.add(ev);
    }
    
    public boolean hasEnderTeleport() {
        return this.elEnderTeleport.hasHandlers();
    }
    
    public void publishEnderTeleport(final EnderTeleportEvent event) {
        this.elEnderTeleport.publish(event);
    }
    
    @Override
    public IEventHandle onEntityLivingAttacked(final IEventHandler<EntityLivingAttackedEvent> ev) {
        return this.elEntityLivingAttacked.add(ev);
    }
    
    public boolean hasEntityLivingAttacked() {
        return this.elEntityLivingAttacked.hasHandlers();
    }
    
    public void publishEntityLivingAttacked(final EntityLivingAttackedEvent event) {
        this.elEntityLivingAttacked.publish(event);
    }
    
    @Override
    public IEventHandle onEntityLivingDeath(final IEventHandler<EntityLivingDeathEvent> ev) {
        return this.elEntityLivingDeath.add(ev);
    }
    
    public boolean hasEntityLivingDeath() {
        return this.elEntityLivingDeath.hasHandlers();
    }
    
    public void publishEntityLivingDeath(final EntityLivingDeathEvent event) {
        this.elEntityLivingDeath.publish(event);
    }
    
    @Override
    public IEventHandle onEntityLivingFall(final IEventHandler<EntityLivingFallEvent> ev) {
        return this.elEntityLivingFall.add(ev);
    }
    
    public boolean hasEntityLivingFall() {
        return this.elEntityLivingFall.hasHandlers();
    }
    
    public void publishEntityLivingFall(final EntityLivingFallEvent event) {
        this.elEntityLivingFall.publish(event);
    }
    
    @Override
    public IEventHandle onEntityLivingHurt(final IEventHandler<EntityLivingHurtEvent> ev) {
        return this.elEntityLivingHurt.add(ev);
    }
    
    public boolean hasEntityLivingHurt() {
        return this.elEntityLivingHurt.hasHandlers();
    }
    
    public void publishEntityLivingHurt(final EntityLivingHurtEvent event) {
        this.elEntityLivingHurt.publish(event);
    }
    
    @Override
    public IEventHandle onEntityLivingJump(final IEventHandler<EntityLivingJumpEvent> ev) {
        return this.elEntityLivingJump.add(ev);
    }
    
    public boolean hasEntityLivingJump() {
        return this.elEntityLivingJump.hasHandlers();
    }
    
    public void publishEntityLivingJump(final EntityLivingJumpEvent event) {
        this.elEntityLivingJump.publish(event);
    }
    
    @Override
    public IEventHandle onEntityLivingDeathDrops(final IEventHandler<EntityLivingDeathDropsEvent> ev) {
        return this.elEntityLivingDeathDrops.add(ev);
    }
    
    public boolean hasEntityLivingDeathDrops() {
        return this.elEntityLivingDeathDrops.hasHandlers();
    }
    
    public void publishEntityLivingDeathDrops(final EntityLivingDeathDropsEvent event) {
        this.elEntityLivingDeathDrops.publish(event);
    }
    
    @Override
    public IEventHandle onItemExpire(final IEventHandler<ItemExpireEvent> ev) {
        return this.elItemExpire.add(ev);
    }
    
    public boolean hasItemExpire() {
        return this.elItemExpire.hasHandlers();
    }
    
    public void publishItemExpire(final ItemExpireEvent event) {
        this.elItemExpire.publish(event);
    }
    
    @Override
    public IEventHandle onItemToss(final IEventHandler<ItemTossEvent> ev) {
        return this.elItemToss.add(ev);
    }
    
    public boolean hasItemToss() {
        return this.elItemToss.hasHandlers();
    }
    
    public void publishItemToss(final ItemTossEvent event) {
        this.elItemToss.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerAnvilRepair(final IEventHandler<PlayerAnvilRepairEvent> ev) {
        return this.elPlayerAnvilRepair.add(ev);
    }
    
    public boolean hasPlayerAnvilRepair() {
        return this.elPlayerAnvilRepair.hasHandlers();
    }
    
    public void publishPlayerAnvilRepair(final PlayerAnvilRepairEvent event) {
        this.elPlayerAnvilRepair.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerAnvilUpdate(final IEventHandler<PlayerAnvilUpdateEvent> ev) {
        return this.elPlayerAnvilUpdate.add(ev);
    }
    
    public boolean hasPlayerAnvilUpdate() {
        return this.elPlayerAnvilUpdate.hasHandlers();
    }
    
    public void publishPlayerAnvilUpdate(final PlayerAnvilUpdateEvent event) {
        this.elPlayerAnvilUpdate.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerSetSpawn(final IEventHandler<PlayerSetSpawnEvent> ev) {
        return this.elPlayerSetSpawn.add(ev);
    }
    
    public boolean hasPlayerSetSpawn() {
        return this.elPlayerSetSpawn.hasHandlers();
    }
    
    public void publishPlayerSetSpawn(final PlayerSetSpawnEvent event) {
        this.elPlayerSetSpawn.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerDestroyItem(final IEventHandler<PlayerDestroyItemEvent> ev) {
        return this.elPlayerDestroyItem.add(ev);
    }
    
    public boolean hasPlayerDestroyItem() {
        return this.elPlayerDestroyItem.hasHandlers();
    }
    
    public void publishPlayerDestroyItem(final PlayerDestroyItemEvent event) {
        this.elPlayerDestroyItem.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerBrewedPotion(final IEventHandler<PlayerBrewedPotionEvent> ev) {
        return this.elPlayerBrewedPotion.add(ev);
    }
    
    public boolean hasPlayerBrewedPotion() {
        return this.elPlayerBrewedPotion.hasHandlers();
    }
    
    public void publishPlayerBrewedPotion(final PlayerBrewedPotionEvent event) {
        this.elPlayerBrewedPotion.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerTick(final IEventHandler<PlayerTickEvent> ev) {
        return this.elPlayerTick.add(ev);
    }
    
    public boolean hasPlayerTick() {
        return this.elPlayerTick.hasHandlers();
    }
    
    public void publishPlayerTick(final PlayerTickEvent event) {
        this.elPlayerTick.publish(event);
    }
    
    @Override
    public IEventHandle onClientTick(final IEventHandler<ClientTickEvent> ev) {
        return this.elClientTick.add(ev);
    }
    
    public boolean hasClientTick() {
        return this.elClientTick.hasHandlers();
    }
    
    public void publishClientTick(final ClientTickEvent event) {
        this.elClientTick.publish(event);
    }
    
    @Override
    public IEventHandle onServerTick(final IEventHandler<ServerTickEvent> ev) {
        return this.elServerTick.add(ev);
    }
    
    public boolean hasServerTick() {
        return this.elServerTick.hasHandlers();
    }
    
    public void publishServerTick(final ServerTickEvent event) {
        this.elServerTick.publish(event);
    }
    
    @Override
    public IEventHandle onRenderTick(final IEventHandler<RenderTickEvent> ev) {
        return this.elRenderTick.add(ev);
    }
    
    public boolean hasRenderTick() {
        return this.elRenderTick.hasHandlers();
    }
    
    public void publishRenderTick(final RenderTickEvent event) {
        this.elRenderTick.publish(event);
    }
    
    @Override
    public IEventHandle onWorldTick(final IEventHandler<WorldTickEvent> ev) {
        return this.elWorldTick.add(ev);
    }
    
    public boolean hasWorldTick() {
        return this.elWorldTick.hasHandlers();
    }
    
    public void publishWorldTick(final WorldTickEvent event) {
        this.elWorldTick.publish(event);
    }
    
    @Override
    public IEventHandle onBlockBreak(final IEventHandler<BlockBreakEvent> ev) {
        return this.elBlockBreak.add(ev);
    }
    
    public boolean hasBlockBreak() {
        return this.elBlockBreak.hasHandlers();
    }
    
    public void publishBlockBreak(final BlockBreakEvent event) {
        this.elBlockBreak.publish(event);
    }
    
    @Override
    public IEventHandle onBlockHarvestDrops(final IEventHandler<BlockHarvestDropsEvent> ev) {
        return this.elBlockHarvestDrops.add(ev);
    }
    
    public boolean hasBlockHarvestDrops() {
        return this.elBlockHarvestDrops.hasHandlers();
    }
    
    public void publishBlockHarvestDrops(final BlockHarvestDropsEvent event) {
        this.elBlockHarvestDrops.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerBreakSpeed(final IEventHandler<PlayerBreakSpeedEvent> ev) {
        return this.elPlayerBreakSpeed.add(ev);
    }
    
    public boolean hasPlayerBreakSpeed() {
        return this.elPlayerBreakSpeed.hasHandlers();
    }
    
    public void publishPlayerBreakSpeed(final PlayerBreakSpeedEvent event) {
        this.elPlayerBreakSpeed.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerRightClickBlock(final IEventHandler<PlayerRightClickBlockEvent> ev) {
        return this.elPlayerRightClickBlock.add(ev);
    }
    
    public boolean hasPlayerRightClickBlock() {
        return this.elPlayerRightClickBlock.hasHandlers();
    }
    
    public void publishPlayerRightClickBlock(final PlayerRightClickBlockEvent event) {
        this.elPlayerRightClickBlock.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerInteractBlock(final IEventHandler<PlayerRightClickBlockEvent> ev) {
        return this.onPlayerRightClickBlock(ev);
    }
    
    @Override
    public IEventHandle onCommand(final IEventHandler<CommandEvent> ev) {
        return this.elCommand.add(ev);
    }
    
    public boolean hasCommand() {
        return this.elCommand.hasHandlers();
    }
    
    public void publishCommand(final CommandEvent event) {
        this.elCommand.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerAdvancement(final IEventHandler<PlayerAdvancementEvent> ev) {
        return this.elPlayerAdvancement.add(ev);
    }
    
    public boolean hasPlayerAdvancement() {
        return this.elPlayerAdvancement.hasHandlers();
    }
    
    public void publishPlayerAdvancement(final PlayerAdvancementEvent event) {
        this.elPlayerAdvancement.publish(event);
    }
    
    @Override
    public IEventHandle onCheckSpawn(final IEventHandler<EntityLivingSpawnEvent.EntityLivingExtendedSpawnEvent> ev) {
        return this.elCheckSpawn.add(ev);
    }
    
    public boolean hasCheckSpawn() {
        return this.elCheckSpawn.hasHandlers();
    }
    
    public void publishCheckSpawn(final EntityLivingSpawnEvent.EntityLivingExtendedSpawnEvent event) {
        this.elCheckSpawn.publish(event);
    }
    
    @Override
    public IEventHandle onSpecialSpawn(final IEventHandler<EntityLivingSpawnEvent.EntityLivingExtendedSpawnEvent> ev) {
        return this.elSpecialSpawn.add(ev);
    }
    
    public boolean hasSpecialSpawn() {
        return this.elSpecialSpawn.hasHandlers();
    }
    
    public void publishSpecialSpawn(final EntityLivingSpawnEvent.EntityLivingExtendedSpawnEvent event) {
        this.elSpecialSpawn.publish(event);
    }
    
    @Override
    public IEventHandle onAllowDespawn(final IEventHandler<EntityLivingSpawnEvent> ev) {
        return this.elAllowDespawn.add(ev);
    }
    
    public boolean hasAllowDespawn() {
        return this.elAllowDespawn.hasHandlers();
    }
    
    public void publishAllowDespawn(final EntityLivingSpawnEvent event) {
        this.elAllowDespawn.publish(event);
    }
    
    @Override
    public IEventHandle onAnimalTame(final IEventHandler<AnimalTameEvent> ev) {
        return this.elAnimalTame.add(ev);
    }
    
    public boolean hasAnimalTame() {
        return this.elAnimalTame.hasHandlers();
    }
    
    public void publishAnimalTame(final AnimalTameEvent event) {
        this.elAnimalTame.publish(event);
    }
    
    @Override
    public IEventHandle onFarmlandTrample(final IEventHandler<BlockFarmlandTrampleEvent> ev) {
        return this.elFarmlandTrample.add(ev);
    }
    
    public boolean hasFarmlandTrample() {
        return this.elFarmlandTrample.hasHandlers();
    }
    
    public void publishFarmlandTrample(final BlockFarmlandTrampleEvent event) {
        this.elFarmlandTrample.publish(event);
    }
    
    @Override
    public IEventHandle onCriticalHit(final IEventHandler<CriticalHitEvent> ev) {
        return this.elCriticalHit.add(ev);
    }
    
    public boolean hasCriticalHit() {
        return this.elCriticalHit.hasHandlers();
    }
    
    public void publishCriticalHit(final CriticalHitEvent event) {
        this.elCriticalHit.publish(event);
    }
    
    @Override
    public IEventHandle onEnchantmentLevelSet(final IEventHandler<EnchantmentLevelSetEvent> ev) {
        return this.elEnchantmentLevelSet.add(ev);
    }
    
    public boolean hasEnchantmentLevelSet() {
        return this.elEnchantmentLevelSet.hasHandlers();
    }
    
    public void publishEnchantmentLevelSet(final EnchantmentLevelSetEvent event) {
        this.elEnchantmentLevelSet.publish(event);
    }
    
    @Override
    public IEventHandle onEntityMount(final IEventHandler<EntityMountEvent> ev) {
        return this.elEntityMountEvent.add(ev);
    }
    
    public boolean hasEntityMount() {
        return this.elEntityMountEvent.hasHandlers();
    }
    
    public void publishEntityMount(final EntityMountEvent event) {
        this.elEntityMountEvent.publish(event);
    }
    
    @Override
    public IEventHandle onExplosionStart(final IEventHandler<ExplosionStartEvent> ev) {
        return this.elExplosionStartEvent.add(ev);
    }
    
    public boolean hasExplosionStart() {
        return this.elExplosionStartEvent.hasHandlers();
    }
    
    public void publishExplosionStart(final ExplosionStartEvent event) {
        this.elExplosionStartEvent.publish(event);
    }
    
    @Override
    public IEventHandle onExplosionDetonate(final IEventHandler<ExplosionDetonateEvent> ev) {
        return this.elExplosionDetonateEvent.add(ev);
    }
    
    public boolean hasExplosionDetonate() {
        return this.elExplosionDetonateEvent.hasHandlers();
    }
    
    public void publishExplosionDetonate(final ExplosionDetonateEvent event) {
        this.elExplosionDetonateEvent.publish(event);
    }
    
    @Override
    public IEventHandle onItemFished(final IEventHandler<ItemFishedEvent> ev) {
        return this.elItemFishedEvent.add(ev);
    }
    
    public boolean hasItemFished() {
        return this.elItemFishedEvent.hasHandlers();
    }
    
    public void publishItemFished(final ItemFishedEvent event) {
        this.elItemFishedEvent.publish(event);
    }
    
    @Override
    public IEventHandle onCropGrowPre(final IEventHandler<CropGrowPreEvent> ev) {
        return this.elCropGrowPre.add(ev);
    }
    
    public boolean hasCropGrowPre() {
        return this.elCropGrowPre.hasHandlers();
    }
    
    public void publishCropGrowPre(final CropGrowPreEvent event) {
        this.elCropGrowPre.publish(event);
    }
    
    @Override
    public IEventHandle onCropGrowPost(final IEventHandler<CropGrowPostEvent> ev) {
        return this.elCropGrowPost.add(ev);
    }
    
    public boolean hasCropGrowPost() {
        return this.elCropGrowPost.hasHandlers();
    }
    
    public void publishCropGrowPost(final CropGrowPostEvent event) {
        this.elCropGrowPost.publish(event);
    }
    
    @Override
    public IEventHandle onBlockPlace(final IEventHandler<BlockPlaceEvent> ev) {
        return this.elBlockPlace.add(ev);
    }
    
    public boolean hasBlockPlace() {
        return this.elBlockPlace.hasHandlers();
    }
    
    public void publishBlockPlace(final BlockPlaceEvent event) {
        this.elBlockPlace.publish(event);
    }
    
    @Override
    public IEventHandle onMobGriefing(final IEventHandler<MobGriefingEvent> ev) {
        return this.elMobGriefing.add(ev);
    }
    
    public boolean hasMobGriefing() {
        return this.elMobGriefing.hasHandlers();
    }
    
    public void publishMobGriefing(final MobGriefingEvent event) {
        this.elMobGriefing.publish(event);
    }
    
    @Override
    public IEventHandle onEntityTravelToDimension(final IEventHandler<EntityTravelToDimensionEvent> ev) {
        return this.elEntityTravelToDimension.add(ev);
    }
    
    public boolean hasEntityTravelToDimension() {
        return this.elEntityTravelToDimension.hasHandlers();
    }
    
    public void publishEntityTravelToDimension(final EntityTravelToDimensionEvent event) {
        this.elEntityTravelToDimension.publish(event);
    }
    
    @Override
    public IEventHandle onLivingDestroyBlock(final IEventHandler<LivingDestroyBlockEvent> ev) {
        return this.elLivingDestroyBlock.add(ev);
    }
    
    public boolean hasLivingDestroyBlock() {
        return this.elLivingDestroyBlock.hasHandlers();
    }
    
    public void publishLivingDestroyBlock(final LivingDestroyBlockEvent event) {
        this.elLivingDestroyBlock.publish(event);
    }
    
    @Override
    public IEventHandle onLivingExperienceDrop(final IEventHandler<LivingExperienceDropEvent> ev) {
        return this.elLivingExperienceDrop.add(ev);
    }
    
    public boolean hasLivingExperienceDrop() {
        return this.elLivingExperienceDrop.hasHandlers();
    }
    
    public void publishLivingExperienceDrop(final LivingExperienceDropEvent event) {
        this.elLivingExperienceDrop.publish(event);
    }
    
    @Override
    public IEventHandle onLivingKnockBack(final IEventHandler<LivingKnockBackEvent> ev) {
        return this.elLivingKnockBack.add(ev);
    }
    
    public boolean hasLivingKnockBack() {
        return this.elLivingKnockBack.hasHandlers();
    }
    
    public void publishLivingKnockBack(final LivingKnockBackEvent event) {
        this.elLivingKnockBack.publish(event);
    }
    
    @Override
    public IEventHandle onLootingLevel(final IEventHandler<LootingLevelEvent> ev) {
        return this.elLootingLevel.add(ev);
    }
    
    public boolean hasLootingLevel() {
        return this.elLootingLevel.hasHandlers();
    }
    
    public void publishLootingLevel(final LootingLevelEvent event) {
        this.elLootingLevel.publish(event);
    }
    
    @Override
    public IEventHandle onMinecartCollision(final IEventHandler<MinecartCollisionEvent> ev) {
        return this.elMinecartCollision.add(ev);
    }
    
    public boolean hasMinecartCollision() {
        return this.elMinecartCollision.hasHandlers();
    }
    
    public void publishMinecartCollision(final MinecartCollisionEvent event) {
        this.elMinecartCollision.publish(event);
    }
    
    @Override
    public IEventHandle onMinecartInteract(final IEventHandler<MinecartInteractEvent> ev) {
        return this.elMinecartInteract.add(ev);
    }
    
    public boolean hasMinecartInteract() {
        return this.elMinecartInteract.hasHandlers();
    }
    
    public void publishMinecartInteract(final MinecartInteractEvent event) {
        this.elMinecartInteract.publish(event);
    }
    
    @Override
    public IEventHandle onMinecartUpdate(final IEventHandler<MinecartUpdateEvent> ev) {
        return this.elMinecartUpdate.add(ev);
    }
    
    public boolean hasMinecartUpdate() {
        return this.elMinecartUpdate.hasHandlers();
    }
    
    public void publishMinecartUpdate(final MinecartUpdateEvent event) {
        this.elMinecartUpdate.publish(event);
    }
    
    @Override
    public IEventHandle onNoteBlock(final IEventHandler<INoteBlockEvent> ev) {
        return this.elNoteBlock.add(ev);
    }
    
    public boolean hasNoteBlock() {
        return this.elNoteBlock.hasHandlers();
    }
    
    public void publishNoteBlock(final INoteBlockEvent event) {
        this.elNoteBlock.publish(event);
    }
    
    @Override
    public IEventHandle onNoteBlockChange(final IEventHandler<NoteBlockChangeEvent> ev) {
        return this.elNoteBlockChange.add(ev);
    }
    
    public boolean hasNoteBlockChange() {
        return this.elNoteBlockChange.hasHandlers();
    }
    
    public void publishNoteBlockChange(final NoteBlockChangeEvent event) {
        this.elNoteBlockChange.publish(event);
    }
    
    @Override
    public IEventHandle onNoteBlockPlay(final IEventHandler<NoteBlockPlayEvent> ev) {
        return this.elNoteBlockPlay.add(ev);
    }
    
    public boolean hasNoteBlockPlay() {
        return this.elNoteBlockPlay.hasHandlers();
    }
    
    public void publishNoteBlockPlay(final NoteBlockPlayEvent event) {
        this.elNoteBlockPlay.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerCloseContainer(final IEventHandler<PlayerCloseContainerEvent> ev) {
        return this.elPlayerCloseContainer.add(ev);
    }
    
    public boolean hasPlayerCloseContainer() {
        return this.elPlayerCloseContainer.hasHandlers();
    }
    
    public void publishPlayerCloseContainer(final PlayerCloseContainerEvent event) {
        this.elPlayerCloseContainer.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerItemPickup(final IEventHandler<PlayerItemPickupEvent> ev) {
        return this.elPlayerItemPickup.add(ev);
    }
    
    public boolean hasPlayerItemPickup() {
        return this.elPlayerItemPickup.hasHandlers();
    }
    
    public void publishPlayerItemPickup(final PlayerItemPickupEvent event) {
        this.elPlayerItemPickup.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerVisibility(final IEventHandler<PlayerVisibilityEvent> ev) {
        return this.elPlayerVisibility.add(ev);
    }
    
    public boolean hasPlayerVisibility() {
        return this.elPlayerVisibility.hasHandlers();
    }
    
    public void publishPlayerVisibility(final PlayerVisibilityEvent event) {
        this.elPlayerVisibility.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerLeftClickBlock(final IEventHandler<PlayerLeftClickBlockEvent> ev) {
        return this.elPlayerLeftClickBlock.add(ev);
    }
    
    public boolean hasPlayerLeftClickBlock() {
        return this.elPlayerLeftClickBlock.hasHandlers();
    }
    
    public void publishPlayerLeftClickBlock(final PlayerLeftClickBlockEvent event) {
        this.elPlayerLeftClickBlock.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerRightClickItem(final IEventHandler<PlayerRightClickItemEvent> ev) {
        return this.elPlayerRightClickItem.add(ev);
    }
    
    public boolean hasPlayerRightClickItem() {
        return this.elPlayerRightClickItem.hasHandlers();
    }
    
    public void publishPlayerRightClickItem(final PlayerRightClickItemEvent event) {
        this.elPlayerRightClickItem.publish(event);
    }
    
    @Override
    public IEventHandle onSleepingLocationCheck(final IEventHandler<SleepingLocationCheckEvent> ev) {
        return this.elSleepingLocationCheck.add(ev);
    }
    
    public boolean hasSleepingLocationCheck() {
        return this.elSleepingLocationCheck.hasHandlers();
    }
    
    public void publishSleepingLocationCheck(final SleepingLocationCheckEvent event) {
        this.elSleepingLocationCheck.publish(event);
    }
    
    @Override
    public IEventHandle onSleepingTimeCheck(final IEventHandler<SleepingTimeCheckEvent> ev) {
        return this.elSleepingTimeCheck.add(ev);
    }
    
    public boolean hasSleepingTimeCheck() {
        return this.elSleepingTimeCheck.hasHandlers();
    }
    
    public void publishSleepingTimeCheck(final SleepingTimeCheckEvent event) {
        this.elSleepingTimeCheck.publish(event);
    }
    
    @Override
    public IEventHandle onPotionBrewPre(final IEventHandler<PotionBrewPreEvent> ev) {
        return this.elPotionBrewPre.add(ev);
    }
    
    public boolean hasPotionBrewPre() {
        return this.elPotionBrewPre.hasHandlers();
    }
    
    public void publishPotionBrewPre(final PotionBrewPreEvent event) {
        this.elPotionBrewPre.publish(event);
    }
    
    @Override
    public IEventHandle onPotionBrewPost(final IEventHandler<PotionBrewPostEvent> ev) {
        return this.elPotionBrewPost.add(ev);
    }
    
    public boolean hasPotionBrewPost() {
        return this.elPotionBrewPost.hasHandlers();
    }
    
    public void publishPotionBrewPost(final PotionBrewPostEvent event) {
        this.elPotionBrewPost.publish(event);
    }
    
    @Override
    public IEventHandle onProjectileImpactArrow(final IEventHandler<ProjectileImpactArrowEvent> ev) {
        return this.elProjectileImpactArrow.add(ev);
    }
    
    public boolean hasProjectileImpactArrow() {
        return this.elProjectileImpactArrow.hasHandlers();
    }
    
    public void publishProjectileImpactArrow(final ProjectileImpactArrowEvent event) {
        this.elProjectileImpactArrow.publish(event);
    }
    
    @Override
    public IEventHandle onProjectileImpactFireball(final IEventHandler<ProjectileImpactFireballEvent> ev) {
        return this.elProjectileImpactFireball.add(ev);
    }
    
    public boolean hasProjectileImpactFireball() {
        return this.elProjectileImpactFireball.hasHandlers();
    }
    
    public void publishProjectileImpactFireball(final ProjectileImpactFireballEvent event) {
        this.elProjectileImpactFireball.publish(event);
    }
    
    @Override
    public IEventHandle onProjectileImpactThrowable(final IEventHandler<ProjectileImpactThrowableEvent> ev) {
        return this.elProjectileImpactThrowable.add(ev);
    }
    
    public boolean hasProjectileImpactThrowable() {
        return this.elProjectileImpactThrowable.hasHandlers();
    }
    
    public void publishProjectileImpactThrowable(final ProjectileImpactThrowableEvent event) {
        this.elProjectileImpactThrowable.publish(event);
    }
    
    @Override
    public IEventHandle onArrowLoose(final IEventHandler<ArrowLooseEvent> ev) {
        return this.elArrowLoose.add(ev);
    }
    
    public boolean hasArrowLoose() {
        return this.elArrowLoose.hasHandlers();
    }
    
    public void publishArrowLoose(final ArrowLooseEvent event) {
        this.elArrowLoose.publish(event);
    }
    
    @Override
    public IEventHandle onArrowNock(final IEventHandler<ArrowNockEvent> ev) {
        return this.elArrowNock.add(ev);
    }
    
    public boolean hasArrowNock() {
        return this.elArrowNock.hasHandlers();
    }
    
    public void publishArrowNock(final ArrowNockEvent event) {
        this.elArrowNock.publish(event);
    }
    
    @Override
    public IEventHandle onEntityJoinWorld(final IEventHandler<EntityJoinWorldEvent> ev) {
        return this.elEntityJoinWorld.add(ev);
    }
    
    public boolean hasEntityJoinWorld() {
        return this.elEntityJoinWorld.hasHandlers();
    }
    
    public void publishEntityJoinWorld(final EntityJoinWorldEvent event) {
        this.elEntityJoinWorld.publish(event);
    }
    
    @Override
    public IEventHandle onEntityLivingEquipmentChange(final IEventHandler<EntityLivingEquipmentChangeEvent> ev) {
        return this.elEntityLivingEquipmentChange.add(ev);
    }
    
    public boolean hasEntityLivingEquipmentChange() {
        return this.elEntityLivingEquipmentChange.hasHandlers();
    }
    
    public void publishEntityLivingEquipmentChange(final EntityLivingEquipmentChangeEvent event) {
        this.elEntityLivingEquipmentChange.publish(event);
    }
    
    @Override
    public IEventHandle onEntityLivingDamage(final IEventHandler<EntityLivingDamageEvent> ev) {
        return this.elEntityLivingDamage.add(ev);
    }
    
    public boolean hasEntityLivingDamage() {
        return this.elEntityLivingDamage.hasHandlers();
    }
    
    public void publishEntityLivingDamage(final EntityLivingDamageEvent event) {
        this.elEntityLivingDamage.publish(event);
    }
    
    @Override
    public IEventHandle onEntityLivingHeal(final IEventHandler<EntityLivingHealEvent> ev) {
        return this.elEntityLivingHeal.add(ev);
    }
    
    public boolean hasEntityLivingHeal() {
        return this.elEntityLivingHeal.hasHandlers();
    }
    
    public void publishEntityLivingHeal(final EntityLivingHealEvent event) {
        this.elEntityLivingHeal.publish(event);
    }
    
    @Override
    public IEventHandle onEntityLivingUpdate(final IEventHandler<EntityLivingUpdateEvent> ev) {
        return this.elEntityLivingUpdateEvent.add(ev);
    }
    
    public boolean hasEntityLivingUpdateEvent() {
        return this.elEntityLivingUpdateEvent.hasHandlers();
    }
    
    public void publishEntityLivingUpdateEvent(final EntityLivingUpdateEvent event) {
        this.elEntityLivingUpdateEvent.publish(event);
    }
    
    @Override
    public IEventHandle onPotionEffectAdded(final IEventHandler<PotionEffectAddedEvent> ev) {
        return this.elPotionEffectAdded.add(ev);
    }
    
    public boolean hasPotionEffectAdded() {
        return this.elPotionEffectAdded.hasHandlers();
    }
    
    public void publishPotionEffectAdded(final PotionEffectAddedEvent event) {
        this.elPotionEffectAdded.publish(event);
    }
    
    @Override
    public IEventHandle onPlayerClone(final IEventHandler<PlayerCloneEvent> ev) {
        return this.elPlayerCloneEvent.add(ev);
    }
    
    public boolean hasPlayerCloneEvent() {
        return this.elPlayerCloneEvent.hasHandlers();
    }
    
    public void publishPlayerCloneEvent(final PlayerCloneEvent event) {
        this.elPlayerCloneEvent.publish(event);
    }
    
    @Override
    public IEventHandle onBlockNeighborNotify(final IEventHandler<BlockNeighborNotifyEvent> ev) {
        return this.elBlockNeighborNotify.add(ev);
    }
    
    public boolean hasBlockNeighborNotifyEvent() {
        return this.elBlockNeighborNotify.hasHandlers();
    }
    
    public void publishBlockNeighborNotifyEvent(final BlockNeighborNotifyEvent ev) {
        this.elBlockNeighborNotify.publish(ev);
    }
    
    @Override
    public IEventHandle onPortalSpawn(final IEventHandler<PortalSpawnEvent> ev) {
        return this.elPortalSpawn.add(ev);
    }
    
    public boolean hasPortalSpawnEvent() {
        return this.elPortalSpawn.hasHandlers();
    }
    
    public void publishPortalSpawnEvent(final PortalSpawnEvent ev) {
        this.elPortalSpawn.publish(ev);
    }
}
