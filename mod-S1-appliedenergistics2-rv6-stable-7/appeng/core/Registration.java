// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core;

import java.lang.reflect.InvocationTargetException;
import net.minecraft.advancements.ICriterionInstance;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraft.advancements.ICriterionTrigger;
import net.minecraft.advancements.CriteriaTriggers;
import java.lang.reflect.Method;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.item.ItemStack;
import appeng.api.movable.IMovableRegistry;
import appeng.api.definitions.IItems;
import appeng.api.definitions.IBlocks;
import appeng.api.definitions.IParts;
import net.minecraft.world.WorldProvider;
import appeng.api.features.IWorldGen;
import appeng.tile.AEBaseTile;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.tileentity.TileEntitySign;
import net.minecraft.tileentity.TileEntityShulkerBox;
import net.minecraft.tileentity.TileEntityPiston;
import net.minecraft.tileentity.TileEntityNote;
import net.minecraft.tileentity.TileEntityMobSpawner;
import net.minecraft.tileentity.TileEntityHopper;
import net.minecraft.tileentity.TileEntityFurnace;
import net.minecraft.tileentity.TileEntityFlowerPot;
import net.minecraft.tileentity.TileEntityEndPortal;
import net.minecraft.tileentity.TileEntityEnderChest;
import net.minecraft.tileentity.TileEntityEnchantmentTable;
import net.minecraft.tileentity.TileEntityDropper;
import net.minecraft.tileentity.TileEntityDispenser;
import net.minecraft.tileentity.TileEntityDaylightDetector;
import net.minecraft.tileentity.TileEntityComparator;
import net.minecraft.tileentity.TileEntityCommandBlock;
import net.minecraft.tileentity.TileEntityChest;
import net.minecraft.tileentity.TileEntityBrewingStand;
import net.minecraft.tileentity.TileEntityBeacon;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.tileentity.TileEntityBanner;
import net.minecraft.init.Blocks;
import appeng.worldgen.MeteoriteWorldGen;
import net.minecraftforge.fml.common.IWorldGenerator;
import net.minecraftforge.fml.common.registry.GameRegistry;
import appeng.worldgen.QuartzWorldGen;
import appeng.api.features.IWirelessTermHandler;
import appeng.api.definitions.IItemDefinition;
import appeng.api.config.Upgrades;
import appeng.bootstrap.components.IPostInitComponent;
import appeng.core.localization.GuiText;
import appeng.core.localization.PlayerMessages;
import appeng.core.features.registries.P2PTunnelRegistry;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import appeng.core.worlddata.SpatialDimensionManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import appeng.bootstrap.components.IEntityRegistrationComponent;
import net.minecraftforge.fml.common.registry.EntityEntry;
import appeng.recipes.AERecipeLoader;
import appeng.bootstrap.components.IRecipeRegistrationComponent;
import appeng.recipes.game.FacadeRecipe;
import appeng.items.parts.ItemFacade;
import appeng.recipes.game.DisassembleRecipe;
import net.minecraft.item.crafting.IRecipe;
import appeng.items.parts.ItemPart;
import appeng.items.materials.ItemMaterial;
import appeng.bootstrap.components.IOreDictComponent;
import appeng.bootstrap.components.IItemRegistrationComponent;
import net.minecraft.item.Item;
import appeng.bootstrap.components.IBlockRegistrationComponent;
import net.minecraft.block.Block;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.relauncher.Side;
import appeng.bootstrap.IModelRegistry;
import appeng.bootstrap.components.IModelRegistrationComponent;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.event.RegistryEvent;
import appeng.api.networking.IGridCacheRegistry;
import appeng.api.features.IRegistryContainer;
import appeng.bootstrap.ICriterionTriggerRegistry;
import appeng.core.stats.Stats;
import appeng.core.stats.PartItemPredicate;
import appeng.fluids.registries.BasicFluidCellGuiHandler;
import appeng.api.storage.ICellGuiHandler;
import appeng.core.features.registries.cell.BasicItemCellGuiHandler;
import appeng.core.features.registries.cell.CreativeCellHandler;
import appeng.api.storage.ICellHandler;
import appeng.core.features.registries.cell.BasicCellHandler;
import appeng.me.cache.CraftingGridCache;
import appeng.api.networking.crafting.ICraftingGrid;
import appeng.me.cache.SecurityCache;
import appeng.api.networking.security.ISecurityGrid;
import appeng.me.cache.SpatialPylonCache;
import appeng.api.networking.spatial.ISpatialCache;
import appeng.me.cache.P2PCache;
import appeng.me.cache.GridStorageCache;
import appeng.api.networking.storage.IStorageGrid;
import appeng.me.cache.PathGridCache;
import appeng.api.networking.pathing.IPathingGrid;
import appeng.me.cache.EnergyGridCache;
import appeng.api.networking.energy.IEnergyGrid;
import appeng.api.networking.IGridCache;
import appeng.me.cache.TickManagerCache;
import appeng.api.networking.ticking.ITickManager;
import appeng.loot.ChestLoot;
import appeng.parts.PartPlacement;
import appeng.hooks.TickHandler;
import appeng.bootstrap.components.IInitComponent;
import com.google.common.base.Preconditions;
import java.io.File;
import javax.annotation.Nonnull;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import appeng.api.recipes.ISubItemResolver;
import appeng.recipes.AEItemResolver;
import java.util.Set;
import net.minecraftforge.common.DimensionManager;
import appeng.spatial.StorageWorldProvider;
import java.util.HashSet;
import appeng.spatial.BiomeGenStorage;
import appeng.core.features.AEFeature;
import net.minecraftforge.registries.IForgeRegistry;
import appeng.api.features.IRecipeHandlerRegistry;
import appeng.bootstrap.components.IPreInitComponent;
import appeng.recipes.ores.OreDictionaryHandler;
import net.minecraftforge.common.MinecraftForge;
import appeng.capabilities.Capabilities;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import appeng.core.stats.AdvancementTriggers;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.DimensionType;

