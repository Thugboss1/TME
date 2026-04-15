// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.events;

import crafttweaker.api.recipes.IRecipeAction;
import crafttweaker.mc1120.recipes.MCRecipeBase;
import crafttweaker.api.entity.IEntityDrop;
import crafttweaker.api.entity.IEntityDropFunction;
import net.minecraft.item.ItemStack;
import crafttweaker.api.event.PortalSpawnEvent;
import crafttweaker.mc1120.events.handling.MCPortalSpawnEvent;
import crafttweaker.api.event.BlockNeighborNotifyEvent;
import crafttweaker.mc1120.events.handling.MCBlockNeighborNotifyEvent;
import crafttweaker.api.event.PlayerCloneEvent;
import crafttweaker.mc1120.events.handling.MCPlayerCloneEvent;
import crafttweaker.api.event.PotionEffectAddedEvent;
import crafttweaker.mc1120.events.handling.MCPotionEffectAddedEvent;
import net.minecraftforge.event.entity.living.PotionEvent;
import crafttweaker.api.event.EntityLivingUpdateEvent;
import crafttweaker.mc1120.events.handling.MCEntityLivingUpdateEvent;
import crafttweaker.api.event.EntityLivingHealEvent;
import crafttweaker.mc1120.events.handling.MCEntityLivingHealEvent;
import net.minecraftforge.event.entity.living.LivingHealEvent;
import crafttweaker.api.event.EntityLivingEquipmentChangeEvent;
import crafttweaker.mc1120.events.handling.MCEntityLivingEquipmentChangeEvent;
import net.minecraftforge.event.entity.living.LivingEquipmentChangeEvent;
import crafttweaker.api.event.EntityLivingDamageEvent;
import crafttweaker.mc1120.events.handling.MCEntityLivingDamageEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import crafttweaker.mc1120.events.handling.MCEntityJoinWorldEvent;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import crafttweaker.mc1120.events.handling.MCArrowNockEvent;
import net.minecraftforge.event.entity.player.ArrowNockEvent;
import crafttweaker.mc1120.events.handling.MCArrowLooseEvent;
import net.minecraftforge.event.entity.player.ArrowLooseEvent;
import crafttweaker.api.event.ProjectileImpactThrowableEvent;
import crafttweaker.mc1120.events.handling.MCProjectileImpactThrowableEvent;
import crafttweaker.api.event.ProjectileImpactFireballEvent;
import crafttweaker.mc1120.events.handling.MCProjectileImpactFireballEvent;
import crafttweaker.api.event.ProjectileImpactArrowEvent;
import crafttweaker.mc1120.events.handling.MCProjectileImpactArrowEvent;
import net.minecraftforge.event.entity.ProjectileImpactEvent;
import crafttweaker.api.event.PotionBrewPostEvent;
import crafttweaker.mc1120.events.handling.MCPotionBrewPostEvent;
import crafttweaker.api.event.PotionBrewPreEvent;
import crafttweaker.mc1120.events.handling.MCPotionBrewPreEvent;
import net.minecraftforge.event.brewing.PotionBrewEvent;
import crafttweaker.mc1120.events.handling.MCSleepingTimeCheckEvent;
import net.minecraftforge.event.entity.player.SleepingTimeCheckEvent;
import crafttweaker.mc1120.events.handling.MCSleepingLocationCheckEvent;
import net.minecraftforge.event.entity.player.SleepingLocationCheckEvent;
import crafttweaker.api.event.PlayerRightClickItemEvent;
import crafttweaker.mc1120.events.handling.MCPlayerRightClickItemEvent;
import crafttweaker.api.event.PlayerLeftClickBlockEvent;
import crafttweaker.mc1120.events.handling.MCPlayerLeftClickBlockEvent;
import crafttweaker.api.event.PlayerVisibilityEvent;
import crafttweaker.mc1120.events.handling.MCPlayerVisibilityEvent;
import crafttweaker.api.event.PlayerItemPickupEvent;
import crafttweaker.mc1120.events.handling.MCPlayerItemPickupEvent;
import crafttweaker.api.event.PlayerCloseContainerEvent;
import crafttweaker.mc1120.events.handling.MCPlayerCloseContainerEvent;
import crafttweaker.api.event.NoteBlockPlayEvent;
import crafttweaker.mc1120.events.handling.MCNoteBlockPlayEvent;
import crafttweaker.api.event.NoteBlockChangeEvent;
import crafttweaker.mc1120.events.handling.MCNoteBlockChangeEvent;
import crafttweaker.api.event.INoteBlockEvent;
import crafttweaker.mc1120.events.handling.MCNoteBlockEvent;
import net.minecraftforge.event.world.NoteBlockEvent;
import crafttweaker.mc1120.events.handling.MCMinecartUpdateEvent;
import net.minecraftforge.event.entity.minecart.MinecartUpdateEvent;
import crafttweaker.mc1120.events.handling.MCMinecartInteractEvent;
import net.minecraftforge.event.entity.minecart.MinecartInteractEvent;
import crafttweaker.mc1120.events.handling.MCMinecartCollisionEvent;
import net.minecraftforge.event.entity.minecart.MinecartCollisionEvent;
import crafttweaker.mc1120.events.handling.MCLootingLevelEvent;
import net.minecraftforge.event.entity.living.LootingLevelEvent;
import crafttweaker.mc1120.events.handling.MCLivingKnockBackEvent;
import net.minecraftforge.event.entity.living.LivingKnockBackEvent;
import crafttweaker.mc1120.events.handling.MCLivingExperienceDropEvent;
import net.minecraftforge.event.entity.living.LivingExperienceDropEvent;
import crafttweaker.mc1120.events.handling.MCLivingDestroyBlockEvent;
import net.minecraftforge.event.entity.living.LivingDestroyBlockEvent;
import crafttweaker.mc1120.events.handling.MCEntityTravelToDimensionEvent;
import net.minecraftforge.event.entity.EntityTravelToDimensionEvent;
import crafttweaker.api.event.MobGriefingEvent;
import crafttweaker.mc1120.events.handling.MCMobGriefingEvent;
import net.minecraftforge.event.entity.EntityMobGriefingEvent;
import crafttweaker.api.event.BlockPlaceEvent;
import crafttweaker.mc1120.events.handling.MCBlockPlaceEvent;
import crafttweaker.api.event.CropGrowPostEvent;
import crafttweaker.mc1120.events.handling.MCCropGrowPostEvent;
import crafttweaker.api.event.CropGrowPreEvent;
import crafttweaker.mc1120.events.handling.MCCropGrowPreEvent;
import crafttweaker.mc1120.events.handling.MCItemFishedEvent;
import net.minecraftforge.event.entity.player.ItemFishedEvent;
import crafttweaker.api.event.ExplosionStartEvent;
import crafttweaker.mc1120.events.handling.MCExplosionStartEvent;
import crafttweaker.api.event.ExplosionDetonateEvent;
import crafttweaker.mc1120.events.handling.MCExplosionDetonateEvent;
import net.minecraftforge.event.world.ExplosionEvent;
import crafttweaker.mc1120.events.handling.MCEntityMountEvent;
import net.minecraftforge.event.entity.EntityMountEvent;
import crafttweaker.mc1120.events.handling.MCEnchantmentLevelSetEvent;
import net.minecraftforge.event.enchanting.EnchantmentLevelSetEvent;
import crafttweaker.mc1120.events.handling.MCCriticalHitEvent;
import net.minecraftforge.event.entity.player.CriticalHitEvent;
import crafttweaker.api.event.BlockFarmlandTrampleEvent;
import crafttweaker.mc1120.events.handling.MCBlockFarmlandTrampleEvent;
import crafttweaker.mc1120.events.handling.MCAnimalTameEvent;
import net.minecraftforge.event.entity.living.AnimalTameEvent;
import crafttweaker.api.event.EntityLivingSpawnEvent;
import crafttweaker.mc1120.events.handling.MCEntityLivingSpawnEvent;
import net.minecraftforge.event.entity.living.LivingSpawnEvent;
import crafttweaker.api.event.PlayerAdvancementEvent;
import crafttweaker.mc1120.events.handling.MCPlayerAdvancementEvent;
import net.minecraftforge.event.entity.player.AdvancementEvent;
import crafttweaker.mc1120.events.handling.MCCommandEvent;
import net.minecraftforge.event.CommandEvent;
import crafttweaker.api.event.PlayerRightClickBlockEvent;
import crafttweaker.mc1120.events.handling.MCPlayerRightClickBlockEvent;
import crafttweaker.api.event.PlayerBreakSpeedEvent;
import crafttweaker.mc1120.events.handling.MCPlayerBreakSpeedEvent;
import crafttweaker.api.event.BlockHarvestDropsEvent;
import crafttweaker.mc1120.events.handling.MCBlockHarvestDropsEvent;
import crafttweaker.api.event.BlockBreakEvent;
import crafttweaker.mc1120.events.handling.MCBlockBreakEvent;
import net.minecraftforge.event.world.BlockEvent;
import crafttweaker.api.event.WorldTickEvent;
import crafttweaker.mc1120.events.handling.MCWorldTickEvent;
import crafttweaker.api.event.RenderTickEvent;
import crafttweaker.mc1120.events.handling.MCRenderTickEvent;
import crafttweaker.api.event.ServerTickEvent;
import crafttweaker.mc1120.events.handling.MCServerTickEvent;
import crafttweaker.api.event.ClientTickEvent;
import crafttweaker.mc1120.events.handling.MCClientTickEvent;
import crafttweaker.api.event.PlayerTickEvent;
import crafttweaker.mc1120.events.handling.MCPlayerTickEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import crafttweaker.mc1120.events.handling.MCPlayerBrewedPotionEvent;
import net.minecraftforge.event.brewing.PlayerBrewedPotionEvent;
import crafttweaker.mc1120.events.handling.MCPlayerDestroyItemEvent;
import net.minecraftforge.event.entity.player.PlayerDestroyItemEvent;
import crafttweaker.mc1120.events.handling.MCPlayerSetSpawnEvent;
import net.minecraftforge.event.entity.player.PlayerSetSpawnEvent;
import crafttweaker.api.event.PlayerAnvilUpdateEvent;
import crafttweaker.mc1120.events.handling.MCPlayerAnvilUpdateEvent;
import net.minecraftforge.event.AnvilUpdateEvent;
import crafttweaker.api.event.PlayerAnvilRepairEvent;
import crafttweaker.mc1120.events.handling.MCPlayerAnvilRepairEvent;
import net.minecraftforge.event.entity.player.AnvilRepairEvent;
import crafttweaker.mc1120.events.handling.MCItemTossEvent;
import net.minecraftforge.event.entity.item.ItemTossEvent;
import crafttweaker.mc1120.events.handling.MCItemExpireEvent;
import net.minecraftforge.event.entity.item.ItemExpireEvent;
import crafttweaker.api.event.EntityLivingJumpEvent;
import crafttweaker.mc1120.events.handling.MCEntityLivingJumpEvent;
import net.minecraftforge.event.entity.living.LivingEvent;
import crafttweaker.api.event.EntityLivingHurtEvent;
import crafttweaker.mc1120.events.handling.MCEntityLivingHurtEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import crafttweaker.api.event.EntityLivingFallEvent;
import crafttweaker.mc1120.events.handling.MCEntityLivingFallEvent;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import crafttweaker.api.event.EntityLivingDeathEvent;
import crafttweaker.mc1120.events.handling.MCEntityLivingDeathEvent;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import crafttweaker.api.event.EntityLivingAttackedEvent;
import crafttweaker.mc1120.events.handling.MCEntityLivingAttackedEvent;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import crafttweaker.mc1120.events.handling.MCEnderTeleportEvent;
import net.minecraftforge.event.entity.living.EnderTeleportEvent;
import crafttweaker.mc1120.events.handling.MCEntityStruckByLightningEvent;
import net.minecraftforge.event.entity.EntityStruckByLightningEvent;
import crafttweaker.api.event.PlayerAttackEntityEvent;
import crafttweaker.mc1120.events.handling.MCPlayerAttackEntityEvent;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import crafttweaker.api.event.EntityLivingUseItemEvent;
import crafttweaker.mc1120.events.handling.MCEntityLivingUseItemEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import crafttweaker.mc1120.events.handling.MCPlayerPickupXpEvent;
import net.minecraftforge.event.entity.player.PlayerPickupXpEvent;
import crafttweaker.mc1120.oredict.MCOreDictEntry;
import net.minecraftforge.oredict.OreDictionary;
import crafttweaker.api.event.PlayerUseHoeEvent;
import crafttweaker.mc1120.events.handling.MCPlayerUseHoeEvent;
import net.minecraftforge.event.entity.player.UseHoeEvent;
import crafttweaker.api.event.PlayerOpenContainerEvent;
import crafttweaker.mc1120.events.handling.MCPlayerOpenContainerEvent;
import net.minecraftforge.event.entity.player.PlayerContainerEvent;
import crafttweaker.mc1120.events.handling.MCPlayerWakeUpEvent;
import net.minecraftforge.event.entity.player.PlayerWakeUpEvent;
import crafttweaker.mc1120.events.handling.MCPlayerSleepInBedEvent;
import net.minecraftforge.event.entity.player.PlayerSleepInBedEvent;
import crafttweaker.api.event.PlayerDeathDropsEvent;
import crafttweaker.mc1120.events.handling.MCPlayerDeathDropsEvent;
import net.minecraftforge.event.entity.player.PlayerDropsEvent;
import crafttweaker.api.event.PlayerFillBucketEvent;
import crafttweaker.mc1120.events.handling.MCPlayerFillBucketEvent;
import net.minecraftforge.event.entity.player.FillBucketEvent;
import crafttweaker.api.event.PlayerBonemealEvent;
import crafttweaker.mc1120.events.handling.MCPlayerBonemealEvent;
import net.minecraftforge.event.entity.player.BonemealEvent;
import crafttweaker.api.damage.IDamageSource;
import crafttweaker.api.entity.IEntity;
import java.util.Random;
import java.util.List;
import crafttweaker.api.entity.IEntityDefinition;
import net.minecraft.entity.Entity;
import crafttweaker.api.event.EntityLivingDeathDropsEvent;
import crafttweaker.mc1120.events.handling.MCEntityLivingDeathDropsEvent;
import java.util.function.Consumer;
import java.util.function.Function;
import crafttweaker.mc1120.damage.MCDamageSource;
import net.minecraft.entity.player.EntityPlayer;
import java.util.Collection;
import net.minecraft.entity.item.EntityItem;
import java.util.ArrayList;
import net.minecraft.entity.EntityList;
import net.minecraftforge.event.entity.living.LivingDropsEvent;
import crafttweaker.api.event.PlayerChangedDimensionEvent;
import crafttweaker.mc1120.events.handling.MCPlayerChangedDimensionEvent;
import crafttweaker.api.event.PlayerInteractEntityEvent;
import crafttweaker.mc1120.events.handling.MCPlayerInteractEntityEvent;
import crafttweaker.mc1120.events.handling.MCPlayerInteractEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import crafttweaker.api.event.PlayerLoggedOutEvent;
import crafttweaker.mc1120.events.handling.MCPlayerLoggedOutEvent;
import crafttweaker.api.event.PlayerSmeltedEvent;
import crafttweaker.mc1120.events.handling.MCPlayerSmeltedEvent;
import crafttweaker.api.player.IPlayer;
import crafttweaker.api.event.PlayerCraftedEvent;
import crafttweaker.mc1120.events.handling.MCPlayerCraftedEvent;
import crafttweaker.api.recipes.ICraftingInfo;
import crafttweaker.api.recipes.ICraftingInventory;
import crafttweaker.mc1120.recipes.MCCraftingInventorySquared;
import crafttweaker.api.recipes.CraftingInfo;
import java.util.function.Predicate;
import java.util.Objects;
import crafttweaker.mc1120.recipes.MCRecipeManager;
import net.minecraft.inventory.InventoryCrafting;
import crafttweaker.api.event.PlayerPickupItemEvent;
import crafttweaker.mc1120.events.handling.MCPlayerPickupItemEvent;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import crafttweaker.api.event.PlayerRespawnEvent;
import crafttweaker.mc1120.events.handling.MCPlayerRespawnEvent;
import crafttweaker.api.event.PlayerLoggedInEvent;
import crafttweaker.mc1120.events.handling.MCPlayerLoggedInEvent;
import crafttweaker.api.minecraft.CraftTweakerMC;
import crafttweaker.CrafttweakerImplementationAPI;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import java.util.Iterator;
import crafttweaker.mc1120.item.MCItemStack;
import crafttweaker.api.item.IItemStack;
import java.util.Map;
import crafttweaker.mc1120.furnace.MCFurnaceManager;
import net.minecraftforge.event.furnace.FurnaceFuelBurnTimeEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import crafttweaker.runtime.ScriptLoader;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import crafttweaker.mc1120.brackets.BracketHandlerEnchantments;
import crafttweaker.mc1120.brackets.BracketHandlerBiomeType;
import crafttweaker.mc1120.brackets.BracketHandlerBiome;
import crafttweaker.mc1120.brackets.BracketHandlerPotion;
import crafttweaker.mc1120.brackets.BracketHandlerEntity;
import crafttweaker.mc1120.brackets.BracketHandlerLiquid;
import crafttweaker.mc1120.brackets.BracketHandlerItem;
import crafttweaker.CraftTweakerAPI;
import net.minecraft.item.crafting.IRecipe;
import net.minecraftforge.event.RegistryEvent;

