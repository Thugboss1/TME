// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

import java.util.ArrayList;
import mekanism.common.security.SecurityFrequency;
import mekanism.common.content.entangloporter.InventoryFrequency;
import java.util.HashMap;
import mekanism.common.frequency.Frequency;
import org.apache.logging.log4j.LogManager;
import java.util.HashSet;
import net.minecraft.world.WorldServer;
import net.minecraftforge.event.world.WorldEvent;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.event.world.ChunkDataEvent;
import mekanism.client.ClientTickHandler;
import mekanism.common.network.PacketDataRequest;
import mekanism.api.transmitters.DynamicNetwork;
import mekanism.common.transmitters.grid.FluidNetwork;
import mekanism.common.transmitters.grid.GasNetwork;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import mekanism.common.network.PacketTransmitterUpdate;
import mekanism.common.transmitters.grid.EnergyNetwork;
import net.minecraftforge.fml.common.eventhandler.Event;
import mekanism.common.recipe.machines.SmeltingRecipe;
import mekanism.common.recipe.outputs.ItemStackOutput;
import mekanism.common.recipe.inputs.ItemStackInput;
import net.minecraft.item.crafting.FurnaceRecipes;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.biome.BiomeProvider;
import mekanism.common.network.PacketSimpleGui;
import net.minecraftforge.common.ForgeChunkManager;
import mekanism.common.chunkloading.ChunkManager;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.IWorldGenerator;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import java.io.File;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.integration.multipart.MultipartMekanism;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.common.MinecraftForge;
import java.util.Locale;
import mekanism.api.MekanismAPI;
import net.minecraft.launchwrapper.Launch;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import mekanism.common.integration.IMCHandler;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import mekanism.api.transmitters.TransmitterNetworkRegistry;
import mekanism.common.content.transporter.PathfinderCache;
import mekanism.common.content.transporter.TransporterManager;
import net.minecraftforge.fml.common.event.FMLServerStoppingEvent;
import mekanism.common.command.CommandMek;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import mekanism.common.fixers.MekanismDataFixers;
import mekanism.common.tile.transmitter.TileEntityUniversalCable;
import mekanism.common.tile.transmitter.TileEntityThermodynamicConductor;
import mekanism.common.tile.TileEntityThermalEvaporationValve;
import mekanism.common.tile.TileEntityThermalEvaporationController;
import mekanism.common.tile.TileEntityThermalEvaporationBlock;
import mekanism.common.tile.TileEntityTeleporter;
import mekanism.common.tile.TileEntitySuperheatingElement;
import mekanism.common.tile.TileEntityStructuralGlass;
import mekanism.common.tile.TileEntitySolarNeutronActivator;
import mekanism.common.tile.TileEntitySeismicVibrator;
import mekanism.common.tile.TileEntitySecurityDesk;
import mekanism.common.tile.TileEntityRotaryCondensentrator;
import mekanism.common.tile.transmitter.TileEntityRestrictiveTransporter;
import mekanism.common.tile.TileEntityResistiveHeater;
import mekanism.common.tile.TileEntityQuantumEntangloporter;
import mekanism.common.tile.TileEntityPurificationChamber;
import mekanism.common.tile.transmitter.TileEntityPressurizedTube;
import mekanism.common.tile.TileEntityPressureDisperser;
import mekanism.common.tile.TileEntityPrecisionSawmill;
import mekanism.common.tile.TileEntityPersonalChest;
import mekanism.common.tile.TileEntityPRC;
import mekanism.common.tile.TileEntityOsmiumCompressor;
import mekanism.common.tile.TileEntityOredictionificator;
import mekanism.common.tile.TileEntityMetallurgicInfuser;
import mekanism.common.tile.transmitter.TileEntityMechanicalPipe;
import mekanism.common.tile.transmitter.TileEntityLogisticalTransporter;
import mekanism.common.tile.TileEntityLogisticalSorter;
import mekanism.common.tile.TileEntityLaserTractorBeam;
import mekanism.common.tile.TileEntityLaserAmplifier;
import mekanism.common.tile.TileEntityLaser;
import mekanism.common.tile.TileEntityInductionProvider;
import mekanism.common.tile.TileEntityInductionPort;
import mekanism.common.tile.TileEntityInductionCell;
import mekanism.common.tile.TileEntityInductionCasing;
import mekanism.common.tile.TileEntityGlowPanel;
import mekanism.common.tile.TileEntityGasTank;
import mekanism.common.tile.TileEntityFuelwoodHeater;
import mekanism.common.tile.TileEntityFormulaicAssemblicator;
import mekanism.common.tile.TileEntityFluidicPlenisher;
import mekanism.common.tile.TileEntityFluidTank;
import mekanism.common.tile.TileEntityFactory;
import mekanism.common.tile.TileEntityEnrichmentChamber;
import mekanism.common.tile.TileEntityEnergyCube;
import mekanism.common.tile.TileEntityEnergizedSmelter;
import mekanism.common.tile.TileEntityEliteFactory;
import mekanism.common.tile.TileEntityElectrolyticSeparator;
import mekanism.common.tile.TileEntityElectricPump;
import mekanism.common.tile.TileEntityDynamicValve;
import mekanism.common.tile.TileEntityDynamicTank;
import mekanism.common.tile.transmitter.TileEntityDiversionTransporter;
import mekanism.common.tile.TileEntityDigitalMiner;
import mekanism.common.tile.TileEntityCrusher;
import mekanism.common.tile.TileEntityCombiner;
import mekanism.common.tile.TileEntityChemicalWasher;
import mekanism.common.tile.TileEntityChemicalOxidizer;
import mekanism.common.tile.TileEntityChemicalInjectionChamber;
import mekanism.common.tile.TileEntityChemicalInfuser;
import mekanism.common.tile.TileEntityChemicalDissolutionChamber;
import mekanism.common.tile.TileEntityChemicalCrystallizer;
import mekanism.common.tile.TileEntityChargepad;
import mekanism.common.tile.TileEntityCardboardBox;
import mekanism.common.tile.TileEntityBoundingBlock;
import mekanism.common.tile.TileEntityBoilerValve;
import mekanism.common.tile.TileEntityBoilerCasing;
import mekanism.common.tile.TileEntityBin;
import mekanism.common.tile.TileEntityAmbientAccumulator;
import mekanism.common.tile.TileEntityAdvancedFactory;
import mekanism.common.tile.TileEntityAdvancedBoundingBlock;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.oredict.OreDictionary;
import mekanism.common.util.MekanismUtils;
import mekanism.common.tier.BaseTier;
import mekanism.common.block.states.BlockStateTransmitter;
import java.util.Iterator;
import mekanism.api.infuse.InfuseType;
import net.minecraftforge.fluids.FluidStack;
import mekanism.api.gas.OreGas;
import mekanism.api.gas.Gas;
import mekanism.api.gas.GasRegistry;
import net.minecraftforge.fluids.FluidRegistry;
import mekanism.api.gas.GasStack;
import mekanism.api.infuse.InfuseObject;
import mekanism.api.infuse.InfuseRegistry;
import mekanism.api.EnumColor;
import mekanism.common.recipe.RecipeHandler;
import net.minecraft.init.Blocks;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.config.MekanismConfig;
import net.minecraft.init.Items;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.item.ItemStack;
import mekanism.common.recipe.GasConversionHandler;
import net.minecraftforge.registries.IForgeRegistryEntry;
import mekanism.common.recipe.BinRecipe;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.client.event.ModelRegistryEvent;
import mekanism.common.entity.EntityFlame;
import mekanism.common.entity.EntityBabySkeleton;
import mekanism.common.entity.EntityBalloon;
import mekanism.common.entity.EntityRobit;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import mekanism.common.entity.EntityObsidianTNT;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import mekanism.api.Coord4D;
import com.mojang.authlib.GameProfile;
import mekanism.common.voice.VoiceServerManager;
import mekanism.common.world.GenHandler;
import mekanism.common.base.IModule;
import java.util.List;
import java.util.Map;
import mekanism.common.frequency.FrequencyManager;
import mekanism.common.content.boiler.SynchronizedBoilerData;
import mekanism.common.content.matrix.SynchronizedMatrixData;
import mekanism.common.content.tank.SynchronizedTankData;
import mekanism.common.multiblock.MultiblockManager;
import net.minecraftforge.common.config.Configuration;
import mekanism.common.integration.MekanismHooks;
import net.minecraftforge.fml.common.SidedProxy;
import org.apache.logging.log4j.Logger;
import java.util.UUID;
import java.util.Set;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "mekanism", useMetadata = true, guiFactory = "mekanism.client.gui.ConfigGuiFactory", acceptedMinecraftVersions = "[1.12,1.13)", version = "1.12.2-9.8.3.390")
@Mod.EventBusSubscriber
public class Mekanism
{
    public static final String MODID = "mekanism";
    public static final String MOD_NAME = "Mekanism";
    public static final String LOG_TAG = "[Mekanism]";
    public static final PlayerState playerState;
    public static final Set<UUID> freeRunnerOn;
    public static PacketHandler packetHandler;
    public static Logger logger;
    @SidedProxy(clientSide = "mekanism.client.ClientProxy", serverSide = "mekanism.common.CommonProxy")
    public static CommonProxy proxy;
    @Mod.Instance("mekanism")
    public static Mekanism instance;
    public static MekanismHooks hooks;
    public static Configuration configuration;
    public static Version versionNumber;
    public static MultiblockManager<SynchronizedTankData> tankManager;
    public static MultiblockManager<SynchronizedMatrixData> matrixManager;
    public static MultiblockManager<SynchronizedBoilerData> boilerManager;
    public static FrequencyManager publicTeleporters;
    public static Map<UUID, FrequencyManager> privateTeleporters;
    public static FrequencyManager publicEntangloporters;
    public static Map<UUID, FrequencyManager> privateEntangloporters;
    public static FrequencyManager securityFrequencies;
    public static CreativeTabMekanism tabMekanism;
    public static List<IModule> modulesLoaded;
    public static CommonWorldTickHandler worldTickHandler;
    public static GenHandler genHandler;
    public static int baseWorldGenVersion;
    public static VoiceServerManager voiceManager;
    public static GameProfile gameProfile;
    public static KeySync keyMap;
    public static Set<Coord4D> activeVibrators;
    
