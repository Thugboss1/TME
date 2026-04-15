// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import forestry.api.arboriculture.IToolGrafter;
import forestry.arboriculture.blocks.BlockForestryLeaves;
import net.minecraftforge.event.world.BlockEvent;
import java.util.Random;
import net.minecraft.world.World;
import forestry.arboriculture.proxy.ProxyArboricultureClient;
import net.minecraftforge.client.event.ModelBakeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.google.common.collect.UnmodifiableIterator;
import forestry.core.render.TextureManagerForestry;
import java.util.Map;
import forestry.api.arboriculture.IAlleleFruit;
import forestry.arboriculture.genetics.alleles.AlleleFruits;
import forestry.arboriculture.models.WoodTextureManager;
import forestry.arboriculture.models.TextureLeaves;
import net.minecraftforge.client.event.TextureStitchEvent;
import forestry.core.utils.IMCUtil;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import forestry.arboriculture.network.PacketRegistryArboriculture;
import forestry.core.network.IPacketRegistry;
import forestry.arboriculture.blocks.BlockDefaultLeaves;
import forestry.api.genetics.IItemTranslator;
import net.minecraft.block.BlockNewLeaf;
import forestry.api.genetics.IIndividualTranslator;
import forestry.api.genetics.IIndividual;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockPlanks;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLeaves;
import net.minecraft.block.state.IBlockState;
import forestry.api.arboriculture.ITree;
import forestry.api.genetics.IBlockTranslator;
import net.minecraft.init.Blocks;
import forestry.arboriculture.genetics.alleles.AlleleLeafEffects;
import forestry.arboriculture.genetics.TreeBranchDefinition;
import net.minecraftforge.fluids.Fluid;
import java.util.Iterator;
import forestry.core.items.ItemRegistryCore;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.Item;
import forestry.api.core.ForestryAPI;
import forestry.api.recipes.RecipeManagers;
import forestry.core.fluids.Fluids;
import forestry.api.arboriculture.WoodBlockKind;
import forestry.api.arboriculture.EnumVanillaWoodType;
import java.util.Collection;
import java.util.Collections;
import forestry.api.arboriculture.EnumForestryWoodType;
import forestry.api.arboriculture.IWoodType;
import java.util.ArrayList;
import forestry.core.recipes.RecipeUtil;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import forestry.arboriculture.blocks.BlockArbLog;
import forestry.api.storage.ICrateRegistry;
import forestry.core.items.ItemFruit;
import forestry.api.storage.StorageManager;
import java.util.Objects;
import forestry.core.config.LocalizedConfiguration;
import java.io.File;
import forestry.Forestry;
import forestry.core.utils.VillagerTradeLists;
import forestry.api.arboriculture.EnumGermlingType;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import forestry.core.config.Config;
import forestry.arboriculture.tiles.TileFruitPod;
import forestry.arboriculture.tiles.TileLeaves;
import net.minecraft.tileentity.TileEntity;
import forestry.core.tiles.TileUtil;
import forestry.arboriculture.tiles.TileSapling;
import forestry.arboriculture.genetics.TreeDefinition;
import java.util.Set;
import forestry.modules.ModuleHelper;
import forestry.core.commands.SubCommand;
import forestry.arboriculture.commands.CommandTree;
import forestry.core.ModuleCore;
import forestry.arboriculture.blocks.BlockForestryStairs;
import forestry.arboriculture.blocks.BlockForestryFence;
import forestry.arboriculture.blocks.BlockForestrySlab;
import forestry.arboriculture.blocks.BlockForestryPlanks;
import forestry.arboriculture.blocks.BlockForestryLog;
import forestry.arboriculture.worldgen.TreeDecorator;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.common.capabilities.Capability;
import forestry.arboriculture.capabilities.ArmorNaturalist;
import forestry.core.capabilities.NullStorage;
import forestry.api.core.IArmorNaturalist;
import net.minecraftforge.common.capabilities.CapabilityManager;
import forestry.arboriculture.genetics.TreekeepingMode;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.AlleleManager;
import forestry.arboriculture.genetics.TreeRoot;
import forestry.arboriculture.genetics.TreeMutationFactory;
import forestry.api.arboriculture.TreeManager;
import forestry.arboriculture.genetics.TreeFactory;
import com.google.common.base.Preconditions;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import forestry.arboriculture.blocks.BlockRegistryArboriculture;
import javax.annotation.Nullable;
import forestry.arboriculture.items.ItemRegistryArboriculture;
import net.minecraft.block.Block;
import java.util.List;
import net.minecraftforge.fml.common.SidedProxy;
import forestry.arboriculture.proxy.ProxyArboriculture;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry", moduleID = "arboriculture", name = "Arboriculture", author = "Binnie & SirSengir", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.arboriculture.description", lootTable = "arboriculture")
public class ModuleArboriculture extends BlankForestryModule
{
    private static final String CONFIG_CATEGORY = "arboriculture";
    @SidedProxy(clientSide = "forestry.arboriculture.proxy.ProxyArboricultureClient", serverSide = "forestry.arboriculture.proxy.ProxyArboriculture")
    public static ProxyArboriculture proxy;
    public static String treekeepingMode;
    public static final List<Block> validFences;
    @Nullable
    private static ItemRegistryArboriculture items;
    @Nullable
    private static BlockRegistryArboriculture blocks;
    @Nullable
    public static VillagerRegistry.VillagerProfession villagerArborist;
    
