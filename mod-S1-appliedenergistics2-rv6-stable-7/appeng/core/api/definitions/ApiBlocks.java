// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.api.definitions;

import net.minecraftforge.registries.IForgeRegistry;
import appeng.bootstrap.IBootstrapComponent;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import appeng.decorative.stair.BlockStairCommon;
import appeng.api.definitions.IItemDefinition;
import net.minecraft.item.ItemSlab;
import com.google.common.base.Verify;
import net.minecraft.block.BlockSlab;
import appeng.decorative.slab.BlockSlabCommon;
import appeng.core.features.BlockDefinition;
import appeng.debug.TileEnergyGenerator;
import appeng.debug.BlockEnergyGenerator;
import appeng.debug.TileCubeGenerator;
import appeng.debug.BlockCubeGenerator;
import appeng.debug.TilePhantomNode;
import appeng.debug.BlockPhantomNode;
import appeng.debug.TileChunkLoader;
import appeng.debug.BlockChunkloader;
import appeng.debug.TileItemGen;
import appeng.debug.BlockItemGen;
import appeng.block.networking.CableBusRendering;
import appeng.block.networking.BlockCableBus;
import appeng.block.paint.PaintRendering;
import appeng.tile.misc.TilePaint;
import appeng.block.paint.BlockPaint;
import appeng.tile.misc.TileLightDetector;
import appeng.block.misc.BlockLightDetector;
import appeng.tile.crafting.TileMolecularAssembler;
import appeng.block.crafting.BlockMolecularAssembler;
import appeng.tile.crafting.TileCraftingMonitorTile;
import appeng.block.crafting.BlockCraftingMonitor;
import appeng.tile.crafting.TileCraftingStorageTile;
import appeng.block.crafting.ItemCraftingStorage;
import appeng.block.crafting.BlockCraftingStorage;
import appeng.tile.crafting.TileCraftingTile;
import appeng.client.render.crafting.CraftingCubeRendering;
import appeng.block.crafting.BlockCraftingUnit;
import appeng.tile.networking.TileCreativeEnergyCell;
import appeng.block.networking.BlockCreativeEnergyCell;
import appeng.tile.networking.TileDenseEnergyCell;
import appeng.block.networking.BlockDenseEnergyCell;
import appeng.block.networking.BlockEnergyCellRendering;
import appeng.tile.networking.TileEnergyCell;
import net.minecraft.item.ItemBlock;
import java.util.function.Function;
import appeng.block.AEBaseItemBlockChargeable;
import appeng.block.networking.BlockEnergyCell;
import appeng.tile.misc.TileQuartzGrowthAccelerator;
import appeng.block.misc.BlockQuartzGrowthAccelerator;
import appeng.tile.misc.TileVibrationChamber;
import appeng.block.misc.BlockVibrationChamber;
import appeng.tile.networking.TileEnergyAcceptor;
import appeng.block.networking.BlockEnergyAcceptor;
import appeng.tile.misc.TileCondenser;
import appeng.block.misc.BlockCondenser;
import appeng.tile.storage.TileIOPort;
import appeng.block.storage.BlockIOPort;
import appeng.tile.misc.TileCellWorkbench;
import appeng.block.misc.BlockCellWorkbench;
import appeng.fluids.tile.TileFluidInterface;
import appeng.fluids.block.BlockFluidInterface;
import appeng.tile.misc.TileInterface;
import appeng.block.misc.BlockInterface;
import appeng.block.storage.ChestRendering;
import appeng.tile.storage.TileChest;
import appeng.block.storage.BlockChest;
import appeng.block.storage.DriveRendering;
import appeng.tile.storage.TileDrive;
import appeng.block.storage.BlockDrive;
import appeng.block.networking.ControllerRendering;
import appeng.tile.networking.TileController;
import appeng.block.networking.BlockController;
import appeng.tile.spatial.TileSpatialIOPort;
import appeng.block.spatial.BlockSpatialIOPort;
import appeng.client.render.spatial.SpatialPylonRendering;
import appeng.tile.spatial.TileSpatialPylon;
import appeng.block.spatial.BlockSpatialPylon;
import appeng.block.qnb.BlockQuantumLinkChamber;
import appeng.block.qnb.QuantumBridgeRendering;
import appeng.tile.qnb.TileQuantumBridge;
import appeng.block.qnb.BlockQuantumRing;
import appeng.block.misc.SecurityStationRendering;
import appeng.tile.misc.TileSecurityStation;
import appeng.block.misc.BlockSecurityStation;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.entity.Entity;
import appeng.entity.EntityIds;
import net.minecraft.util.ResourceLocation;
import appeng.entity.EntityTinyTNTPrimed;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import appeng.hooks.DispenserBehaviorTinyTNT;
import net.minecraft.block.BlockDispenser;
import appeng.block.misc.BlockTinyTNT;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import appeng.tile.misc.TileCharger;
import appeng.block.misc.BlockCharger;
import appeng.block.networking.WirelessRendering;
import appeng.tile.networking.TileWireless;
import appeng.block.networking.BlockWireless;
import appeng.block.misc.InscriberRendering;
import appeng.tile.misc.TileInscriber;
import appeng.block.misc.BlockInscriber;
import appeng.block.grindstone.CrankRendering;
import appeng.tile.grindstone.TileCrank;
import appeng.block.grindstone.BlockCrank;
import appeng.tile.grindstone.TileGrinder;
import appeng.block.grindstone.BlockGrinder;
import appeng.block.misc.SkyCompassRendering;
import appeng.tile.misc.TileSkyCompass;
import appeng.block.misc.BlockSkyCompass;
import appeng.block.storage.SkyChestRenderingCustomizer;
import appeng.tile.AEBaseTile;
import appeng.bootstrap.definitions.TileEntityDefinition;
import appeng.tile.storage.TileSkyChest;
import appeng.block.storage.BlockSkyChest;
import appeng.decorative.solid.BlockSkyStone;
import appeng.decorative.solid.BlockFluix;
import appeng.block.misc.BlockQuartzFixture;
import appeng.decorative.solid.BlockQuartzLamp;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.IModel;
import appeng.client.render.model.GlassModel;
import appeng.bootstrap.IItemRendering;
import appeng.bootstrap.IBlockRendering;
import appeng.bootstrap.BlockRenderingCustomizer;
import appeng.decorative.solid.BlockQuartzGlass;
import appeng.decorative.solid.BlockChiseledQuartz;
import appeng.decorative.solid.BlockQuartzPillar;
import appeng.decorative.solid.BlockQuartz;
import appeng.block.spatial.BlockMatrixFrame;
import appeng.decorative.solid.BlockChargedQuartzOre;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import appeng.core.features.AEFeature;
import net.minecraft.block.Block;
import java.util.function.Supplier;
import appeng.decorative.solid.BlockQuartzOre;
import appeng.core.features.registries.PartModels;
import appeng.bootstrap.FeatureFactory;
import appeng.api.definitions.ITileDefinition;
import appeng.api.definitions.IBlockDefinition;
import appeng.api.definitions.IBlocks;

