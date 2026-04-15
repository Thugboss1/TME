// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.worldgen;

import forestry.api.arboriculture.IWoodAccess;
import forestry.api.arboriculture.IWoodType;
import forestry.api.arboriculture.WoodBlockKind;
import forestry.api.arboriculture.TreeManager;
import forestry.api.arboriculture.EnumVanillaWoodType;
import forestry.api.arboriculture.EnumForestryWoodType;
import net.minecraftforge.fml.common.registry.VillagerRegistry;
import forestry.arboriculture.ModuleArboriculture;
import forestry.modules.ModuleHelper;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.registries.ForgeRegistry;
import forestry.api.apiculture.IAlleleBeeSpecies;
import forestry.api.genetics.AlleleManager;
import java.util.Iterator;
import net.minecraft.world.biome.Biome;
import forestry.api.apiculture.IBeeGenome;
import java.util.ArrayList;
import forestry.api.core.EnumHumidity;
import forestry.api.core.EnumTemperature;
import forestry.api.apiculture.IBee;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import forestry.api.apiculture.BeeManager;
import net.minecraft.item.ItemStack;
import forestry.api.apiculture.EnumBeeType;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.apiculture.tiles.TileBeeHouse;
import forestry.apiculture.ModuleApiculture;
import net.minecraft.util.math.Vec3i;
import forestry.apiculture.flowers.Flower;
import forestry.api.apiculture.FlowerManager;
import forestry.apiculture.flowers.FlowerRegistry;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import forestry.core.config.Constants;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockTorch;
import net.minecraft.block.BlockDoor;
import forestry.core.blocks.BlockBase;
import forestry.core.ModuleCore;
import net.minecraft.block.BlockStairs;
import net.minecraft.block.BlockLog;
import net.minecraft.block.BlockSlab;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockHorizontal;
import net.minecraft.init.Blocks;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.world.gen.structure.StructureComponent;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import java.util.Random;
import net.minecraft.world.gen.structure.StructureVillagePieces;

public class VillageApiaristHouse extends StructureVillagePieces.House1
{
    private static final Random random;
    private final Materials materials;
    private int averageGroundLevel;
    
    public VillageApiaristHouse() {
        this.averageGroundLevel = -1;
        this.materials = new Materials(VillageApiaristHouse.random);
    }
    
    public VillageApiaristHouse(final StructureVillagePieces.Start startPiece, final int componentType, final Random random, final StructureBoundingBox boundingBox, final EnumFacing facing) {
        super(startPiece, componentType, random, boundingBox, facing);
        this.averageGroundLevel = -1;
        this.materials = new Materials(random);
    }
    
    @Nullable
    public static VillageApiaristHouse buildComponent(final StructureVillagePieces.Start startPiece, final List<StructureComponent> pieces, final Random random, final int structureMinX, final int structureMinY, final int structureMinZ, final EnumFacing facing, final int componentType) {
        final StructureBoundingBox bbox = StructureBoundingBox.func_175897_a(structureMinX, structureMinY, structureMinZ, -4, 0, 0, 12, 9, 12, facing);
        if (!func_74895_a(bbox) || StructureComponent.func_74883_a((List)pieces, bbox) != null) {
            return null;
        }
        return new VillageApiaristHouse(startPiece, componentType, random, bbox, facing);
    }
    
