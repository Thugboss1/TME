// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import net.minecraft.world.biome.Biome;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import forestry.core.entities.ParticleSnow;
import net.minecraftforge.client.event.TextureStitchEvent;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTUtil;
import forestry.core.utils.IMCUtil;
import forestry.apiculture.blocks.BlockCandle;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraft.util.math.BlockPos;
import forestry.apiculture.worldgen.HiveDecorator;
import net.minecraft.world.DimensionType;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.world.gen.IChunkGenerator;
import forestry.core.ISaveEventHandler;
import forestry.apiculture.genetics.alleles.AlleleEffects;
import forestry.apiculture.genetics.BeeBranchDefinition;
import forestry.api.genetics.IClassification;
import forestry.api.apiculture.hives.IHiveDescription;
import forestry.apiculture.worldgen.HiveDescription;
import java.util.Set;
import net.minecraft.world.storage.loot.LootTableList;
import forestry.apiculture.genetics.IBeeDefinition;
import forestry.apiculture.genetics.HiveDrop;
import forestry.api.apiculture.IHiveDrop;
import forestry.api.apiculture.hives.IHiveRegistry;
import forestry.food.items.ItemRegistryFood;
import forestry.apiculture.blocks.BlockHoneyComb;
import forestry.core.items.ItemRegistryFluids;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraft.potion.PotionUtils;
import net.minecraft.init.PotionTypes;
import java.util.Map;
import com.google.common.collect.ImmutableMap;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.util.NonNullList;
import forestry.api.recipes.RecipeManagers;
import forestry.core.fluids.Fluids;
import forestry.core.items.EnumElectronTube;
import forestry.apiculture.blocks.BlockAlvearyType;
import forestry.apiculture.items.EnumPropolis;
import forestry.food.ModuleFood;
import forestry.core.recipes.RecipeUtil;
import forestry.core.ModuleFluids;
import forestry.api.storage.ICrateRegistry;
import forestry.core.items.ItemRegistryCore;
import forestry.apiculture.items.EnumHoneyComb;
import forestry.apiculture.items.EnumPollenCluster;
import forestry.api.storage.StorageManager;
import forestry.apiculture.network.PacketRegistryApiculture;
import forestry.core.network.IPacketRegistry;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockFlowerPot;
import net.minecraft.block.BlockFlower;
import net.minecraft.init.Blocks;
import forestry.api.genetics.IFlowerAcceptableRule;
import net.minecraftforge.registries.IForgeRegistry;
import java.util.List;
import forestry.core.utils.VillagerTradeLists;
import net.minecraft.init.Items;
import net.minecraft.entity.passive.EntityVillager;
import forestry.api.apiculture.EnumBeeType;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import forestry.apiculture.entities.EntityMinecartApiary;
import net.minecraft.entity.Entity;
import forestry.core.utils.EntityUtil;
import forestry.apiculture.entities.EntityMinecartBeehouse;
import net.minecraft.util.ResourceLocation;
import forestry.apiculture.tiles.TileCandle;
import forestry.apiculture.multiblock.TileAlvearySieve;
import forestry.apiculture.multiblock.TileAlvearyStabiliser;
import forestry.apiculture.multiblock.TileAlvearyHygroregulator;
import forestry.apiculture.multiblock.TileAlvearyFan;
import forestry.apiculture.multiblock.TileAlvearyHeater;
import forestry.apiculture.multiblock.TileAlvearySwarmer;
import forestry.apiculture.tiles.TileHive;
import net.minecraft.tileentity.TileEntity;
import forestry.core.tiles.TileUtil;
import forestry.apiculture.multiblock.TileAlvearyPlain;
import forestry.core.config.Constants;
import forestry.core.utils.Log;
import forestry.api.apiculture.IBeekeepingMode;
import java.util.Objects;
import forestry.core.config.LocalizedConfiguration;
import java.io.File;
import forestry.Forestry;
import forestry.apiculture.trigger.ApicultureTriggers;
import forestry.modules.ModuleHelper;
import forestry.core.commands.SubCommand;
import forestry.apiculture.commands.CommandBee;
import forestry.core.ModuleCore;
import forestry.core.config.Config;
import net.minecraftforge.common.MinecraftForge;
import forestry.apiculture.genetics.BeeDefinition;
import net.minecraftforge.common.capabilities.Capability;
import forestry.apiculture.capabilities.ArmorApiarist;
import forestry.core.capabilities.NullStorage;
import forestry.api.apiculture.IArmorApiarist;
import net.minecraftforge.common.capabilities.CapabilityManager;
import forestry.apiculture.genetics.BeekeepingMode;
import forestry.api.genetics.ISpeciesRoot;
import forestry.api.genetics.AlleleManager;
import forestry.apiculture.genetics.BeeRoot;
import forestry.apiculture.genetics.JubilanceFactory;
import forestry.apiculture.genetics.BeeMutationFactory;
import forestry.apiculture.genetics.BeeFactory;
import forestry.api.apiculture.BeeManager;
import forestry.api.apiculture.IBeeGenome;
import java.util.ArrayList;
import forestry.api.apiculture.FlowerManager;
import forestry.apiculture.flowers.FlowerRegistry;
import forestry.apiculture.worldgen.HiveGenHelper;
import forestry.api.apiculture.hives.HiveManager;
import com.google.common.base.Preconditions;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import forestry.apiculture.worldgen.HiveRegistry;
import forestry.apiculture.blocks.BlockRegistryApiculture;
import forestry.apiculture.items.ItemRegistryApiculture;
import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.api.modules.ForestryModule;
import forestry.modules.BlankForestryModule;

@ForestryModule(containerID = "forestry", moduleID = "apiculture", name = "Apiculture", author = "SirSengir", url = "http://forestry.sengir.net/", unlocalizedDescription = "for.module.apiculture.description", lootTable = "apiculture")
public class ModuleApiculture extends BlankForestryModule
{
    private static final String CONFIG_CATEGORY = "apiculture";
    private static float secondPrincessChance;
    @SideOnly(Side.CLIENT)
    @Nullable
    private static TextureAtlasSprite beeSprite;
    @Nullable
    private static ItemRegistryApiculture items;
    @Nullable
    private static BlockRegistryApiculture blocks;
    @Nullable
    private static HiveRegistry hiveRegistry;
    public static String beekeepingMode;
    public static int ticksPerBeeWorkCycle;
    public static boolean hivesDamageOnPeaceful;
    public static boolean hivesDamageUnderwater;
    public static boolean hivesDamageOnlyPlayers;
    public static boolean hiveDamageOnAttack;
    public static boolean doSelfPollination;
    public static int maxFlowersSpawnedPerHive;
    @Nullable
    public static VillagerRegistry.VillagerProfession villagerApiarist;
    