public final class ApiBlocks implements IBlocks
{
    private final IBlockDefinition quartzOre;
    private final IBlockDefinition quartzOreCharged;
    private final IBlockDefinition matrixFrame;
    private final IBlockDefinition quartzBlock;
    private final IBlockDefinition quartzPillar;
    private final IBlockDefinition chiseledQuartzBlock;
    private final IBlockDefinition quartzGlass;
    private final IBlockDefinition quartzVibrantGlass;
    private final IBlockDefinition quartzFixture;
    private final IBlockDefinition fluixBlock;
    private final IBlockDefinition skyStoneBlock;
    private final IBlockDefinition smoothSkyStoneBlock;
    private final IBlockDefinition skyStoneBrick;
    private final IBlockDefinition skyStoneSmallBrick;
    private final IBlockDefinition skyStoneChest;
    private final IBlockDefinition smoothSkyStoneChest;
    private final IBlockDefinition skyCompass;
    private final ITileDefinition grindstone;
    private final ITileDefinition crank;
    private final ITileDefinition inscriber;
    private final ITileDefinition wirelessAccessPoint;
    private final ITileDefinition charger;
    private final IBlockDefinition tinyTNT;
    private final ITileDefinition securityStation;
    private final ITileDefinition quantumRing;
    private final ITileDefinition quantumLink;
    private final ITileDefinition spatialPylon;
    private final ITileDefinition spatialIOPort;
    private final ITileDefinition multiPart;
    private final ITileDefinition controller;
    private final ITileDefinition drive;
    private final ITileDefinition chest;
    private final ITileDefinition iface;
    private final ITileDefinition fluidIface;
    private final ITileDefinition cellWorkbench;
    private final ITileDefinition iOPort;
    private final ITileDefinition condenser;
    private final ITileDefinition energyAcceptor;
    private final ITileDefinition vibrationChamber;
    private final ITileDefinition quartzGrowthAccelerator;
    private final ITileDefinition energyCell;
    private final ITileDefinition energyCellDense;
    private final ITileDefinition energyCellCreative;
    private final ITileDefinition craftingUnit;
    private final ITileDefinition craftingAccelerator;
    private final ITileDefinition craftingStorage1k;
    private final ITileDefinition craftingStorage4k;
    private final ITileDefinition craftingStorage16k;
    private final ITileDefinition craftingStorage64k;
    private final ITileDefinition craftingMonitor;
    private final ITileDefinition molecularAssembler;
    private final ITileDefinition lightDetector;
    private final ITileDefinition paint;
    private final IBlockDefinition skyStoneStairs;
    private final IBlockDefinition smoothSkyStoneStairs;
    private final IBlockDefinition skyStoneBrickStairs;
    private final IBlockDefinition skyStoneSmallBrickStairs;
    private final IBlockDefinition fluixStairs;
    private final IBlockDefinition quartzStairs;
    private final IBlockDefinition chiseledQuartzStairs;
    private final IBlockDefinition quartzPillarStairs;
    private final IBlockDefinition skyStoneSlab;
    private final IBlockDefinition smoothSkyStoneSlab;
    private final IBlockDefinition skyStoneBrickSlab;
    private final IBlockDefinition skyStoneSmallBrickSlab;
    private final IBlockDefinition fluixSlab;
    private final IBlockDefinition quartzSlab;
    private final IBlockDefinition chiseledQuartzSlab;
    private final IBlockDefinition quartzPillarSlab;
    private final IBlockDefinition itemGen;
    private final IBlockDefinition chunkLoader;
    private final IBlockDefinition phantomNode;
    private final IBlockDefinition cubeGenerator;
    private final IBlockDefinition energyGenerator;
    