final class Registration
{
    DimensionType storageDimensionType;
    int storageDimensionID;
    Biome storageBiome;
    AdvancementTriggers advancementTriggers;
    
    void preInitialize(final FMLPreInitializationEvent event) {
        Capabilities.register();
        final Api api = Api.INSTANCE;
        final IRecipeHandlerRegistry recipeRegistry = api.registries().recipes();
        this.registerCraftHandlers(recipeRegistry);
        MinecraftForge.EVENT_BUS.register((Object)OreDictionaryHandler.INSTANCE);
        final ApiDefinitions definitions = api.definitions();
        definitions.getRegistry().getBootstrapComponents(IPreInitComponent.class).forEachRemaining(b -> b.preInitialize(event.getSide()));
    }
    
    private void registerSpatialBiome(final IForgeRegistry<Biome> registry) {
        if (!AEConfig.instance().isFeatureEnabled(AEFeature.SPATIAL_IO)) {
            return;
        }
        if (this.storageBiome == null) {
            this.storageBiome = new BiomeGenStorage();
        }
        registry.register(this.storageBiome.setRegistryName("appliedenergistics2:storage_biome"));
    }
    
    private void registerSpatialDimension() {
        final AEConfig config = AEConfig.instance();
        if (!config.isFeatureEnabled(AEFeature.SPATIAL_IO)) {
            return;
        }
        if (config.getStorageProviderID() == -1) {
            final Set<Integer> ids = new HashSet<Integer>();
            for (final DimensionType type : DimensionType.values()) {
                ids.add(type.func_186068_a());
            }
            int newId;
            for (newId = -11; ids.contains(newId); --newId) {}
            config.setStorageProviderID(newId);
            config.save();
        }
        this.storageDimensionType = DimensionType.register("Storage Cell", "_cell", config.getStorageProviderID(), (Class)StorageWorldProvider.class, true);
        if (config.getStorageDimensionID() == -1) {
            config.setStorageDimensionID(DimensionManager.getNextFreeDimId());
            config.save();
        }
        DimensionManager.registerDimension(this.storageDimensionID = config.getStorageDimensionID(), this.storageDimensionType);
    }
    
