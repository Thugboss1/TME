// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.entries;

import com.rwtema.extrautils2.tile.TileInteractionProxy;
import com.rwtema.extrautils2.tile.TileAnalogCrafter;
import com.rwtema.extrautils2.crafting.AnvilRecipe;
import com.rwtema.extrautils2.eventhandlers.SquidSpawnRestrictions;
import com.rwtema.extrautils2.utils.XURandom;
import java.util.Calendar;
import com.rwtema.extrautils2.villagers.GenericTrade;
import com.rwtema.extrautils2.villagers.EntityAINinjaPoof;
import com.rwtema.extrautils2.tile.TileTrashChest;
import java.util.Iterator;
import com.rwtema.extrautils2.backend.ClientRunnable;
import com.rwtema.extrautils2.utils.LogHelper;
import net.minecraft.world.biome.Biome;
import org.apache.commons.lang3.tuple.Pair;
import gnu.trove.map.hash.TObjectIntHashMap;
import java.util.HashSet;
import com.rwtema.extrautils2.ExtraUtils2;
import com.rwtema.extrautils2.tile.TileTerraformerClimograph;
import com.rwtema.extrautils2.tile.TileTerraformer;
import com.rwtema.extrautils2.tile.TileSynergyUnit;
import com.rwtema.extrautils2.tile.TileCreativeHarvest;
import com.rwtema.extrautils2.tile.TileCreativeEnergy;
import com.rwtema.extrautils2.tile.TileCreativeChest;
import java.util.ArrayList;
import com.rwtema.extrautils2.tile.TileRainbowGenerator;
import com.rwtema.extrautils2.tile.TileMinChest;
import com.rwtema.extrautils2.tile.TileLargishChest;
import com.rwtema.extrautils2.dimensions.workhousedim.WorldProviderSpecialDim;
import com.rwtema.extrautils2.backend.XUBlockStateCreator;
import java.util.Map;
import com.rwtema.extrautils2.structure.PatternRecipe;
import com.google.common.collect.ImmutableMap;
import com.rwtema.extrautils2.quarry.TileQuarry;
import com.rwtema.extrautils2.quarry.TileQuarryProxy;
import com.rwtema.extrautils2.power.energy.TilePowerBattery;
import com.google.common.collect.ImmutableSet;
import java.util.Set;
import com.rwtema.extrautils2.power.energy.TilePowerTransmitter;
import com.rwtema.extrautils2.dimensions.deep_dark.TeleporterDeepDark;
import net.minecraft.world.Teleporter;
import net.minecraft.world.WorldServer;
import net.minecraft.world.WorldProvider;
import com.rwtema.extrautils2.dimensions.deep_dark.WorldProviderDeepDark;
import com.rwtema.extrautils2.tile.TileTeleporter;
import com.rwtema.extrautils2.machine.ItemBlockMachine;
import java.util.Locale;
import net.minecraft.item.EnumDyeColor;
import com.rwtema.extrautils2.api.machine.XUMachineGenerators;
import com.rwtema.extrautils2.api.machine.XUMachineCrusher;
import com.rwtema.extrautils2.api.machine.XUMachineEnchanter;
import com.rwtema.extrautils2.api.machine.XUMachineFurnace;
import com.rwtema.extrautils2.api.machine.Machine;
import com.rwtema.extrautils2.api.machine.MachineRegistry;
import com.rwtema.extrautils2.machine.MachineInit;
import java.util.HashMap;
import com.rwtema.extrautils2.machine.TileMachineReceiver;
import com.rwtema.extrautils2.machine.TileMachineProvider;
import com.rwtema.extrautils2.crafting.XUShapelessRecipeClearNBT;
import com.rwtema.extrautils2.crafting.UpgradeRecipe;
import net.minecraft.block.BlockStoneSlab;
import com.rwtema.extrautils2.tile.TileDrum;
import com.rwtema.extrautils2.tile.TileUse;
import com.rwtema.extrautils2.tile.TileMine;
import com.rwtema.extrautils2.tile.TileScanner;
import com.rwtema.extrautils2.tile.TileCrafter;
import com.rwtema.extrautils2.villagers.EmeraldForPotions;
import net.minecraft.entity.passive.EntityVillager;
import com.rwtema.extrautils2.villagers.XUVillagerCareer;
import net.minecraft.block.BlockFlower;
import net.minecraft.block.BlockDoublePlant;
import net.minecraftforge.common.brewing.IBrewingRecipe;
import net.minecraftforge.common.brewing.BrewingOreRecipe;
import com.google.common.collect.Lists;
import net.minecraft.init.PotionTypes;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import net.minecraft.potion.PotionUtils;
import net.minecraft.potion.PotionType;
import com.rwtema.extrautils2.potion.PotionsHelper;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;
import com.rwtema.extrautils2.transfernodes.TileIndexer;
import com.rwtema.extrautils2.transfernodes.GrocketType;
import com.rwtema.extrautils2.utils.helpers.OreDicHelper;
import com.rwtema.extrautils2.tile.TileChunkLoader;
import javax.annotation.Nonnull;
import net.minecraft.dispenser.IPosition;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import com.rwtema.extrautils2.entity.EntityBoomerang;
import java.lang.ref.WeakReference;
import net.minecraft.dispenser.IBlockSource;
import net.minecraft.dispenser.BehaviorDefaultDispenseItem;
import net.minecraft.block.BlockDispenser;
import com.rwtema.extrautils2.tile.TilePlayerChest;
import com.rwtema.extrautils2.transfernodes.TileTransferHolder;
import com.rwtema.extrautils2.backend.XUItemBlock;
import com.rwtema.extrautils2.transfernodes.ItemBlockPipe;
import com.rwtema.extrautils2.backend.MultiBlockStateBuilder;
import net.minecraft.util.EnumFacing;
import com.rwtema.extrautils2.eventhandlers.ProddingStickHandler;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.passive.EntityBat;
import com.google.common.base.Objects;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.Entity;
import net.minecraft.entity.passive.EntityChicken;
import net.minecraft.util.ResourceLocation;
import java.util.List;
import com.rwtema.extrautils2.crafting.EnchantRecipe;
import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.compatibility.XUShapedRecipe;
import com.rwtema.extrautils2.tile.TileScreen;
import com.rwtema.extrautils2.tile.TileSpotlight;
import com.rwtema.extrautils2.api.resonator.ResonatorRecipes;
import com.rwtema.extrautils2.tile.TileResonator;
import com.rwtema.extrautils2.tile.TilePowerOverload;
import com.rwtema.extrautils2.dimensions.TeleportCapabilitiesUpdateHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.item.crafting.IRecipe;
import com.rwtema.extrautils2.crafting.AlwaysLast;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item;
import java.util.Collection;
import java.util.Collections;
import net.minecraft.tileentity.TileEntity;
import com.rwtema.extrautils2.tile.TileSuperMobSpawner;
import com.rwtema.extrautils2.tile.TilePowerHandCrank;
import com.rwtema.extrautils2.tile.TilePassiveGenerator;
import com.rwtema.extrautils2.items.ItemAngelBlock;
import com.rwtema.extrautils2.tile.TileTrashCanEnergy;
import com.rwtema.extrautils2.tile.TileTrashCanFluids;
import com.rwtema.extrautils2.tile.TileTrashCan;
import net.minecraft.item.ItemBlock;
import com.rwtema.extrautils2.items.ItemBlockPlantable;
import com.rwtema.extrautils2.worldgen.SingleChunkWorldGenManager;
import net.minecraft.util.math.BlockPos;
import com.rwtema.extrautils2.compatibility.CompatHelper112;
import java.util.Random;
import net.minecraft.world.chunk.Chunk;
import com.rwtema.extrautils2.worldgen.SingleChunkGen;
import com.rwtema.extrautils2.eventhandlers.RareSeedHandler;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import com.rwtema.extrautils2.tile.TileSoundMuffler;
import com.rwtema.extrautils2.achievements.AchievementHelper;
import com.rwtema.extrautils2.crafting.CraftingHelper;
import java.util.regex.Pattern;
import net.minecraft.inventory.ContainerWorkbench;
import net.minecraftforge.common.config.Configuration;
import net.minecraft.init.Blocks;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.init.Items;
import com.rwtema.extrautils2.blocks.BlockInteractionProxy;
import com.rwtema.extrautils2.items.ItemFireAxe;
import com.rwtema.extrautils2.items.ItemCompoundBow;
import com.rwtema.extrautils2.dimensions.WorldWall;
import com.rwtema.extrautils2.blocks.BlockDecorativeBedrock;
import com.rwtema.extrautils2.blocks.BlockAnalogCrafter;
import com.rwtema.extrautils2.items.ItemFlatTransferNode;
import com.rwtema.extrautils2.items.ItemLawSword;
import com.rwtema.extrautils2.blocks.BlockOpinium;
import com.rwtema.extrautils2.blocks.BlockTrashChest;
import com.rwtema.extrautils2.blocks.BlockTerraformer;
import com.rwtema.extrautils2.items.ItemBiomeMarker;
import com.rwtema.extrautils2.items.ItemTrowel;
import com.rwtema.extrautils2.blocks.BlockSynergy;
import com.rwtema.extrautils2.blocks.BlockCreativeHarvest;
import com.rwtema.extrautils2.blocks.BlockCreativeEnergy;
import com.rwtema.extrautils2.blocks.BlockCreativeChest;
import com.rwtema.extrautils2.blocks.BlockSimpleDecorative;
import com.rwtema.extrautils2.items.ItemMagicApple;
import com.rwtema.extrautils2.blocks.BlockRainbowGenerator;
import com.rwtema.extrautils2.blocks.BlockMiniChest;
import com.rwtema.extrautils2.blocks.BlockLargishChest;
import com.rwtema.extrautils2.blocks.BlockRedstoneLantern;
import com.rwtema.extrautils2.blocks.BlockSpike;
import com.rwtema.extrautils2.quarry.BlockQuarry;
import com.rwtema.extrautils2.quarry.BlockQuarryProxy;
import com.rwtema.extrautils2.power.energy.BlockPowerBattery;
import com.rwtema.extrautils2.power.energy.BlockPowerTransmitter;
import com.rwtema.extrautils2.dimensions.DimensionEntry;
import com.rwtema.extrautils2.blocks.BlockTeleporter;
import com.rwtema.extrautils2.machine.BlockMachine;
import com.rwtema.extrautils2.blocks.BlockDrum;
import com.rwtema.extrautils2.blocks.BlockKlein;
import com.rwtema.extrautils2.blocks.BlockAdvInteractor;
import com.rwtema.extrautils2.blocks.BlockCrafter;
import com.rwtema.extrautils2.potion.PotionPurge;
import com.rwtema.extrautils2.potion.PotionLove;
import com.rwtema.extrautils2.potion.PotionRelapse;
import com.rwtema.extrautils2.potion.PotionFizzyLifting;
import com.rwtema.extrautils2.potion.PotionNapalm;
import com.rwtema.extrautils2.potion.PotionSecondChance;
import com.rwtema.extrautils2.potion.PotionGravity;
import com.rwtema.extrautils2.potion.PotionDoom;
import com.rwtema.extrautils2.transfernodes.ItemIndexerRemote;
import com.rwtema.extrautils2.transfernodes.BlockIndexer;
import com.rwtema.extrautils2.transfernodes.ItemGrocket;
import com.rwtema.extrautils2.items.ItemFilterFluids;
import com.rwtema.extrautils2.items.ItemFilterItems;
import com.rwtema.extrautils2.blocks.BlockWardChunkLoader;
import com.rwtema.extrautils2.items.ItemContract;
import com.rwtema.extrautils2.items.ItemBook;
import com.rwtema.extrautils2.items.ItemBoomerang;
import com.rwtema.extrautils2.items.ItemWrench;
import com.rwtema.extrautils2.blocks.BlockPlayerChest;
import com.rwtema.extrautils2.transfernodes.BlockTransferHolder;
import com.rwtema.extrautils2.transfernodes.BlockTransferPipe;
import com.rwtema.extrautils2.blocks.BlockMoonStone;
import com.rwtema.extrautils2.blocks.BlockIneffableGlass;
import com.rwtema.extrautils2.blocks.BlockDecorativeGlass;
import com.rwtema.extrautils2.items.ItemBagOfHolding;
import com.rwtema.extrautils2.items.ItemPowerManager;
import com.rwtema.extrautils2.items.ItemAngelRing;
import com.rwtema.extrautils2.items.ItemChickenRing;
import com.rwtema.extrautils2.items.ItemGoldenLasso;
import com.rwtema.extrautils2.items.ItemIngredients;
import com.rwtema.extrautils2.blocks.BlockDecorativeSolid;
import com.rwtema.extrautils2.blocks.BlockScreen;
import com.rwtema.extrautils2.blocks.BlockSpotlight;
import com.rwtema.extrautils2.items.ItemSunCrystal;
import com.rwtema.extrautils2.blocks.BlockResonator;
import com.rwtema.extrautils2.blocks.BlockPowerOverload;
import com.rwtema.extrautils2.blocks.BlockRedOrchid;
import com.rwtema.extrautils2.items.ItemGlassCutter;
import com.rwtema.extrautils2.items.ItemFakeCopy;
import com.rwtema.extrautils2.blocks.BlockRedstoneClock;
import com.rwtema.extrautils2.blocks.BlockCursedEarth;
import com.rwtema.extrautils2.blocks.BlockSuperMobSpawner;
import com.rwtema.extrautils2.blocks.BlockPassiveGenerator;
import com.rwtema.extrautils2.blocks.BlockAngelBlock;
import com.rwtema.extrautils2.blocks.BlockTrashCan;
import com.rwtema.extrautils2.blocks.BlockDecorativeSolidWood;
import com.rwtema.extrautils2.blocks.BlockEnderLilly;
import com.rwtema.extrautils2.blocks.BlockSoundMuffler;
import com.rwtema.extrautils2.items.ItemBuildersWand;
import com.rwtema.extrautils2.items.ItemUnstableIngots;
import com.rwtema.extrautils2.items.ItemDestructionWand;
import com.rwtema.extrautils2.items.ItemWateringCan;
import com.rwtema.extrautils2.items.ItemSnowglobe;