    public static ItemRegistryArboriculture getItems() {
        Preconditions.checkNotNull((Object)ModuleArboriculture.items);
        return ModuleArboriculture.items;
    }
    
    public static BlockRegistryArboriculture getBlocks() {
        Preconditions.checkNotNull((Object)ModuleArboriculture.blocks);
        return ModuleArboriculture.blocks;
    }
    
    @Override
    public void setupAPI() {
        TreeManager.treeFactory = new TreeFactory();
        TreeManager.treeMutationFactory = new TreeMutationFactory();
        TreeManager.woodAccess = WoodAccess.getInstance();
        TreeManager.treeRoot = new TreeRoot();
        AlleleManager.alleleRegistry.registerSpeciesRoot(TreeManager.treeRoot);
        TreeManager.treeRoot.registerTreekeepingMode(TreekeepingMode.easy);
        TreeManager.treeRoot.registerTreekeepingMode(TreekeepingMode.normal);
        TreeManager.treeRoot.registerTreekeepingMode(TreekeepingMode.hard);
        TreeManager.treeRoot.registerTreekeepingMode(TreekeepingMode.hardcore);
        TreeManager.treeRoot.registerTreekeepingMode(TreekeepingMode.insane);
        CapabilityManager.INSTANCE.register((Class)IArmorNaturalist.class, (Capability.IStorage)new NullStorage(), () -> ArmorNaturalist.INSTANCE);
    }
    
    @Override
    public void disabledSetupAPI() {
        TreeManager.woodAccess = WoodAccess.getInstance();
        CapabilityManager.INSTANCE.register((Class)IArmorNaturalist.class, (Capability.IStorage)new NullStorage(), () -> ArmorNaturalist.INSTANCE);
    }
    
    @Override
    public void registerItemsAndBlocks() {
        ModuleArboriculture.items = new ItemRegistryArboriculture();
        ModuleArboriculture.blocks = new BlockRegistryArboriculture();
    }
    