public class CommonEventHandler
{
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void registerRecipes(final RegistryEvent.Register<IRecipe> ev) {
        CraftTweakerAPI.logInfo("CraftTweaker: Building registry");
        BracketHandlerItem.rebuildItemRegistry();
        BracketHandlerLiquid.rebuildLiquidRegistry();
        BracketHandlerEntity.rebuildEntityRegistry();
        BracketHandlerPotion.rebuildRegistry();
        BracketHandlerBiome.rebuildBiomeRegistry();
        BracketHandlerBiomeType.rebuildBiomeTypeRegistry();
        BracketHandlerEnchantments.updateEnchantmentRegistry();
        CraftTweakerAPI.logInfo("CraftTweaker: Successfully built item registry");
        MinecraftForge.EVENT_BUS.post((Event)new ScriptRunEvent.Pre());
        final ScriptLoader loader = CraftTweakerAPI.tweaker.getOrCreateLoader("crafttweaker", "recipeEvent");
        loader.setMainName("crafttweaker");
        CraftTweakerAPI.tweaker.loadScript(false, loader);
        MinecraftForge.EVENT_BUS.post((Event)new ScriptRunEvent.Post());
    }
    
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onFurnaceFuelBurnTime(final FurnaceFuelBurnTimeEvent event) {
        if (!MCFurnaceManager.fuelMap.isEmpty() && !event.getItemStack().func_190926_b()) {
            for (final Map.Entry<IItemStack, Integer> entry : MCFurnaceManager.fuelMap.entrySet()) {
                if (entry.getKey().matches(MCItemStack.createNonCopy(event.getItemStack()))) {
                    event.setBurnTime((int)entry.getValue());
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onPlayerLoggedIn(final PlayerEvent.PlayerLoggedInEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerLoggedIn()) {
            CrafttweakerImplementationAPI.events.publishPlayerLoggedIn(new MCPlayerLoggedInEvent(CraftTweakerMC.getIPlayer(ev.player)));
        }
    }
    
    @SubscribeEvent
    public void onPlayerRespawn(final PlayerEvent.PlayerRespawnEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerRespawn()) {
            CrafttweakerImplementationAPI.events.publishPlayerRespawn(new MCPlayerRespawnEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onEntityItemPickup(final EntityItemPickupEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerPickupItem()) {
            CrafttweakerImplementationAPI.events.publishPlayerPickupItem(new MCPlayerPickupItemEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerItemCrafted(final PlayerEvent.ItemCraftedEvent ev) {
        if (ev.craftMatrix instanceof InventoryCrafting && !MCRecipeManager.transformerRecipes.isEmpty()) {
            MCRecipeManager.transformerRecipes.stream().filter(Objects::nonNull).filter(mcRecipeBase -> mcRecipeBase.func_77569_a((InventoryCrafting)ev.craftMatrix, ev.player.field_70170_p)).forEach(recipe -> recipe.applyTransformers((InventoryCrafting)ev.craftMatrix, CraftTweakerMC.getIPlayer(ev.player)));
        }
        final IPlayer iPlayer = CraftTweakerMC.getIPlayer(ev.player);
        if (ev.craftMatrix instanceof InventoryCrafting && !MCRecipeManager.actionRecipes.isEmpty()) {
            MCRecipeManager.actionRecipes.stream().filter(Objects::nonNull).filter(recipe -> recipe.func_77571_b().func_77969_a(ev.crafting)).filter(recipe -> recipe.func_77569_a((InventoryCrafting)ev.craftMatrix, ev.player.field_70170_p)).forEach(recipe -> {
                recipe.getRecipeAction();
                CraftTweakerMC.getIItemStack(ev.crafting);
                new CraftingInfo(new MCCraftingInventorySquared(ev.craftMatrix, iPlayer), iPlayer.getWorld());
                final CraftingInfo craftingInfo;
                final Object o;
                final IItemStack itemStack;
                ((IRecipeAction)o).process(itemStack, craftingInfo, iPlayer);
                return;
            });
        }
        if (CrafttweakerImplementationAPI.events.hasPlayerCrafted()) {
            CrafttweakerImplementationAPI.events.publishPlayerCrafted(new MCPlayerCraftedEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerItemSmelted(final PlayerEvent.ItemSmeltedEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerSmelted()) {
            CrafttweakerImplementationAPI.events.publishPlayerSmelted(new MCPlayerSmeltedEvent(CraftTweakerMC.getIPlayer(ev.player), CraftTweakerMC.getIItemStack(ev.smelting)));
        }
    }
    
    @SubscribeEvent
    public void onPlayerLoggedOut(final PlayerEvent.PlayerLoggedOutEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerLoggedOut()) {
            CrafttweakerImplementationAPI.events.publishPlayerLoggedOut(new MCPlayerLoggedOutEvent(CraftTweakerMC.getIPlayer(ev.player)));
        }
    }
    
    @SubscribeEvent
    public void onPlayerInteract(final PlayerInteractEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerInteract()) {
            CrafttweakerImplementationAPI.events.publishPlayerInteract(new MCPlayerInteractEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerInteractEntity(final PlayerInteractEvent.EntityInteract ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerInteractEntity()) {
            CrafttweakerImplementationAPI.events.publishPlayerInteractEntity(new MCPlayerInteractEntityEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerChangedDimension(final PlayerEvent.PlayerChangedDimensionEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerChangedDimension()) {
            CrafttweakerImplementationAPI.events.publishPlayerChangedDimension(new MCPlayerChangedDimensionEvent(ev));
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public void mobDrop(final LivingDropsEvent ev) {
        final Entity entity = ev.getEntity();
        final IEntityDefinition entityDefinition = CraftTweakerAPI.game.getEntity(EntityList.func_75621_b(ev.getEntity()));
        if (entityDefinition != null) {
            if (entityDefinition.shouldClearDrops()) {
                ev.getDrops().clear();
            }
            else if (!entityDefinition.getDropsToRemove().isEmpty()) {
                final List<EntityItem> removedDrops = new ArrayList<EntityItem>();
                entityDefinition.getDropsToRemove().forEach(drop -> ev.getDrops().forEach(drops -> {
                    if (drop.matches(new MCItemStack(drops.func_92059_d()))) {
                        removedDrops.add(drops);
                    }
                }));
                ev.getDrops().removeAll(removedDrops);
            }
            if (!entityDefinition.getDrops().isEmpty()) {
                final Random rand = entity.field_70170_p.field_73012_v;
                entityDefinition.getDrops().forEach(drop -> {
                    if (drop.isPlayerOnly() && !(ev.getSource().func_76346_g() instanceof EntityPlayer)) {
                        return;
                    }
                    else if (drop.getChance() > 0.0f && drop.getChance() < 1.0f && rand.nextFloat() > drop.getChance()) {
                        return;
                    }
                    else {
                        final int count = (drop.getMin() == 0 && drop.getMax() == 0) ? drop.getItemStack().getAmount() : drop.getRange().getRandom(rand);
                        if (count != 0) {
                            ev.getDrops().add(new EntityItem(entity.field_70170_p, entity.field_70165_t + 0.5, entity.field_70163_u + 0.5, entity.field_70161_v + 0.5, CraftTweakerMC.getItemStack(drop.getItemStack().withAmount(count))));
                        }
                        return;
                    }
                });
            }
            if (!entityDefinition.getDropFunctions().isEmpty()) {
                final IEntity ent = CraftTweakerMC.getIEntity(entity);
                final IDamageSource dmgSource = new MCDamageSource(ev.getSource());
                entityDefinition.getDropFunctions().stream().map(fun -> fun.handle(ent, dmgSource)).filter(Objects::nonNull).filter(item -> item.getAmount() > 0).map((Function<? super Object, ?>)CraftTweakerMC::getItemStack).map(item -> new EntityItem(entity.field_70170_p, entity.field_70165_t + 0.5, entity.field_70163_u + 0.5, entity.field_70161_v + 0.5, item)).forEach(ev.getDrops()::add);
            }
        }
        if (CrafttweakerImplementationAPI.events.hasEntityLivingDeathDrops()) {
            CrafttweakerImplementationAPI.events.publishEntityLivingDeathDrops(new MCEntityLivingDeathDropsEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerBonemeal(final BonemealEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerBonemeal()) {
            CrafttweakerImplementationAPI.events.publishPlayerBonemeal(new MCPlayerBonemealEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerFillBucket(final FillBucketEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerFillBucket()) {
            CrafttweakerImplementationAPI.events.publishPlayerFillBucket(new MCPlayerFillBucketEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerDeathDrops(final PlayerDropsEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerDeathDrops()) {
            CrafttweakerImplementationAPI.events.publishPlayerDeathDrops(new MCPlayerDeathDropsEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerSleepInBed(final PlayerSleepInBedEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerSleepInBed()) {
            CrafttweakerImplementationAPI.events.publishPlayerSleepInBed(new MCPlayerSleepInBedEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerWakeUp(final PlayerWakeUpEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerWakeUp()) {
            CrafttweakerImplementationAPI.events.publishPlayerWakeUp(new MCPlayerWakeUpEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerOpenContainer(final PlayerContainerEvent.Open ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerOpenContainer()) {
            CrafttweakerImplementationAPI.events.publishPlayerOpenContainer(new MCPlayerOpenContainerEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onUseHoe(final UseHoeEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerUseHoe()) {
            CrafttweakerImplementationAPI.events.publishPlayerUseHoe(new MCPlayerUseHoeEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onOreDictEvent(final OreDictionary.OreRegisterEvent ev) {
        final List<IItemStack> ingredients = MCOreDictEntry.REMOVED_CONTENTS.get(ev.getName());
        if (ingredients != null) {
            for (final IItemStack ingredient : ingredients) {
                if (ingredient.matches(CraftTweakerMC.getIItemStackForMatching(ev.getOre()))) {
                    OreDictionary.getOres(ev.getName()).remove((Object)ev.getOre());
                }
            }
        }
    }
    
    @SubscribeEvent
    public void onPlayerPickupXp(final PlayerPickupXpEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerPickupXp()) {
            CrafttweakerImplementationAPI.events.publishPlayerPickupXp(new MCPlayerPickupXpEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onLivingEntityUseItemStartEvent(final LivingEntityUseItemEvent.Start ev) {
        if (CrafttweakerImplementationAPI.events.hasEntityLivingUseItemStart()) {
            CrafttweakerImplementationAPI.events.publishEntityLivingUseItemStart(new MCEntityLivingUseItemEvent.Start(ev));
        }
    }
    
    @SubscribeEvent
    public void onLivingEntityUseItemStopEvent(final LivingEntityUseItemEvent.Stop ev) {
        if (CrafttweakerImplementationAPI.events.hasEntityLivingUseItemStop()) {
            CrafttweakerImplementationAPI.events.publishEntityLivingUseItemStop(new MCEntityLivingUseItemEvent.Stop(ev));
        }
    }
    
    @SubscribeEvent
    public void onLivingEntityUseItemTickEvent(final LivingEntityUseItemEvent.Tick ev) {
        if (CrafttweakerImplementationAPI.events.hasEntityLivingUseItemTick()) {
            CrafttweakerImplementationAPI.events.publishEntityLivingUseItemTick(new MCEntityLivingUseItemEvent.Tick(ev));
        }
    }
    
    @SubscribeEvent
    public void onLivingEntityUseItemFinishEvent(final LivingEntityUseItemEvent.Finish ev) {
        if (CrafttweakerImplementationAPI.events.hasEntityLivingUseItemFinish()) {
            CrafttweakerImplementationAPI.events.publishEntityLivingUseItemFinish(new MCEntityLivingUseItemEvent.Finish(ev));
        }
    }
    
    @SubscribeEvent
    public void onLivingEntityUseItemEvent(final LivingEntityUseItemEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasEntityLivingUseItem()) {
            CrafttweakerImplementationAPI.events.publishEntityLivingUseItem(new MCEntityLivingUseItemEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerAttackEntityEvent(final AttackEntityEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerAttackEntity()) {
            CrafttweakerImplementationAPI.events.publishPlayerAttackEntity(new MCPlayerAttackEntityEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onEntityStruckByLightningEvent(final EntityStruckByLightningEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasEntityStruckByLightning()) {
            CrafttweakerImplementationAPI.events.publishEntityStruckByLightning(new MCEntityStruckByLightningEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onEnderTeleportEvent(final EnderTeleportEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasEnderTeleport()) {
            CrafttweakerImplementationAPI.events.publishEnderTeleport(new MCEnderTeleportEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onLivingAttackEvent(final LivingAttackEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasEntityLivingAttacked()) {
            CrafttweakerImplementationAPI.events.publishEntityLivingAttacked(new MCEntityLivingAttackedEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onEntityLivingDeathEvent(final LivingDeathEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasEntityLivingDeath()) {
            CrafttweakerImplementationAPI.events.publishEntityLivingDeath(new MCEntityLivingDeathEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onEntityLivingFallEvent(final LivingFallEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasEntityLivingFall()) {
            CrafttweakerImplementationAPI.events.publishEntityLivingFall(new MCEntityLivingFallEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onEntityLivingHurtEvent(final LivingHurtEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasEntityLivingHurt()) {
            CrafttweakerImplementationAPI.events.publishEntityLivingHurt(new MCEntityLivingHurtEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onEntityLivingJumpEvent(final LivingEvent.LivingJumpEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasEntityLivingJump()) {
            CrafttweakerImplementationAPI.events.publishEntityLivingJump(new MCEntityLivingJumpEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onItemExpireEvent(final ItemExpireEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasItemExpire()) {
            CrafttweakerImplementationAPI.events.publishItemExpire(new MCItemExpireEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onItemTossEvent(final ItemTossEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasItemToss()) {
            CrafttweakerImplementationAPI.events.publishItemToss(new MCItemTossEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerAnvilRepairEvent(final AnvilRepairEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerAnvilRepair()) {
            CrafttweakerImplementationAPI.events.publishPlayerAnvilRepair(new MCPlayerAnvilRepairEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerAnvilUpdateEvent(final AnvilUpdateEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerAnvilUpdate()) {
            CrafttweakerImplementationAPI.events.publishPlayerAnvilUpdate(new MCPlayerAnvilUpdateEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerSetSpawnEvent(final PlayerSetSpawnEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerSetSpawn()) {
            CrafttweakerImplementationAPI.events.publishPlayerSetSpawn(new MCPlayerSetSpawnEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerDestroyItemEvent(final PlayerDestroyItemEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerDestroyItem()) {
            CrafttweakerImplementationAPI.events.publishPlayerDestroyItem(new MCPlayerDestroyItemEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerBrewedPotionEvent(final PlayerBrewedPotionEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerBrewedPotion()) {
            CrafttweakerImplementationAPI.events.publishPlayerBrewedPotion(new MCPlayerBrewedPotionEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerTickEvent(final TickEvent.PlayerTickEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerTick()) {
            CrafttweakerImplementationAPI.events.publishPlayerTick(new MCPlayerTickEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onClientTickEvent(final TickEvent.ClientTickEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasClientTick()) {
            CrafttweakerImplementationAPI.events.publishClientTick(new MCClientTickEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onServerTickEvent(final TickEvent.ServerTickEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasServerTick()) {
            CrafttweakerImplementationAPI.events.publishServerTick(new MCServerTickEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onRenderTickEvent(final TickEvent.RenderTickEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasRenderTick()) {
            CrafttweakerImplementationAPI.events.publishRenderTick(new MCRenderTickEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onWorldTickEvent(final TickEvent.WorldTickEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasWorldTick()) {
            CrafttweakerImplementationAPI.events.publishWorldTick(new MCWorldTickEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onBlockBreakEvent(final BlockEvent.BreakEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasBlockBreak()) {
            CrafttweakerImplementationAPI.events.publishBlockBreak(new MCBlockBreakEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onBlockHarvestDropsEvent(final BlockEvent.HarvestDropsEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasBlockHarvestDrops()) {
            CrafttweakerImplementationAPI.events.publishBlockHarvestDrops(new MCBlockHarvestDropsEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerBreakSpeedEvent(final net.minecraftforge.event.entity.player.PlayerEvent.BreakSpeed ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerBreakSpeed()) {
            CrafttweakerImplementationAPI.events.publishPlayerBreakSpeed(new MCPlayerBreakSpeedEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerRightClickBlockEvent(final PlayerInteractEvent.RightClickBlock ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerRightClickBlock()) {
            CrafttweakerImplementationAPI.events.publishPlayerRightClickBlock(new MCPlayerRightClickBlockEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onCommandEvent(final CommandEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasCommand()) {
            CrafttweakerImplementationAPI.events.publishCommand(new MCCommandEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerAdvancementEvent(final AdvancementEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerAdvancement()) {
            CrafttweakerImplementationAPI.events.publishPlayerAdvancement(new MCPlayerAdvancementEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onCheckSpawnEvent(final LivingSpawnEvent.CheckSpawn ev) {
        if (CrafttweakerImplementationAPI.events.hasCheckSpawn()) {
            CrafttweakerImplementationAPI.events.publishCheckSpawn(new MCEntityLivingSpawnEvent.MCEntityLivingExtendedSpawnEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onSpecialSpawnEvent(final LivingSpawnEvent.SpecialSpawn ev) {
        if (CrafttweakerImplementationAPI.events.hasSpecialSpawn()) {
            CrafttweakerImplementationAPI.events.publishSpecialSpawn(new MCEntityLivingSpawnEvent.MCEntityLivingSpecialSpawnEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onAllowDespawnEvent(final LivingSpawnEvent.AllowDespawn ev) {
        if (CrafttweakerImplementationAPI.events.hasAllowDespawn()) {
            CrafttweakerImplementationAPI.events.publishAllowDespawn(new MCEntityLivingSpawnEvent((LivingSpawnEvent)ev));
        }
    }
    
    @SubscribeEvent
    public void onAnimalTameEvent(final AnimalTameEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasAnimalTame()) {
            CrafttweakerImplementationAPI.events.publishAnimalTame(new MCAnimalTameEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onFarmlandTrampleEvent(final BlockEvent.FarmlandTrampleEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasFarmlandTrample()) {
            CrafttweakerImplementationAPI.events.publishFarmlandTrample(new MCBlockFarmlandTrampleEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onCriticalHitEvent(final CriticalHitEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasCriticalHit()) {
            CrafttweakerImplementationAPI.events.publishCriticalHit(new MCCriticalHitEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onEnchantmentLevelSet(final EnchantmentLevelSetEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasEnchantmentLevelSet()) {
            CrafttweakerImplementationAPI.events.publishEnchantmentLevelSet(new MCEnchantmentLevelSetEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onEntityMount(final EntityMountEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasEntityMount()) {
            CrafttweakerImplementationAPI.events.publishEntityMount(new MCEntityMountEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onExplosionDetonate(final ExplosionEvent.Detonate ev) {
        if (CrafttweakerImplementationAPI.events.hasExplosionDetonate()) {
            CrafttweakerImplementationAPI.events.publishExplosionDetonate(new MCExplosionDetonateEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onExplosionStart(final ExplosionEvent.Start ev) {
        if (CrafttweakerImplementationAPI.events.hasExplosionStart()) {
            CrafttweakerImplementationAPI.events.publishExplosionStart(new MCExplosionStartEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onItemFished(final ItemFishedEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasItemFished()) {
            CrafttweakerImplementationAPI.events.publishItemFished(new MCItemFishedEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onCropGrowPre(final BlockEvent.CropGrowEvent.Pre ev) {
        if (CrafttweakerImplementationAPI.events.hasCropGrowPre()) {
            CrafttweakerImplementationAPI.events.publishCropGrowPre(new MCCropGrowPreEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onCropGrowPost(final BlockEvent.CropGrowEvent.Post ev) {
        if (CrafttweakerImplementationAPI.events.hasCropGrowPost()) {
            CrafttweakerImplementationAPI.events.publishCropGrowPost(new MCCropGrowPostEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onBlockPlace(final BlockEvent.PlaceEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasBlockPlace()) {
            CrafttweakerImplementationAPI.events.publishBlockPlace(new MCBlockPlaceEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onMobGriefing(final EntityMobGriefingEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasMobGriefing()) {
            CrafttweakerImplementationAPI.events.publishMobGriefing(new MCMobGriefingEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onEntityTravelToDimension(final EntityTravelToDimensionEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasEntityTravelToDimension()) {
            CrafttweakerImplementationAPI.events.publishEntityTravelToDimension(new MCEntityTravelToDimensionEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onLivingDestroyBlock(final LivingDestroyBlockEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasLivingDestroyBlock()) {
            CrafttweakerImplementationAPI.events.publishLivingDestroyBlock(new MCLivingDestroyBlockEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onLivingExperienceDrop(final LivingExperienceDropEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasLivingExperienceDrop()) {
            CrafttweakerImplementationAPI.events.publishLivingExperienceDrop(new MCLivingExperienceDropEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onLivingKnockBackEvent(final LivingKnockBackEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasLivingKnockBack()) {
            CrafttweakerImplementationAPI.events.publishLivingKnockBack(new MCLivingKnockBackEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onLootingLevel(final LootingLevelEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasLootingLevel()) {
            CrafttweakerImplementationAPI.events.publishLootingLevel(new MCLootingLevelEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onMinecartCollision(final MinecartCollisionEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasMinecartCollision()) {
            CrafttweakerImplementationAPI.events.publishMinecartCollision(new MCMinecartCollisionEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onMinecartInteract(final MinecartInteractEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasMinecartInteract()) {
            CrafttweakerImplementationAPI.events.publishMinecartInteract(new MCMinecartInteractEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onMinecartUpdate(final MinecartUpdateEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasMinecartUpdate()) {
            CrafttweakerImplementationAPI.events.publishMinecartUpdate(new MCMinecartUpdateEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onNoteBlock(final NoteBlockEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasNoteBlock()) {
            CrafttweakerImplementationAPI.events.publishNoteBlock(new MCNoteBlockEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onNoteBlockChange(final NoteBlockEvent.Change ev) {
        if (CrafttweakerImplementationAPI.events.hasNoteBlockChange()) {
            CrafttweakerImplementationAPI.events.publishNoteBlockChange(new MCNoteBlockChangeEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onNoteBlockPlay(final NoteBlockEvent.Play ev) {
        if (CrafttweakerImplementationAPI.events.hasNoteBlockPlay()) {
            CrafttweakerImplementationAPI.events.publishNoteBlockPlay(new MCNoteBlockPlayEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerCloseContainer(final PlayerContainerEvent.Close ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerCloseContainer()) {
            CrafttweakerImplementationAPI.events.publishPlayerCloseContainer(new MCPlayerCloseContainerEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerItemPickup(final PlayerEvent.ItemPickupEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerItemPickup()) {
            CrafttweakerImplementationAPI.events.publishPlayerItemPickup(new MCPlayerItemPickupEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerVisibility(final net.minecraftforge.event.entity.player.PlayerEvent.Visibility ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerVisibility()) {
            CrafttweakerImplementationAPI.events.publishPlayerVisibility(new MCPlayerVisibilityEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerLeftClickBlock(final PlayerInteractEvent.LeftClickBlock ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerLeftClickBlock()) {
            CrafttweakerImplementationAPI.events.publishPlayerLeftClickBlock(new MCPlayerLeftClickBlockEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerRightClickItem(final PlayerInteractEvent.RightClickItem ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerRightClickItem()) {
            CrafttweakerImplementationAPI.events.publishPlayerRightClickItem(new MCPlayerRightClickItemEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onSleepingLocationCheck(final SleepingLocationCheckEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasSleepingLocationCheck()) {
            CrafttweakerImplementationAPI.events.publishSleepingLocationCheck(new MCSleepingLocationCheckEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onSleepingTimeCheck(final SleepingTimeCheckEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasSleepingTimeCheck()) {
            CrafttweakerImplementationAPI.events.publishSleepingTimeCheck(new MCSleepingTimeCheckEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPotionBrewPre(final PotionBrewEvent.Pre ev) {
        if (CrafttweakerImplementationAPI.events.hasPotionBrewPre()) {
            CrafttweakerImplementationAPI.events.publishPotionBrewPre(new MCPotionBrewPreEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPotionBrewPost(final PotionBrewEvent.Post ev) {
        if (CrafttweakerImplementationAPI.events.hasPotionBrewPost()) {
            CrafttweakerImplementationAPI.events.publishPotionBrewPost(new MCPotionBrewPostEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onProjectileImpactArrow(final ProjectileImpactEvent.Arrow ev) {
        if (CrafttweakerImplementationAPI.events.hasProjectileImpactArrow()) {
            CrafttweakerImplementationAPI.events.publishProjectileImpactArrow(new MCProjectileImpactArrowEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onProjectileImpactFireball(final ProjectileImpactEvent.Fireball ev) {
        if (CrafttweakerImplementationAPI.events.hasProjectileImpactFireball()) {
            CrafttweakerImplementationAPI.events.publishProjectileImpactFireball(new MCProjectileImpactFireballEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onProjectileImpactThrowable(final ProjectileImpactEvent.Throwable ev) {
        if (CrafttweakerImplementationAPI.events.hasProjectileImpactThrowable()) {
            CrafttweakerImplementationAPI.events.publishProjectileImpactThrowable(new MCProjectileImpactThrowableEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onArrowLoose(final ArrowLooseEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasArrowLoose()) {
            CrafttweakerImplementationAPI.events.publishArrowLoose(new MCArrowLooseEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onArrowNock(final ArrowNockEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasArrowNock()) {
            CrafttweakerImplementationAPI.events.publishArrowNock(new MCArrowNockEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onEntityJoinWorld(final EntityJoinWorldEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasEntityJoinWorld()) {
            CrafttweakerImplementationAPI.events.publishEntityJoinWorld(new MCEntityJoinWorldEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onEntityLivingDamage(final LivingDamageEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasEntityLivingDamage()) {
            CrafttweakerImplementationAPI.events.publishEntityLivingDamage(new MCEntityLivingDamageEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onEntityLivingEquipmentChange(final LivingEquipmentChangeEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasEntityLivingEquipmentChange()) {
            CrafttweakerImplementationAPI.events.publishEntityLivingEquipmentChange(new MCEntityLivingEquipmentChangeEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onEntityLivingHeal(final LivingHealEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasEntityLivingHeal()) {
            CrafttweakerImplementationAPI.events.publishEntityLivingHeal(new MCEntityLivingHealEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onEntityLivingUpdate(final LivingEvent.LivingUpdateEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasEntityLivingUpdateEvent()) {
            CrafttweakerImplementationAPI.events.publishEntityLivingUpdateEvent(new MCEntityLivingUpdateEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPotionEffectAdded(final PotionEvent.PotionAddedEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPotionEffectAdded()) {
            CrafttweakerImplementationAPI.events.publishPotionEffectAdded(new MCPotionEffectAddedEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPlayerClone(final net.minecraftforge.event.entity.player.PlayerEvent.Clone ev) {
        if (CrafttweakerImplementationAPI.events.hasPlayerCloneEvent()) {
            CrafttweakerImplementationAPI.events.publishPlayerCloneEvent(new MCPlayerCloneEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onBlockNeighborNotify(final BlockEvent.NeighborNotifyEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasBlockNeighborNotifyEvent()) {
            CrafttweakerImplementationAPI.events.publishBlockNeighborNotifyEvent(new MCBlockNeighborNotifyEvent(ev));
        }
    }
    
    @SubscribeEvent
    public void onPortalSpawn(final BlockEvent.PortalSpawnEvent ev) {
        if (CrafttweakerImplementationAPI.events.hasPortalSpawnEvent()) {
            CrafttweakerImplementationAPI.events.publishPortalSpawnEvent(new MCPortalSpawnEvent(ev));
        }
    }
}