public class XU2Entries
{
    public static final IItemStackMaker magical_wood;
    public static final IItemStackMaker redstoneCrystal;
    public static final IItemStackMaker stoneburnt;
    public static final ItemClassEntry<ItemSnowglobe> snowGlobe;
    public static ItemEntry<ItemWateringCan> wateringCan;
    public static ItemEntry<ItemDestructionWand> creativeDestructionWand;
    public static ItemEntry<ItemUnstableIngots> unstableIngots;
    public static ItemEntry<ItemBuildersWand> buildersWand;
    public static ItemEntry<ItemDestructionWand> destructionWand;
    public static ItemEntry<ItemBuildersWand> creativeBuildersWand;
    public static BlockClassEntry<BlockSoundMuffler> soundMuffler;
    public static BlockEntry<BlockEnderLilly> blockEnderLilly;
    public static BlockEntry<BlockDecorativeSolidWood> decorativeSolidWood;
    public static BlockEntry<BlockTrashCan> trashCan;
    public static BlockEntry<BlockTrashCan.Fluid> trashCanFluid;
    public static BlockEntry<BlockTrashCan.Energy> trashCanEnergy;
    public static BlockEntry<BlockAngelBlock> angelBlock;
    public static BlockEntry<BlockPassiveGenerator> passiveGenerator;
    public static BlockClassEntry<BlockSuperMobSpawner> mobSpawner;
    public static BlockClassEntry<BlockCursedEarth> cursedEarth;
    public static BlockClassEntry<BlockRedstoneClock> redstoneClock;
    public static BlockCompressedEntry compressedCobblestone;
    public static BlockCompressedEntry compressedDirt;
    public static BlockCompressedEntry compressedSand;
    public static BlockCompressedEntry compressedGravel;
    public static BlockCompressedEntry compressedNetherack;
    public static ItemClassEntry<ItemFakeCopy> itemFakeCopy;
    public static ItemClassEntry<ItemGlassCutter> itemGlassCutter;
    public static ItemEnderShardEntry itemEnderShard;
    public static BlockEntry<BlockRedOrchid> blockRedOrchid;
    public static VoidEntry additionalVanillaRecipes;
    public static VoidEntry telportFix;
    public static ItemEntrySickle[] sickles;
    public static BlockClassEntry<BlockPowerOverload> overload;
    public static BlockClassEntry<BlockResonator> resonator;
    public static ItemEntry<ItemSunCrystal> sunCrystal;
    public static BlockEntry<BlockSpotlight> blockSpotlight;
    public static BlockClassEntry<BlockScreen> blockScreen;
    public static BlockEntry<BlockDecorativeSolid> decorativeSolid;
    public static ItemClassEntry<ItemIngredients> itemIngredients;
    public static ItemClassEntry<ItemGoldenLasso> goldenLasso;
    public static ItemEntry<ItemChickenRing> chickenRing;
    public static ItemEntry<ItemAngelRing> angelRing;
    public static ItemClassEntry<ItemPowerManager> powerManager;
    public static ItemClassEntry<ItemBagOfHolding> bagOfHolding;
    public static BlockClassEntry<BlockDecorativeGlass> decorativeGlass;
    public static BlockClassEntry<BlockIneffableGlass> strangeGlass;
    public static VoidEntry proddingStick;
    public static BlockClassEntry<BlockMoonStone> moonStone;
    public static MultiBlockEntry<BlockTransferPipe> pipe;
    public static BlockEntry<BlockTransferHolder> holder;
    public static BlockClassEntry<BlockPlayerChest> playerChest;
    public static ItemClassEntry<ItemWrench> wrench;
    public static ItemClassEntry<ItemBoomerang> boomerang;
    public static ItemClassEntry<ItemBook> book;
    public static ItemClassEntry<ItemContract> contract;
    public static BlockClassEntry<BlockWardChunkLoader> ward_chunkloader;
    public static ItemClassEntry<ItemFilterItems> filterItems;
    public static ItemClassEntry<ItemFilterFluids> filterFluids;
    public static final String CHEST_WOOD;
    public static ItemClassEntry<ItemGrocket> grocket;
    public static BlockClassEntry<BlockIndexer> indexer;
    public static ItemClassEntry<ItemIndexerRemote> indexerRemote;
    public static PotionEntry<PotionDoom> potionDoom;
    public static PotionEntry<PotionGravity> potionGravity;
    public static PotionEntry<PotionSecondChance> potionAntiDeath;
    public static PotionEntry<PotionNapalm> potionGreekFire;
    public static PotionEntry<PotionFizzyLifting> potionFizzy;
    public static PotionEntry<PotionRelapse> potionRelapse;
    public static PotionEntry<PotionLove> potionLove;
    public static PotionEntry<PotionPurge> potionPurge;
    public static VillagerEntrySimple alchemist;
    public static VillagerEntrySimple red_mechanic;
    public static BlockClassEntry<BlockCrafter> blockCrafter;
    public static BlockClassEntry<BlockAdvInteractor.Scanner> blockScanner;
    public static BlockClassEntry<BlockAdvInteractor.Mine> blockMiner;
    public static BlockClassEntry<BlockAdvInteractor.Use> blockUser;
    public static BlockClassEntry<BlockKlein> kleinFlask;
    public static BlockClassEntry<BlockDrum> drum;
    public static BlockClassEntry<BlockMachine> machineEntry;
    public static BlockClassEntry<BlockTeleporter> teleporter;
    public static DimensionEntry deep_dark;
    public static BlockClassEntry<BlockPowerTransmitter> transmitter;
    public static BlockClassEntry<BlockPowerBattery> battery;
    public static BlockClassEntry<BlockQuarryProxy> quarry_proxy;
    public static BlockClassEntry<BlockQuarry> quarry;
    public static DimensionEntry specialdim;
    public static BlockEntry<BlockSpike> spike_wood;
    public static BlockEntry<BlockSpike> spike_stone;
    public static BlockEntry<BlockSpike> spike_iron;
    public static BlockEntry<BlockSpike> spike_gold;
    public static BlockEntry<BlockSpike> spike_diamond;
    public static BlockEntry<BlockSpike> spike_creative;
    public static BlockClassEntry<BlockRedstoneLantern> redstoneLantern;
    public static BlockClassEntry<BlockLargishChest> largistChest;
    public static BlockClassEntry<BlockMiniChest> miniChest;
    public static BlockClassEntry<BlockRainbowGenerator> rainbowGenerator;
    public static ItemClassEntry<ItemMagicApple> magicApple;
    public static BlockClassEntry<BlockSimpleDecorative> simpleDecorative;
    public static BlockClassEntry<BlockCreativeChest> creativeChest;
    public static BlockClassEntry<BlockCreativeEnergy> creativeEnergy;
    public static BlockClassEntry<BlockCreativeHarvest> creativeHarvest;
    public static BlockClassEntry<BlockSynergy> synergyUnit;
    public static ItemClassEntry<ItemTrowel> trowel;
    public static ItemClassEntry<ItemBiomeMarker> biomeMarker;
    public static BlockClassEntry<BlockTerraformer> terraformer;
    public static BlockClassEntry<BlockTrashChest> trashChest;
    public static BlockClassEntry<BlockOpinium> openium;
    public static ItemClassEntry<ItemLawSword> lawSword;
    public static VillagerEntrySimple shadyMerchant;
    public static VoidEntry squidSpawnRestrictions;
    public static ItemClassEntry<ItemFlatTransferNode> flatTransferNode;
    public static BlockClassEntry<BlockAnalogCrafter> analogCrafter;
    public static BlockClassEntry<BlockDecorativeBedrock> decorativeBedrock;
    public static Entry<WorldWall> wallWorldEntry;
    public static ItemClassEntry<ItemCompoundBow> compoundBow;
    public static ItemClassEntry<ItemFireAxe> fireAxe;
    public static BlockClassEntry<BlockInteractionProxy> interactionProxy;
    
    public static void init() {
    }
    