    @Override
    public void preInit() {
        MinecraftForge.EVENT_BUS.register((Object)this);
        if (TreeConfig.getSpawnRarity(null) > 0.0f) {
            MinecraftForge.TERRAIN_GEN_BUS.register((Object)new TreeDecorator());
        }
        final BlockRegistryArboriculture blocks = getBlocks();
        final WoodAccess woodAccess = WoodAccess.getInstance();
        woodAccess.registerLogs(blocks.logs);
        woodAccess.registerPlanks(blocks.planks);
        woodAccess.registerSlabs(blocks.slabs);
        woodAccess.registerFences(blocks.fences);
        woodAccess.registerFenceGates(blocks.fenceGates);
        woodAccess.registerStairs(blocks.stairs);
        woodAccess.registerDoors(blocks.doors);
        woodAccess.registerLogs(blocks.logsFireproof);
        woodAccess.registerPlanks(blocks.planksFireproof);
        woodAccess.registerSlabs(blocks.slabsFireproof);
        woodAccess.registerFences(blocks.fencesFireproof);
        woodAccess.registerFenceGates(blocks.fenceGatesFireproof);
        woodAccess.registerStairs(blocks.stairsFireproof);
        woodAccess.registerLogs(blocks.logsVanillaFireproof);
        woodAccess.registerPlanks(blocks.planksVanillaFireproof);
        woodAccess.registerSlabs(blocks.slabsVanillaFireproof);
        woodAccess.registerFences(blocks.fencesVanillaFireproof);
        woodAccess.registerFenceGates(blocks.fenceGatesVanillaFireproof);
        woodAccess.registerStairs(blocks.stairsVanillaFireproof);
        ModuleArboriculture.proxy.initializeModels();
        ModuleCore.rootCommand.addChildCommand(new CommandTree());
        if (ModuleHelper.isEnabled("sorting")) {
            ArboricultureFilterRuleType.init();
        }
    }
    
    @Override
    public void addLootPoolNames(final Set<String> lootPoolNames) {
        lootPoolNames.add("forestry_arboriculture_items");
    }
    
