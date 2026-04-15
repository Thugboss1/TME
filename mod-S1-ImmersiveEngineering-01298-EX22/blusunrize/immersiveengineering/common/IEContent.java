// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common;

import net.minecraft.creativetab.CreativeTabs;
import blusunrize.immersiveengineering.common.items.ItemMaintenanceKit;
import blusunrize.immersiveengineering.common.items.ItemIEShield;
import blusunrize.immersiveengineering.common.items.ItemPowerpack;
import blusunrize.immersiveengineering.common.items.ItemFluorescentTube;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.init.SoundEvents;
import blusunrize.immersiveengineering.common.items.ItemGraphiteElectrode;
import blusunrize.immersiveengineering.common.items.ItemCoresample;
import blusunrize.immersiveengineering.common.items.ItemEarmuffs;
import blusunrize.immersiveengineering.common.items.ItemShaderBag;
import blusunrize.immersiveengineering.common.items.ItemShader;
import blusunrize.immersiveengineering.common.items.ItemToolUpgrade;
import blusunrize.immersiveengineering.common.items.ItemSkyhook;
import blusunrize.immersiveengineering.common.items.ItemRailgun;
import blusunrize.immersiveengineering.common.items.ItemChemthrower;
import blusunrize.immersiveengineering.common.items.ItemSpeedloader;
import blusunrize.immersiveengineering.common.items.ItemRevolver;
import blusunrize.immersiveengineering.api.crafting.BlueprintCraftingRecipe;
import blusunrize.immersiveengineering.common.items.ItemEngineersBlueprint;
import blusunrize.immersiveengineering.common.items.ItemJerrycan;
import blusunrize.immersiveengineering.common.items.ItemDrillhead;
import blusunrize.immersiveengineering.common.items.ItemDrill;
import net.minecraftforge.common.MinecraftForge;
import blusunrize.immersiveengineering.common.items.ItemIESeed;
import blusunrize.immersiveengineering.common.items.ItemWireCoil;
import blusunrize.immersiveengineering.common.items.ItemToolbox;
import blusunrize.immersiveengineering.common.items.tools.ItemIEAxe;
import blusunrize.immersiveengineering.common.items.tools.ItemIEShovel;
import blusunrize.immersiveengineering.common.items.tools.ItemIEPickaxe;
import blusunrize.immersiveengineering.api.Lib;
import blusunrize.immersiveengineering.common.items.ItemIETool;
import blusunrize.immersiveengineering.common.items.ItemMaterial;
import blusunrize.immersiveengineering.common.blocks.BlockIEFluidConcrete;
import blusunrize.immersiveengineering.common.blocks.metal.BlockMetalMultiblocks;
import blusunrize.immersiveengineering.common.blocks.metal.BlockConveyor;
import blusunrize.immersiveengineering.common.blocks.metal.BlockMetalDevice1;
import blusunrize.immersiveengineering.common.blocks.metal.BlockMetalDevice0;
import blusunrize.immersiveengineering.common.blocks.metal.BlockConnector;
import blusunrize.immersiveengineering.common.blocks.metal.BlockMetalLadder;
import blusunrize.immersiveengineering.common.blocks.BlockIEScaffoldSlab;
import blusunrize.immersiveengineering.common.blocks.metal.BlockMetalDecoration2;
import blusunrize.immersiveengineering.common.blocks.metal.BlockMetalDecoration1;
import blusunrize.immersiveengineering.common.blocks.metal.BlockMetalDecoration0;
import blusunrize.immersiveengineering.common.blocks.cloth.BlockClothDevice;
import blusunrize.immersiveengineering.common.blocks.plant.BlockIECrop;
import blusunrize.immersiveengineering.common.blocks.plant.BlockTypes_Hemp;
import blusunrize.immersiveengineering.common.blocks.wooden.BlockWoodenDevice1;
import blusunrize.immersiveengineering.common.blocks.wooden.BlockWoodenDevice0;
import blusunrize.immersiveengineering.common.blocks.wooden.BlockWoodenDecoration;
import blusunrize.immersiveengineering.common.blocks.stone.BlockStoneDevice;
import blusunrize.immersiveengineering.common.blocks.BlockIEStairs;
import net.minecraft.util.BlockRenderLayer;
import java.util.Random;
import net.minecraft.block.properties.PropertyEnum;
import net.minecraft.block.material.Material;
import net.minecraft.entity.Entity;
import blusunrize.immersiveengineering.common.crafting.RecipeBannerAdvanced;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.tileentity.BannerPattern;
import blusunrize.immersiveengineering.common.world.IEWorldGen;
import net.minecraftforge.fml.common.registry.GameRegistry;
import java.util.Locale;
import java.lang.reflect.Field;
import net.minecraftforge.common.brewing.AbstractBrewingRecipe;
import net.minecraftforge.common.brewing.IBrewingRecipe;
import net.minecraftforge.common.brewing.BrewingRecipeRegistry;
import blusunrize.immersiveengineering.api.ApiUtils;
import net.minecraftforge.registries.IRegistryDelegate;
import net.minecraft.potion.PotionType;
import net.minecraft.potion.PotionHelper;
import net.minecraftforge.fml.relauncher.ReflectionHelper;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import blusunrize.immersiveengineering.common.datafixers.IEDataFixers;
import net.minecraft.item.ItemShulkerBox;
import blusunrize.immersiveengineering.api.IEApi;
import net.minecraft.world.storage.loot.LootTableList;
import blusunrize.immersiveengineering.common.world.VillageEngineersHouse;
import blusunrize.immersiveengineering.common.util.IEVillagerHandler;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockFeedthrough;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockMixer;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockLightningrod;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockArcFurnace;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockBucketWheel;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockExcavator;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockDieselGenerator;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockRefinery;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockFermenter;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockSqueezer;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockBottlingMachine;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockAutoWorkbench;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockAssembler;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockSilo;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockSheetmetalTank;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockCrusher;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockMetalPress;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockBlastFurnaceAdvanced;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockBlastFurnace;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockAlloySmelter;
import blusunrize.immersiveengineering.api.MultiblockHandler;
import blusunrize.immersiveengineering.common.blocks.multiblocks.MultiblockCokeOven;
import blusunrize.immersiveengineering.api.energy.ThermoelectricHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import blusunrize.immersiveengineering.api.ComparableItemStack;
import java.util.HashSet;
import net.minecraft.tileentity.TileEntityFurnace;
import blusunrize.immersiveengineering.api.tool.ExternalHeaterHandler;
import blusunrize.immersiveengineering.api.tool.RailgunHandler;
import blusunrize.immersiveengineering.api.crafting.IngredientStack;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import java.util.Collection;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.api.tool.ChemthrowerHandler;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import blusunrize.immersiveengineering.api.energy.DieselHandler;
import javax.annotation.Nullable;
import blusunrize.immersiveengineering.common.crafting.MixerPotionHelper;
import net.minecraft.potion.PotionUtils;
import net.minecraft.item.ItemPotion;
import net.minecraft.util.NonNullList;
import blusunrize.immersiveengineering.common.crafting.RecipePotionBullets;
import blusunrize.immersiveengineering.api.tool.AssemblerHandler;
import blusunrize.immersiveengineering.common.crafting.IngredientFluidStack;
import blusunrize.immersiveengineering.common.blocks.ItemBlockIEBase;
import blusunrize.immersiveengineering.api.shader.ShaderRegistry;
import blusunrize.immersiveengineering.api.CapabilitySkyhookData;
import blusunrize.immersiveengineering.api.shader.CapabilityShader;
import blusunrize.immersiveengineering.common.entities.EntityFluorescentTube;
import blusunrize.immersiveengineering.common.entities.EntityIEExplosive;
import blusunrize.immersiveengineering.common.entities.EntityRevolvershotFlare;
import blusunrize.immersiveengineering.common.entities.EntityRailgunShot;
import blusunrize.immersiveengineering.common.entities.EntityChemthrowerShot;
import blusunrize.immersiveengineering.common.entities.EntityWolfpackShot;
import blusunrize.immersiveengineering.common.entities.EntityRevolvershotHoming;
import blusunrize.immersiveengineering.common.entities.EntitySkylineHook;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import blusunrize.immersiveengineering.common.entities.EntityRevolvershot;
import blusunrize.immersiveengineering.common.blocks.BlockFakeLight;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMixer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityLightningrod;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityArcFurnace;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityExcavator;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBucketWheel;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityDieselGenerator;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityRefinery;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityFermenter;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntitySqueezer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBottlingMachine;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityAutoWorkbench;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityAssembler;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntitySilo;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntitySheetmetalTank;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityCrusher;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMetalPress;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityConveyorVertical;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityConveyorBelt;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBelljar;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTurretGun;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTurretChem;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTurret;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityFloodlight;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTeslaCoil;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntitySampleDrill;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityFluidPipe;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityChargingStation;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityElectricLantern;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityThermoelectricGen;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityDynamo;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityFurnaceHeater;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBlastFurnacePreheater;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityFluidPlacer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityFluidPump;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityMetalBarrel;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityCapacitorCreative;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityCapacitorHV;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityCapacitorMV;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityCapacitorLV;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityFeedthrough;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityConnectorProbe;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityConnectorRedstone;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityEnergyMeter;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityRedstoneBreaker;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityBreakerSwitch;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTransformerHV;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityTransformer;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityConnectorStructural;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityRelayHV;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityConnectorHV;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityRelayMV;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityConnectorMV;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityRelayLV;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityConnectorLV;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityStructuralArm;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityToolbox;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityRazorWire;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityLantern;
import blusunrize.immersiveengineering.common.blocks.metal.TileEntityLadder;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityWallmount;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityWoodenPost;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityWindmill;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityWatermill;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityFluidSorter;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityTurntable;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntitySorter;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityModWorkbench;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityWoodenBarrel;
import blusunrize.immersiveengineering.common.blocks.wooden.TileEntityWoodenCrate;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityAlloySmelter;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityCoresample;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityBlastFurnaceAdvanced;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityBlastFurnace;
import blusunrize.immersiveengineering.common.blocks.stone.TileEntityCokeOven;
import blusunrize.immersiveengineering.common.blocks.cloth.TileEntityShaderBanner;
import blusunrize.immersiveengineering.common.blocks.cloth.TileEntityStripCurtain;
import blusunrize.immersiveengineering.common.blocks.cloth.TileEntityBalloon;
import blusunrize.immersiveengineering.common.blocks.TileEntityIESlab;
import blusunrize.immersiveengineering.common.blocks.BlockTypes_Ore;
import blusunrize.immersiveengineering.api.tool.BulletHandler;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.common.util.IELootFunctions;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.DataSerializers;
import blusunrize.immersiveengineering.common.util.IEFluid;
import blusunrize.immersiveengineering.common.items.ItemBullet;
import blusunrize.immersiveengineering.common.blocks.metal.conveyors.ConveyorChute;
import blusunrize.immersiveengineering.common.blocks.metal.conveyors.ConveyorExtractCovered;
import blusunrize.immersiveengineering.common.blocks.metal.conveyors.ConveyorVerticalCovered;
import blusunrize.immersiveengineering.common.blocks.metal.conveyors.ConveyorDropCovered;
import blusunrize.immersiveengineering.common.blocks.metal.conveyors.ConveyorCovered;
import blusunrize.immersiveengineering.common.blocks.metal.conveyors.ConveyorExtract;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.common.blocks.metal.conveyors.ConveyorSplit;
import blusunrize.immersiveengineering.common.blocks.metal.conveyors.ConveyorVertical;
import blusunrize.immersiveengineering.common.blocks.metal.conveyors.ConveyorDrop;
import blusunrize.immersiveengineering.common.blocks.metal.conveyors.ConveyorUncontrolled;
import blusunrize.immersiveengineering.common.blocks.metal.conveyors.ConveyorBasic;
import blusunrize.immersiveengineering.api.tool.ConveyorHandler;
import blusunrize.immersiveengineering.api.energy.wires.WireType;
import net.minecraft.util.ResourceLocation;
import blusunrize.immersiveengineering.common.util.compat.IECompatModule;
import blusunrize.immersiveengineering.api.crafting.BottlingMachineRecipe;
import net.minecraft.init.Blocks;
import blusunrize.immersiveengineering.api.crafting.MixerRecipe;
import blusunrize.immersiveengineering.api.crafting.RefineryRecipe;
import blusunrize.immersiveengineering.api.crafting.FermenterRecipe;
import net.minecraftforge.fluids.FluidRegistry;
import blusunrize.immersiveengineering.api.crafting.SqueezerRecipe;
import net.minecraftforge.fluids.FluidStack;
import blusunrize.immersiveengineering.api.crafting.CokeOvenRecipe;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;
import blusunrize.immersiveengineering.api.tool.ExcavatorHandler;
import blusunrize.immersiveengineering.api.tool.BelljarHandler;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.item.crafting.IRecipe;
import blusunrize.immersiveengineering.common.util.IEPotions;
import net.minecraft.potion.Potion;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Set;
import com.google.common.collect.ImmutableSet;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraftforge.event.RegistryEvent;
import blusunrize.immersiveengineering.common.crafting.ArcRecyclingThreadHandler;
import net.minecraftforge.fluids.Fluid;
import blusunrize.immersiveengineering.common.items.ItemSteelArmor;
import blusunrize.immersiveengineering.common.items.ItemFaradaySuit;
import blusunrize.immersiveengineering.common.items.tools.ItemIESword;
import blusunrize.immersiveengineering.common.items.tools.ItemIEHoe;
import blusunrize.immersiveengineering.common.items.tools.ItemToolBase;
import blusunrize.immersiveengineering.common.items.ItemIEBase;
import blusunrize.immersiveengineering.common.blocks.BlockIEFluid;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalMultiblock;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_Conveyor;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDevice1;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDevice0;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_Connector;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration2;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration1;
import blusunrize.immersiveengineering.common.blocks.metal.BlockTypes_MetalDecoration0;
import blusunrize.immersiveengineering.common.blocks.BlockTypes_MetalsAll;
import blusunrize.immersiveengineering.common.blocks.cloth.BlockTypes_ClothDevice;
import blusunrize.immersiveengineering.common.blocks.wooden.BlockTypes_WoodenDevice1;
import blusunrize.immersiveengineering.common.blocks.wooden.BlockTypes_WoodenDevice0;
import blusunrize.immersiveengineering.common.blocks.wooden.BlockTypes_WoodenDecoration;
import blusunrize.immersiveengineering.common.blocks.wooden.BlockTypes_TreatedWood;
import blusunrize.immersiveengineering.common.blocks.stone.BlockTypes_StoneDevices;
import blusunrize.immersiveengineering.common.blocks.stone.BlockTypes_StoneDecoration;
import blusunrize.immersiveengineering.common.blocks.BlockIESlab;
import blusunrize.immersiveengineering.common.blocks.BlockTypes_MetalsIE;
import blusunrize.immersiveengineering.common.blocks.BlockIEBase;
import net.minecraft.tileentity.TileEntity;
import java.util.List;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import java.util.ArrayList;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class IEContent
{
    public static ArrayList<Block> registeredIEBlocks;
    public static ArrayList<Item> registeredIEItems;
    public static List<Class<? extends TileEntity>> registeredIETiles;
    public static BlockIEBase<BlockTypes_MetalsIE> blockOre;
    public static BlockIEBase<BlockTypes_MetalsIE> blockStorage;
    public static BlockIESlab blockStorageSlabs;
    public static BlockIEBase<BlockTypes_StoneDecoration> blockStoneDecoration;
    public static BlockIEBase<BlockTypes_StoneDecoration> blockStoneDecorationSlabs;
    public static Block blockStoneStair_hempcrete;
    public static Block blockStoneStair_concrete0;
    public static Block blockStoneStair_concrete1;
    public static Block blockStoneStair_concrete2;
    public static BlockIEBase<BlockTypes_StoneDevices> blockStoneDevice;
    public static BlockIEBase<BlockTypes_TreatedWood> blockTreatedWood;
    public static BlockIEBase<BlockTypes_TreatedWood> blockTreatedWoodSlabs;
    public static Block blockWoodenStair;
    public static Block blockWoodenStair1;
    public static Block blockWoodenStair2;
    public static BlockIEBase<BlockTypes_WoodenDecoration> blockWoodenDecoration;
    public static BlockIEBase<BlockTypes_WoodenDevice0> blockWoodenDevice0;
    public static BlockIEBase<BlockTypes_WoodenDevice1> blockWoodenDevice1;
    public static Block blockCrop;
    public static BlockIEBase<BlockTypes_ClothDevice> blockClothDevice;
    public static Block blockFakeLight;
    public static BlockIEBase<BlockTypes_MetalsAll> blockSheetmetal;
    public static BlockIEBase<BlockTypes_MetalsAll> blockSheetmetalSlabs;
    public static BlockIEBase<BlockTypes_MetalDecoration0> blockMetalDecoration0;
    public static BlockIEBase<BlockTypes_MetalDecoration1> blockMetalDecoration1;
    public static BlockIEBase<BlockTypes_MetalDecoration2> blockMetalDecoration2;
    public static BlockIEBase<BlockTypes_MetalDecoration1> blockMetalDecorationSlabs1;
    public static Block blockSteelScaffoldingStair;
    public static Block blockSteelScaffoldingStair1;
    public static Block blockSteelScaffoldingStair2;
    public static Block blockAluminumScaffoldingStair;
    public static Block blockAluminumScaffoldingStair1;
    public static Block blockAluminumScaffoldingStair2;
    public static Block blockMetalLadder;
    public static BlockIEBase<BlockTypes_Connector> blockConnectors;
    public static BlockIEBase<BlockTypes_MetalDevice0> blockMetalDevice0;
    public static BlockIEBase<BlockTypes_MetalDevice1> blockMetalDevice1;
    public static BlockIEBase<BlockTypes_Conveyor> blockConveyor;
    public static BlockIEBase<BlockTypes_MetalMultiblock> blockMetalMultiblock;
    public static BlockIEFluid blockFluidCreosote;
    public static BlockIEFluid blockFluidPlantoil;
    public static BlockIEFluid blockFluidEthanol;
    public static BlockIEFluid blockFluidBiodiesel;
    public static BlockIEFluid blockFluidConcrete;
    public static ItemIEBase itemMaterial;
    public static ItemIEBase itemMetal;
    public static ItemIEBase itemTool;
    public static ItemToolBase itemSteelPick;
    public static ItemToolBase itemSteelShovel;
    public static ItemToolBase itemSteelAxe;
    public static ItemIEHoe itemSteelHoe;
    public static ItemIESword itemSteelSword;
    public static ItemIEBase itemToolbox;
    public static ItemIEBase itemWireCoil;
    public static ItemIEBase itemSeeds;
    public static ItemIEBase itemDrill;
    public static ItemIEBase itemDrillhead;
    public static ItemIEBase itemJerrycan;
    public static ItemIEBase itemMold;
    public static ItemIEBase itemBlueprint;
    public static ItemIEBase itemRevolver;
    public static ItemIEBase itemSpeedloader;
    public static ItemIEBase itemBullet;
    public static ItemIEBase itemChemthrower;
    public static ItemIEBase itemRailgun;
    public static ItemIEBase itemSkyhook;
    public static ItemIEBase itemToolUpgrades;
    public static ItemIEBase itemShader;
    public static ItemIEBase itemShaderBag;
    public static Item itemEarmuffs;
    public static ItemIEBase itemCoresample;
    public static ItemIEBase itemGraphiteElectrode;
    public static ItemFaradaySuit[] itemsFaradaySuit;
    public static ItemIEBase itemFluorescentTube;
    public static Item itemPowerpack;
    public static ItemIEBase itemShield;
    public static ItemIEBase itemMaintenanceKit;
    public static ItemSteelArmor[] itemsSteelArmor;
    public static ItemIEBase itemFakeIcons;
    public static Fluid fluidCreosote;
    public static Fluid fluidPlantoil;
    public static Fluid fluidEthanol;
    public static Fluid fluidBiodiesel;
    public static Fluid fluidConcrete;
    public static Fluid fluidPotion;
    private static ArcRecyclingThreadHandler arcRecycleThread;
    
    @SubscribeEvent
    public static void registerBlocks(final RegistryEvent.Register<Block> event) {
        for (final Block block : IEContent.registeredIEBlocks) {
            event.getRegistry().register(block.setRegistryName(createRegistryName(block.func_149739_a())));
        }
    }
    
    @SubscribeEvent
    public static void registerItems(final RegistryEvent.Register<Item> event) {
        for (final Item item : IEContent.registeredIEItems) {
            event.getRegistry().register(item.setRegistryName(createRegistryName(item.func_77658_a())));
        }
        registerOres();
    }
    
    @SubscribeEvent
    public static void missingItems(final RegistryEvent.MissingMappings<Item> event) {
        final Set<String> knownMissing = (Set<String>)ImmutableSet.of((Object)"fluidethanol", (Object)"fluidconcrete", (Object)"fluidbiodiesel", (Object)"fluidplantoil", (Object)"fluidcreosote");
        for (final RegistryEvent.MissingMappings.Mapping<Item> missing : event.getMappings()) {
            if (knownMissing.contains(missing.key.func_110623_a())) {
                missing.ignore();
            }
        }
    }
    
    @SubscribeEvent
    public static void registerPotions(final RegistryEvent.Register<Potion> event) {
        IEPotions.init();
    }
    
    @SubscribeEvent
    public static void registerRecipes(final RegistryEvent.Register<IRecipe> event) {
        IERecipes.initCraftingRecipes((IForgeRegistry<IRecipe>)event.getRegistry());
        IERecipes.initFurnaceRecipes();
        IERecipes.initBlueprintRecipes();
        BelljarHandler.init();
        ExcavatorHandler.mineralVeinCapacity = Config.IEConfig.Machines.excavator_depletion;
        ExcavatorHandler.mineralChance = Config.IEConfig.Machines.excavator_chance;
        ExcavatorHandler.defaultDimensionBlacklist = Config.IEConfig.Machines.excavator_dimBlacklist;
        final String sulfur = OreDictionary.doesOreNameExist("oreSulfur") ? "oreSulfur" : "dustSulfur";
        ExcavatorHandler.addMineral("Iron", 25, 0.1f, new String[] { "oreIron", "oreNickel", "oreTin", "denseoreIron" }, new float[] { 0.5f, 0.25f, 0.2f, 0.05f });
        ExcavatorHandler.addMineral("Magnetite", 25, 0.1f, new String[] { "oreIron", "oreGold" }, new float[] { 0.85f, 0.15f });
        ExcavatorHandler.addMineral("Pyrite", 20, 0.1f, new String[] { "oreIron", sulfur }, new float[] { 0.5f, 0.5f });
        ExcavatorHandler.addMineral("Bauxite", 20, 0.2f, new String[] { "oreAluminum", "oreTitanium", "denseoreAluminum" }, new float[] { 0.9f, 0.05f, 0.05f });
        ExcavatorHandler.addMineral("Copper", 30, 0.2f, new String[] { "oreCopper", "oreGold", "oreNickel", "denseoreCopper" }, new float[] { 0.65f, 0.25f, 0.05f, 0.05f });
        if (OreDictionary.doesOreNameExist("oreTin")) {
            ExcavatorHandler.addMineral("Cassiterite", 15, 0.2f, new String[] { "oreTin", "denseoreTin" }, new float[] { 0.95f, 0.05f });
        }
        ExcavatorHandler.addMineral("Gold", 20, 0.3f, new String[] { "oreGold", "oreCopper", "oreNickel", "denseoreGold" }, new float[] { 0.65f, 0.25f, 0.05f, 0.05f });
        ExcavatorHandler.addMineral("Nickel", 20, 0.3f, new String[] { "oreNickel", "orePlatinum", "oreIron", "denseoreNickel" }, new float[] { 0.85f, 0.05f, 0.05f, 0.05f });
        if (OreDictionary.doesOreNameExist("orePlatinum")) {
            ExcavatorHandler.addMineral("Platinum", 5, 0.35f, new String[] { "orePlatinum", "oreNickel", "", "oreIridium", "denseorePlatinum" }, new float[] { 0.4f, 0.3f, 0.15f, 0.1f, 0.05f });
        }
        ExcavatorHandler.addMineral("Uranium", 10, 0.35f, new String[] { "oreUranium", "oreLead", "orePlutonium", "denseoreUranium" }, new float[] { 0.55f, 0.3f, 0.1f, 0.05f }).addReplacement("oreUranium", "oreYellorium");
        ExcavatorHandler.addMineral("Quartzite", 5, 0.3f, new String[] { "oreQuartz", "oreCertusQuartz" }, new float[] { 0.6f, 0.4f });
        ExcavatorHandler.addMineral("Galena", 15, 0.2f, new String[] { "oreLead", "oreSilver", "oreSulfur", "denseoreLead", "denseoreSilver" }, new float[] { 0.4f, 0.4f, 0.1f, 0.05f, 0.05f });
        ExcavatorHandler.addMineral("Lead", 10, 0.15f, new String[] { "oreLead", "oreSilver", "denseoreLead" }, new float[] { 0.55f, 0.4f, 0.05f });
        ExcavatorHandler.addMineral("Silver", 10, 0.2f, new String[] { "oreSilver", "oreLead", "denseoreSilver" }, new float[] { 0.55f, 0.4f, 0.05f });
        ExcavatorHandler.addMineral("Lapis", 10, 0.2f, new String[] { "oreLapis", "oreIron", sulfur, "denseoreLapis" }, new float[] { 0.65f, 0.275f, 0.025f, 0.05f });
        ExcavatorHandler.addMineral("Cinnabar", 15, 0.1f, new String[] { "oreRedstone", "denseoreRedstone", "oreRuby", "oreCinnabar", sulfur }, new float[] { 0.75f, 0.05f, 0.05f, 0.1f, 0.05f });
        ExcavatorHandler.addMineral("Coal", 25, 0.1f, new String[] { "oreCoal", "denseoreCoal", "oreDiamond", "oreEmerald" }, new float[] { 0.92f, 0.1f, 0.015f, 0.015f });
        ExcavatorHandler.addMineral("Silt", 25, 0.05f, new String[] { "blockClay", "sand", "gravel" }, new float[] { 0.5f, 0.3f, 0.2f });
        CokeOvenRecipe.addRecipe(new ItemStack((Item)IEContent.itemMaterial, 1, 6), new ItemStack(Items.field_151044_h), 1800, 500);
        CokeOvenRecipe.addRecipe(new ItemStack((Block)IEContent.blockStoneDecoration, 1, 3), "blockCoal", 16200, 5000);
        CokeOvenRecipe.addRecipe(new ItemStack(Items.field_151044_h, 1, 1), "logWood", 900, 250);
        IERecipes.initBlastFurnaceRecipes();
        IERecipes.initMetalPressRecipes();
        IERecipes.initAlloySmeltingRecipes();
        IERecipes.initCrusherRecipes();
        IERecipes.initArcSmeltingRecipes();
        SqueezerRecipe.addRecipe(new FluidStack(IEContent.fluidPlantoil, 80), ItemStack.field_190927_a, Items.field_151014_N, 6400);
        SqueezerRecipe.addRecipe(new FluidStack(IEContent.fluidPlantoil, 60), ItemStack.field_190927_a, Items.field_185163_cU, 6400);
        SqueezerRecipe.addRecipe(new FluidStack(IEContent.fluidPlantoil, 40), ItemStack.field_190927_a, Items.field_151080_bb, 6400);
        SqueezerRecipe.addRecipe(new FluidStack(IEContent.fluidPlantoil, 20), ItemStack.field_190927_a, Items.field_151081_bc, 6400);
        SqueezerRecipe.addRecipe(new FluidStack(IEContent.fluidPlantoil, 120), ItemStack.field_190927_a, IEContent.itemSeeds, 6400);
        SqueezerRecipe.addRecipe(null, new ItemStack((Item)IEContent.itemMaterial, 1, 18), new ItemStack((Item)IEContent.itemMaterial, 8, 17), 19200);
        final Fluid fluidBlood = FluidRegistry.getFluid("blood");
        if (fluidBlood != null) {
            SqueezerRecipe.addRecipe(new FluidStack(fluidBlood, 5), new ItemStack(Items.field_151116_aA), new ItemStack(Items.field_151078_bh), 6400);
        }
        FermenterRecipe.addRecipe(new FluidStack(IEContent.fluidEthanol, 80), ItemStack.field_190927_a, Items.field_151120_aE, 6400);
        FermenterRecipe.addRecipe(new FluidStack(IEContent.fluidEthanol, 80), ItemStack.field_190927_a, Items.field_151127_ba, 6400);
        FermenterRecipe.addRecipe(new FluidStack(IEContent.fluidEthanol, 80), ItemStack.field_190927_a, Items.field_151034_e, 6400);
        FermenterRecipe.addRecipe(new FluidStack(IEContent.fluidEthanol, 80), ItemStack.field_190927_a, "cropPotato", 6400);
        RefineryRecipe.addRecipe(new FluidStack(IEContent.fluidBiodiesel, 16), new FluidStack(IEContent.fluidPlantoil, 8), new FluidStack(IEContent.fluidEthanol, 8), 80);
        MixerRecipe.addRecipe(new FluidStack(IEContent.fluidConcrete, 500), new FluidStack(FluidRegistry.WATER, 500), new Object[] { "sand", "sand", Items.field_151119_aD, "gravel" }, 3200);
        BottlingMachineRecipe.addRecipe(new ItemStack(Blocks.field_150360_v, 1, 1), new ItemStack(Blocks.field_150360_v, 1, 0), new FluidStack(FluidRegistry.WATER, 1000));
        IECompatModule.doModulesRecipes();
        IERecipes.postInitOreDictRecipes();
    }
    
    private static ResourceLocation createRegistryName(String unlocalized) {
        unlocalized = unlocalized.substring(unlocalized.indexOf("immersive"));
        unlocalized = unlocalized.replaceFirst("\\.", ":");
        return new ResourceLocation(unlocalized);
    }
    
    public static Fluid setupFluid(final Fluid fluid) {
        FluidRegistry.addBucketForFluid(fluid);
        if (!FluidRegistry.registerFluid(fluid)) {
            return FluidRegistry.getFluid(fluid.getName());
        }
        return fluid;
    }
    
    public static void preInit() {
        WireType.init();
        ConveyorHandler.registerMagnetSupression((entity, iConveyorTile) -> {
            final NBTTagCompound data = entity.getEntityData();
            if (!data.func_74767_n("PreventRemoteMovement")) {
                data.func_74757_a("PreventRemoteMovement", true);
            }
            return;
        }, (entity, iConveyorTile) -> entity.getEntityData().func_82580_o("PreventRemoteMovement"));
        ConveyorHandler.registerConveyorHandler(new ResourceLocation("immersiveengineering", "conveyor"), ConveyorBasic.class, tileEntity -> new ConveyorBasic());
        ConveyorHandler.registerConveyorHandler(new ResourceLocation("immersiveengineering", "uncontrolled"), ConveyorUncontrolled.class, tileEntity -> new ConveyorUncontrolled());
        ConveyorHandler.registerConveyorHandler(new ResourceLocation("immersiveengineering", "dropper"), ConveyorDrop.class, tileEntity -> new ConveyorDrop());
        ConveyorHandler.registerConveyorHandler(new ResourceLocation("immersiveengineering", "vertical"), ConveyorVertical.class, tileEntity -> new ConveyorVertical());
        ConveyorHandler.registerConveyorHandler(new ResourceLocation("immersiveengineering", "splitter"), ConveyorSplit.class, tileEntity -> {
            new ConveyorSplit((tileEntity instanceof ConveyorHandler.IConveyorTile) ? ((ConveyorHandler.IConveyorTile)tileEntity).getFacing() : EnumFacing.NORTH);
            return;
        });
        ConveyorHandler.registerConveyorHandler(new ResourceLocation("immersiveengineering", "extract"), ConveyorExtract.class, tileEntity -> {
            new ConveyorExtract((tileEntity instanceof ConveyorHandler.IConveyorTile) ? ((ConveyorHandler.IConveyorTile)tileEntity).getFacing() : EnumFacing.NORTH);
            return;
        });
        ConveyorHandler.registerConveyorHandler(new ResourceLocation("immersiveengineering", "covered"), ConveyorCovered.class, tileEntity -> new ConveyorCovered());
        ConveyorHandler.registerConveyorHandler(new ResourceLocation("immersiveengineering", "droppercovered"), ConveyorDropCovered.class, tileEntity -> new ConveyorDropCovered());
        ConveyorHandler.registerConveyorHandler(new ResourceLocation("immersiveengineering", "verticalcovered"), ConveyorVerticalCovered.class, tileEntity -> new ConveyorVerticalCovered());
        ConveyorHandler.registerConveyorHandler(new ResourceLocation("immersiveengineering", "extractcovered"), ConveyorExtractCovered.class, tileEntity -> {
            new ConveyorExtractCovered((tileEntity instanceof ConveyorHandler.IConveyorTile) ? ((ConveyorHandler.IConveyorTile)tileEntity).getFacing() : EnumFacing.NORTH);
            return;
        });
        ConveyorHandler.registerSubstitute(new ResourceLocation("immersiveengineering", "conveyor"), new ResourceLocation("immersiveengineering", "uncontrolled"));
        ConveyorHandler.registerConveyorHandler(new ResourceLocation("immersiveengineering", "chute_" + BlockTypes_MetalsAll.IRON.func_176610_l()), ConveyorChute.ConveyorChuteIron.class, tileEntity -> new ConveyorChute.ConveyorChuteIron());
        ConveyorHandler.registerConveyorHandler(new ResourceLocation("immersiveengineering", "chute_" + BlockTypes_MetalsAll.STEEL.func_176610_l()), ConveyorChute.ConveyorChuteSteel.class, tileEntity -> new ConveyorChute.ConveyorChuteSteel());
        ConveyorHandler.registerConveyorHandler(new ResourceLocation("immersiveengineering", "chute_" + BlockTypes_MetalsAll.ALUMINUM.func_176610_l()), ConveyorChute.ConveyorChuteAluminum.class, tileEntity -> new ConveyorChute.ConveyorChuteAluminum());
        ConveyorHandler.registerConveyorHandler(new ResourceLocation("immersiveengineering", "chute_" + BlockTypes_MetalsAll.COPPER.func_176610_l()), ConveyorChute.ConveyorChuteCopper.class, tileEntity -> new ConveyorChute.ConveyorChuteCopper());
        ItemBullet.initBullets();
        DataSerializers.func_187189_a((DataSerializer)IEFluid.OPTIONAL_FLUID_STACK);
        IELootFunctions.preInit();
    }
    
    public static void preInitEnd() {
        if (!BulletHandler.homingCartridges.isEmpty()) {
            BulletHandler.registerBullet("wolfpack", new ItemBullet.WolfpackBullet());
            BulletHandler.registerBullet("wolfpackPart", new ItemBullet.WolfpackPartBullet());
        }
    }
    
    public static void registerOres() {
        registerToOreDict("ore", IEContent.blockOre, new int[0]);
        registerToOreDict("block", IEContent.blockStorage, new int[0]);
        registerToOreDict("slab", IEContent.blockStorageSlabs, new int[0]);
        registerToOreDict("blockSheetmetal", IEContent.blockSheetmetal, new int[0]);
        registerToOreDict("slabSheetmetal", IEContent.blockSheetmetalSlabs, new int[0]);
        registerToOreDict("", IEContent.itemMetal, new int[0]);
        OreDictionary.registerOre("stickTreatedWood", new ItemStack((Item)IEContent.itemMaterial, 1, 0));
        OreDictionary.registerOre("stickIron", new ItemStack((Item)IEContent.itemMaterial, 1, 1));
        OreDictionary.registerOre("stickSteel", new ItemStack((Item)IEContent.itemMaterial, 1, 2));
        OreDictionary.registerOre("stickAluminum", new ItemStack((Item)IEContent.itemMaterial, 1, 3));
        OreDictionary.registerOre("fiberHemp", new ItemStack((Item)IEContent.itemMaterial, 1, 4));
        OreDictionary.registerOre("fabricHemp", new ItemStack((Item)IEContent.itemMaterial, 1, 5));
        OreDictionary.registerOre("fuelCoke", new ItemStack((Item)IEContent.itemMaterial, 1, 6));
        OreDictionary.registerOre("itemSlag", new ItemStack((Item)IEContent.itemMaterial, 1, 7));
        OreDictionary.registerOre("dustCoke", new ItemStack((Item)IEContent.itemMaterial, 1, 17));
        OreDictionary.registerOre("dustHOPGraphite", new ItemStack((Item)IEContent.itemMaterial, 1, 18));
        OreDictionary.registerOre("ingotHOPGraphite", new ItemStack((Item)IEContent.itemMaterial, 1, 19));
        OreDictionary.registerOre("wireCopper", new ItemStack((Item)IEContent.itemMaterial, 1, 20));
        OreDictionary.registerOre("wireElectrum", new ItemStack((Item)IEContent.itemMaterial, 1, 21));
        OreDictionary.registerOre("wireAluminum", new ItemStack((Item)IEContent.itemMaterial, 1, 22));
        OreDictionary.registerOre("wireSteel", new ItemStack((Item)IEContent.itemMaterial, 1, 23));
        OreDictionary.registerOre("dustSaltpeter", new ItemStack((Item)IEContent.itemMaterial, 1, 24));
        OreDictionary.registerOre("dustSulfur", new ItemStack((Item)IEContent.itemMaterial, 1, 25));
        OreDictionary.registerOre("electronTube", new ItemStack((Item)IEContent.itemMaterial, 1, 26));
        OreDictionary.registerOre("plankTreatedWood", new ItemStack((Block)IEContent.blockTreatedWood, 1, 32767));
        OreDictionary.registerOre("slabTreatedWood", new ItemStack((Block)IEContent.blockTreatedWoodSlabs, 1, 32767));
        OreDictionary.registerOre("fenceTreatedWood", new ItemStack((Block)IEContent.blockWoodenDecoration, 1, BlockTypes_WoodenDecoration.FENCE.getMeta()));
        OreDictionary.registerOre("scaffoldingTreatedWood", new ItemStack((Block)IEContent.blockWoodenDecoration, 1, BlockTypes_WoodenDecoration.SCAFFOLDING.getMeta()));
        OreDictionary.registerOre("blockFuelCoke", new ItemStack((Block)IEContent.blockStoneDecoration, 1, BlockTypes_StoneDecoration.COKE.getMeta()));
        OreDictionary.registerOre("concrete", new ItemStack((Block)IEContent.blockStoneDecoration, 1, BlockTypes_StoneDecoration.CONCRETE.getMeta()));
        OreDictionary.registerOre("concrete", new ItemStack((Block)IEContent.blockStoneDecoration, 1, BlockTypes_StoneDecoration.CONCRETE_TILE.getMeta()));
        OreDictionary.registerOre("fenceSteel", new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_FENCE.getMeta()));
        OreDictionary.registerOre("fenceAluminum", new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.ALUMINUM_FENCE.getMeta()));
        OreDictionary.registerOre("scaffoldingSteel", new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_0.getMeta()));
        OreDictionary.registerOre("scaffoldingSteel", new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_1.getMeta()));
        OreDictionary.registerOre("scaffoldingSteel", new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.STEEL_SCAFFOLDING_2.getMeta()));
        OreDictionary.registerOre("scaffoldingAluminum", new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.ALUMINUM_SCAFFOLDING_0.getMeta()));
        OreDictionary.registerOre("scaffoldingAluminum", new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.ALUMINUM_SCAFFOLDING_1.getMeta()));
        OreDictionary.registerOre("scaffoldingAluminum", new ItemStack((Block)IEContent.blockMetalDecoration1, 1, BlockTypes_MetalDecoration1.ALUMINUM_SCAFFOLDING_2.getMeta()));
        OreDictionary.registerOre("blockClay", new ItemStack(Blocks.field_150435_aG));
        OreDictionary.registerOre("bricksStone", new ItemStack(Blocks.field_150417_aV));
        OreDictionary.registerOre("blockIce", new ItemStack(Blocks.field_150432_aD));
        OreDictionary.registerOre("blockPackedIce", new ItemStack(Blocks.field_150403_cj));
        OreDictionary.registerOre("craftingTableWood", new ItemStack(Blocks.field_150462_ai));
        OreDictionary.registerOre("rodBlaze", new ItemStack(Items.field_151072_bj));
        OreDictionary.registerOre("charcoal", new ItemStack(Items.field_151044_h, 1, 1));
    }
    
    public static void init() {
        if (Config.IEConfig.Machines.arcfurnace_recycle) {
            (IEContent.arcRecycleThread = new ArcRecyclingThreadHandler()).start();
        }
        IEContent.blockOre.setHarvestLevel("pickaxe", 1, IEContent.blockOre.func_176203_a(BlockTypes_Ore.COPPER.getMeta()));
        IEContent.blockOre.setHarvestLevel("pickaxe", 1, IEContent.blockOre.func_176203_a(BlockTypes_Ore.ALUMINUM.getMeta()));
        IEContent.blockOre.setHarvestLevel("pickaxe", 2, IEContent.blockOre.func_176203_a(BlockTypes_Ore.LEAD.getMeta()));
        IEContent.blockOre.setHarvestLevel("pickaxe", 2, IEContent.blockOre.func_176203_a(BlockTypes_Ore.SILVER.getMeta()));
        IEContent.blockOre.setHarvestLevel("pickaxe", 2, IEContent.blockOre.func_176203_a(BlockTypes_Ore.NICKEL.getMeta()));
        IEContent.blockOre.setHarvestLevel("pickaxe", 2, IEContent.blockOre.func_176203_a(BlockTypes_Ore.URANIUM.getMeta()));
        IEContent.blockStorage.setHarvestLevel("pickaxe", 1, IEContent.blockStorage.func_176203_a(BlockTypes_MetalsIE.COPPER.getMeta()));
        IEContent.blockStorage.setHarvestLevel("pickaxe", 1, IEContent.blockStorage.func_176203_a(BlockTypes_MetalsIE.ALUMINUM.getMeta()));
        IEContent.blockStorage.setHarvestLevel("pickaxe", 2, IEContent.blockStorage.func_176203_a(BlockTypes_MetalsIE.LEAD.getMeta()));
        IEContent.blockStorage.setHarvestLevel("pickaxe", 2, IEContent.blockStorage.func_176203_a(BlockTypes_MetalsIE.SILVER.getMeta()));
        IEContent.blockStorage.setHarvestLevel("pickaxe", 2, IEContent.blockStorage.func_176203_a(BlockTypes_MetalsIE.NICKEL.getMeta()));
        IEContent.blockStorage.setHarvestLevel("pickaxe", 2, IEContent.blockStorage.func_176203_a(BlockTypes_MetalsIE.URANIUM.getMeta()));
        IEContent.blockStorage.setHarvestLevel("pickaxe", 2, IEContent.blockStorage.func_176203_a(BlockTypes_MetalsIE.CONSTANTAN.getMeta()));
        IEContent.blockStorage.setHarvestLevel("pickaxe", 2, IEContent.blockStorage.func_176203_a(BlockTypes_MetalsIE.ELECTRUM.getMeta()));
        IEContent.blockStorage.setHarvestLevel("pickaxe", 2, IEContent.blockStorage.func_176203_a(BlockTypes_MetalsIE.STEEL.getMeta()));
        addConfiguredWorldgen(IEContent.blockOre.func_176203_a(0), "copper", Config.IEConfig.Ores.ore_copper);
        addConfiguredWorldgen(IEContent.blockOre.func_176203_a(1), "bauxite", Config.IEConfig.Ores.ore_bauxite);
        addConfiguredWorldgen(IEContent.blockOre.func_176203_a(2), "lead", Config.IEConfig.Ores.ore_lead);
        addConfiguredWorldgen(IEContent.blockOre.func_176203_a(3), "silver", Config.IEConfig.Ores.ore_silver);
        addConfiguredWorldgen(IEContent.blockOre.func_176203_a(4), "nickel", Config.IEConfig.Ores.ore_nickel);
        addConfiguredWorldgen(IEContent.blockOre.func_176203_a(5), "uranium", Config.IEConfig.Ores.ore_uranium);
        registerTile(TileEntityIESlab.class);
        registerTile(TileEntityBalloon.class);
        registerTile(TileEntityStripCurtain.class);
        registerTile(TileEntityShaderBanner.class);
        registerTile(TileEntityCokeOven.class);
        registerTile(TileEntityBlastFurnace.class);
        registerTile(TileEntityBlastFurnaceAdvanced.class);
        registerTile(TileEntityCoresample.class);
        registerTile(TileEntityAlloySmelter.class);
        registerTile(TileEntityWoodenCrate.class);
        registerTile(TileEntityWoodenBarrel.class);
        registerTile(TileEntityModWorkbench.class);
        registerTile(TileEntitySorter.class);
        registerTile(TileEntityTurntable.class);
        registerTile(TileEntityFluidSorter.class);
        registerTile(TileEntityWatermill.class);
        registerTile(TileEntityWindmill.class);
        registerTile(TileEntityWoodenPost.class);
        registerTile(TileEntityWallmount.class);
        registerTile(TileEntityLadder.class);
        registerTile(TileEntityLantern.class);
        registerTile(TileEntityRazorWire.class);
        registerTile(TileEntityToolbox.class);
        registerTile(TileEntityStructuralArm.class);
        registerTile(TileEntityConnectorLV.class);
        registerTile(TileEntityRelayLV.class);
        registerTile(TileEntityConnectorMV.class);
        registerTile(TileEntityRelayMV.class);
        registerTile(TileEntityConnectorHV.class);
        registerTile(TileEntityRelayHV.class);
        registerTile(TileEntityConnectorStructural.class);
        registerTile(TileEntityTransformer.class);
        registerTile(TileEntityTransformerHV.class);
        registerTile(TileEntityBreakerSwitch.class);
        registerTile(TileEntityRedstoneBreaker.class);
        registerTile(TileEntityEnergyMeter.class);
        registerTile(TileEntityConnectorRedstone.class);
        registerTile(TileEntityConnectorProbe.class);
        registerTile(TileEntityFeedthrough.class);
        registerTile(TileEntityCapacitorLV.class);
        registerTile(TileEntityCapacitorMV.class);
        registerTile(TileEntityCapacitorHV.class);
        registerTile(TileEntityCapacitorCreative.class);
        registerTile(TileEntityMetalBarrel.class);
        registerTile(TileEntityFluidPump.class);
        registerTile(TileEntityFluidPlacer.class);
        registerTile(TileEntityBlastFurnacePreheater.class);
        registerTile(TileEntityFurnaceHeater.class);
        registerTile(TileEntityDynamo.class);
        registerTile(TileEntityThermoelectricGen.class);
        registerTile(TileEntityElectricLantern.class);
        registerTile(TileEntityChargingStation.class);
        registerTile(TileEntityFluidPipe.class);
        registerTile(TileEntitySampleDrill.class);
        registerTile(TileEntityTeslaCoil.class);
        registerTile(TileEntityFloodlight.class);
        registerTile(TileEntityTurret.class);
        registerTile(TileEntityTurretChem.class);
        registerTile(TileEntityTurretGun.class);
        registerTile(TileEntityBelljar.class);
        registerTile(TileEntityConveyorBelt.class);
        registerTile(TileEntityConveyorVertical.class);
        registerTile(TileEntityMetalPress.class);
        registerTile(TileEntityCrusher.class);
        registerTile(TileEntitySheetmetalTank.class);
        registerTile(TileEntitySilo.class);
        registerTile(TileEntityAssembler.class);
        registerTile(TileEntityAutoWorkbench.class);
        registerTile(TileEntityBottlingMachine.class);
        registerTile(TileEntitySqueezer.class);
        registerTile(TileEntityFermenter.class);
        registerTile(TileEntityRefinery.class);
        registerTile(TileEntityDieselGenerator.class);
        registerTile(TileEntityBucketWheel.class);
        registerTile(TileEntityExcavator.class);
        registerTile(TileEntityArcFurnace.class);
        registerTile(TileEntityLightningrod.class);
        registerTile(TileEntityMixer.class);
        registerTile(BlockFakeLight.TileEntityFakeLight.class);
        int i = 0;
        EntityRegistry.registerModEntity(new ResourceLocation("immersiveengineering", "revolverShot"), (Class)EntityRevolvershot.class, "revolverShot", i++, (Object)ImmersiveEngineering.instance, 64, 1, true);
        EntityRegistry.registerModEntity(new ResourceLocation("immersiveengineering", "skylineHook"), (Class)EntitySkylineHook.class, "skylineHook", i++, (Object)ImmersiveEngineering.instance, 64, 1, true);
        EntityRegistry.registerModEntity(new ResourceLocation("immersiveengineering", "revolverShotHoming"), (Class)EntityRevolvershotHoming.class, "revolverShotHoming", i++, (Object)ImmersiveEngineering.instance, 64, 1, true);
        EntityRegistry.registerModEntity(new ResourceLocation("immersiveengineering", "revolverShotWolfpack"), (Class)EntityWolfpackShot.class, "revolverShotWolfpack", i++, (Object)ImmersiveEngineering.instance, 64, 1, true);
        EntityRegistry.registerModEntity(new ResourceLocation("immersiveengineering", "chemthrowerShot"), (Class)EntityChemthrowerShot.class, "chemthrowerShot", i++, (Object)ImmersiveEngineering.instance, 64, 1, true);
        EntityRegistry.registerModEntity(new ResourceLocation("immersiveengineering", "railgunShot"), (Class)EntityRailgunShot.class, "railgunShot", i++, (Object)ImmersiveEngineering.instance, 64, 5, true);
        EntityRegistry.registerModEntity(new ResourceLocation("immersiveengineering", "revolverShotFlare"), (Class)EntityRevolvershotFlare.class, "revolverShotFlare", i++, (Object)ImmersiveEngineering.instance, 64, 1, true);
        EntityRegistry.registerModEntity(new ResourceLocation("immersiveengineering", "explosive"), (Class)EntityIEExplosive.class, "explosive", i++, (Object)ImmersiveEngineering.instance, 64, 1, true);
        EntityRegistry.registerModEntity(new ResourceLocation("immersiveengineering", "fluorescentTube"), (Class)EntityFluorescentTube.class, "fluorescentTube", i++, (Object)ImmersiveEngineering.instance, 64, 1, true);
        CapabilityShader.register();
        CapabilitySkyhookData.register();
        ShaderRegistry.itemShader = IEContent.itemShader;
        ShaderRegistry.itemShaderBag = IEContent.itemShaderBag;
        ShaderRegistry.itemExamples.add(new ItemStack((Item)IEContent.itemRevolver));
        ShaderRegistry.itemExamples.add(new ItemStack((Item)IEContent.itemDrill));
        ShaderRegistry.itemExamples.add(new ItemStack((Item)IEContent.itemChemthrower));
        ShaderRegistry.itemExamples.add(new ItemStack((Item)IEContent.itemRailgun));
        IEContent.itemMaterial.setBurnTime(6, 3200);
        final Item itemBlockStoneDecoration = Item.func_150898_a((Block)IEContent.blockStoneDecoration);
        if (itemBlockStoneDecoration instanceof ItemBlockIEBase) {
            ((ItemBlockIEBase)itemBlockStoneDecoration).setBurnTime(3, 32000);
        }
        addBanner("hammer", "hmr", new ItemStack((Item)IEContent.itemTool, 1, 0), new int[0]);
        addBanner("bevels", "bvl", "plateIron", new int[0]);
        addBanner("ornate", "orn", "dustSilver", new int[0]);
        addBanner("treated_wood", "twd", "plankTreatedWood", new int[0]);
        addBanner("windmill", "wnd", new ItemStack[] { new ItemStack((Block)IEContent.blockWoodenDevice1, 1, BlockTypes_WoodenDevice1.WINDMILL.getMeta()) }, new int[0]);
        if (!BulletHandler.homingCartridges.isEmpty()) {
            final ItemStack wolfpackCartridge = BulletHandler.getBulletStack("wolfpack");
            addBanner("wolf_r", "wlfr", wolfpackCartridge, 1);
            addBanner("wolf_l", "wlfl", wolfpackCartridge, -1);
            addBanner("wolf", "wlf", wolfpackCartridge, 0, 0);
        }
        AssemblerHandler.registerSpecialQueryConverters(o -> {
            if (o instanceof IngredientFluidStack) {
                return new AssemblerHandler.RecipeQuery(((IngredientFluidStack)o).getFluid(), ((IngredientFluidStack)o).getFluid().amount);
            }
            else {
                return null;
            }
        });
        AssemblerHandler.registerRecipeAdapter((Class<? extends IRecipe>)RecipePotionBullets.class, new AssemblerHandler.IRecipeAdapter<RecipePotionBullets>() {
            @Nullable
            @Override
            public AssemblerHandler.RecipeQuery[] getQueriedInputs(final RecipePotionBullets recipe, final NonNullList<ItemStack> input) {
                AssemblerHandler.RecipeQuery bullet = null;
                AssemblerHandler.RecipeQuery potion = null;
                for (int i = 0; i < input.size() - 1; ++i) {
                    final ItemStack s = (ItemStack)input.get(i);
                    if (!s.func_190926_b()) {
                        if (bullet == null && RecipePotionBullets.isPotionBullet(s)) {
                            bullet = AssemblerHandler.createQueryFromItemStack(s);
                        }
                        else {
                            if (potion != null || !(s.func_77973_b() instanceof ItemPotion)) {
                                return null;
                            }
                            potion = AssemblerHandler.createQuery(MixerPotionHelper.getFluidStackForType(PotionUtils.func_185191_c(s), 250));
                        }
                    }
                }
                if (bullet == null || potion == null) {
                    return null;
                }
                return new AssemblerHandler.RecipeQuery[] { bullet, potion };
            }
        });
        DieselHandler.registerFuel(IEContent.fluidBiodiesel, 125);
        DieselHandler.registerFuel(FluidRegistry.getFluid("fuel"), 375);
        DieselHandler.registerFuel(FluidRegistry.getFluid("diesel"), 175);
        DieselHandler.registerDrillFuel(IEContent.fluidBiodiesel);
        DieselHandler.registerDrillFuel(FluidRegistry.getFluid("fuel"));
        DieselHandler.registerDrillFuel(FluidRegistry.getFluid("diesel"));
        IEContent.blockFluidCreosote.setPotionEffects(new PotionEffect(IEPotions.flammable, 100, 0));
        IEContent.blockFluidEthanol.setPotionEffects(new PotionEffect(MobEffects.field_76431_k, 40, 0));
        IEContent.blockFluidBiodiesel.setPotionEffects(new PotionEffect(IEPotions.flammable, 100, 1));
        IEContent.blockFluidConcrete.setPotionEffects(new PotionEffect(MobEffects.field_76421_d, 20, 3, false, false));
        ChemthrowerHandler.registerEffect(FluidRegistry.WATER, new ChemthrowerHandler.ChemthrowerEffect_Extinguish());
        ChemthrowerHandler.registerEffect(IEContent.fluidPotion, new ChemthrowerHandler.ChemthrowerEffect() {
            @Override
            public void applyToEntity(final EntityLivingBase target, @Nullable final EntityPlayer shooter, final ItemStack thrower, final FluidStack fluid) {
                if (fluid.tag != null) {
                    final List<PotionEffect> effects = PotionUtils.func_185185_a(fluid.tag);
                    for (final PotionEffect e : effects) {
                        final PotionEffect newEffect = new PotionEffect(e.func_188419_a(), (int)Math.ceil(e.func_76459_b() * 0.05), e.func_76458_c());
                        newEffect.setCurativeItems((List)new ArrayList(e.getCurativeItems()));
                        target.func_70690_d(newEffect);
                    }
                }
            }
            
            @Override
            public void applyToEntity(final EntityLivingBase target, @Nullable final EntityPlayer shooter, final ItemStack thrower, final Fluid fluid) {
            }
            
            @Override
            public void applyToBlock(final World world, final RayTraceResult mop, @Nullable final EntityPlayer shooter, final ItemStack thrower, final FluidStack fluid) {
            }
            
            @Override
            public void applyToBlock(final World world, final RayTraceResult mop, @Nullable final EntityPlayer shooter, final ItemStack thrower, final Fluid fluid) {
            }
        });
        ChemthrowerHandler.registerEffect(IEContent.fluidConcrete, new ChemthrowerHandler.ChemthrowerEffect() {
            @Override
            public void applyToEntity(final EntityLivingBase target, @Nullable final EntityPlayer shooter, final ItemStack thrower, final FluidStack fluid) {
                this.hit(target.field_70170_p, target.func_180425_c(), EnumFacing.UP);
            }
            
            @Override
            public void applyToEntity(final EntityLivingBase target, @Nullable final EntityPlayer shooter, final ItemStack thrower, final Fluid fluid) {
            }
            
            @Override
            public void applyToBlock(final World world, final RayTraceResult mop, @Nullable final EntityPlayer shooter, final ItemStack thrower, final FluidStack fluid) {
                final IBlockState hit = world.func_180495_p(mop.func_178782_a());
                if (hit.func_177230_c() != IEContent.blockStoneDecoration || hit.func_177230_c().func_176201_c(hit) != BlockTypes_StoneDecoration.CONCRETE_SPRAYED.getMeta()) {
                    final BlockPos pos = mop.func_178782_a().func_177972_a(mop.field_178784_b);
                    if (!world.func_175623_d(pos)) {
                        return;
                    }
                    final AxisAlignedBB aabb = new AxisAlignedBB(pos);
                    final List<EntityChemthrowerShot> otherProjectiles = world.func_72872_a((Class)EntityChemthrowerShot.class, aabb);
                    if (otherProjectiles.size() >= 8) {
                        this.hit(world, pos, mop.field_178784_b);
                    }
                }
            }
            
            @Override
            public void applyToBlock(final World world, final RayTraceResult mop, @Nullable final EntityPlayer shooter, final ItemStack thrower, final Fluid fluid) {
            }
            
            private void hit(final World world, final BlockPos pos, final EnumFacing side) {
                final AxisAlignedBB aabb = new AxisAlignedBB(pos);
                final List<EntityChemthrowerShot> otherProjectiles = world.func_72872_a((Class)EntityChemthrowerShot.class, aabb);
                for (final EntityChemthrowerShot shot : otherProjectiles) {
                    shot.func_70106_y();
                }
                world.func_175656_a(pos, IEContent.blockStoneDecoration.func_176203_a(BlockTypes_StoneDecoration.CONCRETE_SPRAYED.getMeta()));
                for (final EntityLivingBase living : world.func_72872_a((Class)EntityLivingBase.class, aabb)) {
                    living.func_70690_d(new PotionEffect(IEPotions.concreteFeet, Integer.MAX_VALUE));
                }
            }
        });
        ChemthrowerHandler.registerEffect(IEContent.fluidCreosote, new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, IEPotions.flammable, 140, 0));
        ChemthrowerHandler.registerFlammable(IEContent.fluidCreosote);
        ChemthrowerHandler.registerEffect(IEContent.fluidBiodiesel, new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, IEPotions.flammable, 140, 1));
        ChemthrowerHandler.registerFlammable(IEContent.fluidBiodiesel);
        ChemthrowerHandler.registerFlammable(IEContent.fluidEthanol);
        ChemthrowerHandler.registerEffect("oil", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, new PotionEffect[] { new PotionEffect(IEPotions.flammable, 140, 0), new PotionEffect(MobEffects.field_76440_q, 80, 1) }));
        ChemthrowerHandler.registerFlammable("oil");
        ChemthrowerHandler.registerEffect("fuel", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, IEPotions.flammable, 100, 1));
        ChemthrowerHandler.registerFlammable("fuel");
        ChemthrowerHandler.registerEffect("diesel", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, IEPotions.flammable, 140, 1));
        ChemthrowerHandler.registerFlammable("diesel");
        ChemthrowerHandler.registerEffect("kerosene", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, IEPotions.flammable, 100, 1));
        ChemthrowerHandler.registerFlammable("kerosene");
        ChemthrowerHandler.registerEffect("biofuel", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, IEPotions.flammable, 140, 1));
        ChemthrowerHandler.registerFlammable("biofuel");
        ChemthrowerHandler.registerEffect("rocket_fuel", new ChemthrowerHandler.ChemthrowerEffect_Potion(null, 0.0f, IEPotions.flammable, 60, 2));
        ChemthrowerHandler.registerFlammable("rocket_fuel");
        RailgunHandler.registerProjectileProperties(new IngredientStack("stickIron"), 15.0, 1.25).setColourMap(new int[][] { { 14211288, 14211288, 14211288, 11053224, 6842472, 6842472 } });
        RailgunHandler.registerProjectileProperties(new IngredientStack("stickAluminum"), 13.0, 1.05).setColourMap(new int[][] { { 14211288, 14211288, 14211288, 11053224, 6842472, 6842472 } });
        RailgunHandler.registerProjectileProperties(new IngredientStack("stickSteel"), 18.0, 1.25).setColourMap(new int[][] { { 11842740, 11842740, 11842740, 8026746, 5592405, 5592405 } });
        RailgunHandler.registerProjectileProperties(new ItemStack((Item)IEContent.itemGraphiteElectrode), 24.0, 0.9).setColourMap(new int[][] { { 2368548, 2368548, 2368548, 1513239, 1513239, 657930 } });
        ExternalHeaterHandler.defaultFurnaceEnergyCost = Config.IEConfig.Machines.heater_consumption;
        ExternalHeaterHandler.defaultFurnaceSpeedupCost = Config.IEConfig.Machines.heater_speedupConsumption;
        ExternalHeaterHandler.registerHeatableAdapter((Class<? extends TileEntity>)TileEntityFurnace.class, new ExternalHeaterHandler.DefaultFurnaceAdapter());
        final BelljarHandler.DefaultPlantHandler hempBelljarHandler = new BelljarHandler.DefaultPlantHandler() {
            private HashSet<ComparableItemStack> validSeeds = new HashSet<ComparableItemStack>();
            
            @Override
            protected HashSet<ComparableItemStack> getSeedSet() {
                return this.validSeeds;
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public IBlockState[] getRenderedPlant(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile) {
                final int age = Math.min(4, Math.round(growth * 4.0f));
                if (age == 4) {
                    return new IBlockState[] { IEContent.blockCrop.func_176203_a(age), IEContent.blockCrop.func_176203_a(age + 1) };
                }
                return new IBlockState[] { IEContent.blockCrop.func_176203_a(age) };
            }
            
            @SideOnly(Side.CLIENT)
            @Override
            public float getRenderSize(final ItemStack seed, final ItemStack soil, final float growth, final TileEntity tile) {
                return 0.6875f;
            }
        };
        BelljarHandler.registerHandler(hempBelljarHandler);
        hempBelljarHandler.register(new ItemStack((Item)IEContent.itemSeeds), new ItemStack[] { new ItemStack((Item)IEContent.itemMaterial, 4, 4), new ItemStack((Item)IEContent.itemSeeds, 2) }, new ItemStack(Blocks.field_150346_d), IEContent.blockCrop.func_176223_P());
        ThermoelectricHandler.registerSource(new IngredientStack(new ItemStack(Blocks.field_189877_df)), 1300);
        ThermoelectricHandler.registerSourceInKelvin("blockIce", 273);
        ThermoelectricHandler.registerSourceInKelvin("blockPackedIce", 200);
        ThermoelectricHandler.registerSourceInKelvin("blockUranium", 2000);
        ThermoelectricHandler.registerSourceInKelvin("blockYellorium", 2000);
        ThermoelectricHandler.registerSourceInKelvin("blockPlutonium", 4000);
        ThermoelectricHandler.registerSourceInKelvin("blockBlutonium", 4000);
        MultiblockHandler.registerMultiblock(MultiblockCokeOven.instance);
        MultiblockHandler.registerMultiblock(MultiblockAlloySmelter.instance);
        MultiblockHandler.registerMultiblock(MultiblockBlastFurnace.instance);
        MultiblockHandler.registerMultiblock(MultiblockBlastFurnaceAdvanced.instance);
        MultiblockHandler.registerMultiblock(MultiblockMetalPress.instance);
        MultiblockHandler.registerMultiblock(MultiblockCrusher.instance);
        MultiblockHandler.registerMultiblock(MultiblockSheetmetalTank.instance);
        MultiblockHandler.registerMultiblock(MultiblockSilo.instance);
        MultiblockHandler.registerMultiblock(MultiblockAssembler.instance);
        MultiblockHandler.registerMultiblock(MultiblockAutoWorkbench.instance);
        MultiblockHandler.registerMultiblock(MultiblockBottlingMachine.instance);
        MultiblockHandler.registerMultiblock(MultiblockSqueezer.instance);
        MultiblockHandler.registerMultiblock(MultiblockFermenter.instance);
        MultiblockHandler.registerMultiblock(MultiblockRefinery.instance);
        MultiblockHandler.registerMultiblock(MultiblockDieselGenerator.instance);
        MultiblockHandler.registerMultiblock(MultiblockExcavator.instance);
        MultiblockHandler.registerMultiblock(MultiblockBucketWheel.instance);
        MultiblockHandler.registerMultiblock(MultiblockArcFurnace.instance);
        MultiblockHandler.registerMultiblock(MultiblockLightningrod.instance);
        MultiblockHandler.registerMultiblock(MultiblockMixer.instance);
        MultiblockHandler.registerMultiblock(MultiblockFeedthrough.instance);
        IEVillagerHandler.initIEVillagerHouse();
        IEVillagerHandler.initIEVillagerTrades();
        if (Config.IEConfig.villagerHouse) {
            LootTableList.func_186375_a(VillageEngineersHouse.woodenCrateLoot);
        }
        for (final ResourceLocation rl : EventHandler.lootInjections) {
            LootTableList.func_186375_a(rl);
        }
        IEApi.forbiddenInCrates.add(stack -> {
            if (stack.func_77973_b() == IEContent.itemToolbox) {
                return true;
            }
            else if (stack.func_77973_b() == IEContent.itemToolbox) {
                return true;
            }
            else if (OreDictionary.itemMatches(new ItemStack((Block)IEContent.blockWoodenDevice0, 1, 0), stack, true)) {
                return true;
            }
            else {
                return OreDictionary.itemMatches(new ItemStack((Block)IEContent.blockWoodenDevice0, 1, 5), stack, true) || stack.func_77973_b() instanceof ItemShulkerBox;
            }
        });
        TileEntityFluidPipe.initCovers();
        IEDataFixers.register();
    }
    
    public static void postInit() {
        try {
            final String mixPredicateName = "net.minecraft.potion.PotionHelper$MixPredicate";
            final Class<?> mixPredicateClass = Class.forName(mixPredicateName);
            final Field output = ReflectionHelper.findField((Class)mixPredicateClass, ObfuscationReflectionHelper.remapFieldNames(mixPredicateName, new String[] { "field_185200_c" }));
            final Field reagent = ReflectionHelper.findField((Class)mixPredicateClass, ObfuscationReflectionHelper.remapFieldNames(mixPredicateName, new String[] { "field_185199_b" }));
            final Field input = ReflectionHelper.findField((Class)mixPredicateClass, ObfuscationReflectionHelper.remapFieldNames(mixPredicateName, new String[] { "field_185198_a" }));
            output.setAccessible(true);
            reagent.setAccessible(true);
            input.setAccessible(true);
            for (final Object mixPredicate : PotionHelper.field_185213_a) {
                MixerPotionHelper.registerPotionRecipe((PotionType)((IRegistryDelegate)output.get(mixPredicate)).get(), (PotionType)((IRegistryDelegate)input.get(mixPredicate)).get(), ApiUtils.createIngredientStack(reagent.get(mixPredicate)));
            }
        }
        catch (final Exception x) {
            x.printStackTrace();
        }
        for (final IBrewingRecipe recipe : BrewingRecipeRegistry.getRecipes()) {
            if (recipe instanceof AbstractBrewingRecipe) {
                final IngredientStack ingredientStack = ApiUtils.createIngredientStack(((AbstractBrewingRecipe)recipe).getIngredient());
                final ItemStack input2 = ((AbstractBrewingRecipe)recipe).getInput();
                final ItemStack output2 = ((AbstractBrewingRecipe)recipe).getOutput();
                if (input2.func_77973_b() != Items.field_151068_bn || output2.func_77973_b() != Items.field_151068_bn) {
                    continue;
                }
                MixerPotionHelper.registerPotionRecipe(PotionUtils.func_185191_c(output2), PotionUtils.func_185191_c(input2), ingredientStack);
            }
        }
        if (IEContent.arcRecycleThread != null) {
            try {
                IEContent.arcRecycleThread.join();
                IEContent.arcRecycleThread.finishUp();
            }
            catch (final InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    
    public static void refreshFluidReferences() {
        IEContent.fluidCreosote = FluidRegistry.getFluid("creosote");
        IEContent.fluidPlantoil = FluidRegistry.getFluid("plantoil");
        IEContent.fluidEthanol = FluidRegistry.getFluid("ethanol");
        IEContent.fluidBiodiesel = FluidRegistry.getFluid("biodiesel");
        IEContent.fluidConcrete = FluidRegistry.getFluid("concrete");
        IEContent.fluidPotion = FluidRegistry.getFluid("potion");
    }
    
    public static void registerToOreDict(final String type, final ItemIEBase item, final int... metas) {
        if (metas == null || metas.length < 1) {
            for (int meta = 0; meta < item.getSubNames().length; ++meta) {
                if (!item.isMetaHidden(meta)) {
                    String name = item.getSubNames()[meta];
                    name = createOreDictName(name);
                    if (type != null && !type.isEmpty()) {
                        name = name.substring(0, 1).toUpperCase() + name.substring(1);
                    }
                    OreDictionary.registerOre(type + name, new ItemStack((Item)item, 1, meta));
                }
            }
        }
        else {
            for (final int meta2 : metas) {
                if (!item.isMetaHidden(meta2)) {
                    String name2 = item.getSubNames()[meta2];
                    name2 = createOreDictName(name2);
                    if (type != null && !type.isEmpty()) {
                        name2 = name2.substring(0, 1).toUpperCase() + name2.substring(1);
                    }
                    OreDictionary.registerOre(type + name2, new ItemStack((Item)item, 1, meta2));
                }
            }
        }
    }
    
    private static String createOreDictName(final String name) {
        final String upperName = name.toUpperCase();
        final StringBuilder sb = new StringBuilder();
        boolean nextCapital = false;
        for (int i = 0; i < name.length(); ++i) {
            if (name.charAt(i) == '_') {
                nextCapital = true;
            }
            else {
                char nextChar = name.charAt(i);
                if (nextCapital) {
                    nextChar = upperName.charAt(i);
                    nextCapital = false;
                }
                sb.append(nextChar);
            }
        }
        return sb.toString();
    }
    
    public static void registerToOreDict(final String type, final BlockIEBase item, final int... metas) {
        if (metas == null || metas.length < 1) {
            for (int meta = 0; meta < item.getMetaEnums().length; ++meta) {
                if (!item.isMetaHidden(meta)) {
                    String name = item.getMetaEnums()[meta].toString();
                    if (type != null && !type.isEmpty()) {
                        name = name.substring(0, 1).toUpperCase(Locale.ENGLISH) + name.substring(1).toLowerCase(Locale.ENGLISH);
                    }
                    OreDictionary.registerOre(type + name, new ItemStack((Block)item, 1, meta));
                }
            }
        }
        else {
            for (final int meta2 : metas) {
                if (!item.isMetaHidden(meta2)) {
                    String name2 = item.getMetaEnums()[meta2].toString();
                    if (type != null && !type.isEmpty()) {
                        name2 = name2.substring(0, 1).toUpperCase(Locale.ENGLISH) + name2.substring(1).toLowerCase(Locale.ENGLISH);
                    }
                    OreDictionary.registerOre(type + name2, new ItemStack((Block)item, 1, meta2));
                }
            }
        }
    }
    
    public static void registerOre(final String type, final ItemStack ore, final ItemStack ingot, final ItemStack dust, final ItemStack nugget, final ItemStack plate, final ItemStack block, final ItemStack slab, final ItemStack sheet, final ItemStack slabSheet) {
        if (!ore.func_190926_b()) {
            OreDictionary.registerOre("ore" + type, ore);
        }
        if (!ingot.func_190926_b()) {
            OreDictionary.registerOre("ingot" + type, ingot);
        }
        if (!dust.func_190926_b()) {
            OreDictionary.registerOre("dust" + type, dust);
        }
        if (!nugget.func_190926_b()) {
            OreDictionary.registerOre("nugget" + type, nugget);
        }
        if (!plate.func_190926_b()) {
            OreDictionary.registerOre("plate" + type, plate);
        }
        if (!block.func_190926_b()) {
            OreDictionary.registerOre("block" + type, block);
        }
        if (!slab.func_190926_b()) {
            OreDictionary.registerOre("slab" + type, slab);
        }
        if (!sheet.func_190926_b()) {
            OreDictionary.registerOre("blockSheetmetal" + type, sheet);
        }
        if (!slabSheet.func_190926_b()) {
            OreDictionary.registerOre("slabSheetmetal" + type, slabSheet);
        }
    }
    
    public static void registerTile(final Class<? extends TileEntity> tile) {
        String s = tile.getSimpleName();
        s = s.substring(s.indexOf("TileEntity") + "TileEntity".length());
        GameRegistry.registerTileEntity((Class)tile, "immersiveengineering:" + s);
        IEContent.registeredIETiles.add(tile);
    }
    
    public static void addConfiguredWorldgen(final IBlockState state, final String name, final int[] config) {
        if (config != null && config.length >= 5 && config[0] > 0) {
            IEWorldGen.addOreGen(name, state, config[0], config[1], config[2], config[3], config[4]);
        }
    }
    
    public static void addBanner(String name, String id, final Object item, final int... offset) {
        name = "immersiveengineering_" + name;
        id = "ie_" + id;
        ItemStack craftingStack = ItemStack.field_190927_a;
        if (item instanceof ItemStack && (offset == null || offset.length < 1)) {
            craftingStack = (ItemStack)item;
        }
        final BannerPattern e = (BannerPattern)EnumHelper.addEnum((Class)BannerPattern.class, name.toUpperCase(), new Class[] { String.class, String.class, ItemStack.class }, new Object[] { name, id, craftingStack });
        if (craftingStack.func_190926_b()) {
            RecipeBannerAdvanced.addAdvancedPatternRecipe(e, ApiUtils.createIngredientStack(item), offset);
        }
    }
    
    static {
        IEContent.registeredIEBlocks = new ArrayList<Block>();
        IEContent.registeredIEItems = new ArrayList<Item>();
        IEContent.registeredIETiles = new ArrayList<Class<? extends TileEntity>>();
        IEContent.itemsFaradaySuit = new ItemFaradaySuit[4];
        IEContent.itemsSteelArmor = new ItemSteelArmor[4];
        IEContent.fluidCreosote = setupFluid(new Fluid("creosote", new ResourceLocation("immersiveengineering:blocks/fluid/creosote_still"), new ResourceLocation("immersiveengineering:blocks/fluid/creosote_flow")).setDensity(1100).setViscosity(3000));
        IEContent.fluidPlantoil = setupFluid(new Fluid("plantoil", new ResourceLocation("immersiveengineering:blocks/fluid/plantoil_still"), new ResourceLocation("immersiveengineering:blocks/fluid/plantoil_flow")).setDensity(925).setViscosity(2000));
        IEContent.fluidEthanol = setupFluid(new Fluid("ethanol", new ResourceLocation("immersiveengineering:blocks/fluid/ethanol_still"), new ResourceLocation("immersiveengineering:blocks/fluid/ethanol_flow")).setDensity(789).setViscosity(1000));
        IEContent.fluidBiodiesel = setupFluid(new Fluid("biodiesel", new ResourceLocation("immersiveengineering:blocks/fluid/biodiesel_still"), new ResourceLocation("immersiveengineering:blocks/fluid/biodiesel_flow")).setDensity(789).setViscosity(1000));
        IEContent.fluidConcrete = setupFluid(new Fluid("concrete", new ResourceLocation("immersiveengineering:blocks/fluid/concrete_still"), new ResourceLocation("immersiveengineering:blocks/fluid/concrete_flow")).setDensity(2400).setViscosity(4000));
        IEContent.fluidPotion = setupFluid(new IEFluid.FluidPotion("potion", new ResourceLocation("immersiveengineering:blocks/fluid/potion_still"), new ResourceLocation("immersiveengineering:blocks/fluid/potion_flow")));
        IEContent.blockOre = (BlockIEBase)new BlockIEBase("ore", Material.field_151576_e, PropertyEnum.func_177709_a("type", (Class)BlockTypes_Ore.class), ItemBlockIEBase.class, new Object[0]).setOpaque(true).func_149711_c(3.0f).func_149752_b(5.0f);
        IEContent.blockStorage = (BlockIEBase)new BlockIEBase("storage", Material.field_151573_f, PropertyEnum.func_177709_a("type", (Class)BlockTypes_MetalsIE.class), ItemBlockIEBase.class, new Object[0]).setOpaque(true).func_149711_c(5.0f).func_149752_b(10.0f);
        IEContent.blockStorageSlabs = (BlockIESlab)new BlockIESlab("storage_slab", Material.field_151573_f, PropertyEnum.func_177709_a("type", (Class)BlockTypes_MetalsIE.class)).func_149711_c(5.0f).func_149752_b(10.0f);
        IEContent.blockStoneDecoration = (BlockIEBase)new BlockIEBase("stone_decoration", Material.field_151576_e, PropertyEnum.func_177709_a("type", BlockTypes_StoneDecoration.class), ItemBlockIEBase.class, new Object[0]) {
            public int quantityDropped(final IBlockState state, final int fortune, final Random random) {
                if (this.func_176201_c(state) == BlockTypes_StoneDecoration.CONCRETE_SPRAYED.getMeta()) {
                    return 0;
                }
                return super.quantityDropped(state, fortune, random);
            }
        }.setMetaExplosionResistance(BlockTypes_StoneDecoration.CONCRETE_LEADED.getMeta(), 180).func_149711_c(2.0f).func_149752_b(10.0f);
        final int insGlassMeta = BlockTypes_StoneDecoration.INSULATING_GLASS.getMeta();
        IEContent.blockStoneDecoration.setMetaBlockLayer(insGlassMeta, BlockRenderLayer.TRANSLUCENT).setMetaLightOpacity(insGlassMeta, 0).setNotNormalBlock(insGlassMeta);
        final int sprConcreteMeta = BlockTypes_StoneDecoration.CONCRETE_SPRAYED.getMeta();
        IEContent.blockStoneDecoration.setMetaHidden(sprConcreteMeta).setMetaBlockLayer(sprConcreteMeta, BlockRenderLayer.CUTOUT).setMetaLightOpacity(sprConcreteMeta, 0).setNotNormalBlock(sprConcreteMeta).setMetaHardness(sprConcreteMeta, 0.2f).setMetaHammerHarvest(sprConcreteMeta);
        IEContent.blockStoneDecorationSlabs = (BlockIEBase)new BlockIESlab("stone_decoration_slab", Material.field_151576_e, PropertyEnum.func_177709_a("type", (Class)BlockTypes_StoneDecoration.class)).setMetaHidden(3, 8, sprConcreteMeta).setMetaExplosionResistance(BlockTypes_StoneDecoration.CONCRETE_LEADED.getMeta(), 180).func_149711_c(2.0f).func_149752_b(10.0f);
        IEContent.blockStoneStair_hempcrete = (Block)new BlockIEStairs("stone_decoration_stairs_hempcrete", IEContent.blockStoneDecoration.func_176203_a(BlockTypes_StoneDecoration.HEMPCRETE.getMeta()));
        IEContent.blockStoneStair_concrete0 = (Block)new BlockIEStairs("stone_decoration_stairs_concrete", IEContent.blockStoneDecoration.func_176203_a(BlockTypes_StoneDecoration.CONCRETE.getMeta()));
        IEContent.blockStoneStair_concrete1 = (Block)new BlockIEStairs("stone_decoration_stairs_concrete_tile", IEContent.blockStoneDecoration.func_176203_a(BlockTypes_StoneDecoration.CONCRETE_TILE.getMeta()));
        IEContent.blockStoneStair_concrete2 = (Block)new BlockIEStairs("stone_decoration_stairs_concrete_leaded", IEContent.blockStoneDecoration.func_176203_a(BlockTypes_StoneDecoration.CONCRETE_LEADED.getMeta())).setExplosionResistance(180.0f);
        IEContent.blockStoneDevice = new BlockStoneDevice();
        IEContent.blockTreatedWood = (BlockIEBase)new BlockIEBase("treated_wood", Material.field_151575_d, PropertyEnum.func_177709_a("type", (Class)BlockTypes_TreatedWood.class), ItemBlockIEBase.class, new Object[0]).setOpaque(true).setHasFlavour(new int[0]).func_149711_c(2.0f).func_149752_b(5.0f);
        IEContent.blockTreatedWoodSlabs = (BlockIESlab)new BlockIESlab("treated_wood_slab", Material.field_151575_d, PropertyEnum.func_177709_a("type", (Class)BlockTypes_TreatedWood.class)).setHasFlavour(new int[0]).func_149711_c(2.0f).func_149752_b(5.0f);
        IEContent.blockWoodenStair = (Block)new BlockIEStairs("treated_wood_stairs0", IEContent.blockTreatedWood.func_176203_a(0)).setHasFlavour(true);
        IEContent.blockWoodenStair1 = (Block)new BlockIEStairs("treated_wood_stairs1", IEContent.blockTreatedWood.func_176203_a(1)).setHasFlavour(true);
        IEContent.blockWoodenStair2 = (Block)new BlockIEStairs("treated_wood_stairs2", IEContent.blockTreatedWood.func_176203_a(2)).setHasFlavour(true);
        IEContent.blockWoodenDecoration = new BlockWoodenDecoration();
        IEContent.blockWoodenDevice0 = new BlockWoodenDevice0();
        IEContent.blockWoodenDevice1 = new BlockWoodenDevice1().setMetaHidden(BlockTypes_WoodenDevice1.WINDMILL_ADVANCED.getMeta());
        IEContent.blockCrop = (Block)new BlockIECrop("hemp", (net.minecraft.block.properties.PropertyEnum<Enum>)PropertyEnum.func_177709_a("type", (Class)BlockTypes_Hemp.class));
        IEContent.blockClothDevice = new BlockClothDevice();
        IEContent.blockFakeLight = new BlockFakeLight();
        IEContent.blockSheetmetal = (BlockIEBase)new BlockIEBase("sheetmetal", Material.field_151573_f, PropertyEnum.func_177709_a("type", (Class)BlockTypes_MetalsAll.class), ItemBlockIEBase.class, new Object[0]).setOpaque(true).func_149711_c(3.0f).func_149752_b(10.0f);
        IEContent.blockSheetmetalSlabs = (BlockIESlab)new BlockIESlab("sheetmetal_slab", Material.field_151573_f, PropertyEnum.func_177709_a("type", (Class)BlockTypes_MetalsAll.class)).func_149711_c(3.0f).func_149752_b(10.0f);
        IEContent.blockMetalDecoration0 = new BlockMetalDecoration0();
        IEContent.blockMetalDecoration1 = new BlockMetalDecoration1();
        IEContent.blockMetalDecoration2 = new BlockMetalDecoration2();
        IEContent.blockMetalDecorationSlabs1 = (BlockIESlab)new BlockIEScaffoldSlab("metal_decoration1_slab", Material.field_151573_f, PropertyEnum.func_177709_a("type", (Class)BlockTypes_MetalDecoration1.class)).setMetaHidden(0, 4).func_149711_c(3.0f).func_149752_b(15.0f);
        IEContent.blockSteelScaffoldingStair = (Block)new BlockIEStairs("steel_scaffolding_stairs0", IEContent.blockMetalDecoration1.func_176203_a(1)).setRenderLayer(BlockRenderLayer.CUTOUT_MIPPED);
        IEContent.blockSteelScaffoldingStair1 = (Block)new BlockIEStairs("steel_scaffolding_stairs1", IEContent.blockMetalDecoration1.func_176203_a(2)).setRenderLayer(BlockRenderLayer.CUTOUT_MIPPED);
        IEContent.blockSteelScaffoldingStair2 = (Block)new BlockIEStairs("steel_scaffolding_stairs2", IEContent.blockMetalDecoration1.func_176203_a(3)).setRenderLayer(BlockRenderLayer.CUTOUT_MIPPED);
        IEContent.blockAluminumScaffoldingStair = (Block)new BlockIEStairs("aluminum_scaffolding_stairs0", IEContent.blockMetalDecoration1.func_176203_a(5)).setRenderLayer(BlockRenderLayer.CUTOUT_MIPPED);
        IEContent.blockAluminumScaffoldingStair1 = (Block)new BlockIEStairs("aluminum_scaffolding_stairs1", IEContent.blockMetalDecoration1.func_176203_a(6)).setRenderLayer(BlockRenderLayer.CUTOUT_MIPPED);
        IEContent.blockAluminumScaffoldingStair2 = (Block)new BlockIEStairs("aluminum_scaffolding_stairs2", IEContent.blockMetalDecoration1.func_176203_a(7)).setRenderLayer(BlockRenderLayer.CUTOUT_MIPPED);
        IEContent.blockMetalLadder = new BlockMetalLadder();
        IEContent.blockConnectors = new BlockConnector();
        IEContent.blockMetalDevice0 = new BlockMetalDevice0();
        IEContent.blockMetalDevice1 = new BlockMetalDevice1();
        IEContent.blockConveyor = new BlockConveyor();
        IEContent.blockMetalMultiblock = new BlockMetalMultiblocks();
        IEContent.blockFluidCreosote = new BlockIEFluid("fluidCreosote", IEContent.fluidCreosote, Material.field_151586_h).setFlammability(40, 400);
        IEContent.blockFluidPlantoil = new BlockIEFluid("fluidPlantoil", IEContent.fluidPlantoil, Material.field_151586_h);
        IEContent.blockFluidEthanol = new BlockIEFluid("fluidEthanol", IEContent.fluidEthanol, Material.field_151586_h).setFlammability(60, 600);
        IEContent.blockFluidBiodiesel = new BlockIEFluid("fluidBiodiesel", IEContent.fluidBiodiesel, Material.field_151586_h).setFlammability(60, 200);
        IEContent.blockFluidConcrete = new BlockIEFluidConcrete("fluidConcrete", IEContent.fluidConcrete, Material.field_151586_h);
        IEContent.itemMaterial = new ItemMaterial();
        IEContent.itemMetal = new ItemIEBase("metal", 64, new String[] { "ingot_copper", "ingot_aluminum", "ingot_lead", "ingot_silver", "ingot_nickel", "ingot_uranium", "ingot_constantan", "ingot_electrum", "ingot_steel", "dust_copper", "dust_aluminum", "dust_lead", "dust_silver", "dust_nickel", "dust_uranium", "dust_constantan", "dust_electrum", "dust_steel", "dust_iron", "dust_gold", "nugget_copper", "nugget_aluminum", "nugget_lead", "nugget_silver", "nugget_nickel", "nugget_uranium", "nugget_constantan", "nugget_electrum", "nugget_steel", "nugget_iron", "plate_copper", "plate_aluminum", "plate_lead", "plate_silver", "plate_nickel", "plate_uranium", "plate_constantan", "plate_electrum", "plate_steel", "plate_iron", "plate_gold" });
        IEContent.itemTool = new ItemIETool();
        IEContent.itemSteelPick = new ItemIEPickaxe(Lib.MATERIAL_Steel, "pickaxe_steel", "pickaxe", "ingotSteel");
        IEContent.itemSteelShovel = new ItemIEShovel(Lib.MATERIAL_Steel, "shovel_steel", "shovel", "ingotSteel");
        IEContent.itemSteelAxe = new ItemIEAxe(Lib.MATERIAL_Steel, "axe_steel", "axe", "ingotSteel");
        IEContent.itemSteelHoe = new ItemIEHoe(Lib.MATERIAL_Steel, "hoe_steel", "ingotSteel");
        IEContent.itemSteelSword = new ItemIESword(Lib.MATERIAL_Steel, "sword_steel", "ingotSteel");
        IEContent.itemToolbox = new ItemToolbox();
        IEContent.itemWireCoil = new ItemWireCoil();
        WireType.ieWireCoil = IEContent.itemWireCoil;
        IEContent.itemSeeds = new ItemIESeed(IEContent.blockCrop, new String[] { "hemp" });
        if (Config.IEConfig.hempSeedWeight > 0) {
            MinecraftForge.addGrassSeed(new ItemStack((Item)IEContent.itemSeeds), Config.IEConfig.hempSeedWeight);
        }
        IEContent.itemDrill = new ItemDrill();
        IEContent.itemDrillhead = new ItemDrillhead();
        IEContent.itemJerrycan = new ItemJerrycan();
        IEContent.itemMold = new ItemIEBase("mold", 1, new String[] { "plate", "gear", "rod", "bullet_casing", "wire", "packing4", "packing9", "unpacking" });
        IEContent.itemBlueprint = new ItemEngineersBlueprint().setRegisterSubModels(false);
        BlueprintCraftingRecipe.itemBlueprint = IEContent.itemBlueprint;
        IEContent.itemRevolver = new ItemRevolver();
        IEContent.itemSpeedloader = new ItemSpeedloader();
        IEContent.itemBullet = new ItemBullet();
        IEContent.itemChemthrower = new ItemChemthrower();
        IEContent.itemRailgun = new ItemRailgun();
        IEContent.itemSkyhook = new ItemSkyhook();
        IEContent.itemToolUpgrades = new ItemToolUpgrade();
        IEContent.itemShader = new ItemShader();
        IEContent.itemShaderBag = new ItemShaderBag();
        IEContent.itemEarmuffs = (Item)new ItemEarmuffs();
        IEContent.itemCoresample = new ItemCoresample();
        IEContent.itemGraphiteElectrode = new ItemGraphiteElectrode();
        ItemFaradaySuit.mat = EnumHelper.addArmorMaterial("IMMERSIVEENGINEERING:FARADAY", "immersiveengineering:faradaySuit", 1, new int[] { 1, 3, 2, 1 }, 0, SoundEvents.field_187713_n, 0.0f);
        for (int i = 0; i < IEContent.itemsFaradaySuit.length; ++i) {
            IEContent.itemsFaradaySuit[i] = new ItemFaradaySuit(EntityEquipmentSlot.values()[2 + i]);
        }
        IEContent.itemFluorescentTube = new ItemFluorescentTube();
        IEContent.itemPowerpack = (Item)new ItemPowerpack();
        IEContent.itemShield = new ItemIEShield();
        IEContent.itemMaintenanceKit = new ItemMaintenanceKit();
        ItemSteelArmor.mat = EnumHelper.addArmorMaterial("IMMERSIVEENGINEERING:STEEL", "immersiveengineering:steelArmor", 21, new int[] { 2, 6, 7, 2 }, 10, SoundEvents.field_187725_r, 1.0f).setRepairItem(new ItemStack((Item)IEContent.itemMetal, 1, 8));
        for (int i = 0; i < IEContent.itemsSteelArmor.length; ++i) {
            IEContent.itemsSteelArmor[i] = new ItemSteelArmor(EntityEquipmentSlot.values()[2 + i]);
        }
        IEContent.itemFakeIcons = new ItemIEBase("fake_icon", 1, new String[] { "birthday", "lucky", "drillbreak" }) {
            @Override
            public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
            }
        };
    }
}