    public static ItemRegistryApiculture getItems() {
        Preconditions.checkNotNull((Object)ModuleApiculture.items);
        return ModuleApiculture.items;
    }
    
    public static BlockRegistryApiculture getBlocks() {
        Preconditions.checkNotNull((Object)ModuleApiculture.blocks);
        return ModuleApiculture.blocks;
    }
    
    public static HiveRegistry getHiveRegistry() {
        Preconditions.checkNotNull((Object)ModuleApiculture.hiveRegistry);
        return ModuleApiculture.hiveRegistry;
    }
    
    @SideOnly(Side.CLIENT)
    public static TextureAtlasSprite getBeeSprite() {
        Preconditions.checkNotNull((Object)ModuleApiculture.beeSprite, (Object)"Bee sprite has not been registered");
        return ModuleApiculture.beeSprite;
    }
    
    @Override
    public void setupAPI() {
        HiveManager.hiveRegistry = (ModuleApiculture.hiveRegistry = new HiveRegistry());
        HiveManager.genHelper = new HiveGenHelper();
        FlowerManager.flowerRegistry = new FlowerRegistry();
        BeeManager.commonVillageBees = new ArrayList<IBeeGenome>();
        BeeManager.uncommonVillageBees = new ArrayList<IBeeGenome>();
        BeeManager.beeFactory = new BeeFactory();
        BeeManager.beeMutationFactory = new BeeMutationFactory();
        BeeManager.jubilanceFactory = new JubilanceFactory();
        BeeManager.armorApiaristHelper = new ArmorApiaristHelper();
        BeeManager.beeRoot = new BeeRoot();
        AlleleManager.alleleRegistry.registerSpeciesRoot(BeeManager.beeRoot);
        BeeManager.beeRoot.registerBeekeepingMode(BeekeepingMode.easy);
        BeeManager.beeRoot.registerBeekeepingMode(BeekeepingMode.normal);
        BeeManager.beeRoot.registerBeekeepingMode(BeekeepingMode.hard);
        BeeManager.beeRoot.registerBeekeepingMode(BeekeepingMode.hardcore);
        BeeManager.beeRoot.registerBeekeepingMode(BeekeepingMode.insane);
        CapabilityManager.INSTANCE.register((Class)IArmorApiarist.class, (Capability.IStorage)new NullStorage(), () -> ArmorApiarist.INSTANCE);
    }
    
    @Override
    public void registerItemsAndBlocks() {
        ModuleApiculture.items = new ItemRegistryApiculture();
        ModuleApiculture.blocks = new BlockRegistryApiculture();
    }
    
    @Override
    public void preInit() {
        BeeDefinition.preInit();
        MinecraftForge.EVENT_BUS.register((Object)this);
        if (Config.enableVillagers) {
            VillageCreationApiculture.registerVillageComponents();
        }
        ModuleCore.rootCommand.addChildCommand(new CommandBee());
        if (ModuleHelper.isEnabled("sorting")) {
            ApicultureFilterRuleType.init();
            ApicultureFilterRule.init();
        }
    }
    
    @Override
    public void registerTriggers() {
        ApicultureTriggers.initialize();
    }
    