    public ApiBlocks(final FeatureFactory registry, final PartModels partModels) {
        this.quartzOre = registry.block("quartz_ore", (Supplier<Block>)BlockQuartzOre::new).features(AEFeature.CERTUS_ORE).bootstrap((block, item) -> side -> OreDictionary.registerOre("oreCertusQuartz", new ItemStack(block))).build();
        this.quartzOreCharged = registry.block("charged_quartz_ore", (Supplier<Block>)BlockChargedQuartzOre::new).features(AEFeature.CERTUS_ORE, AEFeature.CHARGED_CERTUS_ORE).useCustomItemModel().bootstrap((block, item) -> side -> {
            OreDictionary.registerOre("oreCertusQuartz", new ItemStack(block));
            OreDictionary.registerOre("oreChargedCertusQuartz", new ItemStack(block));
            return;
        }).build();
        this.matrixFrame = registry.block("matrix_frame", (Supplier<Block>)BlockMatrixFrame::new).features(AEFeature.SPATIAL_IO).build();
        final FeatureFactory deco = registry.features(AEFeature.DECORATIVE_BLOCKS);
        this.quartzBlock = deco.block("quartz_block", (Supplier<Block>)BlockQuartz::new).build();
        this.quartzPillar = deco.block("quartz_pillar", (Supplier<Block>)BlockQuartzPillar::new).build();
        this.chiseledQuartzBlock = deco.block("chiseled_quartz_block", (Supplier<Block>)BlockChiseledQuartz::new).build();
        this.quartzGlass = registry.features(AEFeature.QUARTZ_GLASS).block("quartz_glass", (Supplier<Block>)BlockQuartzGlass::new).useCustomItemModel().rendering(new BlockRenderingCustomizer() {
            @SideOnly(Side.CLIENT)
            @Override
            public void customize(final IBlockRendering rendering, final IItemRendering itemRendering) {
                rendering.builtInModel("models/block/builtin/quartz_glass", (IModel)new GlassModel());
            }
        }).build();
        this.quartzVibrantGlass = deco.block("quartz_vibrant_glass", (Supplier<Block>)BlockQuartzLamp::new).addFeatures(AEFeature.DECORATIVE_LIGHTS, AEFeature.QUARTZ_GLASS).useCustomItemModel().build();
        this.quartzFixture = registry.block("quartz_fixture", (Supplier<Block>)BlockQuartzFixture::new).features(AEFeature.DECORATIVE_LIGHTS).useCustomItemModel().build();
        this.fluixBlock = registry.features(AEFeature.FLUIX).block("fluix_block", (Supplier<Block>)BlockFluix::new).build();
        this.skyStoneBlock = registry.features(AEFeature.SKY_STONE).block("sky_stone_block", () -> new BlockSkyStone(BlockSkyStone.SkystoneType.STONE)).build();
        this.smoothSkyStoneBlock = registry.features(AEFeature.SKY_STONE).block("smooth_sky_stone_block", () -> new BlockSkyStone(BlockSkyStone.SkystoneType.BLOCK)).build();
        this.skyStoneBrick = deco.block("sky_stone_brick", () -> new BlockSkyStone(BlockSkyStone.SkystoneType.BRICK)).addFeatures(AEFeature.SKY_STONE).build();
        this.skyStoneSmallBrick = deco.block("sky_stone_small_brick", () -> new BlockSkyStone(BlockSkyStone.SkystoneType.SMALL_BRICK)).addFeatures(AEFeature.SKY_STONE).build();
        this.skyStoneChest = registry.block("sky_stone_chest", () -> new BlockSkyChest(BlockSkyChest.SkyChestType.STONE)).features(AEFeature.SKY_STONE, AEFeature.SKY_STONE_CHESTS).tileEntity(new TileEntityDefinition(TileSkyChest.class, "sky_stone_chest")).rendering(new SkyChestRenderingCustomizer(BlockSkyChest.SkyChestType.STONE)).build();
        this.smoothSkyStoneChest = registry.block("smooth_sky_stone_chest", () -> new BlockSkyChest(BlockSkyChest.SkyChestType.BLOCK)).features(AEFeature.SKY_STONE, AEFeature.SKY_STONE_CHESTS).tileEntity(new TileEntityDefinition(TileSkyChest.class, "sky_stone_chest")).rendering(new SkyChestRenderingCustomizer(BlockSkyChest.SkyChestType.BLOCK)).build();
        this.skyCompass = registry.block("sky_compass", (Supplier<Block>)BlockSkyCompass::new).features(AEFeature.METEORITE_COMPASS).tileEntity(new TileEntityDefinition(TileSkyCompass.class)).rendering(new SkyCompassRendering()).build();
        this.grindstone = registry.block("grindstone", (Supplier<Block>)BlockGrinder::new).features(AEFeature.GRIND_STONE).tileEntity(new TileEntityDefinition(TileGrinder.class)).build();
        this.crank = registry.block("crank", (Supplier<Block>)BlockCrank::new).features(AEFeature.GRIND_STONE).tileEntity(new TileEntityDefinition(TileCrank.class)).rendering(new CrankRendering()).useCustomItemModel().build();
        this.inscriber = registry.block("inscriber", (Supplier<Block>)BlockInscriber::new).features(AEFeature.INSCRIBER).tileEntity(new TileEntityDefinition(TileInscriber.class)).rendering(new InscriberRendering()).build();
        this.wirelessAccessPoint = registry.block("wireless_access_point", (Supplier<Block>)BlockWireless::new).features(AEFeature.WIRELESS_ACCESS_TERMINAL).tileEntity(new TileEntityDefinition(TileWireless.class)).rendering(new WirelessRendering()).build();
        this.charger = registry.block("charger", (Supplier<Block>)BlockCharger::new).features(AEFeature.CHARGER).tileEntity(new TileEntityDefinition(TileCharger.class)).rendering(new BlockRenderingCustomizer() {
            @SideOnly(Side.CLIENT)
            @Override
            public void customize(final IBlockRendering rendering, final IItemRendering itemRendering) {
                rendering.tesr(BlockCharger.createTesr());
            }
        }).build();
        this.tinyTNT = registry.block("tiny_tnt", (Supplier<Block>)BlockTinyTNT::new).features(AEFeature.TINY_TNT).bootstrap((block, item) -> side -> BlockDispenser.field_149943_a.func_82595_a((Object)item, (Object)new DispenserBehaviorTinyTNT())).bootstrap((block, item) -> r -> r.register((IForgeRegistryEntry)EntityEntryBuilder.create().entity((Class)EntityTinyTNTPrimed.class).id(new ResourceLocation("appliedenergistics2", EntityTinyTNTPrimed.class.getName()), EntityIds.get((Class<? extends Entity>)EntityTinyTNTPrimed.class)).name("EntityTinyTNTPrimed").tracker(16, 4, true).build())).build();
        this.securityStation = registry.block("security_station", (Supplier<Block>)BlockSecurityStation::new).features(AEFeature.SECURITY).tileEntity(new TileEntityDefinition(TileSecurityStation.class)).rendering(new SecurityStationRendering()).build();
        this.quantumRing = registry.block("quantum_ring", (Supplier<Block>)BlockQuantumRing::new).features(AEFeature.QUANTUM_NETWORK_BRIDGE).tileEntity(new TileEntityDefinition(TileQuantumBridge.class, "quantum_ring")).rendering(new QuantumBridgeRendering()).build();
        this.quantumLink = registry.block("quantum_link", (Supplier<Block>)BlockQuantumLinkChamber::new).features(AEFeature.QUANTUM_NETWORK_BRIDGE).tileEntity(new TileEntityDefinition(TileQuantumBridge.class, "quantum_ring")).rendering(new QuantumBridgeRendering()).build();
        this.spatialPylon = registry.block("spatial_pylon", (Supplier<Block>)BlockSpatialPylon::new).features(AEFeature.SPATIAL_IO).tileEntity(new TileEntityDefinition(TileSpatialPylon.class)).useCustomItemModel().rendering(new SpatialPylonRendering()).build();
        this.spatialIOPort = registry.block("spatial_io_port", (Supplier<Block>)BlockSpatialIOPort::new).features(AEFeature.SPATIAL_IO).tileEntity(new TileEntityDefinition(TileSpatialIOPort.class)).build();
        this.controller = registry.block("controller", (Supplier<Block>)BlockController::new).features(AEFeature.CHANNELS).tileEntity(new TileEntityDefinition(TileController.class)).useCustomItemModel().rendering(new ControllerRendering()).build();
        this.drive = registry.block("drive", (Supplier<Block>)BlockDrive::new).features(AEFeature.STORAGE_CELLS, AEFeature.ME_DRIVE).tileEntity(new TileEntityDefinition(TileDrive.class)).useCustomItemModel().rendering(new DriveRendering()).build();
        this.chest = registry.block("chest", (Supplier<Block>)BlockChest::new).features(AEFeature.STORAGE_CELLS, AEFeature.ME_CHEST).tileEntity(new TileEntityDefinition(TileChest.class)).useCustomItemModel().rendering(new ChestRendering()).build();
        this.iface = registry.block("interface", (Supplier<Block>)BlockInterface::new).features(AEFeature.INTERFACE).tileEntity(new TileEntityDefinition(TileInterface.class)).build();
        this.fluidIface = registry.block("fluid_interface", (Supplier<Block>)BlockFluidInterface::new).features(AEFeature.FLUID_INTERFACE).tileEntity(new TileEntityDefinition(TileFluidInterface.class)).build();
        this.cellWorkbench = registry.block("cell_workbench", (Supplier<Block>)BlockCellWorkbench::new).features(AEFeature.STORAGE_CELLS).tileEntity(new TileEntityDefinition(TileCellWorkbench.class)).build();
        this.iOPort = registry.block("io_port", (Supplier<Block>)BlockIOPort::new).features(AEFeature.STORAGE_CELLS, AEFeature.IO_PORT).tileEntity(new TileEntityDefinition(TileIOPort.class)).build();
        this.condenser = registry.block("condenser", (Supplier<Block>)BlockCondenser::new).features(AEFeature.CONDENSER).tileEntity(new TileEntityDefinition(TileCondenser.class)).build();
        this.energyAcceptor = registry.block("energy_acceptor", (Supplier<Block>)BlockEnergyAcceptor::new).features(AEFeature.ENERGY_ACCEPTOR).tileEntity(new TileEntityDefinition(TileEnergyAcceptor.class)).build();
        this.vibrationChamber = registry.block("vibration_chamber", (Supplier<Block>)BlockVibrationChamber::new).features(AEFeature.POWER_GEN).tileEntity(new TileEntityDefinition(TileVibrationChamber.class)).build();
        this.quartzGrowthAccelerator = registry.block("quartz_growth_accelerator", (Supplier<Block>)BlockQuartzGrowthAccelerator::new).tileEntity(new TileEntityDefinition(TileQuartzGrowthAccelerator.class)).features(AEFeature.CRYSTAL_GROWTH_ACCELERATOR).build();
        this.energyCell = registry.block("energy_cell", (Supplier<Block>)BlockEnergyCell::new).features(AEFeature.ENERGY_CELLS).item((Function<Block, ItemBlock>)AEBaseItemBlockChargeable::new).tileEntity(new TileEntityDefinition(TileEnergyCell.class)).rendering(new BlockEnergyCellRendering(new ResourceLocation("appliedenergistics2", "energy_cell"))).build();
        this.energyCellDense = registry.block("dense_energy_cell", (Supplier<Block>)BlockDenseEnergyCell::new).features(AEFeature.ENERGY_CELLS, AEFeature.DENSE_ENERGY_CELLS).item((Function<Block, ItemBlock>)AEBaseItemBlockChargeable::new).tileEntity(new TileEntityDefinition(TileDenseEnergyCell.class)).rendering(new BlockEnergyCellRendering(new ResourceLocation("appliedenergistics2", "dense_energy_cell"))).build();
        this.energyCellCreative = registry.block("creative_energy_cell", (Supplier<Block>)BlockCreativeEnergyCell::new).features(AEFeature.CREATIVE).tileEntity(new TileEntityDefinition(TileCreativeEnergyCell.class)).build();
        final FeatureFactory crafting = registry.features(AEFeature.CRAFTING_CPU);
        this.craftingUnit = crafting.block("crafting_unit", () -> new BlockCraftingUnit(BlockCraftingUnit.CraftingUnitType.UNIT)).rendering(new CraftingCubeRendering("crafting_unit", BlockCraftingUnit.CraftingUnitType.UNIT)).tileEntity(new TileEntityDefinition(TileCraftingTile.class, "crafting_unit")).useCustomItemModel().build();
        this.craftingAccelerator = crafting.block("crafting_accelerator", () -> new BlockCraftingUnit(BlockCraftingUnit.CraftingUnitType.ACCELERATOR)).rendering(new CraftingCubeRendering("crafting_accelerator", BlockCraftingUnit.CraftingUnitType.ACCELERATOR)).tileEntity(new TileEntityDefinition(TileCraftingTile.class, "crafting_unit")).useCustomItemModel().build();
        this.craftingStorage1k = crafting.block("crafting_storage_1k", () -> new BlockCraftingStorage(BlockCraftingUnit.CraftingUnitType.STORAGE_1K)).item((Function<Block, ItemBlock>)ItemCraftingStorage::new).tileEntity(new TileEntityDefinition(TileCraftingStorageTile.class, "crafting_storage")).rendering(new CraftingCubeRendering("crafting_storage_1k", BlockCraftingUnit.CraftingUnitType.STORAGE_1K)).useCustomItemModel().build();
        this.craftingStorage4k = crafting.block("crafting_storage_4k", () -> new BlockCraftingStorage(BlockCraftingUnit.CraftingUnitType.STORAGE_4K)).item((Function<Block, ItemBlock>)ItemCraftingStorage::new).tileEntity(new TileEntityDefinition(TileCraftingStorageTile.class, "crafting_storage")).rendering(new CraftingCubeRendering("crafting_storage_4k", BlockCraftingUnit.CraftingUnitType.STORAGE_4K)).useCustomItemModel().build();
        this.craftingStorage16k = crafting.block("crafting_storage_16k", () -> new BlockCraftingStorage(BlockCraftingUnit.CraftingUnitType.STORAGE_16K)).item((Function<Block, ItemBlock>)ItemCraftingStorage::new).tileEntity(new TileEntityDefinition(TileCraftingStorageTile.class, "crafting_storage")).rendering(new CraftingCubeRendering("crafting_storage_16k", BlockCraftingUnit.CraftingUnitType.STORAGE_16K)).useCustomItemModel().build();
        this.craftingStorage64k = crafting.block("crafting_storage_64k", () -> new BlockCraftingStorage(BlockCraftingUnit.CraftingUnitType.STORAGE_64K)).item((Function<Block, ItemBlock>)ItemCraftingStorage::new).tileEntity(new TileEntityDefinition(TileCraftingStorageTile.class, "crafting_storage")).rendering(new CraftingCubeRendering("crafting_storage_64k", BlockCraftingUnit.CraftingUnitType.STORAGE_64K)).useCustomItemModel().build();
        this.craftingMonitor = crafting.block("crafting_monitor", (Supplier<Block>)BlockCraftingMonitor::new).tileEntity(new TileEntityDefinition(TileCraftingMonitorTile.class)).rendering(new CraftingCubeRendering("crafting_monitor", BlockCraftingUnit.CraftingUnitType.MONITOR)).useCustomItemModel().build();
        this.molecularAssembler = registry.block("molecular_assembler", (Supplier<Block>)BlockMolecularAssembler::new).features(AEFeature.MOLECULAR_ASSEMBLER).tileEntity(new TileEntityDefinition(TileMolecularAssembler.class)).build();
        this.lightDetector = registry.block("light_detector", (Supplier<Block>)BlockLightDetector::new).features(AEFeature.LIGHT_DETECTOR).tileEntity(new TileEntityDefinition(TileLightDetector.class)).useCustomItemModel().build();
        this.paint = registry.block("paint", (Supplier<Block>)BlockPaint::new).features(AEFeature.PAINT_BALLS).tileEntity(new TileEntityDefinition(TilePaint.class)).rendering(new PaintRendering()).build();
        this.skyStoneStairs = makeStairs("sky_stone_stairs", registry, this.skyStoneBlock());
        this.smoothSkyStoneStairs = makeStairs("smooth_sky_stone_stairs", registry, this.smoothSkyStoneBlock());
        this.skyStoneBrickStairs = makeStairs("sky_stone_brick_stairs", registry, this.skyStoneBrick());
        this.skyStoneSmallBrickStairs = makeStairs("sky_stone_small_brick_stairs", registry, this.skyStoneSmallBrick());
        this.fluixStairs = makeStairs("fluix_stairs", registry, this.fluixBlock());
        this.quartzStairs = makeStairs("quartz_stairs", registry, this.quartzBlock());
        this.chiseledQuartzStairs = makeStairs("chiseled_quartz_stairs", registry, this.chiseledQuartzBlock());
        this.quartzPillarStairs = makeStairs("quartz_pillar_stairs", registry, this.quartzPillar());
        this.multiPart = registry.block("cable_bus", (Supplier<Block>)BlockCableBus::new).rendering(new CableBusRendering(partModels)).bootstrap((block, item) -> side -> ((BlockCableBus)block).setupTile()).build();
        this.skyStoneSlab = makeSlab("sky_stone_slab", "sky_stone_double_slab", registry, this.skyStoneBlock());
        this.smoothSkyStoneSlab = makeSlab("smooth_sky_stone_slab", "smooth_sky_stone_double_slab", registry, this.smoothSkyStoneBlock());
        this.skyStoneBrickSlab = makeSlab("sky_stone_brick_slab", "sky_stone_brick_double_slab", registry, this.skyStoneBrick());
        this.skyStoneSmallBrickSlab = makeSlab("sky_stone_small_brick_slab", "sky_stone_small_brick_double_slab", registry, this.skyStoneSmallBrick());
        this.fluixSlab = makeSlab("fluix_slab", "fluix_double_slab", registry, this.fluixBlock());
        this.quartzSlab = makeSlab("quartz_slab", "quartz_double_slab", registry, this.quartzBlock());
        this.chiseledQuartzSlab = makeSlab("chiseled_quartz_slab", "chiseled_quartz_double_slab", registry, this.chiseledQuartzBlock());
        this.quartzPillarSlab = makeSlab("quartz_pillar_slab", "quartz_pillar_double_slab", registry, this.quartzPillar());
        this.itemGen = registry.block("debug_item_gen", (Supplier<Block>)BlockItemGen::new).features(AEFeature.UNSUPPORTED_DEVELOPER_TOOLS, AEFeature.CREATIVE).tileEntity(new TileEntityDefinition(TileItemGen.class)).useCustomItemModel().build();
        this.chunkLoader = registry.block("debug_chunk_loader", (Supplier<Block>)BlockChunkloader::new).features(AEFeature.UNSUPPORTED_DEVELOPER_TOOLS, AEFeature.CREATIVE).tileEntity(new TileEntityDefinition(TileChunkLoader.class)).useCustomItemModel().build();
        this.phantomNode = registry.block("debug_phantom_node", (Supplier<Block>)BlockPhantomNode::new).features(AEFeature.UNSUPPORTED_DEVELOPER_TOOLS, AEFeature.CREATIVE).tileEntity(new TileEntityDefinition(TilePhantomNode.class)).useCustomItemModel().build();
        this.cubeGenerator = registry.block("debug_cube_gen", (Supplier<Block>)BlockCubeGenerator::new).features(AEFeature.UNSUPPORTED_DEVELOPER_TOOLS, AEFeature.CREATIVE).tileEntity(new TileEntityDefinition(TileCubeGenerator.class)).useCustomItemModel().build();
        this.energyGenerator = registry.block("debug_energy_gen", (Supplier<Block>)BlockEnergyGenerator::new).features(AEFeature.UNSUPPORTED_DEVELOPER_TOOLS, AEFeature.CREATIVE).tileEntity(new TileEntityDefinition(TileEnergyGenerator.class)).useCustomItemModel().build();
    }
    