    static {
        magical_wood = BlockDecorativeSolidWood.DecorStates.magical_wood;
        redstoneCrystal = ItemIngredients.Type.REDSTONE_CRYSTAL;
        stoneburnt = BlockDecorativeSolid.DecorStates.stoneburnt;
        snowGlobe = new ItemClassEntry<ItemSnowglobe>(ItemSnowglobe.class) {
            @Override
            public void addRecipes() {
                OreDictionary.registerOre("doorWood", Items.field_179570_aq);
                OreDictionary.registerOre("doorWood", Items.field_179572_au);
                OreDictionary.registerOre("doorWood", Items.field_179567_at);
                OreDictionary.registerOre("doorWood", Items.field_179569_ar);
                OreDictionary.registerOre("doorWood", Items.field_179571_av);
                OreDictionary.registerOre("doorWood", Items.field_179568_as);
                OreDictionary.registerOre("doorIron", Items.field_151139_aw);
                this.addShapeless("snow_globe", this.newStack(), "blockGlass", "treeSapling", Items.field_151126_ay, "doorWood", "logWood", "grass", Items.field_151079_bi, "netherStar");
            }
            
            @Override
            public void registerOres() {
                OreDictionary.registerOre("magic_snow_globe", this.newStack(1, 1));
            }
        };
        XU2Entries.wateringCan = new ItemClassEntry<ItemWateringCan>(ItemWateringCan.class) {
            @Override
            public void addRecipes() {
                this.addShaped("watering_can", this.newStackLowestDamage(), "S  ", "SBS", " S ", 'S', Blocks.field_150348_b, 'B', Items.field_151054_z);
            }
        };
        XU2Entries.creativeDestructionWand = new ItemEntry<ItemDestructionWand>("ItemCreativeDestructionWand") {
            public ItemDestructionWand initValue() {
                return new ItemDestructionWand(this.name.toLowerCase().substring(4), this.name, new float[] { 0.7490196f, 0.29411766f, 0.95686275f }, 49);
            }
        };
        XU2Entries.unstableIngots = new ItemClassEntry<ItemUnstableIngots>(ItemUnstableIngots.class) {
            @Override
            public void loadAdditionalConfig(final Configuration config) {
                ItemUnstableIngots.TIME_OUT = config.getInt("gameplay", "Unstable Ingot: Explosion Time", 200, 0, 2400, "Choose the time until explosion.");
                for (final String clazzName : config.get("gameplay", "Unstable Ingot: Allowed Classes", new String[] { ContainerWorkbench.class.getName() }, "Choose allowed container classnames.", false, -1, (Pattern)null).getStringList()) {
                    Label_0091: {
                        Class<?> aClass;
                        try {
                            aClass = Class.forName(clazzName);
                        }
                        catch (final ClassNotFoundException ignore) {
                            break Label_0091;
                        }
                        ItemUnstableIngots.ALLOWED_CLASSES.add(aClass);
                    }
                }
            }
            
            @Override
            public void registerOres() {
                OreDictionary.registerOre("ingotUnstable", this.newStack(1, 0));
                OreDictionary.registerOre("ingotUnstable", this.newStack(1, 2));
                OreDictionary.registerOre("nuggetUnstable", this.newStack(1, 1));
            }
            
            @Override
            public void addRecipes() {
                ((ItemUnstableIngots)this.value).addRecipes();
            }
        };
        XU2Entries.buildersWand = new ItemEntry<ItemBuildersWand>("ItemBuildersWand") {
            public ItemBuildersWand initValue() {
                return new ItemBuildersWand(this.name, 9, this.name.toLowerCase().substring(4), new float[] { 0.95686275f, 0.9019608f, 0.30588236f });
            }
            
            @Override
            public void addRecipes() {
                CraftingHelper.addShaped("builders_wand", this.newStack(), "  G", " W ", "W  ", 'W', XU2Entries.magical_wood, 'G', "ingotGold");
            }
            
            @Override
            public void addAchievements() {
                AchievementHelper.addAchievement("Builders Wand", "Places blocks on blocks", this, XU2Entries.magical_wood);
            }
        };
        XU2Entries.destructionWand = new ItemEntry<ItemDestructionWand>("ItemDestructionWand") {
            public ItemDestructionWand initValue() {
                return new ItemDestructionWand(this.name.toLowerCase().substring(4), this.name, new float[] { 0.95686275f, 0.9019608f, 0.30588236f }, 9);
            }
            
            @Override
            public void addAchievements() {
                AchievementHelper.addAchievement("Destruction Wand", "Breaks blocks", this, XU2Entries.buildersWand);
            }
            
            @Override
            public void addRecipes() {
                CraftingHelper.addShaped("destruction_wand", this.newStack(), " GG", " WG", "W  ", 'W', XU2Entries.magical_wood, 'G', "ingotGold");
            }
        };
        XU2Entries.creativeBuildersWand = new ItemEntry<ItemBuildersWand>("ItemCreativeBuildersWand") {
            public ItemBuildersWand initValue() {
                return new ItemBuildersWand(this.name, 49, "creativebuilderswand", new float[] { 0.7490196f, 0.29411766f, 0.95686275f });
            }
        };
        XU2Entries.soundMuffler = new BlockClassEntry<BlockSoundMuffler>(BlockSoundMuffler.class, new Class[] { TileSoundMuffler.class }) {
            @Override
            public void addRecipes() {
                this.addShapeless("sound_muffler", (Block)this.value, Blocks.field_150325_L, Blocks.field_150323_B);
            }
        };
        XU2Entries.blockEnderLilly = new BlockClassEntry<BlockEnderLilly>(BlockEnderLilly.class, new Class[0]) {
            final IBlockState target = Blocks.field_150377_bs.func_176223_P();
            
            @Override
            public void postInit() {
                RareSeedHandler.register(this.newStack(1), 0.0078125);
                SingleChunkWorldGenManager.register(new SingleChunkGen("EnderLillies", 0) {
                    @Override
                    public void genChunk(final Chunk chunk, final Object provider, final Random random) {
                        if (!CompatHelper112.isChunkProviderEnd(provider)) {
                            return;
                        }
                        final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
                        final int dx = random.nextInt(16);
                        final int dz = random.nextInt(16);
                        final int dy = chunk.func_76611_b(dx, dz) - 1;
                        if (dy <= 0) {
                            return;
                        }
                        pos.func_181079_c(dx, dy, dz);
                        final IBlockState blockState = chunk.func_177435_g((BlockPos)pos);
                        if (blockState == BlockClassEntry.this.target) {
                            pos.func_181079_c(dx, dy + 1, dz);
                            if (this.isAir(chunk, (BlockPos)pos)) {
                                this.setBlockState(chunk, (BlockPos)pos, ((BlockEnderLilly)BlockClassEntry.this.value).FULLY_GROWN_STATE);
                            }
                        }
                    }
                });
            }
        }.setItemClass(ItemBlockPlantable.class);
        XU2Entries.decorativeSolidWood = new BlockClassEntry<BlockDecorativeSolidWood>(BlockDecorativeSolidWood.class, new Class[0]) {
            @Override
            public void addAchievements() {
                AchievementHelper.addAchievement("Magical Wood", "*snicker*", XU2Entries.magical_wood, null);
            }
            
            @Override
            public void addRecipes() {
                for (final BlockDecorativeSolidWood.DecorStates decorState : BlockDecorativeSolidWood.DecorStates.values()) {
                    decorState.addRecipes();
                }
            }
        };
        XU2Entries.trashCan = new BlockClassEntry<BlockTrashCan>(BlockTrashCan.class, new Class[] { TileTrashCan.class }) {
            @Override
            public void addRecipes() {
                this.addShaped("trash_can", (Block)this.value, "SSS", "CcC", "CCC", 'S', "stone", 'C', "cobblestone", 'c', XU2Entries.CHEST_WOOD);
            }
        };
        XU2Entries.trashCanFluid = new BlockClassEntry<BlockTrashCan.Fluid>("TrashCanFluid", BlockTrashCan.Fluid.class, new Class[] { TileTrashCanFluids.class }) {
            @Override
            public void addRecipes() {
                this.addShaped("trash_can_fluid", (Block)this.value, "SSS", "CcC", "CCC", 'S', "stone", 'C', "cobblestone", 'c', Items.field_151133_ar);
            }
        };
        XU2Entries.trashCanEnergy = new BlockClassEntry<BlockTrashCan.Energy>("TrashCanEnergy", BlockTrashCan.Energy.class, new Class[] { TileTrashCanEnergy.class }) {
            @Override
            public void addRecipes() {
                this.addShaped("trash_can_energy", (Block)this.value, "SSS", "CcC", "CCC", 'S', "stone", 'C', "cobblestone", 'c', "blockRedstone");
            }
        };
        XU2Entries.angelBlock = new BlockEntry<BlockAngelBlock>("AngelBlock", new Class[0]) {
            public BlockAngelBlock initValue() {
                return new BlockAngelBlock();
            }
            
            @Override
            public void addRecipes() {
                this.addShaped("angel_block", this.newStack(1), " G ", "WOW", 'G', "ingotGold", 'W', Items.field_151008_G, 'O', Blocks.field_150343_Z);
            }
        }.setItemClass(ItemAngelBlock.class);
        XU2Entries.passiveGenerator = new BlockClassEntry<BlockPassiveGenerator>(BlockPassiveGenerator.class, new Class[] { TilePassiveGenerator.class, TilePowerHandCrank.class }) {
            @Override
            public void addRecipes() {
                for (final BlockPassiveGenerator.GeneratorType generatorTypes : BlockPassiveGenerator.GeneratorType.values()) {
                    generatorTypes.addRecipe();
                }
            }
            
            @Override
            public void addAchievements() {
                for (final BlockPassiveGenerator.GeneratorType generatorTypes : BlockPassiveGenerator.GeneratorType.values()) {
                    generatorTypes.registerAchievements();
                }
            }
        };
        XU2Entries.mobSpawner = new BlockClassEntry<BlockSuperMobSpawner>(BlockSuperMobSpawner.class, (Class<? extends TileEntity>[])new Class[] { TileSuperMobSpawner.class });
        XU2Entries.cursedEarth = new BlockClassEntry<BlockCursedEarth>(BlockCursedEarth.class, new Class[0]) {
            @Override
            public void loadAdditionalConfig(final Configuration config) {
                Collections.addAll(BlockCursedEarth.entity_blacklist, config.getStringList("Cursed Earth Entity BlackList", "gameplay", new String[0], "Add an entity id (mod:name) to this list to prevent cursed earth from spawning it."));
            }
        };
        XU2Entries.redstoneClock = new BlockClassEntry<BlockRedstoneClock>(BlockRedstoneClock.class, new Class[0]) {
            @Override
            public void addRecipes() {
                this.addShaped("redstone_clock", (Block)this.value, "SRS", "RTR", "SRS", 'S', "stone", 'T', Blocks.field_150429_aA, 'R', "dustRedstone");
            }
        };
        XU2Entries.compressedCobblestone = new BlockCompressedEntry(Blocks.field_150347_e, "cobblestone", 8);
        XU2Entries.compressedDirt = new BlockCompressedEntry(Blocks.field_150346_d, "dirt", 4);
        XU2Entries.compressedSand = new BlockCompressedEntry((Block)Blocks.field_150354_m, "sand", 2);
        XU2Entries.compressedGravel = new BlockCompressedEntry(Blocks.field_150351_n, "gravel", 2);
        XU2Entries.compressedNetherack = new BlockCompressedEntry(Blocks.field_150424_aL, "netherrack", 6);
        XU2Entries.itemFakeCopy = new ItemClassEntry<ItemFakeCopy>(ItemFakeCopy.class);
        XU2Entries.itemGlassCutter = new ItemClassEntry<ItemGlassCutter>(ItemGlassCutter.class) {
            @Override
            public void addRecipes() {
                this.addShaped("glass_cutter", (Item)this.value, "  i", " si", "i  ", 's', "stickWood", 'i', "ingotIron");
            }
        };
        XU2Entries.itemEnderShard = new ItemEnderShardEntry();
        XU2Entries.blockRedOrchid = new BlockClassEntry<BlockRedOrchid>(BlockRedOrchid.class, new Class[0]) {
            @Override
            public void postInit() {
                SingleChunkWorldGenManager.register(new SingleChunkGen("RedOrchid", 0) {
                    @Override
                    public void genChunk(final Chunk chunk, final Object provider, final Random random) {
                        final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
                        for (int i = 0; i < 256; ++i) {
                            final int dx = random.nextInt(16);
                            final int dz = random.nextInt(16);
                            final int dy = 1 + random.nextInt(32);
                            pos.func_181079_c(dx, dy, dz);
                            Block block = chunk.func_177435_g((BlockPos)pos).func_177230_c();
                            if (block == Blocks.field_150450_ax || block == Blocks.field_150439_ay) {
                                for (int j = 1; j < 3; ++j) {
                                    pos.func_181079_c(dx, dy + j, dz);
                                    block = chunk.func_177435_g((BlockPos)pos).func_177230_c();
                                    if (block == Blocks.field_150350_a) {
                                        this.report(chunk, dx, dy, dz);
                                        this.setBlockState(chunk, (BlockPos)pos, ((BlockRedOrchid)BlockClassEntry.this.value).FULLY_GROWN_STATE);
                                        break;
                                    }
                                    if (block != Blocks.field_150450_ax && block != Blocks.field_150439_ay) {
                                        break;
                                    }
                                }
                            }
                        }
                    }
                });
                RareSeedHandler.register(this.newStack(1), 0.015625);
            }
        }.setItemClass(ItemBlockPlantable.class);
        XU2Entries.additionalVanillaRecipes = new VoidEntry("additionalVanillaRecipes") {
            @Override
            public void addRecipes() {
                CraftingHelper.addRecipe((IRecipe)new AlwaysLast.XUShapedRecipeAlwaysLast(CraftingHelper.createLocation("shortcut_chest"), new ItemStack((Block)Blocks.field_150486_ae, 4), new Object[] { "WWW", "W W", "WWW", 'W', "logWood" }));
                CraftingHelper.addRecipe((IRecipe)new AlwaysLast.XUShapedRecipeAlwaysLast(CraftingHelper.createLocation("shortcut_stick"), new ItemStack(Items.field_151055_y, 16), new Object[] { "W", "W", 'W', "logWood" }));
                CraftingHelper.addRecipe((IRecipe)new AlwaysLast.XUShapedRecipeAlwaysLast(CraftingHelper.createLocation("shortcut_hopper"), new ItemStack((Block)Blocks.field_150438_bZ, 1), new Object[] { "IWI", "IWI", " I ", 'W', "logWood", 'I', "ingotIron" }));
            }
        };
        XU2Entries.telportFix = new VoidEntry("sendCapabilitiesAfterDimensionChange") {
            @Override
            public void preInitLoad() {
                MinecraftForge.EVENT_BUS.register((Object)TeleportCapabilitiesUpdateHandler.class);
            }
        };
        XU2Entries.sickles = new ItemEntrySickle[] { new ItemEntrySickle(0), new ItemEntrySickle(1), new ItemEntrySickle(2), new ItemEntrySickle(3), new ItemEntrySickle(4) };
        XU2Entries.overload = new BlockClassEntry<BlockPowerOverload>(BlockPowerOverload.class, (Class<? extends TileEntity>[])new Class[] { TilePowerOverload.class });
        XU2Entries.resonator = new BlockClassEntry<BlockResonator>(BlockResonator.class, new Class[] { TileResonator.class }) {
            @Override
            public void preInitRegister() {
                super.preInitRegister();
                ResonatorRecipes.registerRecipe = TileResonator::register;
                ResonatorRecipes.removeRecipe = TileResonator::removeRecipe;
            }
            
            @Override
            public void addAchievements() {
                AchievementHelper.addAchievement("Power Resonator", "Imbue energy to objects", this, BlockPassiveGenerator.GeneratorType.SOLAR);
            }
            
            @Override
            public void addRecipes() {
                this.addShaped("resonator", this.newStack(1), "RCR", "IcI", "III", 'I', "ingotIron", 'R', "dustRedstone", 'C', "blockCoal", 'c', XU2Entries.redstoneCrystal);
            }
        };
        XU2Entries.sunCrystal = new ItemClassEntry<ItemSunCrystal>(ItemSunCrystal.class) {
            IItemStackMaker EMPTY_GEM = this::newStackLowestDamage;
            
            @Override
            public void addAchievements() {
                AchievementHelper.addAchievement("Luminescent Potential", "Collect the suns rays", this.EMPTY_GEM, XU2Entries.resonator);
                AchievementHelper.addAchievement("Sun Crystal", "Light through walls", this, this.EMPTY_GEM);
            }
            
            @Override
            public void addRecipes() {
                this.addShapeless("sun_crystal", this.newStackLowestDamage(), "gemDiamond", "dustGlowstone", "dustGlowstone", "dustGlowstone", "dustGlowstone");
            }
        };
        XU2Entries.blockSpotlight = new BlockClassEntry<BlockSpotlight>(BlockSpotlight.class, new Class[] { TileSpotlight.class }) {
            @Override
            public void addAchievements() {
            }
            
            @Override
            public void addRecipes() {
            }
        };
        XU2Entries.blockScreen = new BlockClassEntry<BlockScreen>(BlockScreen.class, new Class[] { TileScreen.class }) {
            @Override
            public void loadAdditionalConfig(final Configuration config) {
                BlockScreen.maxSize = 262144;
            }
            
            @Override
            public void addAchievements() {
                AchievementHelper.addAchievement("Screen", "For you viewing pleasure", this, XU2Entries.stoneburnt);
            }
            
            @Override
            public void addRecipes() {
                CraftingHelper.addShaped("screen", this.newStack(1), true, "BBB", "ERE", 'R', XU2Entries.redstoneCrystal, 'B', XU2Entries.stoneburnt, 'E', XU2Entries.itemEnderShard.newStack());
            }
        };
        XU2Entries.decorativeSolid = new BlockClassEntry<BlockDecorativeSolid>(BlockDecorativeSolid.class, new Class[0]) {
            @Override
            public void addAchievements() {
                AchievementHelper.addAchievement("Powered Stone", "Stone that conducts intense amounts of energy", XU2Entries.stoneburnt, XU2Entries.resonator);
            }
            
            @Override
            public void addRecipes() {
                for (final BlockDecorativeSolid.DecorStates decorState : BlockDecorativeSolid.DecorStates.values()) {
                    decorState.addRecipes();
                }
            }
            
            @Override
            public void postInit() {
            }
        };
        XU2Entries.itemIngredients = new ItemClassEntry<ItemIngredients>(ItemIngredients.class) {
            @Override
            public void registerOres() {
                for (final ItemIngredients.Type type : ItemIngredients.Type.values()) {
                    type.registerOres();
                }
            }
            
            @Override
            public void preInitRegister() {
                super.preInitRegister();
                for (final ItemIngredients.Type type : ItemIngredients.Type.values()) {
                    type.preInitRegister();
                }
            }
            
            @Override
            public void addAchievements() {
                for (final ItemIngredients.Type type : ItemIngredients.Type.values()) {
                    type.addAchievement();
                }
            }
            
            @Override
            public void addRecipes() {
                for (final ItemIngredients.Type type : ItemIngredients.Type.values()) {
                    type.addRecipes();
                }
            }
        };
        XU2Entries.goldenLasso = new ItemClassEntry<ItemGoldenLasso>(ItemGoldenLasso.class) {
            @Override
            public void addAchievements() {
                AchievementHelper.addAchievement("Golden Lasso", "Animal Transport", this.getOreDicMaker(), XU2Entries.magical_wood);
                AchievementHelper.addAchievement("Cursed Lasso", "Evil Monster Capture", this.getMetaMaker(1), this.getOreDicMaker());
            }
            
            @Override
            public void addRecipes() {
                final ResourceLocation location = CraftingHelper.createLocation("golden_lasso");
                CraftingHelper.addRecipe((IRecipe)new EnchantRecipe(location, (IRecipe)new XUShapedRecipe(location, this.newStack(1, 0), new Object[] { "gsg", "s s", "gsg", 's', Items.field_151007_F, 'g', "nuggetGold" }), 8, (List<List<ItemStack>>)ImmutableList.of((Object)OreDictionary.getOres("nuggetGold"), (Object)ImmutableList.of((Object)new ItemStack(Items.field_151007_F)), (Object)OreDictionary.getOres("nuggetGold"), (Object)ImmutableList.of((Object)new ItemStack(Items.field_151007_F)), (Object)ImmutableList.of(), (Object)ImmutableList.of((Object)new ItemStack(Items.field_151007_F)), (Object)OreDictionary.getOres("nuggetGold"), (Object)ImmutableList.of((Object)new ItemStack(Items.field_151007_F)), (Object)OreDictionary.getOres("nuggetGold")), new int[] { 3, 3 }));
                this.addShapeless("golden_lasso_evil", this.newStack(1, 1), this.newStack(1, 0), XU2Entries.itemIngredients.isActive() ? ItemIngredients.Type.EVIL_DROP.newStack() : new ItemStack(Items.field_151144_bL, 1, 1));
            }
        };
        XU2Entries.chickenRing = new ItemClassEntry<ItemChickenRing>(ItemChickenRing.class) {
            @Override
            public void addRecipes() {
                this.addShaped("chicken_ring", this.newStack(1, 0), "FIF", "ICI", "rIr", 'F', "feather", 'I', "ingotIron", 'r', XU2Entries.redstoneCrystal, 'C', ItemGoldenLasso.newCraftingStack((Class<? extends Entity>)EntityChicken.class));
                this.addShaped("squid_ring", this.newStack(1, 1), "bdb", "sre", "bdb", 'b', "dyeBlack", 'd', "gemDiamond", 's', ItemGoldenLasso.newCraftingStack((Class<? extends Entity>)EntitySquid.class), 'e', Items.field_151079_bi, 'r', this.newStack(1, 0));
            }
        };
        XU2Entries.angelRing = new ItemClassEntry<ItemAngelRing>(ItemAngelRing.class) {
            @Override
            public void addRecipes() {
                final Object[] leftWing = { "blockGlass", Items.field_151008_G, "dyePurple", Items.field_151116_aA, "nuggetGold", new ItemStack(Items.field_151044_h, 1, 0) };
                final Object[] rightWing = { "blockGlass", Items.field_151008_G, "dyePink", Items.field_151116_aA, "nuggetGold", new ItemStack(Items.field_151044_h, 1, 1) };
                for (int i = 0; i < leftWing.length; ++i) {
                    this.addShaped("angel_ring_" + i, this.newStack(1, i), !Objects.equal(leftWing[i], rightWing[i]), "LGR", "GrG", "BGH", 'L', leftWing[i], 'R', rightWing[i], 'B', ItemGoldenLasso.newCraftingStack((Class<? extends Entity>)EntityBat.class), 'G', "ingotGold", 'r', XU2Entries.chickenRing.isActive() ? XU2Entries.chickenRing.newStack(1, 1) : XU2Entries.redstoneCrystal, 'H', ItemGoldenLasso.newCraftingStack((Class<? extends Entity>)EntityGhast.class));
                    this.addShapeless("angel_ring_convert_" + i, this.newStack(1, i), leftWing[i], this.newWildcardStack(), rightWing[i]);
                }
            }
        };
        XU2Entries.powerManager = new ItemClassEntry<ItemPowerManager>(ItemPowerManager.class) {
            @Override
            public void addRecipes() {
                this.addShaped("power_manager", this.newStack(1), " c", "ss", "ss", 's', "stone", 'c', XU2Entries.redstoneCrystal);
            }
        };
        XU2Entries.bagOfHolding = new ItemClassEntry<ItemBagOfHolding>(ItemBagOfHolding.class) {
            @Override
            public void addRecipes() {
                this.addShaped("bag_of_holding", this.newStack(), "ggg", "cBc", "ggg", 'g', "ingotGold", 'c', XU2Entries.CHEST_WOOD, 'B', XU2Entries.magical_wood);
            }
        };
        XU2Entries.decorativeGlass = new BlockClassEntry<BlockDecorativeGlass>(BlockDecorativeGlass.class, new Class[0]) {
            @Override
            public void addAchievements() {
                AchievementHelper.addAchievement("Powered Glass", "Glass that gives off energy", BlockDecorativeGlass.DecorStates.glass_redstone, XU2Entries.resonator);
            }
            
            @Override
            public void addRecipes() {
                for (final BlockDecorativeGlass.DecorStates decorState : BlockDecorativeGlass.DecorStates.values()) {
                    decorState.addRecipes();
                }
            }
        };
        XU2Entries.strangeGlass = new BlockClassEntry<BlockIneffableGlass>(BlockIneffableGlass.class, new Class[0]) {
            @Override
            public void addRecipes() {
                for (final BlockIneffableGlass.DecorStates decorStates : BlockIneffableGlass.DecorStates.values()) {
                    decorStates.addRecipes();
                }
            }
        };
        XU2Entries.proddingStick = new VoidEntry("WoodenStickPoke") {
            @Override
            public void postInit() {
                ProddingStickHandler.register();
            }
        };
        XU2Entries.moonStone = new BlockClassEntry<BlockMoonStone>(BlockMoonStone.class, new Class[0]) {
            @Override
            public void postInit() {
                SingleChunkWorldGenManager.register(new SingleChunkGen("MoonStone", 0) {
                    public IBlockState defaultState = ((BlockMoonStone)BlockClassEntry.this.value).func_176223_P();
                    
                    @Override
                    public void genChunk(final Chunk chunk, final Object provider, final Random random) {
                        for (int i = 0; i < 4; ++i) {
                            final int dx = 1 + random.nextInt(14);
                            final int dy = 1 + random.nextInt(64);
                            final int dz = 1 + random.nextInt(14);
                            final BlockPos pos = new BlockPos(dx, dy, dz);
                            if (chunk.func_177435_g(pos) == BlockMoonStone.mimicState) {
                                for (final EnumFacing facing : EnumFacing.values()) {
                                    if (this.isAir(chunk, pos, facing)) {
                                        this.setBlockState(chunk, pos, this.defaultState);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                });
            }
        }.setItemClass(null);
        XU2Entries.pipe = new MultiBlockEntry<BlockTransferPipe>(BlockTransferPipe.stateBuilder, "pipe") {
            @Override
            public void addAchievements() {
                AchievementHelper.addAchievement("Pipes!", "Point to Point Transport", this, XU2Entries.resonator);
            }
            
            @Override
            public void addRecipes() {
                this.addShaped("transfer_pipes", this.newStack(64), "SSS", "GRG", "SSS", 'S', new ItemStack((Block)Blocks.field_150333_U), 'G', "blockGlass", 'R', "dustRedstone");
            }
        }.setItemBlockClass(ItemBlockPipe.class);
        XU2Entries.holder = new BlockClassEntry<BlockTransferHolder>(BlockTransferHolder.class, new Class[] { TileTransferHolder.class }) {
            @Override
            public String getConfigLabel() {
                return XU2Entries.pipe.getConfigLabel();
            }
        }.setItemClass(null);
        XU2Entries.playerChest = new BlockClassEntry<BlockPlayerChest>(BlockPlayerChest.class, new Class[] { TilePlayerChest.class }) {
            @Override
            public void addRecipes() {
                this.addShaped("player_chest", (Block)this.value, "SSS", "SCS", "ScS", 'S', XU2Entries.stoneburnt, 'C', Blocks.field_150477_bB, 'c', XU2Entries.redstoneCrystal);
            }
        };
        XU2Entries.wrench = new ItemClassEntry<ItemWrench>(ItemWrench.class) {
            @Override
            public void addAchievements() {
                AchievementHelper.addAchievement("Wrench", "Wrench it!", this, null);
            }
            
            @Override
            public void addRecipes() {
                this.addShaped("wrench", this.newStack(1), " RS", " Sr", "S  ", 'S', "ingotIron", 'R', "dyeRed", 'r', "dustRedstone");
            }
        };
        XU2Entries.boomerang = new ItemClassEntry<ItemBoomerang>(ItemBoomerang.class) {
            @Override
            public void addAchievements() {
                AchievementHelper.addAchievement("Boomerang", "It returns", this, XU2Entries.magical_wood);
            }
            
            @Override
            public void init() {
            }
            
            @Override
            public void addRecipes() {
                this.addShaped("boomerang", this.newStack(1), " W ", "W W", 'W', XU2Entries.magical_wood);
            }
            
            @Override
            public void postInit() {
                BlockDispenser.field_149943_a.func_82595_a((Object)this.value, (Object)new BehaviorDefaultDispenseItem() {
                    @Nonnull
                    public ItemStack func_82487_b(final IBlockSource source, final ItemStack stack) {
                        final World world = source.func_82618_k();
                        final TileEntity tile = source.func_150835_j();
                        final WeakReference<EntityBoomerang> reference = EntityBoomerang.getBoomerangOwners(world).get(tile);
                        final EntityBoomerang t;
                        if (reference != null && (t = reference.get()) != null && !t.field_70128_L) {
                            return stack;
                        }
                        final IPosition position = BlockDispenser.func_149939_a(source);
                        final IBlockState iBlockState = source.func_189992_e();
                        final EnumFacing direction = (EnumFacing)iBlockState.func_177229_b((IProperty)BlockDispenser.field_176441_a);
                        final EntityBoomerang boomerang = new EntityBoomerang(world, position.func_82615_a(), position.func_82617_b(), position.func_82616_c(), stack, tile);
                        boomerang.func_70186_c(direction.func_82601_c(), direction.func_96559_d(), direction.func_82599_e(), 0.75f, 4.0f);
                        world.func_72838_d((Entity)boomerang);
                        return stack;
                    }
                    
                    protected void func_82485_a(final IBlockSource source) {
                        source.func_82618_k().func_175669_a(1002, source.func_180699_d(), 0);
                    }
                });
            }
        };
        XU2Entries.book = new ItemClassEntry<ItemBook>(ItemBook.class) {
            @Override
            public void addRecipes() {
                CraftingHelper.addShapeless("manual", this.newStack(1), ImmutableList.of((Object)new ItemStack(Items.field_151122_aG, 1, 32767), (Object)new ItemStack(Items.field_151099_bA, 1, 32767), (Object)new ItemStack(Items.field_151164_bB, 1, 32767)), "ingotGold", Blocks.field_150343_Z);
            }
        };
        XU2Entries.contract = new ItemClassEntry<ItemContract>(ItemContract.class) {
            @Override
            public void addRecipes() {
                CraftingHelper.addShapeless("contract", this.newStack(1), Items.field_151008_G, Items.field_151121_aF, Items.field_151069_bo, "dyeBlack");
            }
            
            @Override
            public void addAchievements() {
                AchievementHelper.addAchievement("Villager Contract", "Head of Villager Soul Resources", this, XU2Entries.goldenLasso.getOreDicMaker());
            }
        };
        XU2Entries.ward_chunkloader = new BlockClassEntry<BlockWardChunkLoader>("ChunkLoader", BlockWardChunkLoader.class, new Class[] { TileChunkLoader.class }) {
            @Override
            public void addRecipes() {
                CraftingHelper.addShaped("chunk_loader", this.newStack(1), "SES", "SLS", " S ", 'S', "stickWood", 'E', ItemIngredients.Type.EYE_REDSTONE.newStack(1), 'L', ItemGoldenLasso.newCraftingVillagerStack(true, null));
            }
            
            @Override
            public void addAchievements() {
                AchievementHelper.addAchievement("Chunk Loader", "Persistence", this, XU2Entries.contract);
            }
        };
        XU2Entries.filterItems = new ItemClassEntry<ItemFilterItems>("Filter", ItemFilterItems.class) {
            @Override
            public void addRecipes() {
                this.addShaped("filter_items", this.newStack(), "rsr", "sSs", "rsr", 'r', "dustRedstone", 's', "stickWood", 'S', "string");
            }
        };
        XU2Entries.filterFluids = new ItemClassEntry<ItemFilterFluids>(ItemFilterFluids.class) {
            @Override
            public void addRecipes() {
                this.addShaped("filter_fluids", this.newStack(), "rsr", "sSs", "rsr", 'r', "gemLapis", 's', "stickWood", 'S', "string");
            }
        };
        CHEST_WOOD = OreDicHelper.extendVanillaOres("chestWood", new ItemStack((Block)Blocks.field_150486_ae), new ItemStack(Blocks.field_150447_bR));
        XU2Entries.grocket = new ItemClassEntry<ItemGrocket>(ItemGrocket.class) {
            @Override
            public void addRecipes() {
                CraftingHelper.addShaped("transfer_node_items", this.newStack(4, GrocketType.TRANSFER_NODE_ITEMS.ordinal()), "RPR", "SCS", 'P', XU2Entries.pipe, 'R', "dustRedstone", 'S', "stone", 'C', XU2Entries.CHEST_WOOD);
                CraftingHelper.addShaped("transfer_filter_items", this.newStack(4, GrocketType.FILTER_ITEMS.ordinal()), "RFR", "SPS", 'P', XU2Entries.pipe, 'F', XU2Entries.filterItems, 'R', "dustRedstone", 'S', "stone");
                CraftingHelper.addShapeless("transfer_pipe_filter", this.newStack(4, GrocketType.FILTER_PIPE.ordinal()), XU2Entries.pipe, XU2Entries.filterItems, "dustRedstone");
                CraftingHelper.addShaped("transfer_node_fluids", this.newStack(4, GrocketType.TRANSFER_NODE_FLUIDS.ordinal()), "RPR", "SCS", 'P', XU2Entries.pipe, 'R', "dustRedstone", 'S', "stone", 'C', Items.field_151133_ar);
                CraftingHelper.addShaped("transfer_node_items_retrieve", this.newStack(2, GrocketType.TRANSFER_NODE_ITEMS_RETRIEVE.ordinal()), " E ", "NSN", " E ", 'E', Items.field_151079_bi, 'N', this.newStack(1, GrocketType.TRANSFER_NODE_ITEMS.ordinal()), 'S', "gemEmerald");
                CraftingHelper.addShaped("transfer_node_fluids_retrieve", this.newStack(2, GrocketType.TRANSFER_NODE_FLUIDS_RETRIEVE.ordinal()), " E ", "NSN", " E ", 'E', Items.field_151079_bi, 'N', this.newStack(1, GrocketType.TRANSFER_NODE_FLUIDS.ordinal()), 'S', "gemDiamond");
                CraftingHelper.addShaped("transfer_node_energy", this.newStack(1, GrocketType.TRANSFER_NODE_ENERGY.ordinal()), "RPR", "SCS", 'P', XU2Entries.pipe, 'R', "dustRedstone", 'S', "ingotGold", 'C', Blocks.field_150451_bX);
            }
            
            @Override
            public void addAchievements() {
                AchievementHelper.addAchievement("Transfer Nodes", "Simple Item Management", (IItemStackMaker)this.metaCache.getUnchecked((Object)0), XU2Entries.pipe);
            }
            
            @Override
            public String getConfigLabel() {
                return XU2Entries.pipe.getConfigLabel();
            }
        };
        XU2Entries.indexer = new BlockClassEntry<BlockIndexer>(BlockIndexer.class, new Class[] { TileIndexer.class }) {
            @Override
            public void addRecipes() {
                this.addShaped("indexer", (Block)this.value, "SCS", "SsS", "SCS", 'S', XU2Entries.stoneburnt, 'C', XU2Entries.redstoneCrystal, 's', XU2Entries.blockScreen);
            }
            
            @Override
            public void addAchievements() {
                AchievementHelper.addAchievement("Indexer", "Item Retrieval", this, XU2Entries.grocket.getMetaMaker(0));
            }
        };
        XU2Entries.indexerRemote = new ItemClassEntry<ItemIndexerRemote>(ItemIndexerRemote.class) {
            @Override
            public void addRecipes() {
                this.addShaped("indexer_remote", (Item)this.value, "SCS", "SsS", "SCS", 'S', "stone", 'C', ItemIngredients.Type.EYE_REDSTONE, 's', XU2Entries.blockScreen.newStack());
            }
            
            @Override
            public void addAchievements() {
                AchievementHelper.addAchievement("Remote Indexing", "Item Retrieval at distance", this, XU2Entries.indexer);
            }
        };
        XU2Entries.potionDoom = new PotionEntry<PotionDoom>("potion_doom", "Kills in 60 seconds.") {
            @Override
            public void registerTypesAndRecipes() {
                final PotionType doom = PotionsHelper.registerPotionType(new PotionEffect((Potion)this.value, 1200));
            }
            
            @Override
            protected PotionDoom initValue() {
                return new PotionDoom();
            }
        };
        XU2Entries.potionGravity = new PotionEntry<PotionGravity>("potion_gravity", "Pulls fliers down to the ground.") {
            public PotionGravity initValue() {
                return new PotionGravity();
            }
            
            @Override
            public void registerTypesAndRecipes() {
                final PotionType antiFlying = PotionsHelper.registerPotionType(new PotionEffect((Potion)this.value, 1200));
                BrewingRecipeRegistry.addRecipe(PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), PotionsHelper.getAwkwardPotionType()), "obsidian", PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), antiFlying));
                final PotionType antiFlying2 = PotionsHelper.registerDerivedPotionType(new PotionEffect((Potion)this.value, 9600), antiFlying, ".long");
                BrewingRecipeRegistry.addRecipe(PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), antiFlying), "dustRedstone", PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), antiFlying2));
            }
        };
        XU2Entries.potionAntiDeath = new PotionEntry<PotionSecondChance>("potion_second_chance", "Will save from death but only once.") {
            public PotionSecondChance initValue() {
                return new PotionSecondChance();
            }
            
            @Override
            public void registerTypesAndRecipes() {
                final PotionType antiDeath = PotionsHelper.registerPotionType(new PotionEffect((Potion)this.value, 2400));
                BrewingRecipeRegistry.addRecipe(PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), PotionsHelper.getVanillaType("strong_healing")), new ItemStack(Items.field_151153_ao, 1, 1), PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), antiDeath));
            }
        };
        XU2Entries.potionGreekFire = new PotionEntry<PotionNapalm>("potion_greek_fire", "Creates a fire that cannot be extenguished") {
            @Override
            public void registerTypesAndRecipes() {
                final PotionType greekFire = PotionsHelper.registerPotionType(new PotionEffect((Potion)this.value, 2400));
                final PotionType oily = PotionsHelper.newGenericPotion("Oily");
                BrewingRecipeRegistry.addRecipe(PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), PotionsHelper.getAwkwardPotionType()), new ItemStack(Items.field_185164_cV), PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), oily));
                BrewingRecipeRegistry.addRecipe(PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), oily), new ItemStack(Items.field_151129_at), PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), greekFire));
            }
            
            public PotionNapalm initValue() {
                return new PotionNapalm();
            }
        };
        XU2Entries.potionFizzy = new PotionEntry<PotionFizzyLifting>("potion_fizzy_lifting", null) {
            @Override
            public void registerTypesAndRecipes() {
                final PotionType greekFire = PotionsHelper.registerPotionType(new PotionEffect((Potion)this.value, 600));
                BrewingRecipeRegistry.addRecipe(PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), PotionTypes.field_185238_j), new ItemStack(Items.field_151102_aT), PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), greekFire));
            }
            
            public PotionFizzyLifting initValue() {
                return new PotionFizzyLifting();
            }
        };
        XU2Entries.potionRelapse = new PotionEntry<PotionRelapse>("potion_relapse", "Negative potion effects resist being cured.") {
            @Override
            public void registerTypesAndRecipes() {
                final PotionType relapse = PotionsHelper.registerPotionType(new PotionEffect((Potion)this.value, 9600));
                BrewingRecipeRegistry.addRecipe((IBrewingRecipe)new BrewingOreRecipe(PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), PotionsHelper.getAwkwardPotionType()), (List)Lists.newArrayList((Object[])new ItemStack[] { new ItemStack(Blocks.field_150428_aP) }), PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), relapse)));
            }
            
            public PotionRelapse initValue() {
                return new PotionRelapse();
            }
        };
        XU2Entries.potionLove = new PotionEntry<PotionLove>("potion_love", null) {
            public PotionLove initValue() {
                return new PotionLove();
            }
            
            @Override
            public void registerTypesAndRecipes() {
                final PotionType love = PotionsHelper.registerPotionType(new PotionEffect((Potion)this.value, 200));
                BrewingRecipeRegistry.addRecipe((IBrewingRecipe)new BrewingOreRecipe(PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), PotionsHelper.getAwkwardPotionType()), (List)Lists.newArrayList((Object[])new ItemStack[] { new ItemStack((Block)Blocks.field_150398_cm, 1, BlockDoublePlant.EnumPlantType.ROSE.func_176936_a()), new ItemStack((Block)BlockFlower.EnumFlowerType.POPPY.func_176964_a().func_180346_a(), 1, BlockFlower.EnumFlowerType.POPPY.func_176968_b()), new ItemStack((Block)BlockFlower.EnumFlowerType.RED_TULIP.func_176964_a().func_180346_a(), 1, BlockFlower.EnumFlowerType.RED_TULIP.func_176968_b()) }), PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), love)));
            }
        };
        XU2Entries.potionPurge = new PotionEntry<PotionPurge>("potion_Purge", null) {
            public PotionPurge initValue() {
                return new PotionPurge();
            }
            
            @Override
            public void registerTypesAndRecipes() {
                final PotionType Purge = PotionsHelper.registerPotionType(new PotionEffect((Potion)this.value));
                BrewingRecipeRegistry.addRecipe((IBrewingRecipe)new BrewingOreRecipe(PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), PotionsHelper.getAwkwardPotionType()), (List)Lists.newArrayList((Object[])new ItemStack[] { new ItemStack(Items.field_151078_bh) }), PotionUtils.func_185188_a(new ItemStack((Item)Items.field_151068_bn), Purge)));
            }
        };
        XU2Entries.alchemist = new VillagerEntrySimple("alchemist") {
            @Override
            public List<XUVillagerCareer> getCareers() {
                return Lists.newArrayList((Object[])new XUVillagerCareer[] { this.newCareer("alchemist").addAdditionalTrade(0, (EntityVillager.ITradeList)new EmeraldForPotions(false)).addAdditionalTrade(0, (EntityVillager.ITradeList)new EmeraldForPotions(false)).addAdditionalTrade(0, (EntityVillager.ITradeList)new EmeraldForPotions(true)).addAdditionalTrade(1, (EntityVillager.ITradeList)new EmeraldForPotions(false)).addAdditionalTrade(1, (EntityVillager.ITradeList)new EmeraldForPotions(false)).addAdditionalTrade(1, (EntityVillager.ITradeList)new EmeraldForPotions(true)) });
            }
        };
        XU2Entries.red_mechanic = new VillagerEntrySimple("red_mechanic") {
            @Override
            public List<XUVillagerCareer> getCareers() {
                return Lists.newArrayList((Object[])new XUVillagerCareer[] { this.newCareer("red_mechanic").addRandomTrade(0, (EntityVillager.ITradeList)new EntityVillager.ListItemForEmeralds(XU2Entries.redstoneCrystal.newStack(), new EntityVillager.PriceInfo(-4, -8)), (EntityVillager.ITradeList)new EntityVillager.ListItemForEmeralds(XU2Entries.wrench.newStack(), new EntityVillager.PriceInfo(1, 1))) });
            }
        };
        XU2Entries.blockCrafter = new BlockClassEntry<BlockCrafter>(BlockCrafter.class, new Class[] { TileCrafter.class }) {
            @Override
            public void addRecipes() {
                this.addShapeless("crafter", this.newStack(), Blocks.field_150409_cd, XU2Entries.redstoneCrystal, Blocks.field_150462_ai);
            }
        };
        XU2Entries.blockScanner = new BlockClassEntry<BlockAdvInteractor.Scanner>(BlockAdvInteractor.Scanner.class, new Class[] { TileScanner.class }) {
            @Override
            public void addRecipes() {
                this.addShapeless("scanner", this.newStack(), Blocks.field_150409_cd, "dustRedstone", Items.field_151070_bp);
            }
        };
        XU2Entries.blockMiner = new BlockClassEntry<BlockAdvInteractor.Mine>("Miner", BlockAdvInteractor.Mine.class, new Class[] { TileMine.class }) {
            @Override
            public void addRecipes() {
                this.addShapeless("miner", this.newStack(), Blocks.field_150409_cd, XU2Entries.redstoneCrystal, Items.field_151035_b);
            }
        };
        XU2Entries.blockUser = new BlockClassEntry<BlockAdvInteractor.Use>("User", BlockAdvInteractor.Use.class, new Class[] { TileUse.class }) {
            @Override
            public void addRecipes() {
                this.addShapeless("user", this.newStack(), Blocks.field_150409_cd, XU2Entries.redstoneCrystal, Blocks.field_150442_at);
            }
        };
        XU2Entries.kleinFlask = new BlockClassEntry<BlockKlein>(BlockKlein.class, new Class[0]) {
            @Override
            public void addRecipes() {
                this.addShapeless("klein_flash", this.newStack(), Items.field_151069_bo, Items.field_151079_bi, Items.field_151079_bi);
            }
        };
        XU2Entries.drum = new BlockClassEntry<BlockDrum>(BlockDrum.class, new Class[] { TileDrum.Tank16.class, TileDrum.Tank256.class, TileDrum.Tank4096.class, TileDrum.Tank65536.class, TileDrum.TankInf.class }) {
            @Override
            public void addRecipes() {
                this.addShaped("drum_16", this.newStackMeta(BlockDrum.Capacity.DRUM_16.ordinal()), "SsS", "SbS", "SsS", 'S', "cobblestone", 's', ImmutableList.of((Object)new ItemStack((Block)Blocks.field_150333_U, 1, BlockStoneSlab.EnumType.COBBLESTONE.func_176624_a()), (Object)new ItemStack((Block)Blocks.field_150333_U, 1, BlockStoneSlab.EnumType.STONE.func_176624_a()), (Object)"slabStone"), 'b', Items.field_151054_z);
                this.addShaped("drum_256", this.newStackMeta(BlockDrum.Capacity.DRUM_256.ordinal()), "SsS", "SbS", "SsS", 'S', "ingotIron", 's', Blocks.field_150443_bT, 'b', Items.field_151066_bu);
                CraftingHelper.addRecipe((IRecipe)new UpgradeRecipe(CraftingHelper.createLocation("drum_4096"), this.newStackMeta(BlockDrum.Capacity.DRUM_4096.ordinal()), 1, 1, new Object[] { "SsS", "SbS", "SsS", 'S', "gemDiamond", 's', Blocks.field_150445_bS, 'b', this.newStackMeta(BlockDrum.Capacity.DRUM_256.ordinal()) }));
                CraftingHelper.addRecipe((IRecipe)new UpgradeRecipe(CraftingHelper.createLocation("drum_65536"), this.newStackMeta(BlockDrum.Capacity.DRUM_65536.ordinal()), 1, 1, new Object[] { "SbS", "SsS", "SbS", 'S', "ingotDemonicMetal", 's', this.newStackMeta(BlockDrum.Capacity.DRUM_4096.ordinal()), 'b', XU2Entries.kleinFlask }));
                for (final BlockDrum.Capacity capacity : BlockDrum.Capacity.values()) {
                    CraftingHelper.addRecipe((IRecipe)new XUShapelessRecipeClearNBT(CraftingHelper.createLocation("drum_clear_" + capacity.capacity), this.newStackMeta(capacity.ordinal()), new String[] { "Fluid" }));
                }
            }
        };
        XU2Entries.machineEntry = new BlockClassEntry<BlockMachine>(BlockMachine.class, new Class[] { TileMachineProvider.class, TileMachineReceiver.class }) {
            HashMap<String, IItemStackMaker> cache = new HashMap<String, IItemStackMaker>();
            
            {
                try {
                    MachineInit.init();
                }
                catch (final Throwable error) {
                    error.printStackTrace();
                    throw error;
                }
            }
            
            public IItemStackMaker createMaker(final String machine) {
                final Machine machine2 = MachineRegistry.getMachine(machine);
                return this.createMaker(machine2);
            }
            
            public IItemStackMaker createMaker(final Machine machine1) {
                if (machine1 == null) {
                    return this;
                }
                return this.cache.computeIfAbsent(machine1.name, m -> () -> ((BlockMachine)this.value).createStack(machine1));
            }
            
            @Override
            public void addAchievements() {
            }
            
            @Override
            public void addRecipes() {
                this.addShaped("machine_base", this.newStack(4), "IRI", "RCR", "IRI", 'I', "ingotIron", 'R', "dustRedstone", 'C', XU2Entries.CHEST_WOOD);
                this.addShaped("machine_furnace", ((BlockMachine)this.value).createStack(XUMachineFurnace.INSTANCE), "bbb", "bcb", "bbb", 'b', "ingotBrick", 'c', this.newStack());
                this.addShaped("machine_enchanter", ((BlockMachine)this.value).createStack(XUMachineEnchanter.INSTANCE), " e ", "dcd", "iii", 'e', Items.field_151134_bR, 'd', "gemDiamond", 'i', "ingotIron", 'c', this.newStack());
                this.addShaped("machine_crusher", ((BlockMachine)this.value).createStack(XUMachineCrusher.INSTANCE), "ipi", "ici", "ipi", 'p', ImmutableList.of((Object)Blocks.field_150331_J, (Object)Blocks.field_150320_F), 'i', "ingotIron", 'c', this.newStack());
                this.addShaped("generator_furnace", ((BlockMachine)this.value).createStack(XUMachineGenerators.FURNACE_GENERATOR), "iii", "ici", "rpr", 'p', Blocks.field_150460_al, 'i', "ingotIron", 'r', "dustRedstone", 'c', this.newStack());
                this.addShaped("generator_survivalist", ((BlockMachine)this.value).createStack(XUMachineGenerators.SURVIVALIST_GENERATOR), "iii", "ici", "rpr", 'p', Blocks.field_150460_al, 'i', "cobblestone", 'r', "dustRedstone", 'c', "ingotIron");
                this.createSubMachineRecipe(XUMachineGenerators.CULINARY_GENERATOR, Lists.newArrayList((Object[])new Item[] { Items.field_151157_am, Items.field_151083_be, Items.field_151077_bg, Items.field_179557_bn, Items.field_179566_aV, Items.field_179559_bp }), Lists.newArrayList((Object[])new String[] { "cropWheat", "cropPotato", "cropCarrot" }));
                this.createSubMachineRecipe(XUMachineGenerators.POTION_GENERATOR, Items.field_151067_bt, Items.field_151072_bj);
                this.createSubMachineRecipe(XUMachineGenerators.TNT_GENERATOR, Blocks.field_150335_W, Items.field_151016_H);
                this.createSubMachineRecipe(XUMachineGenerators.LAVA_GENERATOR, Items.field_151129_at, "ingotGold");
                this.createSubMachineRecipe(XUMachineGenerators.PINK_GENERATOR, new ItemStack(Blocks.field_150325_L, 1, EnumDyeColor.PINK.func_176765_a()), new ItemStack(Items.field_151100_aR, 1, EnumDyeColor.PINK.func_176767_b()));
                this.createSubMachineRecipe(XUMachineGenerators.NETHERSTAR_GENERATOR, Items.field_151156_bN, new ItemStack(Items.field_151144_bL, 1, 1));
                this.createSubMachineRecipe(XUMachineGenerators.ENDER_GENERATOR, Blocks.field_150343_Z, Items.field_151079_bi);
                this.createSubMachineRecipe(XUMachineGenerators.REDSTONE_GENERATOR, Blocks.field_150451_bX, Items.field_151137_ax, XUMachineGenerators.LAVA_GENERATOR);
                this.createSubMachineRecipe(XUMachineGenerators.OVERCLOCK_GENERATOR, Blocks.field_150340_R, new ItemStack(Items.field_151100_aR, 1, EnumDyeColor.BLUE.func_176767_b()));
                this.createSubMachineRecipe(XUMachineGenerators.DRAGON_GENERATOR, Blocks.field_185764_cQ, Blocks.field_185767_cT);
                this.createSubMachineRecipe(XUMachineGenerators.ICE_GENERATOR, Blocks.field_150432_aD, Items.field_151126_ay);
                this.createSubMachineRecipe(XUMachineGenerators.DEATH_GENERATOR, new ItemStack(Items.field_151070_bp), Lists.newArrayList((Object[])new Item[] { Items.field_151103_aS, Items.field_151078_bh }));
                this.createSubMachineRecipe(XUMachineGenerators.ENCHANT_GENERATOR, Blocks.field_150381_bn, XU2Entries.magical_wood);
                this.createSubMachineRecipe(XUMachineGenerators.SLIME_GENERATOR, Blocks.field_180399_cE, Items.field_151123_aH);
                MachineInit.addMachineRecipes();
            }
            
            private void createSubMachineRecipe(final Machine generator, final Object center, final Object outside) {
                this.createSubMachineRecipe(generator, center, outside, XUMachineGenerators.FURNACE_GENERATOR);
            }
            
            private void createSubMachineRecipe(final Machine generator, final Object center, final Object outside, final Machine furnaceGenerator) {
                this.addShaped("generator_" + generator.location.func_110623_a().toLowerCase(Locale.ENGLISH), ((BlockMachine)this.value).createStack(generator), "iii", "iCi", "rpr", 'C', center, 'i', outside, 'r', "dustRedstone", 'p', ((BlockMachine)this.value).createStack(furnaceGenerator));
            }
        }.setItemClass(ItemBlockMachine.class);
        XU2Entries.teleporter = new BlockClassEntry<BlockTeleporter>(BlockTeleporter.class, new Class[] { TileTeleporter.class }) {
            @Override
            public void addRecipes() {
                this.addShaped("teleporter", XU2Entries.teleporter.newStack(1, 1), "SSS", "S S", "SSS", 'S', XU2Entries.compressedCobblestone.newStack(1));
            }
        };
        XU2Entries.deep_dark = new DimensionEntry("Deep Dark", -11325, WorldProviderDeepDark.class, false) {
            @Override
            public Teleporter createTeleporter(final WorldServer destWorld, final int dest, final int curDim) {
                return new TeleporterDeepDark(destWorld, dest, curDim);
            }
        };
        XU2Entries.transmitter = new BlockClassEntry<BlockPowerTransmitter>(BlockPowerTransmitter.class, new Class[] { TilePowerTransmitter.class }) {
            @Override
            public Set<Entry<?>> getDependencies() {
                return (Set<Entry<?>>)ImmutableSet.of((Object)XU2Entries.battery);
            }
            
            @Override
            public void addRecipes() {
                this.addShaped("transmitter", this.newStack(4), "r", "S", 'S', XU2Entries.stoneburnt, 'r', XU2Entries.redstoneCrystal);
            }
        };
        XU2Entries.battery = new BlockClassEntry<BlockPowerBattery>(BlockPowerBattery.class, new Class[] { TilePowerBattery.class }) {
            @Override
            public Set<Entry<?>> getDependencies() {
                return (Set<Entry<?>>)ImmutableSet.of((Object)XU2Entries.transmitter);
            }
            
            @Override
            public void addRecipes() {
                this.addShaped("battery", this.newStack(), "SSS", "rRr", "SSS", 'S', XU2Entries.stoneburnt, 'r', "blockRedstone", 'R', XU2Entries.redstoneCrystal);
            }
        };
        XU2Entries.quarry_proxy = new BlockClassEntry<BlockQuarryProxy>(BlockQuarryProxy.class, new Class[] { TileQuarryProxy.class }) {
            @Override
            public Set<Entry<?>> getDependencies() {
                return (Set<Entry<?>>)ImmutableSet.of((Object)XU2Entries.quarry, (Object)XU2Entries.specialdim);
            }
            
            @Override
            public void addRecipes() {
                this.addShaped("quarry_proxy", this.newStack(), "eme", "ede", "rrr", 'e', Blocks.field_150377_bs, 'm', Blocks.field_185764_cQ, 'd', Items.field_151046_w, 'r', XU2Entries.stoneburnt);
            }
        };
        XU2Entries.quarry = new BlockClassEntry<BlockQuarry>(BlockQuarry.class, new Class[] { TileQuarry.class }) {
            @Override
            public Set<Entry<?>> getDependencies() {
                return (Set<Entry<?>>)ImmutableSet.of((Object)XU2Entries.quarry_proxy, (Object)XU2Entries.specialdim);
            }
            
            @Override
            public void addRecipes() {
                PatternRecipe.register(new String[][] { { "   ", " u ", "   " }, { " e ", "scn", " w " }, { "   ", " d ", "   " } }, (Map<Character, Object>)ImmutableMap.builder().put((Object)'c', (Object)((BlockQuarry)this.value).func_176223_P()).put((Object)'d', (Object)this.getQuarryProxyState(EnumFacing.DOWN)).put((Object)'u', (Object)this.getQuarryProxyState(EnumFacing.UP)).put((Object)'n', (Object)this.getQuarryProxyState(EnumFacing.NORTH)).put((Object)'s', (Object)this.getQuarryProxyState(EnumFacing.SOUTH)).put((Object)'w', (Object)this.getQuarryProxyState(EnumFacing.WEST)).put((Object)'e', (Object)this.getQuarryProxyState(EnumFacing.EAST)).build(), this.newStack(), XU2Entries.quarry_proxy.newStack());
                this.addShaped("quarry_base", this.newStack(), "mem", "ede", "mem", 'm', Blocks.field_150377_bs, 'd', XU2Entries.snowGlobe.isActive() ? "magic_snow_globe" : "netherStar", 'e', XU2Entries.stoneburnt);
            }
            
            @Nonnull
            private IBlockState getQuarryProxyState(final EnumFacing side) {
                return XU2Entries.quarry_proxy.value.func_176223_P().func_177226_a((IProperty)XUBlockStateCreator.ROTATION_ALL, (Comparable)side);
            }
            
            @Override
            public void loadAdditionalConfig(final Configuration config) {
                WorldProviderSpecialDim.ALLOW_SPECIAL_DIMS = config.get("gameplay", "Quantum Quarry: Enable Nether/End biome generation (has been buggy)", false).getBoolean();
                TileQuarry.ENERGY_PER_OPERATION = config.get("energy", "Quantum Quarry: Base Energy Per Operation", 20000).getInt();
            }
        };
        XU2Entries.specialdim = new DimensionEntry("ExtraUtils2_Quarry_Dim", -9999, WorldProviderSpecialDim.class, true) {
            @Override
            public Set<Entry<?>> getDependencies() {
                return (Set<Entry<?>>)ImmutableSet.of((Object)XU2Entries.quarry_proxy, (Object)XU2Entries.quarry);
            }
        };
        XU2Entries.spike_wood = new BlockEntry<BlockSpike>("spike_wood", new Class[0]) {
            @Override
            protected BlockSpike initValue() {
                return new BlockSpike(BlockSpike.SpikeType.wood);
            }
            
            @Override
            public void addRecipes() {
                BlockSpike.SpikeType.addRecipes(this);
            }
        };
        XU2Entries.spike_stone = new BlockEntry<BlockSpike>("spike_stone", new Class[0]) {
            @Override
            protected BlockSpike initValue() {
                return new BlockSpike(BlockSpike.SpikeType.stone);
            }
            
            @Override
            public void addRecipes() {
                BlockSpike.SpikeType.addRecipes(this);
            }
        };
        XU2Entries.spike_iron = new BlockEntry<BlockSpike>("spike_iron", new Class[0]) {
            @Override
            protected BlockSpike initValue() {
                return new BlockSpike(BlockSpike.SpikeType.iron);
            }
            
            @Override
            public void addRecipes() {
                BlockSpike.SpikeType.addRecipes(this);
            }
        };
        XU2Entries.spike_gold = new BlockEntry<BlockSpike>("spike_gold", new Class[0]) {
            @Override
            protected BlockSpike initValue() {
                return new BlockSpike(BlockSpike.SpikeType.gold);
            }
            
            @Override
            public void addRecipes() {
                BlockSpike.SpikeType.addRecipes(this);
            }
        };
        XU2Entries.spike_diamond = new BlockEntry<BlockSpike>("spike_diamond", new Class[0]) {
            @Override
            protected BlockSpike initValue() {
                return new BlockSpike(BlockSpike.SpikeType.diamond);
            }
            
            @Override
            public void addRecipes() {
                BlockSpike.SpikeType.addRecipes(this);
            }
        };
        XU2Entries.spike_creative = new BlockEntry<BlockSpike>("spike_creative", new Class[0]) {
            @Override
            protected BlockSpike initValue() {
                return new BlockSpike.Creative();
            }
        };
        XU2Entries.redstoneLantern = new BlockClassEntry<BlockRedstoneLantern>(BlockRedstoneLantern.class, new Class[0]) {
            @Override
            public void addRecipes() {
                this.addShaped("lantern", this.newStack(), "RSR", "SCS", "RrR", 'R', "dustRedstone", 'S', XU2Entries.decorativeSolid.isActive() ? BlockDecorativeSolid.DecorStates.stoneslab : "stone", 'C', Items.field_151044_h, 'r', Items.field_151132_bS);
            }
        };
        XU2Entries.largistChest = new BlockClassEntry<BlockLargishChest>(BlockLargishChest.class, new Class[] { TileLargishChest.class }) {
            @Override
            public void addRecipes() {
                this.addShaped("largist_chest", this.newStack(), "sss", "scs", "sss", 'c', Blocks.field_150486_ae, 's', Items.field_151055_y);
            }
        };
        XU2Entries.miniChest = new BlockClassEntry<BlockMiniChest>(BlockMiniChest.class, new Class[] { TileMinChest.class }) {
            @Override
            public void addRecipes() {
                this.addShapeless("mini_chest", this.newStack(9), Blocks.field_150486_ae);
                this.addShaped("mini_chest_to_chest", (Block)Blocks.field_150486_ae, "ccc", "ccc", "ccc", 'c', this);
            }
        };
        XU2Entries.rainbowGenerator = new BlockClassEntry<BlockRainbowGenerator>(BlockRainbowGenerator.class, new Class[] { TileRainbowGenerator.class }) {
            @Override
            public Set<Entry<?>> getDependencies() {
                return (Set<Entry<?>>)ImmutableSet.of((Object)XU2Entries.machineEntry);
            }
            
            @Override
            public void addRecipes() {
                final Machine[] generators = TileRainbowGenerator.GENERATORS;
                final char[] chars = { '1', '2', '3', '4', '5', '6', '7', '8' };
                final ArrayList<Object> top = new ArrayList<Object>((Collection<?>)ImmutableList.of((Object)"123", (Object)"4c5", (Object)"678", (Object)'c', (Object)XU2Entries.redstoneCrystal));
                final ArrayList<Object> bottom = new ArrayList<Object>((Collection<?>)ImmutableList.of((Object)"123", (Object)"4c5", (Object)"678", (Object)'c', (Object)XU2Entries.redstoneCrystal));
                for (int i = 0; i < 8; ++i) {
                    top.add(chars[i]);
                    top.add(XU2Entries.machineEntry.value.createStack(generators[i]));
                }
                for (int i = 8; i < 16; ++i) {
                    bottom.add(chars[i - 8]);
                    bottom.add(XU2Entries.machineEntry.value.createStack(generators[i]));
                }
                this.addShaped("rainbow_gen_bottom", this.newStack(1, ((BlockRainbowGenerator)this.value).func_176223_P().func_177226_a((IProperty)BlockRainbowGenerator.PROPERTY_STATE, (Comparable)BlockRainbowGenerator.State.BOTTOM_HALF)), bottom.toArray());
                this.addShaped("rainbow_gen_top", this.newStack(1, ((BlockRainbowGenerator)this.value).func_176223_P().func_177226_a((IProperty)BlockRainbowGenerator.PROPERTY_STATE, (Comparable)BlockRainbowGenerator.State.TOP_HALF)), top.toArray());
                this.addShapeless("rainbow_gen", this.newStack(1, ((BlockRainbowGenerator)this.value).func_176223_P().func_177226_a((IProperty)BlockRainbowGenerator.PROPERTY_STATE, (Comparable)BlockRainbowGenerator.State.FULL)), this.newStack(1, ((BlockRainbowGenerator)this.value).func_176223_P().func_177226_a((IProperty)BlockRainbowGenerator.PROPERTY_STATE, (Comparable)BlockRainbowGenerator.State.BOTTOM_HALF)), this.newStack(1, ((BlockRainbowGenerator)this.value).func_176223_P().func_177226_a((IProperty)BlockRainbowGenerator.PROPERTY_STATE, (Comparable)BlockRainbowGenerator.State.TOP_HALF)));
            }
        };
        XU2Entries.magicApple = new ItemClassEntry<ItemMagicApple>(ItemMagicApple.class) {
            @Override
            public void addRecipes() {
                this.addShaped("magic_apple", this.newStack(8), "ccc", "cec", "ccc", 'c', Items.field_151034_e, 'e', XU2Entries.magical_wood);
                if (XU2Entries.machineEntry.isActive()) {
                    XUMachineEnchanter.addRecipe(new ItemStack(Items.field_151034_e, 16), this.newStack(16), 1, 16000, "gemLapis");
                }
            }
        };
        XU2Entries.simpleDecorative = new BlockClassEntry<BlockSimpleDecorative>(BlockSimpleDecorative.class, new Class[0]) {
            @Override
            public void registerOres() {
                for (final BlockSimpleDecorative.Type type : BlockSimpleDecorative.Type.values()) {
                    if (type.oreName != null) {
                        OreDictionary.registerOre(type.oreName, type.newStack());
                    }
                }
            }
            
            @Override
            public void addRecipes() {
                for (final BlockSimpleDecorative.Type type : BlockSimpleDecorative.Type.values()) {
                    type.addRecipes();
                }
            }
        };
        XU2Entries.creativeChest = new BlockClassEntry<BlockCreativeChest>(BlockCreativeChest.class, (Class<? extends TileEntity>[])new Class[] { TileCreativeChest.class });
        XU2Entries.creativeEnergy = new BlockClassEntry<BlockCreativeEnergy>(BlockCreativeEnergy.class, (Class<? extends TileEntity>[])new Class[] { TileCreativeEnergy.class });
        XU2Entries.creativeHarvest = new BlockClassEntry<BlockCreativeHarvest>(BlockCreativeHarvest.class, (Class<? extends TileEntity>[])new Class[] { TileCreativeHarvest.class });
        XU2Entries.synergyUnit = new BlockClassEntry<BlockSynergy>(BlockSynergy.class, new Class[] { TileSynergyUnit.class }) {
            @Override
            public void addRecipes() {
            }
            
            @Override
            public boolean isEnabledByDefault() {
                return false;
            }
        };
        XU2Entries.trowel = new ItemClassEntry<ItemTrowel>(ItemTrowel.class) {
            @Override
            public void addRecipes() {
                this.addShaped("trowel", this.newStack(), "  i", " s ", "t  ", 'i', "ingotIron", 's', Blocks.field_150430_aB, 't', "stickWood");
            }
        };
        XU2Entries.biomeMarker = new ItemClassEntry<ItemBiomeMarker>(ItemBiomeMarker.class) {
            @Override
            public void addRecipes() {
                this.addShaped("biome_marker", this.newStack(), "pip", "isi", "pip", 'p', ImmutableList.of((Object)"dyeMagenta", (Object)"dyePurple"), 'i', "ingotIron", 's', "treeSapling");
            }
        };
        XU2Entries.terraformer = new BlockClassEntry<BlockTerraformer>() {
            {
                if (ExtraUtils2.deobf_folder) {
                    final HashSet<BlockTerraformer.Type> validTypes = new HashSet<BlockTerraformer.Type>();
                    final TObjectIntHashMap<BlockTerraformer.Type> sum = (TObjectIntHashMap<BlockTerraformer.Type>)new TObjectIntHashMap();
                    final TObjectIntHashMap<BlockTerraformer.Type> num = (TObjectIntHashMap<BlockTerraformer.Type>)new TObjectIntHashMap();
                    final TObjectIntHashMap<BlockTerraformer.Type> max = (TObjectIntHashMap<BlockTerraformer.Type>)new TObjectIntHashMap(10, 0.5f, 0);
                    final TObjectIntHashMap<BlockTerraformer.Type> min = (TObjectIntHashMap<BlockTerraformer.Type>)new TObjectIntHashMap(10, 0.5f, Integer.MAX_VALUE);
                    final HashMap<BlockTerraformer.Type, Pair<Biome, Biome>> curmax = new HashMap<BlockTerraformer.Type, Pair<Biome, Biome>>();
                    final HashMap<BlockTerraformer.Type, Pair<Biome, Biome>> curmin = new HashMap<BlockTerraformer.Type, Pair<Biome, Biome>>();
                    for (final Biome a : Biome.field_185377_q) {
                        for (final Biome b : Biome.field_185377_q) {
                            if (a == b) {
                                continue;
                            }
                            final TObjectIntHashMap<BlockTerraformer.Type> requirements = TileTerraformer.getTransformationRequirements(a, b);
                            for (final BlockTerraformer.Type type : requirements.keySet()) {
                                validTypes.add(type);
                                num.adjustOrPutValue((Object)type, 1, 1);
                                final int i = requirements.get((Object)type);
                                sum.adjustOrPutValue((Object)type, i, i);
                                if (i > max.get((Object)type)) {
                                    max.put((Object)type, i);
                                    curmax.put(type, (Pair<Biome, Biome>)Pair.of((Object)a, (Object)b));
                                }
                                if (i < min.get((Object)type)) {
                                    min.put((Object)type, i);
                                    curmin.put(type, (Pair<Biome, Biome>)Pair.of((Object)a, (Object)b));
                                }
                            }
                        }
                    }
                    if (LogHelper.isDeObf) {
                        ExtraUtils2.proxy.run(new ClientRunnable((TObjectIntHashMap)min) {
                            final /* synthetic */ HashSet val$validTypes = validTypes;
                            final /* synthetic */ TObjectIntHashMap val$sum = sum;
                            final /* synthetic */ TObjectIntHashMap val$num = num;
                            final /* synthetic */ HashMap val$curmax = curmax;
                            final /* synthetic */ TObjectIntHashMap val$max = max;
                            final /* synthetic */ HashMap val$curmin = BlockTerraformer.class;
                            final /* synthetic */ TObjectIntHashMap val$min = { TileTerraformer.class, TileTerraformerClimograph.class };
                            
                            @Override
                            public void run() {
                                final StringBuilder builder = new StringBuilder("\n");
                                for (final BlockTerraformer.Type type : this.val$validTypes) {
                                    builder.append(type);
                                    builder.append(" - ");
                                    builder.append(this.val$sum.get((Object)type) / this.val$num.get((Object)type));
                                    builder.append(" - ");
                                    builder.append(this.val$num.get((Object)type));
                                    builder.append(" - ");
                                    Pair<Biome, Biome> pair = (Pair<Biome, Biome>)this.val$curmax.get(type);
                                    builder.append(this.val$max.get((Object)type)).append(" (").append(((Biome)pair.getLeft()).func_185359_l()).append(",").append(((Biome)pair.getRight()).func_185359_l()).append(")");
                                    builder.append(" - ");
                                    pair = (Pair<Biome, Biome>)this.val$curmin.get(type);
                                    builder.append(this.val$min.get((Object)type)).append(" (").append(((Biome)pair.getLeft()).func_185359_l()).append(",").append(((Biome)pair.getRight()).func_185359_l()).append(")");
                                    builder.append("\n");
                                }
                                LogHelper.debug(builder.toString(), new Object[0]);
                                LogHelper.debug("", new Object[0]);
                            }
                        });
                    }
                }
            }
            
            @Override
            public void addRecipes() {
                this.addShaped("terraformer_base", this.getBase(), "idi", "sms", "idi", 'm', XU2Entries.machineEntry.newStack(), 'i', "ingotIron", 'd', "gemDiamond", 's', "treeSapling");
                this.addShaped("terraformer_controller", this.getStack(BlockTerraformer.Type.CONTROLLER), "eme", "rcr", 'm', this.getBase(), 'r', "dustRedstone", 'c', Items.field_151132_bS, 'e', Items.field_151079_bi);
                this.addShaped("terraformer_antenna", this.getStack(BlockTerraformer.Type.ANTENNA), "e e", "isi", " i ", 'i', "ingotIron", 'e', Blocks.field_185764_cQ, 's', "treeSapling");
                this.addClimographRecipe(BlockTerraformer.Type.HEATER, Items.field_151129_at);
                this.addClimographRecipe(BlockTerraformer.Type.COOLER, Items.field_151126_ay);
                this.addClimographRecipe(BlockTerraformer.Type.HUMIDIFIER, Items.field_151131_as);
                this.addClimographRecipe(BlockTerraformer.Type.DEHUMIDIFIER, "sand");
                this.addClimographRecipe(BlockTerraformer.Type.MAGIC_ABSORBTION, Blocks.field_150467_bQ);
                this.addClimographRecipe(BlockTerraformer.Type.MAGIC_INFUSER, Blocks.field_150381_bn);
                this.addClimographRecipe(BlockTerraformer.Type.DEHOSTILIFIER, Blocks.field_150391_bh);
            }
            
            public void addClimographRecipe(final BlockTerraformer.Type heater, final Object lavaBucket) {
                this.addShapeless("terraformer_" + heater.toString().toLowerCase(), this.getStack(heater), this.getBase(), lavaBucket, lavaBucket);
            }
            
            @Nonnull
            public ItemStack getStack(final BlockTerraformer.Type controller) {
                return TileTerraformer.getStack(controller);
            }
            
            @Nonnull
            public ItemStack getBase() {
                return this.getStack(BlockTerraformer.Type.CLIMOGRAPH_BASE);
            }
        };
        XU2Entries.trashChest = new BlockClassEntry<BlockTrashChest>(BlockTrashChest.class, new Class[] { TileTrashChest.class }) {
            @Override
            public void addRecipes() {
                this.addShapeless("trash_chest", this.newStack(), XU2Entries.CHEST_WOOD, XU2Entries.trashCan, "dustRedstone");
            }
        };
        XU2Entries.openium = new BlockClassEntry<BlockOpinium>(BlockOpinium.class, new Class[0]) {
            @Override
            public void addRecipes() {
                BlockOpinium.addRecipes();
            }
        };
        XU2Entries.lawSword = new ItemClassEntry<ItemLawSword>(ItemLawSword.class) {
            @Override
            public void addRecipes() {
                if (XU2Entries.openium.isActive()) {
                    this.addShaped("kikoku", this.newStack(), "i", "i", "s", 'i', XU2Entries.openium.newStack(1, BlockOpinium.NUM_TIERS - 1), 's', Items.field_151055_y);
                }
            }
        };
        XU2Entries.shadyMerchant = new VillagerEntrySimple("shady_merchant") {
            @Override
            public List<XUVillagerCareer> getCareers() {
                MinecraftForge.EVENT_BUS.register((Object)new EntityAINinjaPoof.Handler());
                return Lists.newArrayList((Object[])new XUVillagerCareer[] { this.newCareer("shady_merchant").addRandomTrade(0, (EntityVillager.ITradeList)new GenericTrade(GenericTrade.EMERALDS, 1, this.getFakeCopyStackToSell(1)).setMaxTrades(1)).addRandomTrade(0, (EntityVillager.ITradeList)new GenericTrade(GenericTrade.EMERALDS, 1, 3, this.getFakeCopyStackToSell(2)).setMaxTrades(1)).addRandomTrade(0, (EntityVillager.ITradeList)new GenericTrade(GenericTrade.EMERALDS, 5, 8, this.getFakeCopyStackToSell(3)).setMaxTrades(1)).addRandomTrade(0, (EntityVillager.ITradeList)new GenericTrade(GenericTrade.EMERALDS, 1, 1, this.getFakeCopyStackToSell(4)).setMaxTrades(1)).addRandomTrade(0, (EntityVillager.ITradeList)new GenericTrade(GenericTrade.EMERALDS, 4, 16, this.getFakeCopyStackToSell(5)).setMaxTrades(1)).addRandomTrade(0, (EntityVillager.ITradeList)new GenericTrade(GenericTrade.EMERALDS, 8, this.getFakeCopyStackToSell(6)).setMaxTrades(1)).addRandomTrade(0, (EntityVillager.ITradeList)new GenericTrade(GenericTrade.EMERALDS, 8, this.getFakeCopyStackToSell(7)).setMaxTrades(1)).addRandomTrade(0, (EntityVillager.ITradeList)new GenericTrade(GenericTrade.EMERALDS, 2, 6, this.getFakeCopyStackToSell(8)).setMaxTrades(1)) });
            }
            
            public ItemStack getFakeCopyStackToSell(final int meta) {
                final Calendar calendar = Calendar.getInstance();
                if (calendar.get(2) == 3 && calendar.get(5) == 1 && meta != 3 && XURandom.rand.nextBoolean()) {
                    ItemFakeCopy.getOriginalStack(meta);
                }
                return XU2Entries.itemFakeCopy.newStackMeta(meta);
            }
        };
        XU2Entries.squidSpawnRestrictions = new VoidEntry("squidSpawnRestrictions") {
            @Override
            public void postInit() {
                MinecraftForge.EVENT_BUS.register((Object)SquidSpawnRestrictions.class);
            }
        };
        XU2Entries.flatTransferNode = new ItemClassEntry<ItemFlatTransferNode>(ItemFlatTransferNode.class) {
            @Override
            public void addRecipes() {
                CraftingHelper.addRecipe((IRecipe)new AnvilRecipe(CraftingHelper.createLocation("transfer_flatnode_items"), this.newStack(8, 0), new Object[] { "a", " ", "n", 'a', Blocks.field_150467_bQ, 'n', XU2Entries.grocket.newStack(1, GrocketType.TRANSFER_NODE_ITEMS.ordinal()) }));
                CraftingHelper.addRecipe((IRecipe)new AnvilRecipe(CraftingHelper.createLocation("transfer_flatnode_fluids"), this.newStack(8, 1), new Object[] { "a", " ", "n", 'a', Blocks.field_150467_bQ, 'n', XU2Entries.grocket.newStack(1, GrocketType.TRANSFER_NODE_FLUIDS.ordinal()) }));
            }
        };
        XU2Entries.analogCrafter = new BlockClassEntry<BlockAnalogCrafter>(BlockAnalogCrafter.class, new Class[] { TileAnalogCrafter.class }) {
            @Override
            public void addRecipes() {
                this.addShapeless("crafter_analog", this.newStack(), Blocks.field_150462_ai, XU2Entries.CHEST_WOOD, Blocks.field_150442_at);
            }
        };
        XU2Entries.decorativeBedrock = new BlockClassEntry<BlockDecorativeBedrock>(BlockDecorativeBedrock.class, new Class[0]) {
            @Override
            public void addRecipes() {
            }
        };
        XU2Entries.wallWorldEntry = new Entry<WorldWall>("wall_world_type") {
            @Override
            protected WorldWall initValue() {
                return new WorldWall();
            }
            
            @Override
            public void loadAdditionalConfig(final Configuration config) {
                WorldWall.giveSpawnItems = config.get("Settings", "WallWorld_GiveSpawnItems", true).getBoolean();
            }
        };
        XU2Entries.compoundBow = new ItemClassEntry<ItemCompoundBow>(ItemCompoundBow.class) {
            @Override
            public void addRecipes() {
                if (XU2Entries.openium.isActive()) {
                    this.addShaped("compound_bow", this.newStack(), true, " iS", "s S", " iS", 'i', XU2Entries.openium.newStack(1, BlockOpinium.NUM_TIERS - 1), 's', "ingotIron", 'S', "string");
                }
            }
        };
        XU2Entries.fireAxe = new ItemClassEntry<ItemFireAxe>(ItemFireAxe.class) {
            @Override
            public void addRecipes() {
                if (XU2Entries.openium.isActive()) {
                    this.addShaped("fire_axe", this.newStack(), true, "ii", "is", " s", 'i', XU2Entries.openium.newStack(1, BlockOpinium.NUM_TIERS - 1), 's', Items.field_151055_y);
                }
            }
        };
        XU2Entries.interactionProxy = new BlockClassEntry<BlockInteractionProxy>(BlockInteractionProxy.class, new Class[] { TileInteractionProxy.class }) {
            @Override
            public void addRecipes() {
                this.addShaped("porcupine", this.newStack(), "ses", "epe", "ses", 'e', Items.field_151079_bi, 's', "string", 'p', XU2Entries.powerManager.isActive() ? XU2Entries.powerManager.newStack() : XU2Entries.redstoneCrystal.newStack());
            }
        };
    }
}
