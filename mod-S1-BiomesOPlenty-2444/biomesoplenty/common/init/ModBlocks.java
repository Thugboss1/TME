// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.init;

import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableSet;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.util.block.BlockStateUtils;
import biomesoplenty.common.block.IBOPBlock;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import biomesoplenty.common.command.BOPCommand;
import net.minecraft.item.ItemDoor;
import biomesoplenty.core.BiomesOPlenty;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fluids.Fluid;
import biomesoplenty.common.fluids.blocks.BlockHotSpringWaterFluid;
import biomesoplenty.common.fluids.HotSpringWaterFluid;
import biomesoplenty.common.fluids.blocks.BlockPoisonFluid;
import biomesoplenty.common.fluids.PoisonFluid;
import biomesoplenty.common.fluids.blocks.BlockBloodFluid;
import biomesoplenty.common.fluids.BloodFluid;
import biomesoplenty.common.fluids.blocks.BlockHoneyFluid;
import biomesoplenty.common.fluids.HoneyFluid;
import biomesoplenty.common.fluids.blocks.BlockQuicksandFluid;
import net.minecraftforge.fluids.FluidRegistry;
import biomesoplenty.common.fluids.QuicksandFluid;
import biomesoplenty.common.block.BlockBOPTerrarium;
import biomesoplenty.common.block.BlockBOPVine;
import biomesoplenty.common.block.BlockBOPFlower;
import biomesoplenty.common.block.BlockBOPBramblePlant;
import biomesoplenty.common.block.BlockBOPMushroom;
import biomesoplenty.common.block.BlockBOPDoublePlant;
import biomesoplenty.common.block.BlockBOPPlant;
import biomesoplenty.common.block.BlockBOPSapling;
import biomesoplenty.common.block.BlockBOPBamboo;
import biomesoplenty.common.block.BlockBOPLilypad;
import biomesoplenty.common.block.BlockBOPSeaweed;
import biomesoplenty.common.block.BlockBOPCoral;
import biomesoplenty.common.block.BlockBOPDoor;
import biomesoplenty.common.block.BlockBOPFenceGate;
import biomesoplenty.common.block.BlockBOPFence;
import biomesoplenty.common.block.BlockBOPHalfWoodSlab;
import biomesoplenty.common.block.BlockBOPDoubleWoodSlab;
import biomesoplenty.common.block.BlockBOPWoodStairs;
import biomesoplenty.api.enums.BOPWoods;
import biomesoplenty.common.block.BlockBOPPlanks;
import biomesoplenty.common.block.BlockBOPLeaves;
import biomesoplenty.common.block.BlockBOPLog;
import biomesoplenty.api.item.BOPItems;
import net.minecraft.item.Item;
import net.minecraft.item.ItemSlab;
import net.minecraft.block.BlockSlab;
import biomesoplenty.common.block.BlockBOPDoubleOtherSlab;
import biomesoplenty.common.util.inventory.CreativeTabBOP;
import biomesoplenty.common.block.BlockBOPHalfOtherSlab;
import biomesoplenty.common.block.BlockBOPBlueFire;
import biomesoplenty.common.block.BlockBOPHoney;
import biomesoplenty.common.block.BlockBOPHive;
import biomesoplenty.common.block.BlockBOPGem;
import biomesoplenty.common.block.BlockBOPGemOre;
import biomesoplenty.common.block.BlockBOPBiomeBlock;
import biomesoplenty.common.block.BlockBOPCrystal;
import biomesoplenty.common.block.BlockBOPFlesh;
import biomesoplenty.common.block.BlockBOPMud;
import biomesoplenty.common.block.BlockBOPAsh;
import net.minecraftforge.common.EnumPlantType;
import biomesoplenty.common.block.BlockBOPGeneric;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import biomesoplenty.common.block.BlockBOPStoneStairs;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPWhiteSandstone;
import biomesoplenty.common.block.BlockBOPWhiteSand;
import biomesoplenty.common.block.BlockBOPFarmland;
import net.minecraft.creativetab.CreativeTabs;
import biomesoplenty.common.block.BlockBOPGrassPath;
import biomesoplenty.common.block.BlockBOPDirt;
import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.block.Block;
import biomesoplenty.common.block.BlockBOPGrass;