    private static IBlockDefinition makeSlab(final String slabId, final String doubleSlabId, final FeatureFactory registry, final IBlockDefinition blockDef) {
        if (!blockDef.maybeBlock().isPresent()) {
            return new BlockDefinition(slabId, null, null);
        }
        final Block block = blockDef.maybeBlock().get();
        final IBlockDefinition slabDef = registry.block(slabId, () -> new BlockSlabCommon.Half(block)).features(AEFeature.DECORATIVE_BLOCKS).disableItem().build();
        if (!slabDef.maybeBlock().isPresent()) {
            return new BlockDefinition(slabId, null, null);
        }
        final BlockSlab slabBlock = (BlockSlab)slabDef.maybeBlock().get();
        final IBlockDefinition doubleSlabDef = registry.block(doubleSlabId, () -> new BlockSlabCommon.Double((Block)slabBlock, block)).features(AEFeature.DECORATIVE_BLOCKS).disableItem().build();
        Verify.verify(doubleSlabDef.maybeBlock().isPresent());
        final BlockSlab doubleSlabBlock = (BlockSlab)doubleSlabDef.maybeBlock().get();
        final IItemDefinition itemDef = registry.item(slabId, () -> new ItemSlab((Block)slabBlock, slabBlock, doubleSlabBlock)).features(AEFeature.DECORATIVE_BLOCKS).build();
        Verify.verify(itemDef.maybeItem().isPresent());
        return new BlockDefinition(slabId, (Block)slabBlock, (ItemBlock)itemDef.maybeItem().get());
    }
    