    @Override
    public void doInit() {
        registerAlleles();
        TreeDefinition.initTrees();
        registerErsatzGenomes();
        TileUtil.registerTile(TileSapling.class, "sapling");
        TileUtil.registerTile(TileLeaves.class, "leaves");
        TileUtil.registerTile(TileFruitPod.class, "pods");
        final ItemRegistryArboriculture items = getItems();
        final BlockRegistryArboriculture blocks = getBlocks();
        blocks.treeChest.init();
        if (Config.enableVillagers) {
            ModuleArboriculture.villagerArborist = new VillagerRegistry.VillagerProfession("forestry:arborist", "forestry:textures/entity/lumberjack.png", "forestry:textures/entity/zombie_lumberjack.png");
            ForgeRegistries.VILLAGER_PROFESSIONS.register((IForgeRegistryEntry)ModuleArboriculture.villagerArborist);
            final VillagerRegistry.VillagerCareer arboristCareer = new VillagerRegistry.VillagerCareer(ModuleArboriculture.villagerArborist, "arborist");
            arboristCareer.addTrade(1, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new VillagerArboristTrades.GivePlanksForEmeralds(new EntityVillager.PriceInfo(1, 1), new EntityVillager.PriceInfo(10, 32)), (EntityVillager.ITradeList)new VillagerArboristTrades.GivePollenForEmeralds(new EntityVillager.PriceInfo(1, 1), new EntityVillager.PriceInfo(1, 3), EnumGermlingType.SAPLING, 4) });
            arboristCareer.addTrade(2, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new VillagerArboristTrades.GivePlanksForEmeralds(new EntityVillager.PriceInfo(1, 1), new EntityVillager.PriceInfo(10, 32)), (EntityVillager.ITradeList)new VillagerTradeLists.GiveItemForEmeralds(new EntityVillager.PriceInfo(1, 4), items.grafterProven.getItemStack(), new EntityVillager.PriceInfo(1, 1)), (EntityVillager.ITradeList)new VillagerArboristTrades.GivePollenForEmeralds(new EntityVillager.PriceInfo(2, 3), new EntityVillager.PriceInfo(1, 1), EnumGermlingType.POLLEN, 6) });
            arboristCareer.addTrade(3, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new VillagerArboristTrades.GiveLogsForEmeralds(new EntityVillager.PriceInfo(2, 5), new EntityVillager.PriceInfo(6, 18)), (EntityVillager.ITradeList)new VillagerArboristTrades.GiveLogsForEmeralds(new EntityVillager.PriceInfo(2, 5), new EntityVillager.PriceInfo(6, 18)) });
            arboristCareer.addTrade(4, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new VillagerArboristTrades.GivePollenForEmeralds(new EntityVillager.PriceInfo(5, 20), new EntityVillager.PriceInfo(1, 1), EnumGermlingType.POLLEN, 10), (EntityVillager.ITradeList)new VillagerArboristTrades.GivePollenForEmeralds(new EntityVillager.PriceInfo(5, 20), new EntityVillager.PriceInfo(1, 1), EnumGermlingType.SAPLING, 10) });
        }
        final File configFile = new File(Forestry.instance.getConfigFolder(), "arboriculture.cfg");
        LocalizedConfiguration config = new LocalizedConfiguration(configFile, "1.0.0");
        if (!Objects.equals(config.getLoadedConfigVersion(), config.getDefinedConfigVersion())) {
            final boolean deleted = configFile.delete();
            if (deleted) {
                config = new LocalizedConfiguration(configFile, "1.0.0");
            }
        }
        TreeConfig.parse(config);
        config.save();
    }
    
    @Override
    public void registerCrates() {
        final ICrateRegistry crateRegistry = StorageManager.crateRegistry;
        crateRegistry.registerCrate(ItemFruit.EnumFruit.CHERRY.getStack());
        crateRegistry.registerCrate(ItemFruit.EnumFruit.WALNUT.getStack());
        crateRegistry.registerCrate(ItemFruit.EnumFruit.CHESTNUT.getStack());
        crateRegistry.registerCrate(ItemFruit.EnumFruit.LEMON.getStack());
        crateRegistry.registerCrate(ItemFruit.EnumFruit.PLUM.getStack());
        crateRegistry.registerCrate(ItemFruit.EnumFruit.PAPAYA.getStack());
        crateRegistry.registerCrate(ItemFruit.EnumFruit.DATES.getStack());
    }
    
    @Override
    public void registerRecipes() {
        final ItemRegistryCore coreItems = ModuleCore.getItems();
        final BlockRegistryArboriculture blocks = getBlocks();
        final ItemRegistryArboriculture items = getItems();
        for (final BlockArbLog log : blocks.logs) {
            final ItemStack logInput = new ItemStack((Block)log, 1, 32767);
            final ItemStack coalOutput = new ItemStack(Items.field_151044_h, 1, 1);
            RecipeUtil.addSmelting(logInput, coalOutput, 0.15f);
        }
        final List<IWoodType> allWoodTypes = new ArrayList<IWoodType>();
        Collections.addAll(allWoodTypes, EnumForestryWoodType.VALUES);
        Collections.addAll(allWoodTypes, EnumVanillaWoodType.VALUES);
        for (final IWoodType woodType : allWoodTypes) {
            final ItemStack planks = TreeManager.woodAccess.getStack(woodType, WoodBlockKind.PLANKS, false);
            final ItemStack logs = TreeManager.woodAccess.getStack(woodType, WoodBlockKind.LOG, false);
            final ItemStack slabs = TreeManager.woodAccess.getStack(woodType, WoodBlockKind.SLAB, false);
            final ItemStack fences = TreeManager.woodAccess.getStack(woodType, WoodBlockKind.FENCE, false);
            final ItemStack fenceGates = TreeManager.woodAccess.getStack(woodType, WoodBlockKind.FENCE_GATE, false);
            final ItemStack stairs = TreeManager.woodAccess.getStack(woodType, WoodBlockKind.STAIRS, false);
            final ItemStack doors = TreeManager.woodAccess.getStack(woodType, WoodBlockKind.DOOR, false);
            final ItemStack fireproofPlanks = TreeManager.woodAccess.getStack(woodType, WoodBlockKind.PLANKS, true);
            final ItemStack fireproofLogs = TreeManager.woodAccess.getStack(woodType, WoodBlockKind.LOG, true);
            final ItemStack fireproofSlabs = TreeManager.woodAccess.getStack(woodType, WoodBlockKind.SLAB, true);
            final ItemStack fireproofFences = TreeManager.woodAccess.getStack(woodType, WoodBlockKind.FENCE, true);
            final ItemStack fireproofFenceGates = TreeManager.woodAccess.getStack(woodType, WoodBlockKind.FENCE_GATE, true);
            final ItemStack fireproofStairs = TreeManager.woodAccess.getStack(woodType, WoodBlockKind.STAIRS, true);
            if (woodType instanceof EnumForestryWoodType) {
                planks.func_190920_e(4);
                logs.func_190920_e(1);
                RecipeUtil.addShapelessRecipe("planks_" + woodType.func_176610_l(), planks.func_77946_l(), logs.func_77946_l());
                slabs.func_190920_e(6);
                planks.func_190920_e(1);
                RecipeUtil.addRecipe("slabs_" + woodType.func_176610_l(), slabs.func_77946_l(), "###", '#', planks.func_77946_l());
                fences.func_190920_e(3);
                planks.func_190920_e(1);
                RecipeUtil.addRecipe("fences_" + woodType.func_176610_l(), fences.func_77946_l(), "#X#", "#X#", '#', planks.func_77946_l(), 'X', "stickWood");
                fenceGates.func_190920_e(1);
                planks.func_190920_e(1);
                RecipeUtil.addRecipe("fence_gates_" + woodType.func_176610_l(), fenceGates.func_77946_l(), "X#X", "X#X", '#', planks.func_77946_l(), 'X', "stickWood");
                stairs.func_190920_e(4);
                planks.func_190920_e(1);
                RecipeUtil.addRecipe("stairs_" + woodType.func_176610_l(), stairs.func_77946_l(), "#  ", "## ", "###", '#', planks.func_77946_l());
                doors.func_190920_e(3);
                planks.func_190920_e(1);
                RecipeUtil.addRecipe("doors_" + woodType.func_176610_l(), doors.func_77946_l(), "## ", "## ", "## ", '#', planks.func_77946_l());
            }
            fireproofPlanks.func_190920_e(4);
            fireproofLogs.func_190920_e(1);
            RecipeUtil.addShapelessRecipe("fireproof_planks_" + woodType.func_176610_l(), fireproofPlanks.func_77946_l(), fireproofLogs.func_77946_l());
            fireproofSlabs.func_190920_e(6);
            fireproofPlanks.func_190920_e(1);
            RecipeUtil.addRecipe("fireproof_slabs_" + woodType.func_176610_l(), fireproofSlabs.func_77946_l(), "###", '#', fireproofPlanks.func_77946_l());
            fireproofFences.func_190920_e(3);
            fireproofPlanks.func_190920_e(1);
            RecipeUtil.addRecipe("fireproof_fences_" + woodType.func_176610_l(), fireproofFences.func_77946_l(), "#X#", "#X#", '#', fireproofPlanks.func_77946_l(), 'X', "stickWood");
            fireproofFenceGates.func_190920_e(1);
            fireproofPlanks.func_190920_e(1);
            RecipeUtil.addRecipe("fireproof_fence_gates_" + woodType.func_176610_l(), fireproofFenceGates.func_77946_l(), "X#X", "X#X", '#', fireproofPlanks.func_77946_l(), 'X', "stickWood");
            fireproofStairs.func_190920_e(4);
            fireproofPlanks.func_190920_e(1);
            RecipeUtil.addRecipe("fireproof_stairs_" + woodType.func_176610_l(), fireproofStairs.func_77946_l(), "#  ", "## ", "###", '#', fireproofPlanks.func_77946_l());
            doors.func_190920_e(3);
            fireproofPlanks.func_190920_e(1);
            RecipeUtil.addRecipe("fireproof_doors_" + woodType.func_176610_l(), doors.func_77946_l(), "## ", "## ", "## ", '#', fireproofPlanks.func_77946_l());
            if (ModuleHelper.allEnabled("factory", "apiculture")) {
                logs.func_190920_e(1);
                fireproofLogs.func_190920_e(1);
                final FluidStack liquidGlass = Fluids.GLASS.getFluid(500);
                if (liquidGlass == null) {
                    continue;
                }
                RecipeManagers.fabricatorManager.addRecipe(ItemStack.field_190927_a, liquidGlass, fireproofLogs.func_77946_l(), new Object[] { " # ", "#X#", " # ", '#', coreItems.refractoryWax, 'X', logs.func_77946_l() });
                planks.func_190920_e(1);
                fireproofPlanks.func_190920_e(5);
                RecipeManagers.fabricatorManager.addRecipe(ItemStack.field_190927_a, liquidGlass, fireproofPlanks.func_77946_l(), new Object[] { "X#X", "#X#", "X#X", '#', coreItems.refractoryWax, 'X', planks.func_77946_l() });
            }
        }
        if (ModuleHelper.isEnabled("factory")) {
            final int seedOilMultiplier = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.seed");
            final int juiceMultiplier = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.apple");
            final int mulchMultiplier = ForestryAPI.activeMode.getIntegerSetting("squeezer.mulch.apple");
            final ItemStack mulch = new ItemStack((Item)coreItems.mulch);
            final Fluid seedOil = Fluids.SEED_OIL.getFluid();
            if (seedOil != null) {
                RecipeManagers.squeezerManager.addRecipe(20, ItemFruit.EnumFruit.CHERRY.getStack(), new FluidStack(seedOil, 5 * seedOilMultiplier), mulch, 5);
                RecipeManagers.squeezerManager.addRecipe(60, ItemFruit.EnumFruit.WALNUT.getStack(), new FluidStack(seedOil, 18 * seedOilMultiplier), mulch, 5);
                RecipeManagers.squeezerManager.addRecipe(70, ItemFruit.EnumFruit.CHESTNUT.getStack(), new FluidStack(seedOil, 22 * seedOilMultiplier), mulch, 2);
            }
            final Fluid juice = Fluids.JUICE.getFluid();
            if (juice != null) {
                RecipeManagers.squeezerManager.addRecipe(10, ItemFruit.EnumFruit.LEMON.getStack(), new FluidStack(juice, juiceMultiplier * 2), mulch, (int)Math.floor(mulchMultiplier * 0.5f));
                RecipeManagers.squeezerManager.addRecipe(10, ItemFruit.EnumFruit.PLUM.getStack(), new FluidStack(juice, (int)Math.floor(juiceMultiplier * 0.5f)), mulch, mulchMultiplier * 3);
                RecipeManagers.squeezerManager.addRecipe(10, ItemFruit.EnumFruit.PAPAYA.getStack(), new FluidStack(juice, juiceMultiplier * 3), mulch, (int)Math.floor(mulchMultiplier * 0.5f));
                RecipeManagers.squeezerManager.addRecipe(10, ItemFruit.EnumFruit.DATES.getStack(), new FluidStack(juice, (int)Math.floor(juiceMultiplier * 0.25)), mulch, mulchMultiplier);
            }
            RecipeUtil.addFermenterRecipes(new ItemStack((Item)items.sapling, 1, 32767), ForestryAPI.activeMode.getIntegerSetting("fermenter.yield.sapling"), Fluids.BIOMASS);
        }
        RecipeUtil.addRecipe("grafter", items.grafter.getItemStack(), "  B", " # ", "#  ", 'B', "ingotBronze", '#', "stickWood");
        RecipeUtil.addRecipe("tree_chest", blocks.treeChest, " # ", "XYX", "XXX", '#', "blockGlass", 'X', "treeSapling", 'Y', "chestWood");
    }
    
    private static void registerAlleles() {
        TreeBranchDefinition.registerAlleles();
        AlleleLeafEffects.registerAlleles();
    }
    
    private static void registerErsatzGenomes() {
        TreeManager.treeRoot.registerTranslator(Blocks.field_150362_t, (IIndividualTranslator<IIndividual, Object>)new IBlockTranslator<ITree>() {
            @Nullable
            @Override
            public ITree getIndividualFromObject(final IBlockState blockState) {
                if (!(boolean)blockState.func_177229_b((IProperty)BlockLeaves.field_176237_a)) {
                    return null;
                }
                switch ((BlockPlanks.EnumType)blockState.func_177229_b((IProperty)BlockOldLeaf.field_176239_P)) {
                    case OAK: {
                        return TreeDefinition.Oak.getIndividual();
                    }
                    case SPRUCE: {
                        return TreeDefinition.Spruce.getIndividual();
                    }
                    case BIRCH: {
                        return TreeDefinition.Birch.getIndividual();
                    }
                    case JUNGLE: {
                        return TreeDefinition.Jungle.getIndividual();
                    }
                    default: {
                        return null;
                    }
                }
            }
        });
        TreeManager.treeRoot.registerTranslator(Blocks.field_150361_u, (IIndividualTranslator<IIndividual, Object>)new IBlockTranslator<ITree>() {
            @Nullable
            @Override
            public ITree getIndividualFromObject(final IBlockState blockState) {
                if (!(boolean)blockState.func_177229_b((IProperty)BlockLeaves.field_176237_a)) {
                    return null;
                }
                switch ((BlockPlanks.EnumType)blockState.func_177229_b((IProperty)BlockNewLeaf.field_176240_P)) {
                    case ACACIA: {
                        return TreeDefinition.AcaciaVanilla.getIndividual();
                    }
                    case DARK_OAK: {
                        return TreeDefinition.DarkOak.getIndividual();
                    }
                    default: {
                        return null;
                    }
                }
            }
        });
        TreeManager.treeRoot.registerTranslator(Item.func_150898_a(Blocks.field_150345_g), (IIndividualTranslator<IIndividual, Object>)new IItemTranslator<ITree>() {
            @Nullable
            @Override
            public ITree getIndividualFromObject(final ItemStack itemStack) {
                switch (itemStack.func_77960_j()) {
                    case 0: {
                        return TreeDefinition.Oak.getIndividual();
                    }
                    case 1: {
                        return TreeDefinition.Spruce.getIndividual();
                    }
                    case 2: {
                        return TreeDefinition.Birch.getIndividual();
                    }
                    case 3: {
                        return TreeDefinition.Jungle.getIndividual();
                    }
                    case 4: {
                        return TreeDefinition.AcaciaVanilla.getIndividual();
                    }
                    case 5: {
                        return TreeDefinition.DarkOak.getIndividual();
                    }
                    default: {
                        return null;
                    }
                }
            }
        });
        for (final BlockDefaultLeaves leaves : getBlocks().leavesDefault) {
            TreeManager.treeRoot.registerTranslator((Object)leaves, blockState -> {
                final TreeDefinition treeDefinition = leaves.getTreeDefinition(blockState);
                if (treeDefinition != null) {
                    return treeDefinition.getIndividual();
                }
                else {
                    return null;
                }
            });
        }
    }
    
    @Override
    public IPacketRegistry getPacketRegistry() {
        return new PacketRegistryArboriculture();
    }
    
    @Override
    public boolean processIMCMessage(final FMLInterModComms.IMCMessage message) {
        if (message.key.equals("add-fence-block") && message.isStringMessage()) {
            final Block block = (Block)ForgeRegistries.BLOCKS.getValue(new ResourceLocation(message.getStringValue()));
            if (block != null) {
                ModuleArboriculture.validFences.add(block);
            }
            else {
                IMCUtil.logInvalidIMCMessage(message);
            }
            return true;
        }
        if (message.key.equals("blacklist-trees-dimension")) {
            final String treeUID = message.getNBTValue().func_74779_i("treeUID");
            final int[] func_74759_k;
            final int[] dims = func_74759_k = message.getNBTValue().func_74759_k("dimensions");
            for (final int dim : func_74759_k) {
                TreeConfig.blacklistTreeDim(treeUID, dim);
            }
            return true;
        }
        return false;
    }
    
    @Override
    public void getHiddenItems(final List<ItemStack> hiddenItems) {
        hiddenItems.add(new ItemStack((Block)getBlocks().saplingGE));
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void registerSprites(final TextureStitchEvent.Pre event) {
        TextureLeaves.registerAllSprites();
        WoodTextureManager.parseFile();
        for (final IAlleleFruit alleleFruit : AlleleFruits.getFruitAlleles()) {
            alleleFruit.getProvider().registerSprites();
        }
        final List<ResourceLocation> textures = new ArrayList<ResourceLocation>();
        for (final IWoodType type : TreeManager.woodAccess.getRegisteredWoodTypes()) {
            textures.add(new ResourceLocation(type.getHeartTexture()));
            textures.add(new ResourceLocation(type.getBarkTexture()));
            textures.add(new ResourceLocation(type.getDoorLowerTexture()));
            textures.add(new ResourceLocation(type.getDoorUpperTexture()));
            textures.add(new ResourceLocation(type.getPlankTexture()));
            for (final WoodBlockKind kind : WoodBlockKind.values()) {
                for (final Map.Entry<String, String> loc : WoodTextureManager.getTextures(type, kind).entrySet()) {
                    textures.add(new ResourceLocation((String)loc.getValue()));
                }
            }
        }
        for (final ResourceLocation loc2 : textures) {
            TextureManagerForestry.registerSprite(loc2);
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void onModelBake(final ModelBakeEvent event) {
        ((ProxyArboricultureClient)ModuleArboriculture.proxy).onModelBake(event);
    }
    
    @Override
    public void populateChunkRetroGen(final World world, final Random rand, final int chunkX, final int chunkZ) {
        if (TreeConfig.getSpawnRarity(null) > 0.0f) {
            TreeDecorator.decorateTrees(world, rand, chunkX, chunkZ);
        }
    }
    
    @SubscribeEvent
    public void onHarvestDropsEvent(final BlockEvent.HarvestDropsEvent event) {
        final IBlockState state = event.getState();
        final Block block = state.func_177230_c();
        if (block instanceof BlockLeaves && !(block instanceof BlockForestryLeaves)) {
            final EntityPlayer player = event.getHarvester();
            if (player != null) {
                final ItemStack harvestingTool = player.func_184614_ca();
                if (harvestingTool.func_77973_b() instanceof IToolGrafter) {
                    if (event.getDrops().isEmpty()) {
                        final World world = event.getWorld();
                        final Item itemDropped = block.func_180660_a(state, world.field_73012_v, 3);
                        if (itemDropped != Items.field_190931_a) {
                            event.getDrops().add(new ItemStack(itemDropped, 1, block.func_180651_a(state)));
                        }
                    }
                    harvestingTool.func_77972_a(1, (EntityLivingBase)player);
                    if (harvestingTool.func_190926_b()) {
                        ForgeEventFactory.onPlayerDestroyItem(player, harvestingTool, EnumHand.MAIN_HAND);
                    }
                }
            }
        }
    }
    
    static {
        ModuleArboriculture.treekeepingMode = "NORMAL";
        validFences = new ArrayList<Block>();
    }
}