    @SubscribeEvent
    public static void registerBlocks(final RegistryEvent.Register<Block> event) {
        MekanismBlocks.registerBlocks((IForgeRegistry<Block>)event.getRegistry());
    }
    
    @SubscribeEvent
    public static void registerItems(final RegistryEvent.Register<Item> event) {
        MekanismItems.registerItems((IForgeRegistry<Item>)event.getRegistry());
        MekanismBlocks.registerItemBlocks((IForgeRegistry<Item>)event.getRegistry());
        registerOreDict();
    }
    
    @SubscribeEvent
    public static void registerEntities(final RegistryEvent.Register<EntityEntry> event) {
        EntityRegistry.registerModEntity(new ResourceLocation("mekanism", "ObsidianTNT"), (Class)EntityObsidianTNT.class, "ObsidianTNT", 0, (Object)Mekanism.instance, 64, 5, true);
        EntityRegistry.registerModEntity(new ResourceLocation("mekanism", "Robit"), (Class)EntityRobit.class, "Robit", 1, (Object)Mekanism.instance, 64, 2, true);
        EntityRegistry.registerModEntity(new ResourceLocation("mekanism", "Balloon"), (Class)EntityBalloon.class, "Balloon", 2, (Object)Mekanism.instance, 64, 1, true);
        EntityRegistry.registerModEntity(new ResourceLocation("mekanism", "BabySkeleton"), (Class)EntityBabySkeleton.class, "BabySkeleton", 3, (Object)Mekanism.instance, 64, 5, true, 16777215, 8388736);
        EntityRegistry.registerModEntity(new ResourceLocation("mekanism", "Flame"), (Class)EntityFlame.class, "Flame", 4, (Object)Mekanism.instance, 64, 5, true);
    }
    
    @SubscribeEvent
    public static void registerModels(final ModelRegistryEvent event) {
        Mekanism.proxy.registerBlockRenders();
        Mekanism.proxy.registerItemRenders();
    }
    
    @SubscribeEvent
    public static void registerSounds(final RegistryEvent.Register<SoundEvent> event) {
        MekanismSounds.register((IForgeRegistry<SoundEvent>)event.getRegistry());
    }
    