    private static IBlockDefinition makeStairs(final String registryName, final FeatureFactory registry, final IBlockDefinition block) {
        return registry.block(registryName, () -> new BlockStairCommon(block.maybeBlock().get(), block.identifier())).features(AEFeature.DECORATIVE_BLOCKS).rendering(new BlockRenderingCustomizer() {
            @SideOnly(Side.CLIENT)
            @Override
            public void customize(final IBlockRendering rendering, final IItemRendering itemRendering) {
                final ModelResourceLocation model = new ModelResourceLocation(new ResourceLocation("appliedenergistics2", registryName), "facing=east,half=bottom,shape=straight");
                itemRendering.model(model);
            }
        }).build();
    }
    
    @Override
    public IBlockDefinition quartzOre() {
        return this.quartzOre;
    }
    
    @Override
    public IBlockDefinition quartzOreCharged() {
        return this.quartzOreCharged;
    }
    
    @Override
    public IBlockDefinition matrixFrame() {
        return this.matrixFrame;
    }
    
    @Override
    public IBlockDefinition quartzBlock() {
        return this.quartzBlock;
    }
    
    @Override
    public IBlockDefinition quartzPillar() {
        return this.quartzPillar;
    }
    
    @Override
    public IBlockDefinition chiseledQuartzBlock() {
        return this.chiseledQuartzBlock;
    }
    