    private void registerCraftHandlers(final IRecipeHandlerRegistry registry) {
        registry.addNewSubItemResolver(new AEItemResolver());
    }
    
    public void initialize(@Nonnull final FMLInitializationEvent event, @Nonnull final File recipeDirectory) {
        Preconditions.checkNotNull((Object)event);
        Preconditions.checkNotNull((Object)recipeDirectory);
        Preconditions.checkArgument(!recipeDirectory.isFile());
        final Api api = Api.INSTANCE;
        final IRegistryContainer registries = api.registries();
        final ApiDefinitions definitions = api.definitions();
        definitions.getRegistry().getBootstrapComponents(IInitComponent.class).forEachRemaining(b -> b.initialize(event.getSide()));
        MinecraftForge.EVENT_BUS.register((Object)TickHandler.INSTANCE);
        MinecraftForge.EVENT_BUS.register((Object)new PartPlacement());
        if (AEConfig.instance().isFeatureEnabled(AEFeature.CHEST_LOOT)) {
            MinecraftForge.EVENT_BUS.register((Object)new ChestLoot());
        }
        final IGridCacheRegistry gcr = registries.gridCache();
        gcr.registerGridCache(ITickManager.class, TickManagerCache.class);
        gcr.registerGridCache(IEnergyGrid.class, EnergyGridCache.class);
        gcr.registerGridCache(IPathingGrid.class, PathGridCache.class);
        gcr.registerGridCache(IStorageGrid.class, GridStorageCache.class);
        gcr.registerGridCache(P2PCache.class, P2PCache.class);
        gcr.registerGridCache(ISpatialCache.class, SpatialPylonCache.class);
        gcr.registerGridCache(ISecurityGrid.class, SecurityCache.class);
        gcr.registerGridCache(ICraftingGrid.class, CraftingGridCache.class);
        registries.cell().addCellHandler(new BasicCellHandler());
        registries.cell().addCellHandler(new CreativeCellHandler());
        registries.cell().addCellGuiHandler(new BasicItemCellGuiHandler());
        registries.cell().addCellGuiHandler(new BasicFluidCellGuiHandler());
        api.definitions().materials().matterBall().maybeStack(1).ifPresent(ammoStack -> {
            final double weight = 32.0;
            registries.matterCannon().registerAmmo(ammoStack, 32.0);
            return;
        });
        PartItemPredicate.register();
        Stats.register();
        this.advancementTriggers = new AdvancementTriggers(new CriterionTrigggerRegistry());
    }
    