public class ModBlocks
{
    public static void init() {
        BOPBlocks.grass = registerBlock((Block)new BlockBOPGrass(), "grass");
        BOPBlocks.dirt = registerBlock(new BlockBOPDirt(), "dirt");
        BlockBOPGrassPath.createAllPages();
        BOPBlocks.grass_path = registerBlock((Block)BlockBOPGrassPath.paging.getBlock(0), "grass_path", null);
        BlockBOPFarmland.createAllPages();
        BOPBlocks.farmland_0 = registerBlock((Block)BlockBOPFarmland.paging.getBlock(0), "farmland_0", null);
        BOPBlocks.farmland_1 = registerBlock((Block)BlockBOPFarmland.paging.getBlock(1), "farmland_1", null);
        BOPBlocks.white_sand = registerBlock((Block)new BlockBOPWhiteSand(), "white_sand");
        BOPBlocks.white_sandstone = registerBlock(new BlockBOPWhiteSandstone(), "white_sandstone");
        BOPBlocks.white_sandstone_stairs = registerBlock((Block)new BlockBOPStoneStairs(BOPBlocks.white_sandstone.func_176223_P().func_177226_a((IProperty)BlockBOPWhiteSandstone.VARIANT, (Comparable)BlockBOPWhiteSandstone.StoneType.SMOOTH)), "white_sandstone_stairs");
        (BOPBlocks.dried_sand = registerBlock(new BlockBOPGeneric(Material.field_151578_c, SoundType.field_185851_d).addSupportedPlantType(EnumPlantType.Desert), "dried_sand")).setHarvestLevel("pickaxe", 0);
        BOPBlocks.hard_ice = registerBlock(new BlockBOPGeneric(Material.field_151598_x, SoundType.field_185851_d).func_149711_c(0.75f), "hard_ice");
        BOPBlocks.ash_block = registerBlock(new BlockBOPAsh(), "ash_block");
        BOPBlocks.mud = registerBlock(new BlockBOPMud(), "mud");
        BOPBlocks.flesh = registerBlock(new BlockBOPFlesh(), "flesh");
        BOPBlocks.crystal = registerBlock(new BlockBOPCrystal(), "crystal");
        BOPBlocks.biome_block = registerBlock(new BlockBOPBiomeBlock(), "biome_block");
        BOPBlocks.gem_ore = registerBlock(new BlockBOPGemOre(), "gem_ore");
        BOPBlocks.gem_block = registerBlock(new BlockBOPGem(), "gem_block");
        BOPBlocks.hive = registerBlock(new BlockBOPHive(), "hive");
        BOPBlocks.honey_block = registerBlock(new BlockBOPHoney(), "honey_block");
        BOPBlocks.blue_fire = registerBlock(new BlockBOPBlueFire(), "blue_fire", null);
        (BOPBlocks.bamboo_thatching = registerBlock(new BlockBOPGeneric(Material.field_151575_d, SoundType.field_185848_a).func_149711_c(2.0f), "bamboo_thatching")).setHarvestLevel("axe", 0);
        BOPBlocks.mud_brick_block = registerBlock(new BlockBOPGeneric().func_149752_b(2.0f), "mud_brick_block");
        BOPBlocks.mud_brick_stairs = registerBlock((Block)new BlockBOPStoneStairs(BOPBlocks.mud_brick_block.func_176223_P()), "mud_brick_stairs");
        BOPBlocks.other_slab = registerBlock((Block)new BlockBOPHalfOtherSlab(), "other_slab", CreativeTabBOP.instance, false);
        BOPBlocks.double_other_slab = registerBlock((Block)new BlockBOPDoubleOtherSlab(), "double_other_slab", null, false);
        BOPItems.other_slab = ModItems.registerItem((Item)new ItemSlab(BOPBlocks.other_slab, (BlockSlab)BOPBlocks.other_slab, (BlockSlab)BOPBlocks.double_other_slab), "other_slab");
        BlockBOPLog.createAllPages();
        BOPBlocks.log_0 = registerBlock((Block)BlockBOPLog.paging.getBlock(0), "log_0");
        BOPBlocks.log_1 = registerBlock((Block)BlockBOPLog.paging.getBlock(1), "log_1");
        BOPBlocks.log_2 = registerBlock((Block)BlockBOPLog.paging.getBlock(2), "log_2");
        BOPBlocks.log_3 = registerBlock((Block)BlockBOPLog.paging.getBlock(3), "log_3");
        BOPBlocks.log_4 = registerBlock((Block)BlockBOPLog.paging.getBlock(4), "log_4");
        BlockBOPLeaves.createAllPages();
        BOPBlocks.leaves_0 = registerBlock((Block)BlockBOPLeaves.paging.getBlock(0), "leaves_0");
        BOPBlocks.leaves_1 = registerBlock((Block)BlockBOPLeaves.paging.getBlock(1), "leaves_1");
        BOPBlocks.leaves_2 = registerBlock((Block)BlockBOPLeaves.paging.getBlock(2), "leaves_2");
        BOPBlocks.leaves_3 = registerBlock((Block)BlockBOPLeaves.paging.getBlock(3), "leaves_3");
        BOPBlocks.leaves_4 = registerBlock((Block)BlockBOPLeaves.paging.getBlock(4), "leaves_4");
        BOPBlocks.leaves_5 = registerBlock((Block)BlockBOPLeaves.paging.getBlock(5), "leaves_5");
        BOPBlocks.leaves_6 = registerBlock((Block)BlockBOPLeaves.paging.getBlock(6), "leaves_6");
        BlockBOPPlanks.createAllPages();
        BOPBlocks.planks_0 = registerBlock(BlockBOPPlanks.paging.getBlock(0), "planks_0");
        BOPBlocks.sacred_oak_stairs = registerBlock((Block)new BlockBOPWoodStairs(BOPWoods.SACRED_OAK), "sacred_oak_stairs");
        BOPBlocks.cherry_stairs = registerBlock((Block)new BlockBOPWoodStairs(BOPWoods.CHERRY), "cherry_stairs");
        BOPBlocks.umbran_stairs = registerBlock((Block)new BlockBOPWoodStairs(BOPWoods.UMBRAN), "umbran_stairs");
        BOPBlocks.fir_stairs = registerBlock((Block)new BlockBOPWoodStairs(BOPWoods.FIR), "fir_stairs");
        BOPBlocks.ethereal_stairs = registerBlock((Block)new BlockBOPWoodStairs(BOPWoods.ETHEREAL), "ethereal_stairs");
        BOPBlocks.magic_stairs = registerBlock((Block)new BlockBOPWoodStairs(BOPWoods.MAGIC), "magic_stairs");
        BOPBlocks.mangrove_stairs = registerBlock((Block)new BlockBOPWoodStairs(BOPWoods.MANGROVE), "mangrove_stairs");
        BOPBlocks.palm_stairs = registerBlock((Block)new BlockBOPWoodStairs(BOPWoods.PALM), "palm_stairs");
        BOPBlocks.redwood_stairs = registerBlock((Block)new BlockBOPWoodStairs(BOPWoods.REDWOOD), "redwood_stairs");
        BOPBlocks.willow_stairs = registerBlock((Block)new BlockBOPWoodStairs(BOPWoods.WILLOW), "willow_stairs");
        BOPBlocks.pine_stairs = registerBlock((Block)new BlockBOPWoodStairs(BOPWoods.PINE), "pine_stairs");
        BOPBlocks.hellbark_stairs = registerBlock((Block)new BlockBOPWoodStairs(BOPWoods.HELLBARK), "hellbark_stairs");
        BOPBlocks.jacaranda_stairs = registerBlock((Block)new BlockBOPWoodStairs(BOPWoods.JACARANDA), "jacaranda_stairs");
        BOPBlocks.mahogany_stairs = registerBlock((Block)new BlockBOPWoodStairs(BOPWoods.MAHOGANY), "mahogany_stairs");
        BOPBlocks.ebony_stairs = registerBlock((Block)new BlockBOPWoodStairs(BOPWoods.EBONY), "ebony_stairs");
        BOPBlocks.eucalyptus_stairs = registerBlock((Block)new BlockBOPWoodStairs(BOPWoods.EUCALYPTUS), "eucalyptus_stairs");
        BlockBOPDoubleWoodSlab.createAllPages();
        BlockBOPHalfWoodSlab.createAllPages();
        BOPBlocks.wood_slab_0 = registerBlock((Block)BlockBOPHalfWoodSlab.paging.getBlock(0), "wood_slab_0", CreativeTabBOP.instance, false);
        BOPBlocks.double_wood_slab_0 = registerBlock((Block)BlockBOPDoubleWoodSlab.paging.getBlock(0), "double_wood_slab_0", null, false);
        BOPItems.wood_slab_0 = ModItems.registerItem((Item)new ItemSlab(BOPBlocks.wood_slab_0, (BlockSlab)BOPBlocks.wood_slab_0, (BlockSlab)BOPBlocks.double_wood_slab_0), "wood_slab_0");
        BOPBlocks.wood_slab_1 = registerBlock((Block)BlockBOPHalfWoodSlab.paging.getBlock(1), "wood_slab_1", CreativeTabBOP.instance, false);
        BOPBlocks.double_wood_slab_1 = registerBlock((Block)BlockBOPDoubleWoodSlab.paging.getBlock(1), "double_wood_slab_1", null, false);
        BOPItems.wood_slab_1 = ModItems.registerItem((Item)new ItemSlab(BOPBlocks.wood_slab_1, (BlockSlab)BOPBlocks.wood_slab_1, (BlockSlab)BOPBlocks.double_wood_slab_1), "wood_slab_1");
        BOPBlocks.sacred_oak_fence = registerBlock((Block)new BlockBOPFence(BOPWoods.SACRED_OAK), "sacred_oak_fence");
        BOPBlocks.cherry_fence = registerBlock((Block)new BlockBOPFence(BOPWoods.CHERRY), "cherry_fence");
        BOPBlocks.umbran_fence = registerBlock((Block)new BlockBOPFence(BOPWoods.UMBRAN), "umbran_fence");
        BOPBlocks.fir_fence = registerBlock((Block)new BlockBOPFence(BOPWoods.FIR), "fir_fence");
        BOPBlocks.ethereal_fence = registerBlock((Block)new BlockBOPFence(BOPWoods.ETHEREAL), "ethereal_fence");
        BOPBlocks.magic_fence = registerBlock((Block)new BlockBOPFence(BOPWoods.MAGIC), "magic_fence");
        BOPBlocks.mangrove_fence = registerBlock((Block)new BlockBOPFence(BOPWoods.MANGROVE), "mangrove_fence");
        BOPBlocks.palm_fence = registerBlock((Block)new BlockBOPFence(BOPWoods.PALM), "palm_fence");
        BOPBlocks.redwood_fence = registerBlock((Block)new BlockBOPFence(BOPWoods.REDWOOD), "redwood_fence");
        BOPBlocks.willow_fence = registerBlock((Block)new BlockBOPFence(BOPWoods.WILLOW), "willow_fence");
        BOPBlocks.pine_fence = registerBlock((Block)new BlockBOPFence(BOPWoods.PINE), "pine_fence");
        BOPBlocks.hellbark_fence = registerBlock((Block)new BlockBOPFence(BOPWoods.HELLBARK), "hellbark_fence");
        BOPBlocks.jacaranda_fence = registerBlock((Block)new BlockBOPFence(BOPWoods.JACARANDA), "jacaranda_fence");
        BOPBlocks.mahogany_fence = registerBlock((Block)new BlockBOPFence(BOPWoods.MAHOGANY), "mahogany_fence");
        BOPBlocks.ebony_fence = registerBlock((Block)new BlockBOPFence(BOPWoods.EBONY), "ebony_fence");
        BOPBlocks.eucalyptus_fence = registerBlock((Block)new BlockBOPFence(BOPWoods.EUCALYPTUS), "eucalyptus_fence");
        BOPBlocks.sacred_oak_fence_gate = registerBlock((Block)new BlockBOPFenceGate(BOPWoods.SACRED_OAK), "sacred_oak_fence_gate");
        BOPBlocks.cherry_fence_gate = registerBlock((Block)new BlockBOPFenceGate(BOPWoods.CHERRY), "cherry_fence_gate");
        BOPBlocks.umbran_fence_gate = registerBlock((Block)new BlockBOPFenceGate(BOPWoods.UMBRAN), "umbran_fence_gate");
        BOPBlocks.fir_fence_gate = registerBlock((Block)new BlockBOPFenceGate(BOPWoods.FIR), "fir_fence_gate");
        BOPBlocks.ethereal_fence_gate = registerBlock((Block)new BlockBOPFenceGate(BOPWoods.ETHEREAL), "ethereal_fence_gate");
        BOPBlocks.magic_fence_gate = registerBlock((Block)new BlockBOPFenceGate(BOPWoods.MAGIC), "magic_fence_gate");
        BOPBlocks.mangrove_fence_gate = registerBlock((Block)new BlockBOPFenceGate(BOPWoods.MANGROVE), "mangrove_fence_gate");
        BOPBlocks.palm_fence_gate = registerBlock((Block)new BlockBOPFenceGate(BOPWoods.PALM), "palm_fence_gate");
        BOPBlocks.redwood_fence_gate = registerBlock((Block)new BlockBOPFenceGate(BOPWoods.REDWOOD), "redwood_fence_gate");
        BOPBlocks.willow_fence_gate = registerBlock((Block)new BlockBOPFenceGate(BOPWoods.WILLOW), "willow_fence_gate");
        BOPBlocks.pine_fence_gate = registerBlock((Block)new BlockBOPFenceGate(BOPWoods.PINE), "pine_fence_gate");
        BOPBlocks.hellbark_fence_gate = registerBlock((Block)new BlockBOPFenceGate(BOPWoods.HELLBARK), "hellbark_fence_gate");
        BOPBlocks.jacaranda_fence_gate = registerBlock((Block)new BlockBOPFenceGate(BOPWoods.JACARANDA), "jacaranda_fence_gate");
        BOPBlocks.mahogany_fence_gate = registerBlock((Block)new BlockBOPFenceGate(BOPWoods.MAHOGANY), "mahogany_fence_gate");
        BOPBlocks.ebony_fence_gate = registerBlock((Block)new BlockBOPFenceGate(BOPWoods.EBONY), "ebony_fence_gate");
        BOPBlocks.eucalyptus_fence_gate = registerBlock((Block)new BlockBOPFenceGate(BOPWoods.EUCALYPTUS), "eucalyptus_fence_gate");
        BOPBlocks.sacred_oak_door = registerDoor(new BlockBOPDoor(BOPWoods.SACRED_OAK), "sacred_oak_door", BOPItems.sacred_oak_door);
        BOPBlocks.cherry_door = registerDoor(new BlockBOPDoor(BOPWoods.CHERRY), "cherry_door", BOPItems.cherry_door);
        BOPBlocks.umbran_door = registerDoor(new BlockBOPDoor(BOPWoods.UMBRAN), "umbran_door", BOPItems.umbran_door);
        BOPBlocks.fir_door = registerDoor(new BlockBOPDoor(BOPWoods.FIR), "fir_door", BOPItems.fir_door);
        BOPBlocks.ethereal_door = registerDoor(new BlockBOPDoor(BOPWoods.ETHEREAL), "ethereal_door", BOPItems.ethereal_door);
        BOPBlocks.magic_door = registerDoor(new BlockBOPDoor(BOPWoods.MAGIC), "magic_door", BOPItems.magic_door);
        BOPBlocks.mangrove_door = registerDoor(new BlockBOPDoor(BOPWoods.MANGROVE), "mangrove_door", BOPItems.mangrove_door);
        BOPBlocks.palm_door = registerDoor(new BlockBOPDoor(BOPWoods.PALM), "palm_door", BOPItems.palm_door);
        BOPBlocks.redwood_door = registerDoor(new BlockBOPDoor(BOPWoods.REDWOOD), "redwood_door", BOPItems.redwood_door);
        BOPBlocks.willow_door = registerDoor(new BlockBOPDoor(BOPWoods.WILLOW), "willow_door", BOPItems.willow_door);
        BOPBlocks.pine_door = registerDoor(new BlockBOPDoor(BOPWoods.PINE), "pine_door", BOPItems.pine_door);
        BOPBlocks.hellbark_door = registerDoor(new BlockBOPDoor(BOPWoods.HELLBARK), "hellbark_door", BOPItems.hellbark_door);
        BOPBlocks.jacaranda_door = registerDoor(new BlockBOPDoor(BOPWoods.JACARANDA), "jacaranda_door", BOPItems.jacaranda_door);
        BOPBlocks.mahogany_door = registerDoor(new BlockBOPDoor(BOPWoods.MAHOGANY), "mahogany_door", BOPItems.mahogany_door);
        BOPBlocks.ebony_door = registerDoor(new BlockBOPDoor(BOPWoods.EBONY), "ebony_door", BOPItems.ebony_door);
        BOPBlocks.eucalyptus_door = registerDoor(new BlockBOPDoor(BOPWoods.EUCALYPTUS), "eucalyptus_door", BOPItems.eucalyptus_door);
        BOPBlocks.coral = registerBlock(new BlockBOPCoral(), "coral");
        BOPBlocks.seaweed = registerBlock(new BlockBOPSeaweed(), "seaweed");
        BOPBlocks.waterlily = registerBlock((Block)new BlockBOPLilypad(), "waterlily");
        BOPBlocks.bamboo = registerBlock(new BlockBOPBamboo(), "bamboo");
        BlockBOPSapling.createAllPages();
        BOPBlocks.sapling_0 = registerBlock(BlockBOPSapling.paging.getBlock(0), "sapling_0");
        BOPBlocks.sapling_1 = registerBlock(BlockBOPSapling.paging.getBlock(1), "sapling_1");
        BOPBlocks.sapling_2 = registerBlock(BlockBOPSapling.paging.getBlock(2), "sapling_2");
        BlockBOPPlant.createAllPages();
        BOPBlocks.plant_0 = registerBlock(BlockBOPPlant.paging.getBlock(0), "plant_0");
        BOPBlocks.plant_1 = registerBlock(BlockBOPPlant.paging.getBlock(1), "plant_1");
        BOPBlocks.double_plant = registerBlock(new BlockBOPDoublePlant(), "double_plant");
        BOPBlocks.mushroom = registerBlock(new BlockBOPMushroom(), "mushroom");
        BOPBlocks.bramble_plant = registerBlock(new BlockBOPBramblePlant(), "bramble_plant");
        BlockBOPFlower.createAllPages();
        BOPBlocks.flower_0 = registerBlock(BlockBOPFlower.paging.getBlock(0), "flower_0");
        BOPBlocks.flower_1 = registerBlock(BlockBOPFlower.paging.getBlock(1), "flower_1");
        BOPBlocks.ivy = registerBlock((Block)new BlockBOPVine(true), "ivy");
        BOPBlocks.willow_vine = registerBlock((Block)new BlockBOPVine(true), "willow_vine");
        BOPBlocks.terrarium = registerBlock(new BlockBOPTerrarium(), "terrarium");
        (BOPBlocks.sand_fluid = QuicksandFluid.instance).setViscosity(10000);
        BOPBlocks.sand_fluid.setDensity(50000);
        FluidRegistry.addBucketForFluid(BOPBlocks.sand_fluid);
        BOPBlocks.sand = registerFluidBlock(BOPBlocks.sand_fluid, (Block)new BlockQuicksandFluid(BOPBlocks.sand_fluid), "sand");
        (BOPBlocks.honey_fluid = HoneyFluid.instance).setViscosity(1500);
        FluidRegistry.addBucketForFluid(BOPBlocks.honey_fluid);
        BOPBlocks.honey = registerFluidBlock(BOPBlocks.honey_fluid, (Block)new BlockHoneyFluid(BOPBlocks.honey_fluid), "honey");
        FluidRegistry.addBucketForFluid(BOPBlocks.blood_fluid = BloodFluid.instance);
        BOPBlocks.blood = registerFluidBlock(BOPBlocks.blood_fluid, (Block)new BlockBloodFluid(BOPBlocks.blood_fluid), "blood");
        FluidRegistry.addBucketForFluid(BOPBlocks.poison_fluid = PoisonFluid.instance);
        BOPBlocks.poison = registerFluidBlock(BOPBlocks.poison_fluid, (Block)new BlockPoisonFluid(BOPBlocks.poison_fluid), "poison");
        FluidRegistry.addBucketForFluid(BOPBlocks.hot_spring_water_fluid = HotSpringWaterFluid.instance);
        BOPBlocks.hot_spring_water = registerFluidBlock(BOPBlocks.hot_spring_water_fluid, (Block)new BlockHotSpringWaterFluid(BOPBlocks.hot_spring_water_fluid), "hot_spring_water");
    }
    