    @Override
    public IBlockDefinition quartzGlass() {
        return this.quartzGlass;
    }
    
    @Override
    public IBlockDefinition quartzVibrantGlass() {
        return this.quartzVibrantGlass;
    }
    
    @Override
    public IBlockDefinition quartzFixture() {
        return this.quartzFixture;
    }
    
    @Override
    public IBlockDefinition fluixBlock() {
        return this.fluixBlock;
    }
    
    @Override
    public IBlockDefinition skyStoneBlock() {
        return this.skyStoneBlock;
    }
    
    @Override
    public IBlockDefinition smoothSkyStoneBlock() {
        return this.smoothSkyStoneBlock;
    }
    
    @Override
    public IBlockDefinition skyStoneBrick() {
        return this.skyStoneBrick;
    }
    
    @Override
    public IBlockDefinition skyStoneSmallBrick() {
        return this.skyStoneSmallBrick;
    }
    
    @Override
    public IBlockDefinition skyStoneChest() {
        return this.skyStoneChest;
    }
    
    @Override
    public IBlockDefinition smoothSkyStoneChest() {
        return this.smoothSkyStoneChest;
    }
    
    @Override
    public IBlockDefinition skyCompass() {
        return this.skyCompass;
    }
    
    @Override
    public IBlockDefinition skyStoneStairs() {
        return this.skyStoneStairs;
    }
    