    public boolean func_74875_a(final World world, final Random random, final StructureBoundingBox structBoundingBox) {
        if (this.averageGroundLevel < 0) {
            this.averageGroundLevel = this.func_74889_b(world, structBoundingBox);
            if (this.averageGroundLevel < 0) {
                return true;
            }
            this.field_74887_e.func_78886_a(0, this.averageGroundLevel - this.field_74887_e.field_78894_e + 9 - 1, 0);
        }
        this.func_175804_a(world, structBoundingBox, 1, 1, 1, 7, 4, 4, Blocks.field_150350_a.func_176223_P(), Blocks.field_150350_a.func_176223_P(), false);
        this.func_175804_a(world, structBoundingBox, 2, 1, 6, 8, 4, 10, Blocks.field_150350_a.func_176223_P(), Blocks.field_150350_a.func_176223_P(), false);
        this.buildGarden(world, structBoundingBox);
        this.func_175804_a(world, structBoundingBox, 1, 1, 6, 1, 1, 10, this.materials.fence, this.materials.fence, false);
        this.func_175804_a(world, structBoundingBox, 8, 1, 6, 8, 1, 10, this.materials.fence, this.materials.fence, false);
        this.func_175804_a(world, structBoundingBox, 2, 1, 10, 7, 1, 10, this.materials.fence, this.materials.fence, false);
        this.func_175811_a(world, this.materials.fenceGate.func_177226_a((IProperty)BlockHorizontal.field_185512_D, (Comparable)EnumFacing.EAST), 8, 1, 8, structBoundingBox);
        this.func_175811_a(world, this.materials.fenceGate.func_177226_a((IProperty)BlockHorizontal.field_185512_D, (Comparable)EnumFacing.EAST), 1, 1, 8, structBoundingBox);
        this.func_175811_a(world, this.materials.fenceGate.func_177226_a((IProperty)BlockHorizontal.field_185512_D, (Comparable)EnumFacing.NORTH), 4, 1, 10, structBoundingBox);
        this.plantFlowerGarden(world, structBoundingBox, 2, 1, 5, 7, 1, 9);
        this.buildApiaries(world, structBoundingBox);
        final IBlockState slabFloor = this.materials.slabs.func_177226_a((IProperty)BlockSlab.field_176554_a, (Comparable)BlockSlab.EnumBlockHalf.BOTTOM);
        this.func_175804_a(world, structBoundingBox, 2, 0, 1, 6, 0, 4, slabFloor, slabFloor, false);
        this.func_175804_a(world, structBoundingBox, 1, 0, 1, 1, 0, 4, this.materials.planks, this.materials.planks, false);
        this.func_175804_a(world, structBoundingBox, 7, 0, 1, 7, 0, 4, this.materials.planks, this.materials.planks, false);
        final IBlockState cobblestoneState = Blocks.field_150347_e.func_176223_P();
        this.func_175804_a(world, structBoundingBox, 0, 0, 0, 0, 2, 5, cobblestoneState, cobblestoneState, false);
        this.func_175804_a(world, structBoundingBox, 8, 0, 0, 8, 2, 5, cobblestoneState, cobblestoneState, false);
        this.func_175804_a(world, structBoundingBox, 1, 0, 0, 7, 1, 0, cobblestoneState, cobblestoneState, false);
        this.func_175804_a(world, structBoundingBox, 1, 0, 5, 7, 1, 5, cobblestoneState, cobblestoneState, false);
        this.func_175804_a(world, structBoundingBox, 0, 3, 0, 0, 3, 5, this.materials.planks, this.materials.planks, false);
        this.func_175804_a(world, structBoundingBox, 8, 3, 0, 8, 3, 5, this.materials.planks, this.materials.planks, false);
        this.func_175804_a(world, structBoundingBox, 1, 2, 0, 7, 3, 0, this.materials.planks, this.materials.planks, false);
        this.func_175804_a(world, structBoundingBox, 1, 2, 5, 7, 3, 5, this.materials.planks, this.materials.planks, false);
        final IBlockState slabCeiling = this.materials.slabs.func_177226_a((IProperty)BlockSlab.field_176554_a, (Comparable)BlockSlab.EnumBlockHalf.TOP);
        this.func_175804_a(world, structBoundingBox, 1, 4, 1, 7, 4, 4, slabCeiling, slabCeiling, false);
        final IBlockState logBracing = this.materials.logs.func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)BlockLog.EnumAxis.X);
        this.func_175804_a(world, structBoundingBox, 0, 4, 1, 8, 4, 1, logBracing, logBracing, false);
        this.func_175804_a(world, structBoundingBox, 0, 4, 4, 8, 4, 4, logBracing, logBracing, false);
        this.func_175804_a(world, structBoundingBox, 0, 5, 2, 8, 5, 3, this.materials.planks, this.materials.planks, false);
        this.func_175811_a(world, this.materials.planks, 0, 4, 2, structBoundingBox);
        this.func_175811_a(world, this.materials.planks, 0, 4, 3, structBoundingBox);
        this.func_175811_a(world, this.materials.planks, 8, 4, 2, structBoundingBox);
        this.func_175811_a(world, this.materials.planks, 8, 4, 3, structBoundingBox);
        this.buildRoof(world, structBoundingBox);
        this.func_175811_a(world, this.materials.planks, 0, 2, 1, structBoundingBox);
        this.func_175811_a(world, this.materials.planks, 0, 2, 4, structBoundingBox);
        this.func_175811_a(world, this.materials.planks, 8, 2, 1, structBoundingBox);
        this.func_175811_a(world, this.materials.planks, 8, 2, 4, structBoundingBox);
        final IBlockState glassPaneState = Blocks.field_150410_aZ.func_176223_P();
        this.func_175811_a(world, glassPaneState, 0, 2, 2, structBoundingBox);
        this.func_175811_a(world, glassPaneState, 0, 2, 3, structBoundingBox);
        final IBlockState eastStairs = this.materials.stairs.func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)EnumFacing.EAST);
        this.func_175811_a(world, eastStairs, -1, 3, 2, structBoundingBox);
        this.func_175811_a(world, eastStairs, -1, 3, 3, structBoundingBox);
        this.func_175811_a(world, glassPaneState, 8, 2, 2, structBoundingBox);
        this.func_175811_a(world, glassPaneState, 8, 2, 3, structBoundingBox);
        final IBlockState westStairs = this.materials.stairs.func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)EnumFacing.WEST);
        this.func_175811_a(world, westStairs, 9, 3, 2, structBoundingBox);
        this.func_175811_a(world, westStairs, 9, 3, 3, structBoundingBox);
        this.func_175811_a(world, glassPaneState, 2, 2, 5, structBoundingBox);
        this.func_175811_a(world, glassPaneState, 3, 2, 5, structBoundingBox);
        this.func_175811_a(world, glassPaneState, 4, 2, 5, structBoundingBox);
        this.func_175811_a(world, glassPaneState, 5, 2, 0, structBoundingBox);
        this.func_175811_a(world, glassPaneState, 6, 2, 5, structBoundingBox);
        if (random.nextInt(2) == 0) {
            final IBlockState escritoireBlock = ModuleCore.getBlocks().escritoire.func_176223_P().func_177226_a((IProperty)BlockBase.FACING, (Comparable)EnumFacing.EAST);
            this.func_175811_a(world, escritoireBlock, 1, 1, 3, structBoundingBox);
        }
        final IBlockState airState = Blocks.field_150350_a.func_176223_P();
        this.func_175811_a(world, this.materials.door.func_177226_a((IProperty)BlockDoor.field_176520_a, (Comparable)EnumFacing.NORTH), 2, 1, 0, structBoundingBox);
        this.func_175811_a(world, this.materials.door.func_177226_a((IProperty)BlockDoor.field_176520_a, (Comparable)EnumFacing.NORTH).func_177226_a((IProperty)BlockDoor.field_176523_O, (Comparable)BlockDoor.EnumDoorHalf.UPPER), 2, 2, 0, structBoundingBox);
        this.func_175811_a(world, Blocks.field_150478_aa.func_176223_P().func_177226_a((IProperty)BlockTorch.field_176596_a, (Comparable)EnumFacing.NORTH), 2, 3, 1, structBoundingBox);
        if (this.isAirBlockAtCurrentPosition(world, new BlockPos(2, 0, -1), structBoundingBox) && !this.isAirBlockAtCurrentPosition(world, new BlockPos(2, -1, -1), structBoundingBox)) {
            this.func_175811_a(world, this.materials.stairs.func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)EnumFacing.NORTH), 2, 0, -1, structBoundingBox);
        }
        this.func_175811_a(world, airState, 6, 1, 5, structBoundingBox);
        this.func_175811_a(world, airState, 6, 2, 5, structBoundingBox);
        this.func_175811_a(world, Blocks.field_150478_aa.func_176223_P().func_177226_a((IProperty)BlockTorch.field_176596_a, (Comparable)EnumFacing.SOUTH), 6, 3, 4, structBoundingBox);
        this.func_175811_a(world, this.materials.door.func_177226_a((IProperty)BlockDoor.field_176520_a, (Comparable)EnumFacing.SOUTH), 6, 1, 5, structBoundingBox);
        this.func_175811_a(world, this.materials.door.func_177226_a((IProperty)BlockDoor.field_176520_a, (Comparable)EnumFacing.SOUTH).func_177226_a((IProperty)BlockDoor.field_176523_O, (Comparable)BlockDoor.EnumDoorHalf.UPPER), 6, 2, 5, structBoundingBox);
        for (int i = 0; i < 5; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_74871_b(world, j, 7, i, structBoundingBox);
                this.func_175808_b(world, Blocks.field_150347_e.func_176223_P(), j, -1, i, structBoundingBox);
            }
        }
        this.func_186167_a(world, structBoundingBox, random, 7, 1, 3, Constants.VILLAGE_NATURALIST_LOOT_KEY);
        this.func_175804_a(world, structBoundingBox, 1, 1, 1, 1, 3, 1, this.materials.fence, this.materials.fence, false);
        this.func_175804_a(world, structBoundingBox, 1, 1, 4, 1, 3, 4, this.materials.fence, this.materials.fence, false);
        this.func_175804_a(world, structBoundingBox, 7, 1, 1, 7, 3, 1, this.materials.fence, this.materials.fence, false);
        this.func_175804_a(world, structBoundingBox, 7, 1, 4, 7, 3, 4, this.materials.fence, this.materials.fence, false);
        this.func_74893_a(world, this.field_74887_e, 2, 1, 2, 2);
        return true;
    }
    
    private void buildRoof(final World world, final StructureBoundingBox structBoundingBox) {
        for (int z = -1; z <= 2; ++z) {
            for (int x = 0; x <= 8; ++x) {
                final IBlockState northStairs = this.materials.stairs.func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)EnumFacing.NORTH);
                this.func_175811_a(world, northStairs, x, 4 + z, z, structBoundingBox);
                final IBlockState southStairs = this.materials.stairs.func_177226_a((IProperty)BlockStairs.field_176309_a, (Comparable)EnumFacing.SOUTH);
                this.func_175811_a(world, southStairs, x, 4 + z, 5 - z, structBoundingBox);
            }
        }
    }
    
    private void buildGarden(final World world, final StructureBoundingBox box) {
        Block ground = Blocks.field_150346_d;
        if (this.field_189928_h == 1) {
            ground = (Block)Blocks.field_150354_m;
        }
        for (int i = 1; i <= 8; ++i) {
            for (int j = 6; j <= 10; ++j) {
                this.func_175808_b(world, ground.func_176223_P(), i, 0, j, box);
            }
        }
    }
    
    private void plantFlowerGarden(final World world, final StructureBoundingBox box, final int minX, final int minY, final int minZ, final int maxX, final int maxY, final int maxZ) {
        if (this.field_189928_h == 1) {
            this.func_175811_a(world, Blocks.field_150434_aF.func_176223_P(), 4, 1, 7, box);
            return;
        }
        for (int i = minY; i <= maxY; ++i) {
            for (int j = minX; j <= maxX; ++j) {
                for (int k = minZ; k <= maxZ; ++k) {
                    if (world.field_73012_v.nextBoolean()) {
                        final int xCoord = this.func_74865_a(j, k);
                        final int yCoord = this.func_74862_a(i);
                        final int zCoord = this.func_74873_b(j, k);
                        final BlockPos pos = new BlockPos(xCoord, yCoord, zCoord);
                        final IBlockState blockState = world.func_180495_p(pos);
                        if (Blocks.field_150328_O.func_180671_f(world, pos, blockState)) {
                            final FlowerRegistry flowerRegistry = (FlowerRegistry)FlowerManager.flowerRegistry;
                            final Flower flower = flowerRegistry.getRandomPlantableFlower("flowersVanilla", world.field_73012_v);
                            if (flower != null) {
                                this.func_175811_a(world, flower.getBlockState(), j, i, k, box);
                            }
                        }
                    }
                }
            }
        }
    }
    
    private void buildApiaries(final World world, final StructureBoundingBox box) {
        this.populateApiary(world, box, new BlockPos(3, 1, 8));
        this.populateApiary(world, box, new BlockPos(6, 1, 8));
    }
    
    private void populateApiary(final World world, final StructureBoundingBox box, final BlockPos pos) {
        final int xCoord = this.func_74865_a(pos.func_177958_n(), pos.func_177952_p());
        final int yCoord = this.func_74862_a(pos.func_177956_o());
        final int zCoord = this.func_74873_b(pos.func_177958_n(), pos.func_177952_p());
        final BlockPos posNew = new BlockPos(xCoord, yCoord, zCoord);
        if (!box.func_175898_b((Vec3i)posNew)) {
            return;
        }
        final IBlockState blockState = world.func_180495_p(posNew);
        if (ModuleApiculture.getBlocks().beeHouse == blockState.func_177230_c() || !world.func_175667_e(posNew.func_177977_b())) {
            return;
        }
        final IBlockState beeHouseDefaultState = ModuleApiculture.getBlocks().beeHouse.func_176223_P();
        world.func_180501_a(posNew, beeHouseDefaultState, 2);
        final TileBeeHouse beeHouse = TileUtil.getTile((IBlockAccess)world, posNew, TileBeeHouse.class);
        if (beeHouse == null) {
            return;
        }
        final ItemStack randomVillagePrincess = getRandomVillageBeeStack(world, posNew, EnumBeeType.PRINCESS);
        beeHouse.getBeeInventory().setQueen(randomVillagePrincess);
        final ItemStack randomVillageDrone = getRandomVillageBeeStack(world, posNew, EnumBeeType.DRONE);
        beeHouse.getBeeInventory().setDrone(randomVillageDrone);
    }
    
    private static ItemStack getRandomVillageBeeStack(final World world, final BlockPos pos, final EnumBeeType beeType) {
        final IBee randomVillageBee = getRandomVillageBee(world, pos);
        return BeeManager.beeRoot.getMemberStack(randomVillageBee, beeType);
    }
    
    private static IBee getRandomVillageBee(final World world, final BlockPos pos) {
        final Biome biome = world.func_180494_b(pos);
        List<IBeeGenome> candidates;
        if (BeeManager.uncommonVillageBees != null && !BeeManager.uncommonVillageBees.isEmpty() && world.field_73012_v.nextDouble() < 0.2) {
            candidates = BeeManager.uncommonVillageBees;
        }
        else {
            candidates = BeeManager.commonVillageBees;
        }
        final EnumTemperature biomeTemperature = EnumTemperature.getFromBiome(biome, pos);
        final EnumHumidity biomeHumidity = EnumHumidity.getFromValue(biome.func_76727_i());
        final List<IBeeGenome> valid = new ArrayList<IBeeGenome>();
        for (final IBeeGenome genome : candidates) {
            if (checkBiomeHazard(genome, biomeTemperature, biomeHumidity)) {
                valid.add(genome);
            }
        }
        if (valid.isEmpty()) {
            final int index = world.field_73012_v.nextInt(BeeManager.commonVillageBees.size());
            final IBeeGenome genome = BeeManager.commonVillageBees.get(index);
            return BeeManager.beeRoot.getBee(genome);
        }
        return BeeManager.beeRoot.getBee(valid.get(world.field_73012_v.nextInt(valid.size())));
    }
    
    private static boolean checkBiomeHazard(final IBeeGenome genome, final EnumTemperature biomeTemperature, final EnumHumidity biomeHumidity) {
        final IAlleleBeeSpecies species = genome.getPrimary();
        return AlleleManager.climateHelper.isWithinLimits(biomeTemperature, biomeHumidity, species.getTemperature(), genome.getToleranceTemp(), species.getHumidity(), genome.getToleranceHumid());
    }
    
    protected int func_180779_c(final int villagerCount, final int currentVillagerProfession) {
        final ForgeRegistry<VillagerRegistry.VillagerProfession> registry = (ForgeRegistry<VillagerRegistry.VillagerProfession>)ForgeRegistries.VILLAGER_PROFESSIONS;
        if (villagerCount <= 0) {
            return registry.getID((IForgeRegistryEntry)ModuleApiculture.villagerApiarist);
        }
        if (ModuleHelper.isEnabled("arboriculture")) {
            return registry.getID((IForgeRegistryEntry)ModuleArboriculture.villagerArborist);
        }
        return currentVillagerProfession;
    }
    
    private boolean isAirBlockAtCurrentPosition(final World world, final BlockPos pos, final StructureBoundingBox box) {
        final IBlockState blockStateFromPos = this.func_175807_a(world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), box);
        return blockStateFromPos.func_177230_c().isAir(blockStateFromPos, (IBlockAccess)world, pos);
    }
    
    static {
        random = new Random();
    }
    
    private static class Materials
    {
        public final IBlockState planks;
        public final IBlockState slabs;
        public final IBlockState logs;
        public final IBlockState stairs;
        public final IBlockState fence;
        public final IBlockState door;
        public final IBlockState fenceGate;
        
        public Materials(final Random random) {
            IWoodType woodType;
            boolean fireproof;
            if (ModuleHelper.isEnabled("arboriculture")) {
                woodType = EnumForestryWoodType.getRandom(random);
                fireproof = (random.nextInt(4) == 0);
            }
            else {
                woodType = EnumVanillaWoodType.getRandom(random);
                fireproof = false;
            }
            final IWoodAccess woodAccess = TreeManager.woodAccess;
            this.logs = woodAccess.getBlock(woodType, WoodBlockKind.LOG, fireproof).func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)BlockLog.EnumAxis.X);
            this.planks = woodAccess.getBlock(woodType, WoodBlockKind.PLANKS, fireproof);
            this.slabs = woodAccess.getBlock(woodType, WoodBlockKind.SLAB, fireproof);
            this.stairs = woodAccess.getBlock(woodType, WoodBlockKind.STAIRS, fireproof);
            this.fence = woodAccess.getBlock(woodType, WoodBlockKind.FENCE, fireproof);
            this.door = woodAccess.getBlock(woodType, WoodBlockKind.DOOR, false);
            this.fenceGate = woodAccess.getBlock(woodType, WoodBlockKind.FENCE_GATE, fireproof);
        }
    }
}