    @SubscribeEvent
    public void registerBiomes(final RegistryEvent.Register<Biome> event) {
        final IForgeRegistry<Biome> registry = (IForgeRegistry<Biome>)event.getRegistry();
        this.registerSpatialBiome(registry);
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void modelRegistryEvent(final ModelRegistryEvent event) {
        final ApiDefinitions definitions = Api.INSTANCE.definitions();
        final IModelRegistry registry = new ModelLoaderWrapper();
        final Side side = FMLCommonHandler.instance().getEffectiveSide();
        definitions.getRegistry().getBootstrapComponents(IModelRegistrationComponent.class).forEachRemaining(b -> b.modelRegistration(side, registry));
    }
    
    @SubscribeEvent
    public void registerBlocks(final RegistryEvent.Register<Block> event) {
        final IForgeRegistry<Block> registry = (IForgeRegistry<Block>)event.getRegistry();
        final ApiDefinitions definitions = Api.INSTANCE.definitions();
        final Side side = FMLCommonHandler.instance().getEffectiveSide();
        definitions.getRegistry().getBootstrapComponents(IBlockRegistrationComponent.class).forEachRemaining(b -> b.blockRegistration(side, (IForgeRegistry<Block>)registry));
    }
    
    @SubscribeEvent
    public void registerItems(final RegistryEvent.Register<Item> event) {
        final IForgeRegistry<Item> registry = (IForgeRegistry<Item>)event.getRegistry();
        final ApiDefinitions definitions = Api.INSTANCE.definitions();
        final Side side = FMLCommonHandler.instance().getEffectiveSide();
        definitions.getRegistry().getBootstrapComponents(IItemRegistrationComponent.class).forEachRemaining(b -> b.itemRegistration(side, (IForgeRegistry<Item>)registry));
        definitions.getRegistry().getBootstrapComponents(IOreDictComponent.class).forEachRemaining(b -> b.oreRegistration(side));
        ItemMaterial.instance.registerOredicts();
        ItemPart.instance.registerOreDicts();
    }
    
    @SubscribeEvent
    public void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        final IForgeRegistry<IRecipe> registry = (IForgeRegistry<IRecipe>)event.getRegistry();
        final Api api = Api.INSTANCE;
        final ApiDefinitions definitions = api.definitions();
        final Side side = FMLCommonHandler.instance().getEffectiveSide();
        if (AEConfig.instance().isFeatureEnabled(AEFeature.ENABLE_DISASSEMBLY_CRAFTING)) {
            final DisassembleRecipe r = new DisassembleRecipe();
            registry.register(r.setRegistryName("appliedenergistics2".toLowerCase(), "disassemble"));
        }
        if (AEConfig.instance().isFeatureEnabled(AEFeature.ENABLE_FACADE_CRAFTING)) {
            definitions.items().facade().maybeItem().ifPresent(facadeItem -> {
                final FacadeRecipe f = new FacadeRecipe((ItemFacade)facadeItem);
                registry.register(f.setRegistryName("appliedenergistics2".toLowerCase(), "facade"));
                return;
            });
        }
        definitions.getRegistry().getBootstrapComponents(IRecipeRegistrationComponent.class).forEachRemaining(b -> b.recipeRegistration(side, (IForgeRegistry<IRecipe>)registry));
        final AERecipeLoader ldr = new AERecipeLoader();
        ldr.loadProcessingRecipes();
    }
    
    @SubscribeEvent
    public void registerEntities(final RegistryEvent.Register<EntityEntry> event) {
        final IForgeRegistry<EntityEntry> registry = (IForgeRegistry<EntityEntry>)event.getRegistry();
        final ApiDefinitions definitions = Api.INSTANCE.definitions();
        definitions.getRegistry().getBootstrapComponents(IEntityRegistrationComponent.class).forEachRemaining(b -> b.entityRegistration((IForgeRegistry<EntityEntry>)registry));
    }
    
    @SubscribeEvent
    public void attachSpatialDimensionManager(final AttachCapabilitiesEvent<World> event) {
        if (AEConfig.instance().isFeatureEnabled(AEFeature.SPATIAL_IO) && event.getObject() == DimensionManager.getWorld(AEConfig.instance().getStorageDimensionID())) {
            event.addCapability(new ResourceLocation("appliedenergistics2:spatial_dimension_manager"), (ICapabilityProvider)new SpatialDimensionManager((World)event.getObject()));
        }
    }
    