    @Override
    public IBlockDefinition smoothSkyStoneStairs() {
        return this.smoothSkyStoneStairs;
    }
    
    @Override
    public IBlockDefinition skyStoneBrickStairs() {
        return this.skyStoneBrickStairs;
    }
    
    @Override
    public IBlockDefinition skyStoneSmallBrickStairs() {
        return this.skyStoneSmallBrickStairs;
    }
    
    @Override
    public IBlockDefinition fluixStairs() {
        return this.fluixStairs;
    }
    
    @Override
    public IBlockDefinition quartzStairs() {
        return this.quartzStairs;
    }
    
    @Override
    public IBlockDefinition chiseledQuartzStairs() {
        return this.chiseledQuartzStairs;
    }
    
    @Override
    public IBlockDefinition quartzPillarStairs() {
        return this.quartzPillarStairs;
    }
    
    @Override
    public IBlockDefinition skyStoneSlab() {
        return this.skyStoneSlab;
    }
    
    @Override
    public IBlockDefinition smoothSkyStoneSlab() {
        return this.smoothSkyStoneSlab;
    }
    
    @Override
    public IBlockDefinition skyStoneBrickSlab() {
        return this.skyStoneBrickSlab;
    }
    
    @Override
    public IBlockDefinition skyStoneSmallBrickSlab() {
        return this.skyStoneSmallBrickSlab;
    }
    
