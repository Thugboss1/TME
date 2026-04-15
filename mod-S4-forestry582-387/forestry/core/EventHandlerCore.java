// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core;

import net.minecraftforge.fml.common.registry.VillagerRegistry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ai.EntityAIBase;
import forestry.apiculture.ApiaristAI;
import forestry.apiculture.ModuleApiculture;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraft.world.storage.loot.LootPool;
import java.net.URL;
import java.util.Set;
import net.minecraft.world.storage.loot.LootTable;
import net.minecraft.util.ResourceLocation;
import forestry.core.config.Constants;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.models.ModelBlockCustomCached;
import forestry.core.models.ModelBlockCached;
import forestry.core.render.TextureManagerForestry;
import forestry.core.errors.ErrorStateRegistry;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraft.world.World;
import net.minecraftforge.event.world.WorldEvent;
import forestry.api.genetics.IBreedingTracker;
import java.util.Collection;
import forestry.api.genetics.IAlleleRegistry;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.AlleleManager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import forestry.modules.ModuleManager;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;

public class EventHandlerCore
{
    @SubscribeEvent
    public void handleItemPickup(final EntityItemPickupEvent event) {
        if (event.isCanceled() || event.getResult() == Event.Result.ALLOW) {
            return;
        }
        for (final IPickupHandler handler : ModuleManager.pickupHandlers) {
            if (handler.onItemPickup(event.getEntityPlayer(), event.getItem())) {
                event.setResult(Event.Result.ALLOW);
            }
        }
    }
    
    @SubscribeEvent
    public void handlePlayerLoggedIn(final PlayerEvent.PlayerLoggedInEvent event) {
        final EntityPlayer player = event.player;
        syncBreedingTrackers(player);
    }
    
    @SubscribeEvent
    public void handlePlayerChangedDimension(final PlayerEvent.PlayerChangedDimensionEvent event) {
        final EntityPlayer player = event.player;
        syncBreedingTrackers(player);
    }
    
    private static void syncBreedingTrackers(final EntityPlayer player) {
        final IAlleleRegistry alleleRegistry = AlleleManager.alleleRegistry;
        final Collection<ISpeciesRoot> speciesRoots = alleleRegistry.getSpeciesRoot().values();
        for (final ISpeciesRoot speciesRoot : speciesRoots) {
            final IBreedingTracker breedingTracker = speciesRoot.getBreedingTracker(player.func_130014_f_(), player.func_146103_bH());
            breedingTracker.synchToPlayer(player);
        }
    }
    
    @SubscribeEvent
    public void handleWorldLoad(final WorldEvent.Load event) {
        final World world = event.getWorld();
        for (final ISaveEventHandler handler : ModuleManager.saveEventHandlers) {
            handler.onWorldLoad(world);
        }
    }
    
    @SubscribeEvent
    public void handleWorldSave(final WorldEvent.Save event) {
        for (final ISaveEventHandler handler : ModuleManager.saveEventHandlers) {
            handler.onWorldSave(event.getWorld());
        }
    }
    
    @SubscribeEvent
    public void handleWorldUnload(final WorldEvent.Unload event) {
        for (final ISaveEventHandler handler : ModuleManager.saveEventHandlers) {
            handler.onWorldUnload(event.getWorld());
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void handleTextureRemap(final TextureStitchEvent.Pre event) {
        ErrorStateRegistry.initSprites();
        TextureManagerForestry.initDefaultSprites();
        ModelBlockCached.clear();
        ModelBlockCustomCached.clear();
    }
    
    @SubscribeEvent
    public void lootLoad(final LootTableLoadEvent event) {
        if (!event.getName().func_110624_b().equals("minecraft") && !event.getName().equals((Object)Constants.VILLAGE_NATURALIST_LOOT_KEY)) {
            return;
        }
        final Set<String> lootPoolNames = ModuleManager.getLootPoolNames();
        for (final String lootTableFile : ModuleManager.getLootTableFiles()) {
            final ResourceLocation resourceLocation = new ResourceLocation("forestry", event.getName().func_110623_a() + "/" + lootTableFile);
            final URL url = EventHandlerCore.class.getResource("/assets/" + resourceLocation.func_110624_b() + "/loot_tables/" + resourceLocation.func_110623_a() + ".json");
            if (url != null) {
                final LootTable forestryChestAdditions = event.getLootTableManager().func_186521_a(resourceLocation);
                if (forestryChestAdditions == LootTable.field_186464_a) {
                    continue;
                }
                for (final String poolName : lootPoolNames) {
                    final LootPool pool = forestryChestAdditions.getPool(poolName);
                    if (pool != null) {
                        event.getTable().addPool(pool);
                    }
                }
            }
        }
    }
    
    @SubscribeEvent
    public void handleVillagerAI(final EntityJoinWorldEvent event) {
        final Entity entity = event.getEntity();
        if (entity instanceof EntityVillager) {
            final EntityVillager villager = (EntityVillager)entity;
            final VillagerRegistry.VillagerProfession profession = villager.getProfessionForge();
            if (ModuleApiculture.villagerApiarist != null && profession == ModuleApiculture.villagerApiarist) {
                villager.field_70714_bg.func_75776_a(6, (EntityAIBase)new ApiaristAI(villager, 0.6));
            }
        }
    }
}