    @Override
    public void doInit() {
        final File configFile = new File(Forestry.instance.getConfigFolder(), "apiculture.cfg");
        LocalizedConfiguration config = new LocalizedConfiguration(configFile, "3.0.0");
        if (!Objects.equals(config.getLoadedConfigVersion(), config.getDefinedConfigVersion())) {
            final boolean deleted = configFile.delete();
            if (deleted) {
                config = new LocalizedConfiguration(configFile, "3.0.0");
            }
        }
        this.initFlowerRegistry();
        final List<IBeekeepingMode> beekeepingModes = BeeManager.beeRoot.getBeekeepingModes();
        final String[] validBeekeepingModeNames = new String[beekeepingModes.size()];
        for (int i = 0; i < beekeepingModes.size(); ++i) {
            validBeekeepingModeNames[i] = beekeepingModes.get(i).getName();
        }
        ModuleApiculture.beekeepingMode = config.getStringLocalized("beekeeping", "mode", "NORMAL", validBeekeepingModeNames);
        Log.debug("Beekeeping mode read from config: " + ModuleApiculture.beekeepingMode, new Object[0]);
        ModuleApiculture.secondPrincessChance = config.getFloatLocalized("beekeeping", "second.princess", ModuleApiculture.secondPrincessChance, 0.0f, 100.0f);
        ModuleApiculture.maxFlowersSpawnedPerHive = config.getIntLocalized("beekeeping", "flowers.spawn", 20, 0, 1000);
        final String[] blacklist = config.getStringListLocalized("species", "blacklist", Constants.EMPTY_STRINGS);
        parseBeeBlacklist(blacklist);
        ModuleApiculture.ticksPerBeeWorkCycle = config.getIntLocalized("beekeeping", "ticks.work", 550, 250, 850);
        ModuleApiculture.hivesDamageOnPeaceful = config.getBooleanLocalized("beekeeping.hivedamage", "peaceful", ModuleApiculture.hivesDamageOnPeaceful);
        ModuleApiculture.hivesDamageUnderwater = config.getBooleanLocalized("beekeeping.hivedamage", "underwater", ModuleApiculture.hivesDamageUnderwater);
        ModuleApiculture.hivesDamageOnlyPlayers = config.getBooleanLocalized("beekeeping.hivedamage", "onlyPlayers", ModuleApiculture.hivesDamageOnlyPlayers);
        ModuleApiculture.hiveDamageOnAttack = config.getBooleanLocalized("beekeeping.hivedamage", "onlyAfterAttack", ModuleApiculture.hiveDamageOnAttack);
        ModuleApiculture.doSelfPollination = config.getBooleanLocalized("beekeeping", "self.pollination", false);
        config.save();
        createAlleles();
        BeeDefinition.initBees();
        createHives();
        registerBeehiveDrops();
        final ItemRegistryApiculture items = getItems();
        final BlockRegistryApiculture blocks = getBlocks();
        BeeManager.inducers.put(items.royalJelly.getItemStack(), 10);
        TileUtil.registerTile(TileAlvearyPlain.class, "alveary_plain");
        TileUtil.registerTile(TileHive.class, "hive_wild");
        TileUtil.registerTile(TileAlvearySwarmer.class, "alveary_swarmer");
        TileUtil.registerTile(TileAlvearyHeater.class, "alveary_heater");
        TileUtil.registerTile(TileAlvearyFan.class, "alveary_fan");
        TileUtil.registerTile(TileAlvearyHygroregulator.class, "alveary_hygro");
        TileUtil.registerTile(TileAlvearyStabiliser.class, "alveary_stabiliser");
        TileUtil.registerTile(TileAlvearySieve.class, "alveary_sieve");
        TileUtil.registerTile(TileCandle.class, "candle");
        final ResourceLocation beeHouseCartResource = new ResourceLocation("forestry", "cart.beehouse");
        EntityUtil.registerEntity(beeHouseCartResource, (Class<? extends Entity>)EntityMinecartBeehouse.class, "cart.beehouse", 1, 0, 16777215, 256, 3, true);
        final ResourceLocation apiaryCartResource = new ResourceLocation("forestry", "cart.apiary");
        EntityUtil.registerEntity(apiaryCartResource, (Class<? extends Entity>)EntityMinecartApiary.class, "cart.apiary", 2, 0, 16777215, 256, 3, true);
        BeeManager.commonVillageBees.add(BeeDefinition.FOREST.getGenome());
        BeeManager.commonVillageBees.add(BeeDefinition.MEADOWS.getGenome());
        BeeManager.commonVillageBees.add(BeeDefinition.MODEST.getGenome());
        BeeManager.commonVillageBees.add(BeeDefinition.MARSHY.getGenome());
        BeeManager.commonVillageBees.add(BeeDefinition.WINTRY.getGenome());
        BeeManager.commonVillageBees.add(BeeDefinition.TROPICAL.getGenome());
        BeeManager.uncommonVillageBees.add(BeeDefinition.FOREST.getRainResist().getGenome());
        BeeManager.uncommonVillageBees.add(BeeDefinition.COMMON.getGenome());
        BeeManager.uncommonVillageBees.add(BeeDefinition.VALIANT.getGenome());
        if (Config.enableVillagers) {
            final VillageCreationApiculture villageHandler = new VillageCreationApiculture();
            final VillagerRegistry villagerRegistry = VillagerRegistry.instance();
            villagerRegistry.registerVillageCreationHandler((VillagerRegistry.IVillageCreationHandler)villageHandler);
            ModuleApiculture.villagerApiarist = new VillagerRegistry.VillagerProfession("forestry:apiarist", "forestry:textures/entity/beekeeper.png", "forestry:textures/entity/zombie_beekeeper.png");
            final IForgeRegistry<VillagerRegistry.VillagerProfession> villagerProfessions = (IForgeRegistry<VillagerRegistry.VillagerProfession>)ForgeRegistries.VILLAGER_PROFESSIONS;
            villagerProfessions.register((IForgeRegistryEntry)ModuleApiculture.villagerApiarist);
            final ItemStack wildcardPrincess = new ItemStack((Item)items.beePrincessGE, 1);
            final ItemStack wildcardDrone = new ItemStack((Item)items.beeDroneGE, 1);
            final ItemStack apiary = new ItemStack((Block)blocks.apiary);
            final ItemStack provenFrames = items.frameProven.getItemStack();
            final ItemStack monasticDrone = BeeDefinition.MONASTIC.getMemberStack(EnumBeeType.DRONE);
            final ItemStack endDrone = BeeDefinition.ENDED.getMemberStack(EnumBeeType.DRONE);
            final ItemStack propolis = new ItemStack((Item)items.propolis, 1);
            final VillagerRegistry.VillagerCareer apiaristCareer = new VillagerRegistry.VillagerCareer(ModuleApiculture.villagerApiarist, "apiarist");
            apiaristCareer.addTrade(1, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new VillagerApiaristTrades.GiveRandomCombsForItems(items.beeComb, new ItemStack(Items.field_151015_O), new EntityVillager.PriceInfo(8, 12), new EntityVillager.PriceInfo(2, 4)), (EntityVillager.ITradeList)new VillagerApiaristTrades.GiveRandomCombsForItems(items.beeComb, new ItemStack(Items.field_151172_bF), new EntityVillager.PriceInfo(8, 12), new EntityVillager.PriceInfo(2, 4)), (EntityVillager.ITradeList)new VillagerApiaristTrades.GiveRandomCombsForItems(items.beeComb, new ItemStack(Items.field_151174_bG), new EntityVillager.PriceInfo(8, 12), new EntityVillager.PriceInfo(2, 4)) });
            apiaristCareer.addTrade(2, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new VillagerTradeLists.GiveItemForEmeralds(new EntityVillager.PriceInfo(1, 4), new ItemStack((Item)items.smoker), null), (EntityVillager.ITradeList)new VillagerTradeLists.GiveItemForLogsAndEmeralds(apiary, new EntityVillager.PriceInfo(1, 1), new EntityVillager.PriceInfo(16, 32), new EntityVillager.PriceInfo(1, 2)), (EntityVillager.ITradeList)new VillagerApiaristTrades.GiveRandomHiveDroneForItems(propolis, null, wildcardDrone, new EntityVillager.PriceInfo(2, 4)) });
            apiaristCareer.addTrade(3, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new VillagerTradeLists.GiveEmeraldForItems(wildcardPrincess, null), (EntityVillager.ITradeList)new VillagerTradeLists.GiveItemForEmeralds(new EntityVillager.PriceInfo(1, 2), provenFrames, new EntityVillager.PriceInfo(1, 6)) });
            apiaristCareer.addTrade(4, new EntityVillager.ITradeList[] { (EntityVillager.ITradeList)new VillagerTradeLists.GiveItemForItemAndEmerald(wildcardPrincess, null, new EntityVillager.PriceInfo(10, 64), monasticDrone, null), (EntityVillager.ITradeList)new VillagerTradeLists.GiveItemForTwoItems(wildcardPrincess, null, new ItemStack(Items.field_151061_bv), new EntityVillager.PriceInfo(12, 16), endDrone, null) });
        }
        blocks.apiary.init();
        blocks.beeHouse.init();
        blocks.beeChest.init();
    }
    
    @Override
    public void postInit() {
        registerDungeonLoot();
    }
    
    private void initFlowerRegistry() {
        final FlowerRegistry flowerRegistry = (FlowerRegistry)FlowerManager.flowerRegistry;
        flowerRegistry.registerAcceptableFlowerRule(new EndFlowerAcceptableRule(), "flowersEnd");
        flowerRegistry.registerAcceptableFlower(Blocks.field_150380_bt, "flowersEnd");
        flowerRegistry.registerAcceptableFlower(Blocks.field_185765_cR, "flowersEnd");
        flowerRegistry.registerAcceptableFlower(Blocks.field_185766_cS, "flowersEnd");
        flowerRegistry.registerAcceptableFlower(Blocks.field_150395_bd, "flowersJungle");
        flowerRegistry.registerAcceptableFlower((Block)Blocks.field_150329_H, "flowersJungle");
        flowerRegistry.registerAcceptableFlower(Blocks.field_150464_aj, "flowersWheat");
        flowerRegistry.registerAcceptableFlower(Blocks.field_150393_bb, "flowersGourd");
        flowerRegistry.registerAcceptableFlower(Blocks.field_150394_bc, "flowersGourd");
        flowerRegistry.registerAcceptableFlower(Blocks.field_150388_bm, "flowersNether");
        flowerRegistry.registerAcceptableFlower((Block)Blocks.field_150434_aF, "flowersCacti");
        for (final BlockFlower.EnumFlowerType flowerType : BlockFlower.EnumFlowerType.values()) {
            Label_0334: {
                IBlockState blockState = null;
                switch (flowerType.func_176964_a()) {
                    case RED: {
                        blockState = Blocks.field_150328_O.func_176223_P().func_177226_a(Blocks.field_150328_O.func_176494_l(), (Comparable)flowerType);
                        break;
                    }
                    case YELLOW: {
                        blockState = Blocks.field_150327_N.func_176223_P().func_177226_a(Blocks.field_150327_N.func_176494_l(), (Comparable)flowerType);
                        break;
                    }
                    default: {
                        break Label_0334;
                    }
                }
                flowerRegistry.registerPlantableFlower(blockState, 1.0, "flowersVanilla", "flowersSnow");
            }
        }
        flowerRegistry.registerPlantableFlower(Blocks.field_150338_P.func_176223_P(), 1.0, "flowersMushrooms");
        flowerRegistry.registerPlantableFlower(Blocks.field_150337_Q.func_176223_P(), 1.0, "flowersMushrooms");
        flowerRegistry.registerPlantableFlower(Blocks.field_150434_aF.func_176223_P(), 1.0, "flowersCacti");
        final IBlockState flowerPot = Blocks.field_150457_bL.func_176194_O().func_177621_b();
        final PropertyEnum<BlockFlowerPot.EnumFlowerType> CONTENTS = (PropertyEnum<BlockFlowerPot.EnumFlowerType>)BlockFlowerPot.field_176443_b;
        final String[] standardTypes = { "flowersVanilla", "flowersSnow" };
        for (final BlockFlowerPot.EnumFlowerType flowerType2 : BlockFlowerPot.EnumFlowerType.values()) {
            if (flowerType2 != BlockFlowerPot.EnumFlowerType.EMPTY && !flowerType2.func_176610_l().contains("sapling") && flowerType2 != BlockFlowerPot.EnumFlowerType.DEAD_BUSH) {
                if (flowerType2 != BlockFlowerPot.EnumFlowerType.FERN) {
                    if (flowerType2 == BlockFlowerPot.EnumFlowerType.MUSHROOM_RED || flowerType2 == BlockFlowerPot.EnumFlowerType.MUSHROOM_BROWN) {
                        flowerRegistry.registerAcceptableFlower(flowerPot.func_177226_a((IProperty)CONTENTS, (Comparable)flowerType2), "flowersMushrooms");
                    }
                    else if (flowerType2 == BlockFlowerPot.EnumFlowerType.CACTUS) {
                        flowerRegistry.registerAcceptableFlower(flowerPot.func_177226_a((IProperty)CONTENTS, (Comparable)flowerType2), "flowersCacti");
                    }
                    else {
                        flowerRegistry.registerAcceptableFlower(flowerPot.func_177226_a((IProperty)CONTENTS, (Comparable)flowerType2), standardTypes);
                    }
                }
            }
        }
    }
    
    @Override
    public IPacketRegistry getPacketRegistry() {
        return new PacketRegistryApiculture();
    }
    
    @Override
    public void registerCrates() {
        final ItemRegistryCore coreItems = ModuleCore.getItems();
        final ItemRegistryApiculture items = getItems();
        final ICrateRegistry crateRegistry = StorageManager.crateRegistry;
        crateRegistry.registerCrate(coreItems.beeswax.getItemStack());
        crateRegistry.registerCrate(items.pollenCluster.get(EnumPollenCluster.NORMAL, 1));
        crateRegistry.registerCrate(items.pollenCluster.get(EnumPollenCluster.CRYSTALLINE, 1));
        crateRegistry.registerCrate(items.propolis.getItemStack());
        crateRegistry.registerCrate(items.honeydew.getItemStack());
        crateRegistry.registerCrate(items.royalJelly.getItemStack());
        crateRegistry.registerCrate(items.beeComb.get(EnumHoneyComb.HONEY, 1));
        crateRegistry.registerCrate(items.beeComb.get(EnumHoneyComb.COCOA, 1));
        crateRegistry.registerCrate(items.beeComb.get(EnumHoneyComb.SIMMERING, 1));
        crateRegistry.registerCrate(items.beeComb.get(EnumHoneyComb.STRINGY, 1));
        crateRegistry.registerCrate(items.beeComb.get(EnumHoneyComb.FROZEN, 1));
        crateRegistry.registerCrate(items.beeComb.get(EnumHoneyComb.DRIPPING, 1));
        crateRegistry.registerCrate(items.beeComb.get(EnumHoneyComb.SILKY, 1));
        crateRegistry.registerCrate(items.beeComb.get(EnumHoneyComb.PARCHED, 1));
        crateRegistry.registerCrate(items.beeComb.get(EnumHoneyComb.MYSTERIOUS, 1));
        crateRegistry.registerCrate(items.beeComb.get(EnumHoneyComb.POWDERY, 1));
        crateRegistry.registerCrate(items.beeComb.get(EnumHoneyComb.WHEATEN, 1));
        crateRegistry.registerCrate(items.beeComb.get(EnumHoneyComb.MOSSY, 1));
        crateRegistry.registerCrate(items.beeComb.get(EnumHoneyComb.MELLOW, 1));
        crateRegistry.registerCrate(coreItems.refractoryWax.getItemStack());
    }
    
    @Override
    public void registerRecipes() {
        final ItemRegistryCore coreItems = ModuleCore.getItems();
        final ItemRegistryFluids fluidItems = ModuleFluids.getItems();
        final ItemRegistryApiculture items = getItems();
        final BlockRegistryApiculture blocks = getBlocks();
        final ItemStack wovenSilk = coreItems.craftingMaterial.getWovenSilk();
        RecipeUtil.addRecipe("apiarist_hat", (Item)items.apiaristHat, "###", "# #", '#', wovenSilk);
        RecipeUtil.addRecipe("apiarist_chest", (Item)items.apiaristChest, "# #", "###", "###", '#', wovenSilk);
        RecipeUtil.addRecipe("apiarist_legs", (Item)items.apiaristLegs, "###", "# #", "# #", '#', wovenSilk);
        RecipeUtil.addRecipe("apiarist_boots", (Item)items.apiaristBoots, "# #", "# #", '#', wovenSilk);
        RecipeUtil.addRecipe("habitat_locator", items.habitatLocator, " X ", "X#X", " X ", '#', "dustRedstone", 'X', "ingotBronze");
        RecipeUtil.addRecipe("scoop", items.scoop, "#X#", "###", " # ", '#', "stickWood", 'X', "blockWool");
        RecipeUtil.addRecipe("smoker", items.smoker, "LS#", "LF#", "###", '#', "ingotTin", 'S', "stickWood", 'F', Items.field_151033_d, 'L', "leather");
        RecipeUtil.addRecipe("propolis_to_slime", new ItemStack(Items.field_151123_aH), "#X#", "#X#", "#X#", '#', items.propolis, 'X', items.pollenCluster.get(EnumPollenCluster.NORMAL, 1));
        RecipeUtil.addRecipe("honey_melon", new ItemStack(Items.field_151060_bw), "#X#", "#Y#", "#X#", '#', items.honeyDrop, 'X', items.honeydew, 'Y', Items.field_151127_ba);
        RecipeUtil.addRecipe("frame_untreated", items.frameUntreated, "###", "#S#", "###", '#', "stickWood", 'S', Items.field_151007_F);
        RecipeUtil.addRecipe("frame_impregnated", items.frameImpregnated, "###", "#S#", "###", '#', coreItems.stickImpregnated, 'S', Items.field_151007_F);
        RecipeUtil.addRecipe("bee_house_minecart", items.minecartBeehouse.getBeeHouseMinecart(), "B", "C", 'B', new ItemStack((Block)blocks.beeHouse), 'C', Items.field_151143_au);
        RecipeUtil.addRecipe("apiary_minecart", items.minecartBeehouse.getApiaryMinecart(), "B", "C", 'B', new ItemStack((Block)blocks.apiary), 'C', Items.field_151143_au);
        for (int i = 0; i < EnumHoneyComb.VALUES.length; ++i) {
            final int remainder = i & 0xF;
            final int quotient = i >> 4;
            final BlockHoneyComb block = blocks.beeCombs[quotient];
            RecipeUtil.addRecipe("comb." + i, new ItemStack((Block)block, 1, remainder), "###", "###", "###", '#', items.beeComb.get(EnumHoneyComb.get(i), 1));
        }
        if (ModuleHelper.isEnabled("food")) {
            final ItemRegistryFood foodItems = ModuleFood.getItems();
            RecipeUtil.addRecipe("honeyed_slice", new ItemStack((Item)foodItems.honeyedSlice, 4), "###", "#X#", "###", '#', items.honeyDrop, 'X', Items.field_151025_P);
            RecipeUtil.addRecipe("honey_pot", (Item)foodItems.honeyPot, "# #", " X ", "# #", '#', items.honeyDrop, 'X', fluidItems.waxCapsuleEmpty);
            RecipeUtil.addRecipe("ambrosia", (Item)foodItems.ambrosia, "#Y#", "XXX", "###", '#', items.honeydew, 'X', items.royalJelly, 'Y', fluidItems.waxCapsuleEmpty);
        }
        RecipeUtil.addRecipe("bituminous_peat", coreItems.bituminousPeat.getItemStack(), " # ", "XYX", " # ", '#', "dustAsh", 'X', coreItems.peat, 'Y', items.propolis);
        RecipeUtil.addRecipe("beeswax_worth", new ItemStack(Blocks.field_150478_aa, 3), " # ", " # ", " Y ", '#', coreItems.beeswax, 'Y', "stickWood");
        RecipeUtil.addRecipe("pulsating_mesh", coreItems.craftingMaterial.getPulsatingMesh(), "# #", " # ", "# #", '#', items.propolis.get(EnumPropolis.PULSATING, 1));
        RecipeUtil.addRecipe("wax_cast", items.waxCast, "###", "# #", "###", '#', coreItems.beeswax);
        final ItemStack alvearyPlainBlock = blocks.getAlvearyBlockStack(BlockAlvearyType.PLAIN);
        RecipeUtil.addRecipe("alveary_plain", alvearyPlainBlock, "###", "#X#", "###", 'X', coreItems.impregnatedCasing, '#', coreItems.craftingMaterial.getScentedPaneling());
        RecipeUtil.addRecipe("alveary_swarmer", blocks.getAlvearyBlockStack(BlockAlvearyType.SWARMER), "#G#", " X ", "#G#", '#', coreItems.tubes.get(EnumElectronTube.DIAMOND, 1), 'X', alvearyPlainBlock, 'G', "ingotGold");
        RecipeUtil.addRecipe("alveary_fan", blocks.getAlvearyBlockStack(BlockAlvearyType.FAN), "I I", " X ", "I#I", '#', coreItems.tubes.get(EnumElectronTube.GOLD, 1), 'X', alvearyPlainBlock, 'I', "ingotIron");
        RecipeUtil.addRecipe("alveary_heater", blocks.getAlvearyBlockStack(BlockAlvearyType.HEATER), "#I#", " X ", "YYY", '#', coreItems.tubes.get(EnumElectronTube.GOLD, 1), 'X', alvearyPlainBlock, 'I', "ingotIron", 'Y', "stone");
        RecipeUtil.addRecipe("alveary_hygro", blocks.getAlvearyBlockStack(BlockAlvearyType.HYGRO), "GIG", "GXG", "GIG", 'X', alvearyPlainBlock, 'I', "ingotIron", 'G', "blockGlass");
        RecipeUtil.addRecipe("alveary_stabiliser", blocks.getAlvearyBlockStack(BlockAlvearyType.STABILISER), "G G", "GXG", "G G", 'X', alvearyPlainBlock, 'G', "gemQuartz");
        RecipeUtil.addRecipe("alveary_sieve", blocks.getAlvearyBlockStack(BlockAlvearyType.SIEVE), "III", " X ", "WWW", 'X', alvearyPlainBlock, 'I', "ingotIron", 'W', coreItems.craftingMaterial.getWovenSilk());
        if (ModuleHelper.isEnabled("factory")) {
            final FluidStack honeyDropFluid = Fluids.FOR_HONEY.getFluid(100);
            if (honeyDropFluid != null) {
                RecipeManagers.squeezerManager.addRecipe(10, items.honeyDrop.getItemStack(), honeyDropFluid, items.propolis.getItemStack(), 5);
                RecipeManagers.squeezerManager.addRecipe(10, items.honeydew.getItemStack(), honeyDropFluid);
            }
            final ItemStack phosphor = coreItems.phosphor.getItemStack(2);
            NonNullList<ItemStack> lavaIngredients = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            lavaIngredients.add((Object)phosphor);
            lavaIngredients.add((Object)new ItemStack((Block)Blocks.field_150354_m));
            RecipeManagers.squeezerManager.addRecipe(10, lavaIngredients, new FluidStack(FluidRegistry.LAVA, 2000));
            lavaIngredients = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            lavaIngredients.add((Object)phosphor);
            lavaIngredients.add((Object)new ItemStack((Block)Blocks.field_150354_m, 1, 1));
            RecipeManagers.squeezerManager.addRecipe(10, lavaIngredients, new FluidStack(FluidRegistry.LAVA, 2000));
            lavaIngredients = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            lavaIngredients.add((Object)phosphor);
            lavaIngredients.add((Object)new ItemStack(Blocks.field_150346_d));
            RecipeManagers.squeezerManager.addRecipe(10, lavaIngredients, new FluidStack(FluidRegistry.LAVA, 1600));
            RecipeManagers.carpenterManager.addRecipe(50, Fluids.FOR_HONEY.getFluid(500), ItemStack.field_190927_a, coreItems.craftingMaterial.getScentedPaneling(), " J ", "###", "WPW", '#', "plankWood", 'J', items.royalJelly, 'W', coreItems.beeswax, 'P', items.pollenCluster.get(EnumPollenCluster.NORMAL, 1));
            RecipeManagers.carpenterManager.addRecipe(30, new FluidStack(FluidRegistry.WATER, 600), ItemStack.field_190927_a, blocks.candle.getUnlitCandle(24), " X ", "###", "###", '#', coreItems.beeswax, 'X', Items.field_151007_F);
            RecipeManagers.carpenterManager.addRecipe(10, new FluidStack(FluidRegistry.WATER, 200), ItemStack.field_190927_a, blocks.candle.getUnlitCandle(6), "#X#", '#', coreItems.beeswax, 'X', coreItems.craftingMaterial.getSilkWisp());
            RecipeUtil.addShapelessRecipe("candle_unlit_reset", blocks.candle.getUnlitCandle(1), blocks.candle.getUnlitCandle(1));
            RecipeUtil.addShapelessRecipe("candle_lit_reset", blocks.candle.getLitCandle(1), blocks.candle.getLitCandle(1));
            RecipeManagers.centrifugeManager.addRecipe(20, items.beeComb.get(EnumHoneyComb.HONEY, 1), (Map<ItemStack, Float>)ImmutableMap.of((Object)coreItems.beeswax.getItemStack(), (Object)1.0f, (Object)items.honeyDrop.getItemStack(), (Object)0.9f));
            RecipeManagers.centrifugeManager.addRecipe(20, items.beeComb.get(EnumHoneyComb.COCOA, 1), (Map<ItemStack, Float>)ImmutableMap.of((Object)coreItems.beeswax.getItemStack(), (Object)1.0f, (Object)new ItemStack(Items.field_151100_aR, 1, 3), (Object)0.5f));
            RecipeManagers.centrifugeManager.addRecipe(20, items.beeComb.get(EnumHoneyComb.SIMMERING, 1), (Map<ItemStack, Float>)ImmutableMap.of((Object)coreItems.refractoryWax.getItemStack(), (Object)1.0f, (Object)coreItems.phosphor.getItemStack(2), (Object)0.7f));
            RecipeManagers.centrifugeManager.addRecipe(20, items.beeComb.get(EnumHoneyComb.STRINGY, 1), (Map<ItemStack, Float>)ImmutableMap.of((Object)items.propolis.getItemStack(), (Object)1.0f, (Object)items.honeyDrop.getItemStack(), (Object)0.4f));
            RecipeManagers.centrifugeManager.addRecipe(20, items.beeComb.get(EnumHoneyComb.DRIPPING, 1), (Map<ItemStack, Float>)ImmutableMap.of((Object)items.honeydew.getItemStack(), (Object)1.0f, (Object)items.honeyDrop.getItemStack(), (Object)0.4f));
            RecipeManagers.centrifugeManager.addRecipe(20, items.beeComb.get(EnumHoneyComb.FROZEN, 1), (Map<ItemStack, Float>)ImmutableMap.of((Object)coreItems.beeswax.getItemStack(), (Object)0.8f, (Object)items.honeyDrop.getItemStack(), (Object)0.7f, (Object)new ItemStack(Items.field_151126_ay), (Object)0.4f, (Object)items.pollenCluster.get(EnumPollenCluster.CRYSTALLINE, 1), (Object)0.2f));
            RecipeManagers.centrifugeManager.addRecipe(20, items.beeComb.get(EnumHoneyComb.SILKY, 1), (Map<ItemStack, Float>)ImmutableMap.of((Object)items.honeyDrop.getItemStack(), (Object)1.0f, (Object)items.propolis.get(EnumPropolis.SILKY, 1), (Object)0.8f));
            RecipeManagers.centrifugeManager.addRecipe(20, items.beeComb.get(EnumHoneyComb.PARCHED, 1), (Map<ItemStack, Float>)ImmutableMap.of((Object)coreItems.beeswax.getItemStack(), (Object)1.0f, (Object)items.honeyDrop.getItemStack(), (Object)0.9f));
            RecipeManagers.centrifugeManager.addRecipe(20, items.beeComb.get(EnumHoneyComb.MYSTERIOUS, 1), (Map<ItemStack, Float>)ImmutableMap.of((Object)items.propolis.get(EnumPropolis.PULSATING, 1), (Object)1.0f, (Object)items.honeyDrop.getItemStack(), (Object)0.4f));
            RecipeManagers.centrifugeManager.addRecipe(20, items.beeComb.get(EnumHoneyComb.IRRADIATED, 1), (Map<ItemStack, Float>)ImmutableMap.of());
            RecipeManagers.centrifugeManager.addRecipe(20, items.beeComb.get(EnumHoneyComb.POWDERY, 1), (Map<ItemStack, Float>)ImmutableMap.of((Object)items.honeyDrop.getItemStack(), (Object)0.2f, (Object)coreItems.beeswax.getItemStack(), (Object)0.2f, (Object)new ItemStack(Items.field_151016_H), (Object)0.9f));
            RecipeManagers.centrifugeManager.addRecipe(20, items.beeComb.get(EnumHoneyComb.WHEATEN, 1), (Map<ItemStack, Float>)ImmutableMap.of((Object)items.honeyDrop.getItemStack(), (Object)0.2f, (Object)coreItems.beeswax.getItemStack(), (Object)0.2f, (Object)new ItemStack(Items.field_151015_O), (Object)0.8f));
            RecipeManagers.centrifugeManager.addRecipe(20, items.beeComb.get(EnumHoneyComb.MOSSY, 1), (Map<ItemStack, Float>)ImmutableMap.of((Object)coreItems.beeswax.getItemStack(), (Object)1.0f, (Object)items.honeyDrop.getItemStack(), (Object)0.9f));
            RecipeManagers.centrifugeManager.addRecipe(20, items.beeComb.get(EnumHoneyComb.MELLOW, 1), (Map<ItemStack, Float>)ImmutableMap.of((Object)items.honeydew.getItemStack(), (Object)0.6f, (Object)coreItems.beeswax.getItemStack(), (Object)0.2f, (Object)new ItemStack(Items.field_151128_bU), (Object)0.3f));
            RecipeManagers.centrifugeManager.addRecipe(5, items.propolis.get(EnumPropolis.SILKY, 1), (Map<ItemStack, Float>)ImmutableMap.of((Object)coreItems.craftingMaterial.getSilkWisp(), (Object)0.6f, (Object)items.propolis.getItemStack(), (Object)0.1f));
            final FluidStack shortMead = Fluids.SHORT_MEAD.getFluid(1);
            final FluidStack honey = Fluids.FOR_HONEY.getFluid(1);
            if (shortMead != null && honey != null) {
                RecipeManagers.fermenterManager.addRecipe(items.honeydew.getItemStack(), 500, 1.0f, shortMead, honey);
            }
        }
        RecipeUtil.addRecipe("apiary", blocks.apiary, "XXX", "#C#", "###", 'X', "slabWood", '#', "plankWood", 'C', coreItems.impregnatedCasing);
        RecipeUtil.addRecipe("bee_chest", blocks.beeChest, " # ", "XYX", "XXX", '#', "blockGlass", 'X', "beeComb", 'Y', "chestWood");
        RecipeUtil.addRecipe("bee_house", blocks.beeHouse, "XXX", "#C#", "###", 'X', "slabWood", '#', "plankWood", 'C', "beeComb");
        BrewingRecipeRegistry.addRecipe(PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), PotionTypes.field_185233_e), items.pollenCluster.get(EnumPollenCluster.NORMAL, 1), PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), PotionTypes.field_185250_v));
        BrewingRecipeRegistry.addRecipe(PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), PotionTypes.field_185233_e), items.pollenCluster.get(EnumPollenCluster.CRYSTALLINE, 1), PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), PotionTypes.field_185220_C));
    }
    
    private static void registerBeehiveDrops() {
        final ItemRegistryApiculture items = getItems();
        final ItemStack honeyComb = items.beeComb.get(EnumHoneyComb.HONEY, 1);
        final HiveRegistry hiveRegistry = getHiveRegistry();
        hiveRegistry.addDrops(IHiveRegistry.HiveType.FOREST.getHiveUid(), new HiveDrop(0.8, BeeDefinition.FOREST, new ItemStack[] { honeyComb }).setIgnobleShare(0.7), new HiveDrop(0.08, BeeDefinition.FOREST.getRainResist(), new ItemStack[] { honeyComb }), new HiveDrop(0.03, BeeDefinition.VALIANT, new ItemStack[] { honeyComb }));
        hiveRegistry.addDrops(IHiveRegistry.HiveType.MEADOWS.getHiveUid(), new HiveDrop(0.8, BeeDefinition.MEADOWS, new ItemStack[] { honeyComb }).setIgnobleShare(0.7), new HiveDrop(0.03, BeeDefinition.VALIANT, new ItemStack[] { honeyComb }));
        final ItemStack parchedComb = items.beeComb.get(EnumHoneyComb.PARCHED, 1);
        hiveRegistry.addDrops(IHiveRegistry.HiveType.DESERT.getHiveUid(), new HiveDrop(0.8, BeeDefinition.MODEST, new ItemStack[] { parchedComb }).setIgnobleShare(0.7), new HiveDrop(0.03, BeeDefinition.VALIANT, new ItemStack[] { parchedComb }));
        final ItemStack silkyComb = items.beeComb.get(EnumHoneyComb.SILKY, 1);
        hiveRegistry.addDrops(IHiveRegistry.HiveType.JUNGLE.getHiveUid(), new HiveDrop(0.8, BeeDefinition.TROPICAL, new ItemStack[] { silkyComb }).setIgnobleShare(0.7), new HiveDrop(0.03, BeeDefinition.VALIANT, new ItemStack[] { silkyComb }));
        final ItemStack mysteriousComb = items.beeComb.get(EnumHoneyComb.MYSTERIOUS, 1);
        hiveRegistry.addDrops(IHiveRegistry.HiveType.END.getHiveUid(), new HiveDrop(0.9, BeeDefinition.ENDED, new ItemStack[] { mysteriousComb }));
        final ItemStack frozenComb = items.beeComb.get(EnumHoneyComb.FROZEN, 1);
        hiveRegistry.addDrops(IHiveRegistry.HiveType.SNOW.getHiveUid(), new HiveDrop(0.8, BeeDefinition.WINTRY, new ItemStack[] { frozenComb }).setIgnobleShare(0.5), new HiveDrop(0.03, BeeDefinition.VALIANT, new ItemStack[] { frozenComb }));
        final ItemStack mossyComb = items.beeComb.get(EnumHoneyComb.MOSSY, 1);
        hiveRegistry.addDrops(IHiveRegistry.HiveType.SWAMP.getHiveUid(), new HiveDrop(0.8, BeeDefinition.MARSHY, new ItemStack[] { mossyComb }).setIgnobleShare(0.4), new HiveDrop(0.03, BeeDefinition.VALIANT, new ItemStack[] { mossyComb }));
    }
    
    private static void registerDungeonLoot() {
        LootTableList.func_186375_a(Constants.VILLAGE_NATURALIST_LOOT_KEY);
    }
    
    @Override
    public void addLootPoolNames(final Set<String> lootPoolNames) {
        lootPoolNames.add("forestry_apiculture_items");
        lootPoolNames.add("forestry_apiculture_bees");
    }
    
    private static void createHives() {
        final HiveRegistry hiveRegistry = getHiveRegistry();
        hiveRegistry.registerHive(IHiveRegistry.HiveType.FOREST.getHiveUid(), HiveDescription.FOREST);
        hiveRegistry.registerHive(IHiveRegistry.HiveType.MEADOWS.getHiveUid(), HiveDescription.MEADOWS);
        hiveRegistry.registerHive(IHiveRegistry.HiveType.DESERT.getHiveUid(), HiveDescription.DESERT);
        hiveRegistry.registerHive(IHiveRegistry.HiveType.JUNGLE.getHiveUid(), HiveDescription.JUNGLE);
        hiveRegistry.registerHive(IHiveRegistry.HiveType.END.getHiveUid(), HiveDescription.END);
        hiveRegistry.registerHive(IHiveRegistry.HiveType.SNOW.getHiveUid(), HiveDescription.SNOW);
        hiveRegistry.registerHive(IHiveRegistry.HiveType.SWAMP.getHiveUid(), HiveDescription.SWAMP);
    }
    
    private static void createAlleles() {
        final IClassification hymnoptera = AlleleManager.alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.ORDER, "hymnoptera", "Hymnoptera");
        AlleleManager.alleleRegistry.getClassification("class.insecta").addMemberGroup(hymnoptera);
        final IClassification apidae = AlleleManager.alleleRegistry.createAndRegisterClassification(IClassification.EnumClassLevel.FAMILY, "apidae", "Apidae");
        hymnoptera.addMemberGroup(apidae);
        for (final BeeBranchDefinition beeBranch : BeeBranchDefinition.values()) {
            apidae.addMemberGroup(beeBranch.getBranch());
        }
        AlleleEffects.registerAlleles();
    }
    
    public static double getSecondPrincessChance() {
        return ModuleApiculture.secondPrincessChance;
    }
    
    private static void parseBeeBlacklist(final String[] items) {
        for (final String item : items) {
            if (!item.isEmpty()) {
                Log.debug("Blacklisting bee species identified by " + item, new Object[0]);
                AlleleManager.alleleRegistry.blacklistAllele(item);
            }
        }
    }
    
    @Override
    public ISaveEventHandler getSaveEventHandler() {
        return new SaveEventHandlerApiculture();
    }
    
    @Override
    public void populateChunk(final IChunkGenerator chunkGenerator, final World world, final Random rand, final int chunkX, final int chunkZ, final boolean hasVillageGenerated) {
        if (!world.field_73011_w.func_186058_p().equals((Object)DimensionType.THE_END)) {
            return;
        }
        if (Config.getBeehivesAmount() > 0.0) {
            HiveDecorator.decorateHives(world, rand, chunkX, chunkZ);
        }
    }
    
    @Override
    public void decorateBiome(final World world, final Random rand, final BlockPos pos) {
        if (Config.getBeehivesAmount() > 0.0) {
            final int chunkX = pos.func_177958_n() >> 4;
            final int chunkZ = pos.func_177952_p() >> 4;
            HiveDecorator.decorateHives(world, rand, chunkX, chunkZ);
        }
    }
    
    @Override
    public void populateChunkRetroGen(final World world, final Random rand, final int chunkX, final int chunkZ) {
        if (Config.getBeehivesAmount() > 0.0) {
            HiveDecorator.decorateHives(world, rand, chunkX, chunkZ);
        }
    }
    
    @Override
    public boolean processIMCMessage(final FMLInterModComms.IMCMessage message) {
        if (message.key.equals("add-candle-lighting-id")) {
            final ItemStack value = message.getItemStackValue();
            if (value != null) {
                BlockCandle.addItemToLightingList(value.func_77973_b());
            }
            else {
                IMCUtil.logInvalidIMCMessage(message);
            }
            return true;
        }
        if (message.key.equals("add-alveary-slab") && message.isStringMessage()) {
            final String messageString = String.format("Received a '%s' request from mod '%s'. This IMC message has been replaced with the oreDictionary for 'slabWood'. Please contact the author and report this issue.", message.key, message.getSender());
            Log.warning(messageString, new Object[0]);
            return true;
        }
        if (message.key.equals("blacklist-hives-dimension")) {
            final int[] func_74759_k;
            final int[] dims = func_74759_k = message.getNBTValue().func_74759_k("dimensions");
            for (final int dim : func_74759_k) {
                HiveConfig.addBlacklistedDim(dim);
            }
            return true;
        }
        if (message.key.equals("add-plantable-flower")) {
            return this.addPlantableFlower(message);
        }
        return message.key.equals("add-acceptable-flower") && this.addAcceptableFlower(message);
    }
    
    private boolean addPlantableFlower(final FMLInterModComms.IMCMessage message) {
        try {
            final NBTTagCompound tagCompound = message.getNBTValue();
            final IBlockState flowerState = NBTUtil.func_190008_d(tagCompound);
            final double weight = tagCompound.func_74769_h("weight");
            final List<String> flowerTypes = new ArrayList<String>();
            for (final String key : tagCompound.func_150296_c()) {
                if (key.contains("flowertype")) {
                    flowerTypes.add(tagCompound.func_74779_i("flowertype"));
                }
            }
            FlowerManager.flowerRegistry.registerPlantableFlower(flowerState, weight, (String[])flowerTypes.toArray(new String[flowerTypes.size()]));
            return true;
        }
        catch (final Exception e) {
            IMCUtil.logInvalidIMCMessage(message);
            return false;
        }
    }
    
    private boolean addAcceptableFlower(final FMLInterModComms.IMCMessage message) {
        try {
            final NBTTagCompound tagCompound = message.getNBTValue();
            final IBlockState flowerState = NBTUtil.func_190008_d(tagCompound);
            final List<String> flowerTypes = new ArrayList<String>();
            for (final String key : tagCompound.func_150296_c()) {
                if (key.contains("flowertype")) {
                    flowerTypes.add(tagCompound.func_74779_i("flowertype"));
                }
            }
            FlowerManager.flowerRegistry.registerAcceptableFlower(flowerState, (String[])flowerTypes.toArray(new String[flowerTypes.size()]));
            return true;
        }
        catch (final Exception e) {
            IMCUtil.logInvalidIMCMessage(message);
            return false;
        }
    }
    
    @SubscribeEvent
    @SideOnly(Side.CLIENT)
    public void textureHook(final TextureStitchEvent.Pre event) {
        for (int i = 0; i < ParticleSnow.sprites.length; ++i) {
            ParticleSnow.sprites[i] = event.getMap().func_174942_a(new ResourceLocation("forestry:entity/particles/snow." + (i + 1)));
        }
        ModuleApiculture.beeSprite = event.getMap().func_174942_a(new ResourceLocation("forestry:entity/particles/swarm_bee"));
    }
    
    static {
        ModuleApiculture.secondPrincessChance = 0.0f;
        ModuleApiculture.beekeepingMode = "NORMAL";
        ModuleApiculture.ticksPerBeeWorkCycle = 550;
        ModuleApiculture.hivesDamageOnPeaceful = false;
        ModuleApiculture.hivesDamageUnderwater = true;
        ModuleApiculture.hivesDamageOnlyPlayers = false;
        ModuleApiculture.hiveDamageOnAttack = true;
        ModuleApiculture.doSelfPollination = true;
        ModuleApiculture.maxFlowersSpawnedPerHive = 20;
    }
    
    private static class EndFlowerAcceptableRule implements IFlowerAcceptableRule
    {
        @Override
        public boolean isAcceptableFlower(final IBlockState blockState, final World world, final BlockPos pos, final String flowerType) {
            final Biome biomeGenForCoords = world.func_180494_b(pos);
            return BiomeDictionary.hasType(biomeGenForCoords, BiomeDictionary.Type.END);
        }
    }
}