    public static Block registerFluidBlock(final Fluid fluid, final Block fluidBlock, final String name) {
        fluidBlock.setRegistryName(new ResourceLocation("biomesoplenty", name));
        ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)fluidBlock);
        BiomesOPlenty.proxy.registerFluidBlockRendering(fluidBlock, name);
        fluid.setBlock(fluidBlock);
        return fluidBlock;
    }
    
    public static Block registerDoor(final BlockBOPDoor door_block, final String name, Item door_item) {
        final Block block = registerBlock((Block)door_block, name + "_block", null, false);
        door_item = ModItems.registerItem((Item)new ItemDoor(block), name);
        door_block.setDoorItem(door_item);
        return block;
    }
    
    public static void registerBlockItemModel(final Block block, final String stateName, final int stateMeta) {
        final Item item = Item.func_150898_a(block);
        BiomesOPlenty.proxy.registerItemVariantModel(item, stateName, stateMeta);
        ++BOPCommand.blockCount;
    }
    
    public static Block registerBlock(final Block block, final String blockName) {
        return registerBlock(block, blockName, CreativeTabBOP.instance);
    }
    
    public static Block registerBlock(final Block block, final String blockName, final CreativeTabs tab) {
        return registerBlock(block, blockName, tab, true);
    }
    
    public static Block registerBlock(final Block block, final String blockName, @Nullable final CreativeTabs tab, final boolean registerItemModels) {
        Preconditions.checkNotNull((Object)block, (Object)"Cannot register a null block");
        block.func_149663_c(blockName);
        if (tab != null) {
            block.func_149647_a(tab);
        }
        if (block instanceof IBOPBlock) {
            final IBOPBlock bopBlock = (IBOPBlock)block;
            registerBlockWithItem(block, blockName, bopBlock.getItemClass());
            BiomesOPlenty.proxy.registerBlockSided(block);
            IBlockState defaultState = block.func_176223_P();
            if (defaultState == null) {
                defaultState = block.func_176194_O().func_177621_b();
                BiomesOPlenty.logger.error("Missing default state for " + block.func_149739_a());
            }
            if (registerItemModels) {
                final ImmutableSet<IBlockState> presets = BlockStateUtils.getBlockPresets(block);
                if (presets.isEmpty()) {
                    registerBlockItemModel(block, blockName, 0);
                }
                else {
                    for (final IBlockState state : presets) {
                        final String stateName = bopBlock.getStateName(state);
                        final int stateMeta = block.func_176201_c(state);
                        registerBlockItemModel(block, stateName, stateMeta);
                    }
                }
            }
        }
        else {
            registerBlockWithItem(block, blockName, ItemBlock.class);
            registerBlockItemModel(block, blockName, 0);
        }
        return block;
    }
    
    private static void registerBlockWithItem(final Block block, final String blockName, final Class<? extends ItemBlock> clazz) {
        try {
            final Item itemBlock = (clazz != null) ? ((Item)clazz.getConstructor(Block.class).newInstance(block)) : null;
            final ResourceLocation location = new ResourceLocation("biomesoplenty", blockName);
            block.setRegistryName(new ResourceLocation("biomesoplenty", blockName));
            ForgeRegistries.BLOCKS.register((IForgeRegistryEntry)block);
            if (itemBlock != null) {
                itemBlock.setRegistryName(new ResourceLocation("biomesoplenty", blockName));
                ForgeRegistries.ITEMS.register((IForgeRegistryEntry)itemBlock);
            }
        }
        catch (final Exception e) {
            throw new RuntimeException("An error occurred associating an item block during registration of " + blockName, e);
        }
    }
}