    @SubscribeEvent
    public static void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        event.getRegistry().register((IForgeRegistryEntry)new BinRecipe());
        addRecipes();
        GasConversionHandler.addDefaultGasMappings();
    }
    
    public static void addRecipes() {
        GameRegistry.addSmelting(new ItemStack(MekanismBlocks.OreBlock, 1, 0), new ItemStack(MekanismItems.Ingot, 1, 1), 1.0f);
        GameRegistry.addSmelting(new ItemStack(MekanismBlocks.OreBlock, 1, 1), new ItemStack(MekanismItems.Ingot, 1, 5), 1.0f);
        GameRegistry.addSmelting(new ItemStack(MekanismBlocks.OreBlock, 1, 2), new ItemStack(MekanismItems.Ingot, 1, 6), 1.0f);
        GameRegistry.addSmelting(new ItemStack(MekanismItems.Dust, 1, Resource.OSMIUM.ordinal()), new ItemStack(MekanismItems.Ingot, 1, 1), 0.0f);
        GameRegistry.addSmelting(new ItemStack(MekanismItems.Dust, 1, Resource.IRON.ordinal()), new ItemStack(Items.field_151042_j), 0.0f);
        GameRegistry.addSmelting(new ItemStack(MekanismItems.Dust, 1, Resource.GOLD.ordinal()), new ItemStack(Items.field_151043_k), 0.0f);
        GameRegistry.addSmelting(new ItemStack(MekanismItems.OtherDust, 1, 1), new ItemStack(MekanismItems.Ingot, 1, 4), 0.0f);
        GameRegistry.addSmelting(new ItemStack(MekanismItems.Dust, 1, Resource.COPPER.ordinal()), new ItemStack(MekanismItems.Ingot, 1, 5), 0.0f);
        GameRegistry.addSmelting(new ItemStack(MekanismItems.Dust, 1, Resource.TIN.ordinal()), new ItemStack(MekanismItems.Ingot, 1, 6), 0.0f);
        if (MekanismConfig.current().general.machinesManager.isEnabled(BlockStateMachine.MachineType.ENRICHMENT_CHAMBER)) {
            RecipeHandler.addEnrichmentChamberRecipe(new ItemStack(Blocks.field_150343_Z), new ItemStack(MekanismItems.OtherDust, 4, 6));
            RecipeHandler.addEnrichmentChamberRecipe(new ItemStack(Items.field_151044_h, 1, 0), new ItemStack(MekanismItems.CompressedCarbon));
            RecipeHandler.addEnrichmentChamberRecipe(new ItemStack(Items.field_151044_h, 1, 1), new ItemStack(MekanismItems.CompressedCarbon));
            RecipeHandler.addEnrichmentChamberRecipe(new ItemStack(Items.field_151137_ax), new ItemStack(MekanismItems.CompressedRedstone));
            RecipeHandler.addEnrichmentChamberRecipe(new ItemStack(Blocks.field_150341_Y), new ItemStack(Blocks.field_150347_e));
            RecipeHandler.addEnrichmentChamberRecipe(new ItemStack(Blocks.field_150348_b), new ItemStack(Blocks.field_150417_aV, 1, 2));
            RecipeHandler.addEnrichmentChamberRecipe(new ItemStack((Block)Blocks.field_150354_m), new ItemStack(Blocks.field_150351_n));
            RecipeHandler.addEnrichmentChamberRecipe(new ItemStack(Blocks.field_150351_n), new ItemStack(Blocks.field_150347_e));
            RecipeHandler.addEnrichmentChamberRecipe(new ItemStack(Items.field_151016_H), new ItemStack(Items.field_151145_ak));
            RecipeHandler.addEnrichmentChamberRecipe(new ItemStack(Blocks.field_150417_aV, 1, 2), new ItemStack(Blocks.field_150417_aV, 1, 0));
            RecipeHandler.addEnrichmentChamberRecipe(new ItemStack(Blocks.field_150417_aV, 1, 0), new ItemStack(Blocks.field_150417_aV, 1, 3));
            RecipeHandler.addEnrichmentChamberRecipe(new ItemStack(Blocks.field_150417_aV, 1, 1), new ItemStack(Blocks.field_150417_aV, 1, 0));
            RecipeHandler.addEnrichmentChamberRecipe(new ItemStack(Blocks.field_150426_aN), new ItemStack(Items.field_151114_aO, 4));
            RecipeHandler.addEnrichmentChamberRecipe(new ItemStack(Blocks.field_150435_aG), new ItemStack(Items.field_151119_aD, 4));
            RecipeHandler.addEnrichmentChamberRecipe(new ItemStack(MekanismBlocks.SaltBlock), new ItemStack(MekanismItems.Salt, 4));
            RecipeHandler.addEnrichmentChamberRecipe(new ItemStack(Items.field_151045_i), new ItemStack(MekanismItems.CompressedDiamond));
            RecipeHandler.addEnrichmentChamberRecipe(new ItemStack(MekanismItems.Polyethene, 3, 0), new ItemStack(MekanismItems.Polyethene, 1, 2));
            for (int i = 0; i < EnumColor.DYES.length; ++i) {
                RecipeHandler.addEnrichmentChamberRecipe(new ItemStack(MekanismBlocks.PlasticBlock, 1, i), new ItemStack(MekanismBlocks.SlickPlasticBlock, 1, i));
            }
        }
        if (MekanismConfig.current().general.machinesManager.isEnabled(BlockStateMachine.MachineType.COMBINER)) {
            RecipeHandler.addCombinerRecipe(new ItemStack(Items.field_151145_ak), new ItemStack(Blocks.field_150347_e), new ItemStack(Blocks.field_150351_n));
            RecipeHandler.addCombinerRecipe(new ItemStack(Items.field_151044_h, 3), new ItemStack(Blocks.field_150347_e), new ItemStack(Blocks.field_150365_q));
        }
        if (MekanismConfig.current().general.machinesManager.isEnabled(BlockStateMachine.MachineType.OSMIUM_COMPRESSOR)) {
            RecipeHandler.addOsmiumCompressorRecipe(new ItemStack(Items.field_151114_aO), new ItemStack(MekanismItems.Ingot, 1, 3));
        }
        if (MekanismConfig.current().general.machinesManager.isEnabled(BlockStateMachine.MachineType.CRUSHER)) {
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_151042_j), new ItemStack(MekanismItems.Dust, 1, Resource.IRON.ordinal()));
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_151043_k), new ItemStack(MekanismItems.Dust, 1, Resource.GOLD.ordinal()));
            RecipeHandler.addCrusherRecipe(new ItemStack(Blocks.field_150351_n), new ItemStack((Block)Blocks.field_150354_m));
            RecipeHandler.addCrusherRecipe(new ItemStack(Blocks.field_150348_b), new ItemStack(Blocks.field_150347_e));
            RecipeHandler.addCrusherRecipe(new ItemStack(Blocks.field_150347_e), new ItemStack(Blocks.field_150351_n));
            RecipeHandler.addCrusherRecipe(new ItemStack(Blocks.field_150417_aV, 1, 2), new ItemStack(Blocks.field_150348_b));
            RecipeHandler.addCrusherRecipe(new ItemStack(Blocks.field_150417_aV, 1, 0), new ItemStack(Blocks.field_150417_aV, 1, 2));
            RecipeHandler.addCrusherRecipe(new ItemStack(Blocks.field_150417_aV, 1, 3), new ItemStack(Blocks.field_150417_aV, 1, 0));
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_151145_ak), new ItemStack(Items.field_151016_H));
            RecipeHandler.addCrusherRecipe(new ItemStack(Blocks.field_150322_A), new ItemStack((Block)Blocks.field_150354_m, 2));
            RecipeHandler.addCrusherRecipe(new ItemStack(Blocks.field_180395_cM), new ItemStack((Block)Blocks.field_150354_m, 2, 1));
            for (int i = 0; i < 16; ++i) {
                RecipeHandler.addCrusherRecipe(new ItemStack(Blocks.field_150325_L, 1, i), new ItemStack(Items.field_151007_F, 4));
            }
            RecipeHandler.addCrusherRecipe(new ItemStack((Block)Blocks.field_150329_H), new ItemStack(MekanismItems.BioFuel, 4));
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_151120_aE), new ItemStack(MekanismItems.BioFuel, 2));
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_151014_N), new ItemStack(MekanismItems.BioFuel, 2));
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_151015_O), new ItemStack(MekanismItems.BioFuel, 4));
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_151080_bb), new ItemStack(MekanismItems.BioFuel, 2));
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_151081_bc), new ItemStack(MekanismItems.BioFuel, 2));
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_151034_e), new ItemStack(MekanismItems.BioFuel, 4));
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_151025_P), new ItemStack(MekanismItems.BioFuel, 4));
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_151174_bG), new ItemStack(MekanismItems.BioFuel, 4));
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_151172_bF), new ItemStack(MekanismItems.BioFuel, 4));
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_151078_bh), new ItemStack(MekanismItems.BioFuel, 2));
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_151127_ba), new ItemStack(MekanismItems.BioFuel, 4));
            RecipeHandler.addCrusherRecipe(new ItemStack(Blocks.field_150423_aK), new ItemStack(MekanismItems.BioFuel, 6));
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_151168_bH), new ItemStack(MekanismItems.BioFuel, 4));
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_151170_bI), new ItemStack(MekanismItems.BioFuel, 4));
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_185164_cV), new ItemStack(MekanismItems.BioFuel, 4));
            RecipeHandler.addCrusherRecipe(new ItemStack(Items.field_185163_cU), new ItemStack(MekanismItems.BioFuel, 2));
            RecipeHandler.addCrusherRecipe(new ItemStack((Block)Blocks.field_150434_aF), new ItemStack(MekanismItems.BioFuel, 2));
        }
        if (MekanismConfig.current().general.machinesManager.isEnabled(BlockStateMachine.MachineType.PURIFICATION_CHAMBER)) {
            RecipeHandler.addPurificationChamberRecipe(new ItemStack(Blocks.field_150351_n), new ItemStack(Items.field_151145_ak));
        }
        if (MekanismConfig.current().general.machinesManager.isEnabled(BlockStateMachine.MachineType.CHEMICAL_INJECTION_CHAMBER)) {
            RecipeHandler.addChemicalInjectionChamberRecipe(new ItemStack(Blocks.field_150346_d), MekanismFluids.Water, new ItemStack(Blocks.field_150435_aG));
            RecipeHandler.addChemicalInjectionChamberRecipe(new ItemStack(Blocks.field_150405_ch), MekanismFluids.Water, new ItemStack(Blocks.field_150435_aG));
            RecipeHandler.addChemicalInjectionChamberRecipe(new ItemStack(Items.field_151118_aC), MekanismFluids.Water, new ItemStack(Items.field_151119_aD));
            RecipeHandler.addChemicalInjectionChamberRecipe(new ItemStack(Items.field_151016_H), MekanismFluids.HydrogenChloride, new ItemStack(MekanismItems.OtherDust, 1, 3));
        }
        if (MekanismConfig.current().general.machinesManager.isEnabled(BlockStateMachine.MachineType.PRECISION_SAWMILL)) {
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_150468_ap, 3), new ItemStack(Items.field_151055_y, 7));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_150478_aa, 4), new ItemStack(Items.field_151055_y), new ItemStack(Items.field_151044_h), 1.0);
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_150421_aI), new ItemStack(Blocks.field_150344_f, 8), new ItemStack(Items.field_151045_i), 1.0);
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_150342_X), new ItemStack(Blocks.field_150344_f, 6), new ItemStack(Items.field_151122_aG, 3), 1.0);
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_150452_aw), new ItemStack(Blocks.field_150344_f, 2));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_150323_B), new ItemStack(Blocks.field_150344_f, 8), new ItemStack(Items.field_151137_ax), 1.0);
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_150429_aA), new ItemStack(Items.field_151055_y), new ItemStack(Items.field_151137_ax), 1.0);
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_150462_ai), new ItemStack(Blocks.field_150344_f, 4));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack((Block)Blocks.field_150486_ae), new ItemStack(Blocks.field_150344_f, 8));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_150447_bR), new ItemStack(Blocks.field_150344_f, 8), new ItemStack((Block)Blocks.field_150479_bC), 0.75);
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Items.field_151124_az), new ItemStack(Blocks.field_150344_f, 5));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Items.field_185150_aH), new ItemStack(Blocks.field_150344_f, 5, 1));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Items.field_185151_aI), new ItemStack(Blocks.field_150344_f, 5, 2));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Items.field_185152_aJ), new ItemStack(Blocks.field_150344_f, 5, 3));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Items.field_185153_aK), new ItemStack(Blocks.field_150344_f, 5, 4));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Items.field_185154_aL), new ItemStack(Blocks.field_150344_f, 5, 5));
            for (int i = 0; i < 16; ++i) {
                RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Items.field_151104_aV, 1, i), new ItemStack(Blocks.field_150344_f, 3), new ItemStack(Blocks.field_150325_L, 3, i), 1.0);
            }
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_150415_aT), new ItemStack(Blocks.field_150344_f, 3));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Items.field_179570_aq), new ItemStack(Blocks.field_150344_f, 2, 0));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Items.field_179569_ar), new ItemStack(Blocks.field_150344_f, 2, 1));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Items.field_179568_as), new ItemStack(Blocks.field_150344_f, 2, 2));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Items.field_179567_at), new ItemStack(Blocks.field_150344_f, 2, 3));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Items.field_179572_au), new ItemStack(Blocks.field_150344_f, 2, 4));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Items.field_179571_av), new ItemStack(Blocks.field_150344_f, 2, 5));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_180407_aO), new ItemStack(Items.field_151055_y, 3));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_180408_aP), new ItemStack(Items.field_151055_y, 3));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_180404_aQ), new ItemStack(Items.field_151055_y, 3));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_180403_aR), new ItemStack(Items.field_151055_y, 3));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_180405_aT), new ItemStack(Items.field_151055_y, 3));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_180406_aS), new ItemStack(Items.field_151055_y, 3));
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_180390_bo), new ItemStack(Blocks.field_150344_f, 2, 0), new ItemStack(Items.field_151055_y, 4), 1.0);
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_180391_bp), new ItemStack(Blocks.field_150344_f, 2, 1), new ItemStack(Items.field_151055_y, 4), 1.0);
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_180392_bq), new ItemStack(Blocks.field_150344_f, 2, 2), new ItemStack(Items.field_151055_y, 4), 1.0);
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_180386_br), new ItemStack(Blocks.field_150344_f, 2, 3), new ItemStack(Items.field_151055_y, 4), 1.0);
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_180387_bt), new ItemStack(Blocks.field_150344_f, 2, 4), new ItemStack(Items.field_151055_y, 4), 1.0);
            RecipeHandler.addPrecisionSawmillRecipe(new ItemStack(Blocks.field_180385_bs), new ItemStack(Blocks.field_150344_f, 2, 5), new ItemStack(Items.field_151055_y, 4), 1.0);
        }
        if (MekanismConfig.current().general.machinesManager.isEnabled(BlockStateMachine.MachineType.METALLURGIC_INFUSER)) {
            final InfuseType carbon = InfuseRegistry.get("CARBON");
            final InfuseType bio = InfuseRegistry.get("BIO");
            final InfuseType redstone = InfuseRegistry.get("REDSTONE");
            final InfuseType fungi = InfuseRegistry.get("FUNGI");
            final InfuseType diamond = InfuseRegistry.get("DIAMOND");
            final InfuseType obsidian = InfuseRegistry.get("OBSIDIAN");
            InfuseRegistry.registerInfuseObject(new ItemStack(MekanismItems.BioFuel), new InfuseObject(bio, 5));
            InfuseRegistry.registerInfuseObject(new ItemStack(Items.field_151044_h, 1, 0), new InfuseObject(carbon, 10));
            InfuseRegistry.registerInfuseObject(new ItemStack(Items.field_151044_h, 1, 1), new InfuseObject(carbon, 20));
            InfuseRegistry.registerInfuseObject(new ItemStack(Blocks.field_150402_ci, 1, 0), new InfuseObject(carbon, 90));
            InfuseRegistry.registerInfuseObject(new ItemStack(MekanismBlocks.BasicBlock, 1, 3), new InfuseObject(carbon, 180));
            InfuseRegistry.registerInfuseObject(new ItemStack(MekanismItems.CompressedCarbon), new InfuseObject(carbon, 80));
            InfuseRegistry.registerInfuseObject(new ItemStack(Items.field_151137_ax), new InfuseObject(redstone, 10));
            InfuseRegistry.registerInfuseObject(new ItemStack(Blocks.field_150451_bX), new InfuseObject(redstone, 90));
            InfuseRegistry.registerInfuseObject(new ItemStack(MekanismItems.CompressedRedstone), new InfuseObject(redstone, 80));
            InfuseRegistry.registerInfuseObject(new ItemStack((Block)Blocks.field_150337_Q), new InfuseObject(fungi, 10));
            InfuseRegistry.registerInfuseObject(new ItemStack((Block)Blocks.field_150338_P), new InfuseObject(fungi, 10));
            InfuseRegistry.registerInfuseObject(new ItemStack(MekanismItems.CompressedDiamond), new InfuseObject(diamond, 80));
            InfuseRegistry.registerInfuseObject(new ItemStack(MekanismItems.CompressedObsidian), new InfuseObject(obsidian, 80));
            RecipeHandler.addMetallurgicInfuserRecipe(carbon, 10, new ItemStack(Items.field_151042_j), new ItemStack(MekanismItems.EnrichedIron));
            RecipeHandler.addMetallurgicInfuserRecipe(carbon, 10, new ItemStack(MekanismItems.EnrichedIron), new ItemStack(MekanismItems.OtherDust, 1, 1));
            RecipeHandler.addMetallurgicInfuserRecipe(redstone, 10, new ItemStack(Items.field_151042_j), new ItemStack(MekanismItems.EnrichedAlloy));
            RecipeHandler.addMetallurgicInfuserRecipe(fungi, 10, new ItemStack(Blocks.field_150346_d), new ItemStack((Block)Blocks.field_150391_bh));
            RecipeHandler.addMetallurgicInfuserRecipe(bio, 10, new ItemStack(Blocks.field_150347_e), new ItemStack(Blocks.field_150341_Y));
            RecipeHandler.addMetallurgicInfuserRecipe(bio, 10, new ItemStack(Blocks.field_150417_aV, 1, 0), new ItemStack(Blocks.field_150417_aV, 1, 1));
            RecipeHandler.addMetallurgicInfuserRecipe(bio, 10, new ItemStack((Block)Blocks.field_150354_m), new ItemStack(Blocks.field_150346_d));
            RecipeHandler.addMetallurgicInfuserRecipe(bio, 10, new ItemStack(Blocks.field_150346_d), new ItemStack(Blocks.field_150346_d, 1, 2));
            RecipeHandler.addMetallurgicInfuserRecipe(diamond, 10, new ItemStack(MekanismItems.EnrichedAlloy), new ItemStack(MekanismItems.ReinforcedAlloy));
            RecipeHandler.addMetallurgicInfuserRecipe(obsidian, 10, new ItemStack(MekanismItems.ReinforcedAlloy), new ItemStack(MekanismItems.AtomicAlloy));
        }
        if (MekanismConfig.current().general.machinesManager.isEnabled(BlockStateMachine.MachineType.CHEMICAL_INFUSER)) {
            RecipeHandler.addChemicalInfuserRecipe(new GasStack(MekanismFluids.Oxygen, 1), new GasStack(MekanismFluids.SulfurDioxide, 2), new GasStack(MekanismFluids.SulfurTrioxide, 2));
            RecipeHandler.addChemicalInfuserRecipe(new GasStack(MekanismFluids.SulfurTrioxide, 1), new GasStack(MekanismFluids.Water, 1), new GasStack(MekanismFluids.SulfuricAcid, 1));
            RecipeHandler.addChemicalInfuserRecipe(new GasStack(MekanismFluids.Hydrogen, 1), new GasStack(MekanismFluids.Chlorine, 1), new GasStack(MekanismFluids.HydrogenChloride, 1));
            RecipeHandler.addChemicalInfuserRecipe(new GasStack(MekanismFluids.Deuterium, 1), new GasStack(MekanismFluids.Tritium, 1), new GasStack(MekanismFluids.FusionFuel, 2));
        }
        if (MekanismConfig.current().general.machinesManager.isEnabled(BlockStateMachine.MachineType.ELECTROLYTIC_SEPARATOR)) {
            RecipeHandler.addElectrolyticSeparatorRecipe(FluidRegistry.getFluidStack("water", 2), 2.0 * MekanismConfig.current().general.FROM_H2.val(), new GasStack(MekanismFluids.Hydrogen, 2), new GasStack(MekanismFluids.Oxygen, 1));
            RecipeHandler.addElectrolyticSeparatorRecipe(FluidRegistry.getFluidStack("brine", 10), 2.0 * MekanismConfig.current().general.FROM_H2.val(), new GasStack(MekanismFluids.Sodium, 1), new GasStack(MekanismFluids.Chlorine, 1));
            RecipeHandler.addElectrolyticSeparatorRecipe(FluidRegistry.getFluidStack("heavywater", 2), MekanismConfig.current().usage.heavyWaterElectrolysis.val(), new GasStack(MekanismFluids.Deuterium, 2), new GasStack(MekanismFluids.Oxygen, 1));
        }
        RecipeHandler.addThermalEvaporationRecipe(FluidRegistry.getFluidStack("water", 10), FluidRegistry.getFluidStack("brine", 1));
        RecipeHandler.addThermalEvaporationRecipe(FluidRegistry.getFluidStack("brine", 10), FluidRegistry.getFluidStack("liquidlithium", 1));
        if (MekanismConfig.current().general.machinesManager.isEnabled(BlockStateMachine.MachineType.CHEMICAL_CRYSTALLIZER)) {
            RecipeHandler.addChemicalCrystallizerRecipe(new GasStack(MekanismFluids.Lithium, 100), new ItemStack(MekanismItems.OtherDust, 1, 4));
            RecipeHandler.addChemicalCrystallizerRecipe(new GasStack(MekanismFluids.Brine, 15), new ItemStack(MekanismItems.Salt));
        }
        for (final Gas gas : GasRegistry.getRegisteredGasses()) {
            if (gas instanceof OreGas && !((OreGas)gas).isClean()) {
                final OreGas oreGas = (OreGas)gas;
                if (MekanismConfig.current().general.machinesManager.isEnabled(BlockStateMachine.MachineType.CHEMICAL_WASHER)) {
                    RecipeHandler.addChemicalWasherRecipe(new GasStack(oreGas, 1), new GasStack(oreGas.getCleanGas(), 1));
                }
                final Resource gasResource = Resource.getFromName(oreGas.getName());
                if (gasResource == null || !MekanismConfig.current().general.machinesManager.isEnabled(BlockStateMachine.MachineType.CHEMICAL_CRYSTALLIZER)) {
                    continue;
                }
                RecipeHandler.addChemicalCrystallizerRecipe(new GasStack(oreGas.getCleanGas(), 200), new ItemStack(MekanismItems.Crystal, 1, gasResource.ordinal()));
            }
        }
        if (MekanismConfig.current().general.machinesManager.isEnabled(BlockStateMachine.MachineType.PRESSURIZED_REACTION_CHAMBER)) {
            RecipeHandler.addPRCRecipe(new ItemStack(MekanismItems.BioFuel, 2), new FluidStack(FluidRegistry.WATER, 10), new GasStack(MekanismFluids.Hydrogen, 100), new ItemStack(MekanismItems.Substrate), new GasStack(MekanismFluids.Ethene, 100), 0.0, 100);
            RecipeHandler.addPRCRecipe(new ItemStack(MekanismItems.Substrate), new FluidStack(MekanismFluids.Ethene.getFluid(), 50), new GasStack(MekanismFluids.Oxygen, 10), new ItemStack(MekanismItems.Polyethene), new GasStack(MekanismFluids.Oxygen, 5), 1000.0, 60);
            RecipeHandler.addPRCRecipe(new ItemStack(MekanismItems.Substrate), new FluidStack(FluidRegistry.WATER, 200), new GasStack(MekanismFluids.Ethene, 100), new ItemStack(MekanismItems.Substrate, 8), new GasStack(MekanismFluids.Oxygen, 10), 200.0, 400);
            RecipeHandler.addPRCRecipe(new ItemStack(Items.field_151044_h, 1, 32767), new FluidStack(FluidRegistry.WATER, 100), new GasStack(MekanismFluids.Oxygen, 100), new ItemStack(MekanismItems.OtherDust, 1, 3), new GasStack(MekanismFluids.Hydrogen, 100), 0.0, 100);
        }
        if (MekanismConfig.current().general.machinesManager.isEnabled(BlockStateMachine.MachineType.SOLAR_NEUTRON_ACTIVATOR)) {
            RecipeHandler.addSolarNeutronRecipe(new GasStack(MekanismFluids.Lithium, 1), new GasStack(MekanismFluids.Tritium, 1));
        }
        FuelHandler.addGas(MekanismFluids.Hydrogen, 1, MekanismConfig.current().general.FROM_H2.val());
    }
    
    public static void registerOreDict() {
        OreDictionary.registerOre("universalCable", MekanismUtils.getTransmitter(BlockStateTransmitter.TransmitterType.UNIVERSAL_CABLE, BaseTier.BASIC, 1));
        OreDictionary.registerOre("battery", MekanismItems.EnergyTablet.getUnchargedItem());
        OreDictionary.registerOre("pulpWood", MekanismItems.Sawdust);
        OreDictionary.registerOre("dustWood", MekanismItems.Sawdust);
        OreDictionary.registerOre("blockSalt", MekanismBlocks.SaltBlock);
        OreDictionary.registerOre("alloyBasic", new ItemStack(Items.field_151137_ax));
        OreDictionary.registerOre("alloyAdvanced", new ItemStack(MekanismItems.EnrichedAlloy));
        OreDictionary.registerOre("alloyElite", new ItemStack(MekanismItems.ReinforcedAlloy));
        OreDictionary.registerOre("alloyUltimate", new ItemStack(MekanismItems.AtomicAlloy));
        OreDictionary.registerOre("itemSalt", MekanismItems.Salt);
        OreDictionary.registerOre("dustSalt", MekanismItems.Salt);
        OreDictionary.registerOre("foodSalt", MekanismItems.Salt);
        OreDictionary.registerOre("dustDiamond", new ItemStack(MekanismItems.OtherDust, 1, 0));
        OreDictionary.registerOre("dustSteel", new ItemStack(MekanismItems.OtherDust, 1, 1));
        OreDictionary.registerOre("dustSulfur", new ItemStack(MekanismItems.OtherDust, 1, 3));
        OreDictionary.registerOre("dustLithium", new ItemStack(MekanismItems.OtherDust, 1, 4));
        OreDictionary.registerOre("dustRefinedObsidian", new ItemStack(MekanismItems.OtherDust, 1, 5));
        OreDictionary.registerOre("dustObsidian", new ItemStack(MekanismItems.OtherDust, 1, 6));
        OreDictionary.registerOre("ingotRefinedObsidian", new ItemStack(MekanismItems.Ingot, 1, 0));
        OreDictionary.registerOre("ingotOsmium", new ItemStack(MekanismItems.Ingot, 1, 1));
        OreDictionary.registerOre("ingotBronze", new ItemStack(MekanismItems.Ingot, 1, 2));
        OreDictionary.registerOre("ingotRefinedGlowstone", new ItemStack(MekanismItems.Ingot, 1, 3));
        OreDictionary.registerOre("ingotSteel", new ItemStack(MekanismItems.Ingot, 1, 4));
        OreDictionary.registerOre("ingotCopper", new ItemStack(MekanismItems.Ingot, 1, 5));
        OreDictionary.registerOre("ingotTin", new ItemStack(MekanismItems.Ingot, 1, 6));
        OreDictionary.registerOre("nuggetRefinedObsidian", new ItemStack(MekanismItems.Nugget, 1, 0));
        OreDictionary.registerOre("nuggetOsmium", new ItemStack(MekanismItems.Nugget, 1, 1));
        OreDictionary.registerOre("nuggetBronze", new ItemStack(MekanismItems.Nugget, 1, 2));
        OreDictionary.registerOre("nuggetRefinedGlowstone", new ItemStack(MekanismItems.Nugget, 1, 3));
        OreDictionary.registerOre("nuggetSteel", new ItemStack(MekanismItems.Nugget, 1, 4));
        OreDictionary.registerOre("nuggetCopper", new ItemStack(MekanismItems.Nugget, 1, 5));
        OreDictionary.registerOre("nuggetTin", new ItemStack(MekanismItems.Nugget, 1, 6));
        OreDictionary.registerOre("blockOsmium", new ItemStack(MekanismBlocks.BasicBlock, 1, 0));
        OreDictionary.registerOre("blockBronze", new ItemStack(MekanismBlocks.BasicBlock, 1, 1));
        OreDictionary.registerOre("blockRefinedObsidian", new ItemStack(MekanismBlocks.BasicBlock, 1, 2));
        OreDictionary.registerOre("blockCharcoal", new ItemStack(MekanismBlocks.BasicBlock, 1, 3));
        OreDictionary.registerOre("blockRefinedGlowstone", new ItemStack(MekanismBlocks.BasicBlock, 1, 4));
        OreDictionary.registerOre("blockSteel", new ItemStack(MekanismBlocks.BasicBlock, 1, 5));
        OreDictionary.registerOre("blockCopper", new ItemStack(MekanismBlocks.BasicBlock, 1, 12));
        OreDictionary.registerOre("blockTin", new ItemStack(MekanismBlocks.BasicBlock, 1, 13));
        for (final Resource resource : Resource.values()) {
            OreDictionary.registerOre("dust" + resource.getName(), new ItemStack(MekanismItems.Dust, 1, resource.ordinal()));
            OreDictionary.registerOre("dustDirty" + resource.getName(), new ItemStack(MekanismItems.DirtyDust, 1, resource.ordinal()));
            OreDictionary.registerOre("clump" + resource.getName(), new ItemStack(MekanismItems.Clump, 1, resource.ordinal()));
            OreDictionary.registerOre("shard" + resource.getName(), new ItemStack(MekanismItems.Shard, 1, resource.ordinal()));
            OreDictionary.registerOre("crystal" + resource.getName(), new ItemStack(MekanismItems.Crystal, 1, resource.ordinal()));
        }
        OreDictionary.registerOre("oreOsmium", new ItemStack(MekanismBlocks.OreBlock, 1, 0));
        OreDictionary.registerOre("oreCopper", new ItemStack(MekanismBlocks.OreBlock, 1, 1));
        OreDictionary.registerOre("oreTin", new ItemStack(MekanismBlocks.OreBlock, 1, 2));
        if (MekanismConfig.current().general.controlCircuitOreDict.val()) {
            OreDictionary.registerOre("circuitBasic", new ItemStack(MekanismItems.ControlCircuit, 1, 0));
            OreDictionary.registerOre("circuitAdvanced", new ItemStack(MekanismItems.ControlCircuit, 1, 1));
            OreDictionary.registerOre("circuitElite", new ItemStack(MekanismItems.ControlCircuit, 1, 2));
            OreDictionary.registerOre("circuitUltimate", new ItemStack(MekanismItems.ControlCircuit, 1, 3));
        }
        OreDictionary.registerOre("itemCompressedCarbon", new ItemStack(MekanismItems.CompressedCarbon));
        OreDictionary.registerOre("itemCompressedRedstone", new ItemStack(MekanismItems.CompressedRedstone));
        OreDictionary.registerOre("itemCompressedDiamond", new ItemStack(MekanismItems.CompressedDiamond));
        OreDictionary.registerOre("itemCompressedObsidian", new ItemStack(MekanismItems.CompressedObsidian));
        OreDictionary.registerOre("itemEnrichedAlloy", new ItemStack(MekanismItems.EnrichedAlloy));
        OreDictionary.registerOre("itemBioFuel", new ItemStack(MekanismItems.BioFuel));
    }
    
    private static void registerTileEntity(final Class<? extends TileEntity> clazz, final String name) {
        GameRegistry.registerTileEntity((Class)clazz, new ResourceLocation("mekanism", name));
    }
    
    private void registerTileEntities() {
        registerTileEntity(TileEntityAdvancedBoundingBlock.class, "advanced_bounding_block");
        registerTileEntity(TileEntityAdvancedFactory.class, "advanced_smelting_factory");
        registerTileEntity(TileEntityAmbientAccumulator.class, "ambient_accumulator");
        registerTileEntity(TileEntityBin.class, "bin");
        registerTileEntity(TileEntityBoilerCasing.class, "boiler_casing");
        registerTileEntity(TileEntityBoilerValve.class, "boiler_valve");
        registerTileEntity(TileEntityBoundingBlock.class, "bounding_block");
        registerTileEntity(TileEntityCardboardBox.class, "cardboard_box");
        registerTileEntity(TileEntityChargepad.class, "chargepad");
        registerTileEntity(TileEntityChemicalCrystallizer.class, "chemical_crystallizer");
        registerTileEntity(TileEntityChemicalDissolutionChamber.class, "chemical_dissolution_chamber");
        registerTileEntity(TileEntityChemicalInfuser.class, "chemical_infuser");
        registerTileEntity(TileEntityChemicalInjectionChamber.class, "chemical_injection_chamber");
        registerTileEntity(TileEntityChemicalOxidizer.class, "chemical_oxidizer");
        registerTileEntity(TileEntityChemicalWasher.class, "chemical_washer");
        registerTileEntity(TileEntityCombiner.class, "combiner");
        registerTileEntity(TileEntityCrusher.class, "crusher");
        registerTileEntity(TileEntityDigitalMiner.class, "digital_miner");
        registerTileEntity(TileEntityDiversionTransporter.class, "diversion_transporter");
        registerTileEntity(TileEntityDynamicTank.class, "dynamic_tank");
        registerTileEntity(TileEntityDynamicValve.class, "dynamic_valve");
        registerTileEntity(TileEntityElectricPump.class, "electric_pump");
        registerTileEntity(TileEntityElectrolyticSeparator.class, "electrolytic_separator");
        registerTileEntity(TileEntityEliteFactory.class, "ultimate_smelting_factory");
        registerTileEntity(TileEntityEnergizedSmelter.class, "energized_smelter");
        registerTileEntity(TileEntityEnergyCube.class, "energy_cube");
        registerTileEntity(TileEntityEnrichmentChamber.class, "enrichment_chamber");
        registerTileEntity(TileEntityFactory.class, "smelting_factory");
        registerTileEntity(TileEntityFluidTank.class, "fluid_tank");
        registerTileEntity(TileEntityFluidicPlenisher.class, "fluidic_plenisher");
        registerTileEntity(TileEntityFormulaicAssemblicator.class, "formulaic_assemblicator");
        registerTileEntity(TileEntityFuelwoodHeater.class, "fuelwood_heater");
        registerTileEntity(TileEntityGasTank.class, "gas_tank");
        registerTileEntity(TileEntityGlowPanel.class, "glow_panel");
        registerTileEntity(TileEntityInductionCasing.class, "induction_casing");
        registerTileEntity(TileEntityInductionCell.class, "induction_cell");
        registerTileEntity(TileEntityInductionPort.class, "induction_port");
        registerTileEntity(TileEntityInductionProvider.class, "induction_provider");
        registerTileEntity(TileEntityLaser.class, "laser");
        registerTileEntity(TileEntityLaserAmplifier.class, "laser_amplifier");
        registerTileEntity(TileEntityLaserTractorBeam.class, "laser_tractor_beam");
        registerTileEntity(TileEntityLogisticalSorter.class, "logistical_sorter");
        registerTileEntity(TileEntityLogisticalTransporter.class, "logistical_transporter");
        registerTileEntity(TileEntityMechanicalPipe.class, "mechanical_pipe");
        registerTileEntity(TileEntityMetallurgicInfuser.class, "metallurgic_infuser");
        registerTileEntity(TileEntityOredictionificator.class, "oredictionificator");
        registerTileEntity(TileEntityOsmiumCompressor.class, "osmium_compressor");
        registerTileEntity(TileEntityPRC.class, "pressurized_reaction_chamber");
        registerTileEntity(TileEntityPersonalChest.class, "personal_chest");
        registerTileEntity(TileEntityPrecisionSawmill.class, "precision_sawmill");
        registerTileEntity(TileEntityPressureDisperser.class, "pressure_disperser");
        registerTileEntity(TileEntityPressurizedTube.class, "pressurized_tube");
        registerTileEntity(TileEntityPurificationChamber.class, "purification_chamber");
        registerTileEntity(TileEntityQuantumEntangloporter.class, "quantum_entangloporter");
        registerTileEntity(TileEntityResistiveHeater.class, "resistive_heater");
        registerTileEntity(TileEntityRestrictiveTransporter.class, "restrictive_transporter");
        registerTileEntity(TileEntityRotaryCondensentrator.class, "rotary_condensentrator");
        registerTileEntity(TileEntitySecurityDesk.class, "security_desk");
        registerTileEntity(TileEntitySeismicVibrator.class, "seismic_vibrator");
        registerTileEntity(TileEntitySolarNeutronActivator.class, "solar_neutron_activator");
        registerTileEntity(TileEntityStructuralGlass.class, "structural_glass");
        registerTileEntity(TileEntitySuperheatingElement.class, "superheating_element");
        registerTileEntity(TileEntityTeleporter.class, "mekanism_teleporter");
        registerTileEntity(TileEntityThermalEvaporationBlock.class, "thermal_evaporation_block");
        registerTileEntity(TileEntityThermalEvaporationController.class, "thermal_evaporation_controller");
        registerTileEntity(TileEntityThermalEvaporationValve.class, "thermal_evaporation_valve");
        registerTileEntity(TileEntityThermodynamicConductor.class, "thermodynamic_conductor");
        registerTileEntity(TileEntityUniversalCable.class, "universal_cable");
        Mekanism.proxy.registerTESRs();
        MekanismDataFixers.register();
    }
    
    @Mod.EventHandler
    public void serverStarting(final FMLServerStartingEvent event) {
        if (MekanismConfig.current().general.voiceServerEnabled.val()) {
            Mekanism.voiceManager.start();
        }
        CommandMek.register(event);
    }
    
    @Mod.EventHandler
    public void serverStopping(final FMLServerStoppingEvent event) {
        if (MekanismConfig.current().general.voiceServerEnabled.val()) {
            Mekanism.voiceManager.stop();
        }
        Mekanism.playerState.clear();
        Mekanism.activeVibrators.clear();
        Mekanism.worldTickHandler.resetRegenChunks();
        Mekanism.privateTeleporters.clear();
        Mekanism.privateEntangloporters.clear();
        Mekanism.freeRunnerOn.clear();
        MultiblockManager.reset();
        FrequencyManager.reset();
        TransporterManager.reset();
        PathfinderCache.reset();
        TransmitterNetworkRegistry.reset();
    }
    
    @Mod.EventHandler
    public void loadComplete(final FMLInterModComms.IMCEvent event) {
        new IMCHandler().onIMCEvent((List<FMLInterModComms.IMCMessage>)event.getMessages());
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        if (!Launch.blackboard.get("fml.deobfuscatedEnvironment")) {
            final String apiLocation = MekanismAPI.class.getProtectionDomain().getCodeSource().getLocation().toString();
            if (apiLocation.toLowerCase(Locale.ROOT).contains("-api.jar")) {
                Mekanism.proxy.throwApiPresentException();
            }
        }
        final File config = event.getSuggestedConfigurationFile();
        Mekanism.configuration = new Configuration(config);
        Mekanism.proxy.loadConfiguration();
        Mekanism.proxy.onConfigSync(false);
        MinecraftForge.EVENT_BUS.register((Object)MekanismItems.GasMask);
        MinecraftForge.EVENT_BUS.register((Object)MekanismItems.FreeRunners);
        if (Loader.isModLoaded("mcmultipart")) {
            new MultipartMekanism();
        }
        else {
            Mekanism.logger.info("Didn't detect MCMP, ignoring compatibility package");
        }
        Mekanism.proxy.preInit();
        InfuseRegistry.registerInfuseType(new InfuseType("CARBON", new ResourceLocation("mekanism", "blocks/infuse/Carbon")).setTranslationKey("carbon"));
        InfuseRegistry.registerInfuseType(new InfuseType("TIN", new ResourceLocation("mekanism", "blocks/infuse/Tin")).setTranslationKey("tin"));
        InfuseRegistry.registerInfuseType(new InfuseType("DIAMOND", new ResourceLocation("mekanism", "blocks/infuse/Diamond")).setTranslationKey("diamond"));
        InfuseRegistry.registerInfuseType(new InfuseType("REDSTONE", new ResourceLocation("mekanism", "blocks/infuse/Redstone")).setTranslationKey("redstone"));
        InfuseRegistry.registerInfuseType(new InfuseType("FUNGI", new ResourceLocation("mekanism", "blocks/infuse/Fungi")).setTranslationKey("fungi"));
        InfuseRegistry.registerInfuseType(new InfuseType("BIO", new ResourceLocation("mekanism", "blocks/infuse/Bio")).setTranslationKey("bio"));
        InfuseRegistry.registerInfuseType(new InfuseType("OBSIDIAN", new ResourceLocation("mekanism", "blocks/infuse/Obsidian")).setTranslationKey("obsidian"));
        Capabilities.registerCapabilities();
        Mekanism.hooks.hookPreInit();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        GameRegistry.registerWorldGenerator((IWorldGenerator)Mekanism.genHandler, 1);
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)this, (IGuiHandler)new CoreGuiHandler());
        MinecraftForge.EVENT_BUS.register((Object)new CommonPlayerTracker());
        MinecraftForge.EVENT_BUS.register((Object)new CommonPlayerTickHandler());
        Mekanism.logger.info("Version " + Mekanism.versionNumber + " initializing...");
        ForgeChunkManager.setForcedChunkLoadingCallback((Object)this, (ForgeChunkManager.LoadingCallback)new ChunkManager());
        MinecraftForge.EVENT_BUS.register((Object)this);
        PacketSimpleGui.handlers.add(0, Mekanism.proxy);
        if (MekanismConfig.current().general.voiceServerEnabled.val()) {
            Mekanism.voiceManager = new VoiceServerManager();
        }
        TransmitterNetworkRegistry.initiate();
        if (MekanismConfig.current().general.spawnBabySkeletons.val()) {
            for (final Biome biome : BiomeProvider.allowedBiomes) {
                if (biome.func_76747_a(EnumCreatureType.MONSTER) != null && biome.func_76747_a(EnumCreatureType.MONSTER).size() > 0) {
                    EntityRegistry.addSpawn((Class)EntityBabySkeleton.class, 40, 1, 3, EnumCreatureType.MONSTER, new Biome[] { biome });
                }
            }
        }
        this.registerTileEntities();
        Mekanism.hooks.hookInit();
        Mekanism.packetHandler.initialize();
        Mekanism.proxy.init();
        Mekanism.logger.info("Loading complete.");
        Mekanism.logger.info("Mod loaded.");
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        Mekanism.logger.info("Fake player readout: UUID = " + Mekanism.gameProfile.getId().toString() + ", name = " + Mekanism.gameProfile.getName());
        for (final Map.Entry<ItemStack, ItemStack> entry : FurnaceRecipes.func_77602_a().func_77599_b().entrySet()) {
            final SmeltingRecipe recipe = new SmeltingRecipe(new ItemStackInput(entry.getKey()), new ItemStackOutput(entry.getValue()));
            RecipeHandler.Recipe.ENERGIZED_SMELTER.put(recipe);
        }
        Mekanism.hooks.hookPostInit();
        MinecraftForge.EVENT_BUS.post((Event)new MekanismAPI.BoxBlacklistEvent());
        Mekanism.logger.info("Hooking complete.");
    }
    
    @SubscribeEvent
    public void onEnergyTransferred(final EnergyNetwork.EnergyTransferEvent event) {
        try {
            Mekanism.packetHandler.sendToReceivers((IMessage)new PacketTransmitterUpdate.TransmitterUpdateMessage(PacketTransmitterUpdate.PacketType.ENERGY, event.energyNetwork.firstTransmitter().coord(), new Object[] { event.power }), event.energyNetwork.getPacketRange());
        }
        catch (final Exception ex) {}
    }
    
    @SubscribeEvent
    public void onGasTransferred(final GasNetwork.GasTransferEvent event) {
        try {
            Mekanism.packetHandler.sendToReceivers((IMessage)new PacketTransmitterUpdate.TransmitterUpdateMessage(PacketTransmitterUpdate.PacketType.GAS, event.gasNetwork.firstTransmitter().coord(), new Object[] { event.transferType, event.didTransfer }), event.gasNetwork.getPacketRange());
        }
        catch (final Exception ex) {}
    }
    
    @SubscribeEvent
    public void onLiquidTransferred(final FluidNetwork.FluidTransferEvent event) {
        try {
            Mekanism.packetHandler.sendToReceivers((IMessage)new PacketTransmitterUpdate.TransmitterUpdateMessage(PacketTransmitterUpdate.PacketType.FLUID, event.fluidNetwork.firstTransmitter().coord(), new Object[] { event.fluidType, event.didTransfer }), event.fluidNetwork.getPacketRange());
        }
        catch (final Exception ex) {}
    }
    
    @SubscribeEvent
    public void onTransmittersAddedEvent(final DynamicNetwork.TransmittersAddedEvent event) {
        try {
            Mekanism.packetHandler.sendToReceivers((IMessage)new PacketTransmitterUpdate.TransmitterUpdateMessage(PacketTransmitterUpdate.PacketType.UPDATE, event.network.firstTransmitter().coord(), new Object[] { event.newNetwork, event.newTransmitters }), event.network.getPacketRange());
        }
        catch (final Exception ex) {}
    }
    
    @SubscribeEvent
    public void onNetworkClientRequest(final DynamicNetwork.NetworkClientRequest event) {
        try {
            Mekanism.packetHandler.sendToServer((IMessage)new PacketDataRequest.DataRequestMessage(Coord4D.get(event.tileEntity)));
        }
        catch (final Exception ex) {}
    }
    
    @SubscribeEvent
    public void onClientTickUpdate(final DynamicNetwork.ClientTickUpdate event) {
        try {
            if (event.operation == 0) {
                ClientTickHandler.tickingSet.remove(event.network);
            }
            else {
                ClientTickHandler.tickingSet.add(event.network);
            }
        }
        catch (final Exception ex) {}
    }
    
    @SubscribeEvent
    public void onBlacklistUpdate(final MekanismAPI.BoxBlacklistEvent event) {
        event.blacklistWildcard(MekanismBlocks.CardboardBox);
        event.blacklistWildcard(MekanismBlocks.BoundingBlock);
        event.blacklist(MekanismBlocks.BasicBlock2, 9);
        event.blacklist(MekanismBlocks.MachineBlock, 4);
        event.blacklist(MekanismBlocks.MachineBlock2, 9);
        event.blacklist(MekanismBlocks.MachineBlock3, 1);
        event.blacklist(Blocks.field_150357_h, 0);
        event.blacklistWildcard((Block)Blocks.field_150427_aO);
        event.blacklistWildcard(Blocks.field_150384_bq);
        event.blacklistWildcard(Blocks.field_150378_br);
        event.blacklistWildcard(Blocks.field_150324_C);
        event.blacklistWildcard((Block)Blocks.field_180413_ao);
        event.blacklistWildcard((Block)Blocks.field_180414_ap);
        event.blacklistWildcard((Block)Blocks.field_180412_aq);
        event.blacklistWildcard((Block)Blocks.field_180411_ar);
        event.blacklistWildcard((Block)Blocks.field_180410_as);
        event.blacklistWildcard((Block)Blocks.field_180409_at);
        event.blacklistWildcard((Block)Blocks.field_150454_av);
        event.blacklistWildcard(new ResourceLocation("extrautils2", "machine"));
        event.blacklistWildcard(new ResourceLocation("immersiveengineering", "metal_device0"));
        event.blacklistWildcard(new ResourceLocation("immersiveengineering", "metal_device1"));
        event.blacklistWildcard(new ResourceLocation("immersiveengineering", "wooden_device0"));
        event.blacklistWildcard(new ResourceLocation("immersiveengineering", "wooden_device1"));
        event.blacklistWildcard(new ResourceLocation("immersiveengineering", "connector"));
        event.blacklistWildcard(new ResourceLocation("immersiveengineering", "metal_multiblock"));
        event.blacklistWildcard(new ResourceLocation("ic2", "te"));
        event.blacklistMod("storagedrawers");
        event.blacklistMod("colossalchests");
        BoxBlacklistParser.load();
    }
    
    @SubscribeEvent
    public void chunkSave(final ChunkDataEvent.Save event) {
        if (!event.getWorld().field_72995_K) {
            final NBTTagCompound nbtTags = event.getData();
            nbtTags.func_74768_a("MekanismWorldGen", Mekanism.baseWorldGenVersion);
            nbtTags.func_74768_a("MekanismUserWorldGen", MekanismConfig.current().general.userWorldGenVersion.val());
        }
    }
    
    @SubscribeEvent
    public synchronized void onChunkDataLoad(final ChunkDataEvent.Load event) {
        if (!event.getWorld().field_72995_K && MekanismConfig.current().general.enableWorldRegeneration.val()) {
            final NBTTagCompound loadData = event.getData();
            if (loadData.func_74762_e("MekanismWorldGen") == Mekanism.baseWorldGenVersion && loadData.func_74762_e("MekanismUserWorldGen") == MekanismConfig.current().general.userWorldGenVersion.val()) {
                return;
            }
            final ChunkPos coordPair = event.getChunk().func_76632_l();
            Mekanism.worldTickHandler.addRegenChunk(event.getWorld().field_73011_w.getDimension(), coordPair);
        }
    }
    
    @SubscribeEvent
    public void onConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals("mekanism")) {
            Mekanism.proxy.loadConfiguration();
            Mekanism.proxy.onConfigSync(false);
        }
    }
    
    @SubscribeEvent
    public void onWorldLoad(final WorldEvent.Load event) {
        Mekanism.playerState.init(event.getWorld());
    }
    
    @SubscribeEvent
    public void onWorldUnload(final WorldEvent.Unload event) {
        if (event.getWorld() instanceof WorldServer) {
            MekFakePlayer.releaseInstance(event.getWorld());
        }
    }
    
    static {
        playerState = new PlayerState();
        freeRunnerOn = new HashSet<UUID>();
        Mekanism.packetHandler = new PacketHandler();
        Mekanism.logger = LogManager.getLogger("Mekanism");
        Mekanism.hooks = new MekanismHooks();
        Mekanism.versionNumber = new Version(9, 8, 3);
        Mekanism.tankManager = new MultiblockManager<SynchronizedTankData>("dynamicTank");
        Mekanism.matrixManager = new MultiblockManager<SynchronizedMatrixData>("inductionMatrix");
        Mekanism.boilerManager = new MultiblockManager<SynchronizedBoilerData>("thermoelectricBoiler");
        Mekanism.publicTeleporters = new FrequencyManager(Frequency.class, "Teleporter");
        Mekanism.privateTeleporters = new HashMap<UUID, FrequencyManager>();
        Mekanism.publicEntangloporters = new FrequencyManager(InventoryFrequency.class, "Entangloporter");
        Mekanism.privateEntangloporters = new HashMap<UUID, FrequencyManager>();
        Mekanism.securityFrequencies = new FrequencyManager(SecurityFrequency.class, "Security");
        Mekanism.tabMekanism = new CreativeTabMekanism();
        Mekanism.modulesLoaded = new ArrayList<IModule>();
        Mekanism.worldTickHandler = new CommonWorldTickHandler();
        Mekanism.genHandler = new GenHandler();
        Mekanism.baseWorldGenVersion = 0;
        Mekanism.gameProfile = new GameProfile(UUID.nameUUIDFromBytes("mekanism.common".getBytes()), "[Mekanism]");
        Mekanism.keyMap = new KeySync();
        Mekanism.activeVibrators = new HashSet<Coord4D>();
        MekanismFluids.register();
    }
}