    @Override
    public IBlockDefinition fluixSlab() {
        return this.fluixSlab;
    }
    
    @Override
    public IBlockDefinition quartzSlab() {
        return this.quartzSlab;
    }
    
    @Override
    public IBlockDefinition chiseledQuartzSlab() {
        return this.chiseledQuartzSlab;
    }
    
    @Override
    public IBlockDefinition quartzPillarSlab() {
        return this.quartzPillarSlab;
    }
    
    @Override
    public ITileDefinition grindstone() {
        return this.grindstone;
    }
    
    @Override
    public ITileDefinition crank() {
        return this.crank;
    }
    
    @Override
    public ITileDefinition inscriber() {
        return this.inscriber;
    }
    
    @Override
    public ITileDefinition wirelessAccessPoint() {
        return this.wirelessAccessPoint;
    }
    
    @Override
    public ITileDefinition charger() {
        return this.charger;
    }
    
    @Override
    public IBlockDefinition tinyTNT() {
        return this.tinyTNT;
    }
    
    @Override
    public ITileDefinition securityStation() {
        return this.securityStation;
    }
    
    @Override
    public ITileDefinition quantumRing() {
        return this.quantumRing;
    }
    
    @Override
    public ITileDefinition quantumLink() {
        return this.quantumLink;
    }
    
    @Override
    public ITileDefinition spatialPylon() {
        return this.spatialPylon;
    }
    
    @Override
    public ITileDefinition spatialIOPort() {
        return this.spatialIOPort;
    }
    
    @Override
    public ITileDefinition multiPart() {
        return this.multiPart;
    }
    
    @Override
    public ITileDefinition controller() {
        return this.controller;
    }
    
    @Override
    public ITileDefinition drive() {
        return this.drive;
    }
    
    @Override
    public ITileDefinition chest() {
        return this.chest;
    }
    
    @Override
    public ITileDefinition iface() {
        return this.iface;
    }
    
    @Override
    public ITileDefinition fluidIface() {
        return this.fluidIface;
    }
    
    @Override
    public ITileDefinition cellWorkbench() {
        return this.cellWorkbench;
    }
    
    @Override
    public ITileDefinition iOPort() {
        return this.iOPort;
    }
    
    @Override
    public ITileDefinition condenser() {
        return this.condenser;
    }
    
    @Override
    public ITileDefinition energyAcceptor() {
        return this.energyAcceptor;
    }
    
    @Override
    public ITileDefinition vibrationChamber() {
        return this.vibrationChamber;
    }
    
    @Override
    public ITileDefinition quartzGrowthAccelerator() {
        return this.quartzGrowthAccelerator;
    }
    
    @Override
    public ITileDefinition energyCell() {
        return this.energyCell;
    }
    
    @Override
    public ITileDefinition energyCellDense() {
        return this.energyCellDense;
    }
    
    @Override
    public ITileDefinition energyCellCreative() {
        return this.energyCellCreative;
    }
    
    @Override
    public ITileDefinition craftingUnit() {
        return this.craftingUnit;
    }
    
    @Override
    public ITileDefinition craftingAccelerator() {
        return this.craftingAccelerator;
    }
    
    @Override
    public ITileDefinition craftingStorage1k() {
        return this.craftingStorage1k;
    }
    
    @Override
    public ITileDefinition craftingStorage4k() {
        return this.craftingStorage4k;
    }
    
    @Override
    public ITileDefinition craftingStorage16k() {
        return this.craftingStorage16k;
    }
    
    @Override
    public ITileDefinition craftingStorage64k() {
        return this.craftingStorage64k;
    }
    
    @Override
    public ITileDefinition craftingMonitor() {
        return this.craftingMonitor;
    }
    
    @Override
    public ITileDefinition molecularAssembler() {
        return this.molecularAssembler;
    }
    
    @Override
    public ITileDefinition lightDetector() {
        return this.lightDetector;
    }
    
    @Override
    public ITileDefinition paint() {
        return this.paint;
    }
    
    public IBlockDefinition chunkLoader() {
        return this.chunkLoader;
    }
    
    public IBlockDefinition itemGen() {
        return this.itemGen;
    }
    
    public IBlockDefinition phantomNode() {
        return this.phantomNode;
    }
    
    public IBlockDefinition cubeGenerator() {
        return this.cubeGenerator;
    }
    
    public IBlockDefinition energyGenerator() {
        return this.energyGenerator;
    }
}