    void postInit(final FMLPostInitializationEvent event) {
        final IRegistryContainer registries = Api.INSTANCE.registries();
        final ApiDefinitions definitions = Api.INSTANCE.definitions();
        final IParts parts = definitions.parts();
        final IBlocks blocks = definitions.blocks();
        final IItems items = definitions.items();
        this.registerSpatialDimension();
        ((P2PTunnelRegistry)registries.p2pTunnel()).configure();
        PlayerMessages.values();
        GuiText.values();
        definitions.getRegistry().getBootstrapComponents(IPostInitComponent.class).forEachRemaining(b -> b.postInitialize(event.getSide()));
        Upgrades.CRAFTING.registerItem(parts.iface(), 1);
        Upgrades.CRAFTING.registerItem(blocks.iface(), 1);
        Upgrades.SPEED.registerItem(blocks.iOPort(), 3);
        Upgrades.REDSTONE.registerItem(blocks.iOPort(), 1);
        Upgrades.FUZZY.registerItem(parts.levelEmitter(), 1);
        Upgrades.CRAFTING.registerItem(parts.levelEmitter(), 1);
        Upgrades.FUZZY.registerItem(parts.importBus(), 1);
        Upgrades.REDSTONE.registerItem(parts.importBus(), 1);
        Upgrades.CAPACITY.registerItem(parts.importBus(), 2);
        Upgrades.SPEED.registerItem(parts.importBus(), 4);
        Upgrades.CAPACITY.registerItem(parts.fluidImportBus(), 2);
        Upgrades.REDSTONE.registerItem(parts.fluidImportBus(), 1);
        Upgrades.SPEED.registerItem(parts.fluidImportBus(), 4);
        Upgrades.FUZZY.registerItem(parts.exportBus(), 1);
        Upgrades.REDSTONE.registerItem(parts.exportBus(), 1);
        Upgrades.CAPACITY.registerItem(parts.exportBus(), 2);
        Upgrades.SPEED.registerItem(parts.exportBus(), 4);
        Upgrades.CRAFTING.registerItem(parts.exportBus(), 1);
        Upgrades.CAPACITY.registerItem(parts.fluidExportBus(), 2);
        Upgrades.REDSTONE.registerItem(parts.fluidExportBus(), 1);
        Upgrades.SPEED.registerItem(parts.fluidExportBus(), 4);
        Upgrades.FUZZY.registerItem(items.cell1k(), 1);
        Upgrades.INVERTER.registerItem(items.cell1k(), 1);
        Upgrades.FUZZY.registerItem(items.cell4k(), 1);
        Upgrades.INVERTER.registerItem(items.cell4k(), 1);
        Upgrades.FUZZY.registerItem(items.cell16k(), 1);
        Upgrades.INVERTER.registerItem(items.cell16k(), 1);
        Upgrades.FUZZY.registerItem(items.cell64k(), 1);
        Upgrades.INVERTER.registerItem(items.cell64k(), 1);
        Upgrades.FUZZY.registerItem(items.portableCell(), 1);
        Upgrades.INVERTER.registerItem(items.portableCell(), 1);
        Upgrades.FUZZY.registerItem(items.viewCell(), 1);
        Upgrades.INVERTER.registerItem(items.viewCell(), 1);
        Upgrades.FUZZY.registerItem(parts.storageBus(), 1);
        Upgrades.INVERTER.registerItem(parts.storageBus(), 1);
        Upgrades.CAPACITY.registerItem(parts.storageBus(), 5);
        Upgrades.INVERTER.registerItem(parts.fluidStorageBus(), 1);
        Upgrades.CAPACITY.registerItem(parts.fluidStorageBus(), 5);
        Upgrades.FUZZY.registerItem(parts.formationPlane(), 1);
        Upgrades.INVERTER.registerItem(parts.formationPlane(), 1);
        Upgrades.CAPACITY.registerItem(parts.formationPlane(), 5);
        Upgrades.FUZZY.registerItem(items.massCannon(), 1);
        Upgrades.INVERTER.registerItem(items.massCannon(), 1);
        Upgrades.SPEED.registerItem(items.massCannon(), 4);
        Upgrades.SPEED.registerItem(blocks.molecularAssembler(), 5);
        Upgrades.SPEED.registerItem(blocks.inscriber(), 3);
        items.wirelessTerminal().maybeItem().ifPresent(terminal -> registries.wireless().registerWirelessHandler((IWirelessTermHandler)terminal));
        items.chargedStaff().maybeItem().ifPresent(chargedStaff -> registries.charger().addChargeRate(chargedStaff, 320.0));
        items.portableCell().maybeItem().ifPresent(chargedStaff -> registries.charger().addChargeRate(chargedStaff, 800.0));
        items.colorApplicator().maybeItem().ifPresent(colorApplicator -> registries.charger().addChargeRate(colorApplicator, 800.0));
        items.wirelessTerminal().maybeItem().ifPresent(terminal -> registries.charger().addChargeRate(terminal, 8000.0));
        items.entropyManipulator().maybeItem().ifPresent(entropyManipulator -> registries.charger().addChargeRate(entropyManipulator, 8000.0));
        items.massCannon().maybeItem().ifPresent(massCannon -> registries.charger().addChargeRate(massCannon, 8000.0));
        blocks.energyCell().maybeItem().ifPresent(cell -> registries.charger().addChargeRate(cell, 8000.0));
        blocks.energyCellDense().maybeItem().ifPresent(cell -> registries.charger().addChargeRate(cell, 16000.0));
        if (AEConfig.instance().isFeatureEnabled(AEFeature.VILLAGER_TRADING)) {}
        if (AEConfig.instance().isFeatureEnabled(AEFeature.CERTUS_QUARTZ_WORLD_GEN)) {
            GameRegistry.registerWorldGenerator((IWorldGenerator)new QuartzWorldGen(), 0);
        }
        if (AEConfig.instance().isFeatureEnabled(AEFeature.METEORITE_WORLD_GEN)) {
            GameRegistry.registerWorldGenerator((IWorldGenerator)new MeteoriteWorldGen(), 0);
        }
        final IMovableRegistry mr = registries.movable();
        mr.blacklistBlock(Blocks.field_150357_h);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntityBanner.class);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntityBeacon.class);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntityBrewingStand.class);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntityChest.class);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntityCommandBlock.class);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntityComparator.class);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntityDaylightDetector.class);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntityDispenser.class);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntityDropper.class);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntityEnchantmentTable.class);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntityEnderChest.class);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntityEndPortal.class);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntityFlowerPot.class);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntityFurnace.class);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntityHopper.class);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntityMobSpawner.class);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntityNote.class);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntityPiston.class);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntityShulkerBox.class);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntitySign.class);
        mr.whiteListTileEntity((Class<? extends TileEntity>)TileEntitySkull.class);
        mr.whiteListTileEntity(AEBaseTile.class);
        for (final IWorldGen.WorldGenType type : IWorldGen.WorldGenType.values()) {
            registries.worldgen().disableWorldGenForProviderID(type, StorageWorldProvider.class);
            registries.worldgen().disableWorldGenForDimension(type, -1);
            registries.worldgen().disableWorldGenForDimension(type, 1);
        }
        for (final int dimension : AEConfig.instance().getMeteoriteDimensionWhitelist()) {
            registries.worldgen().enableWorldGenForDimension(IWorldGen.WorldGenType.METEORITES, dimension);
        }
    }
    
    private static class ModelLoaderWrapper implements IModelRegistry
    {
        @Override
        public void registerItemVariants(final Item item, final ResourceLocation... names) {
            ModelLoader.registerItemVariants(item, names);
        }
        
        @Override
        public void setCustomModelResourceLocation(final Item item, final int metadata, final ModelResourceLocation model) {
            ModelLoader.setCustomModelResourceLocation(item, metadata, model);
        }
        
        @Override
        public void setCustomMeshDefinition(final Item item, final ItemMeshDefinition meshDefinition) {
            ModelLoader.setCustomMeshDefinition(item, meshDefinition);
        }
        
        @Override
        public void setCustomStateMapper(final Block block, final IStateMapper mapper) {
            ModelLoader.setCustomStateMapper(block, mapper);
        }
    }
    
    private static class CriterionTrigggerRegistry implements ICriterionTriggerRegistry
    {
        private Method method;
        
        CriterionTrigggerRegistry() {
            (this.method = ReflectionHelper.findMethod((Class)CriteriaTriggers.class, "register", "func_192118_a", new Class[] { ICriterionTrigger.class })).setAccessible(true);
        }
        
        @Override
        public void register(final ICriterionTrigger<? extends ICriterionInstance> trigger) {
            try {
                this.method.invoke(null, trigger);
            }
            catch (final IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                AELog.debug(e);
            }
        }
    }
}
