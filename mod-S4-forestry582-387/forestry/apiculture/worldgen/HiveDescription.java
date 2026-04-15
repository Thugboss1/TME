// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.worldgen;

import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import net.minecraftforge.common.BiomeDictionary;
import net.minecraft.init.Blocks;
import forestry.api.apiculture.hives.HiveManager;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import forestry.api.core.EnumTemperature;
import forestry.api.genetics.EnumTolerance;
import forestry.api.genetics.AlleleManager;
import forestry.api.core.EnumHumidity;
import forestry.apiculture.HiveConfig;
import forestry.api.core.BiomeHelper;
import net.minecraft.world.biome.Biome;
import forestry.apiculture.ModuleApiculture;
import forestry.apiculture.genetics.BeeDefinition;
import forestry.api.apiculture.hives.IHiveRegistry;
import forestry.api.apiculture.IBeeGenome;
import net.minecraft.block.state.IBlockState;
import java.util.List;
import forestry.api.apiculture.hives.IHiveGen;
import forestry.api.apiculture.hives.IHiveDescription;

public enum HiveDescription implements IHiveDescription
{
    FOREST(IHiveRegistry.HiveType.FOREST, 3.0f, BeeDefinition.FOREST, HiveManager.genHelper.tree()) {
        @Override
        public void postGen(final World world, final Random rand, final BlockPos pos) {
            super.postGen(world, rand, pos);
            HiveDescription.postGenFlowers(world, rand, pos, HiveDescription.flowerStates);
        }
    }, 
    MEADOWS(IHiveRegistry.HiveType.MEADOWS, 1.0f, BeeDefinition.MEADOWS, HiveManager.genHelper.ground(Blocks.field_150346_d, (Block)Blocks.field_150349_c)) {
        @Override
        public void postGen(final World world, final Random rand, final BlockPos pos) {
            super.postGen(world, rand, pos);
            HiveDescription.postGenFlowers(world, rand, pos, HiveDescription.flowerStates);
        }
    }, 
    DESERT(IHiveRegistry.HiveType.DESERT, 1.0f, BeeDefinition.MODEST, HiveManager.genHelper.ground(Blocks.field_150346_d, (Block)Blocks.field_150349_c, (Block)Blocks.field_150354_m, Blocks.field_150322_A)) {
        @Override
        public void postGen(final World world, final Random rand, final BlockPos pos) {
            super.postGen(world, rand, pos);
            HiveDescription.postGenFlowers(world, rand, pos, HiveDescription.cactusStates);
        }
    }, 
    JUNGLE(IHiveRegistry.HiveType.JUNGLE, 6.0f, BeeDefinition.TROPICAL, HiveManager.genHelper.tree()), 
    END(IHiveRegistry.HiveType.END, 2.0f, BeeDefinition.ENDED, HiveManager.genHelper.ground(Blocks.field_150377_bs, Blocks.field_185772_cY)) {
        @Override
        public boolean isGoodBiome(final Biome biome) {
            return BiomeDictionary.hasType(biome, BiomeDictionary.Type.END);
        }
    }, 
    SNOW(IHiveRegistry.HiveType.SNOW, 2.0f, BeeDefinition.WINTRY, HiveManager.genHelper.ground(Blocks.field_150346_d, (Block)Blocks.field_150349_c, Blocks.field_150433_aE)) {
        @Override
        public void postGen(final World world, final Random rand, final BlockPos pos) {
            final BlockPos posAbove = pos.func_177984_a();
            if (world.func_175623_d(posAbove)) {
                world.func_180501_a(posAbove, Blocks.field_150431_aC.func_176223_P(), 2);
            }
            HiveDescription.postGenFlowers(world, rand, pos, HiveDescription.flowerStates);
        }
    }, 
    SWAMP(IHiveRegistry.HiveType.SWAMP, 2.0f, BeeDefinition.MARSHY, HiveManager.genHelper.ground(Blocks.field_150346_d, (Block)Blocks.field_150349_c)) {
        @Override
        public void postGen(final World world, final Random rand, final BlockPos pos) {
            super.postGen(world, rand, pos);
            HiveDescription.postGenFlowers(world, rand, pos, HiveDescription.mushroomStates);
        }
    };
    
    private static final IHiveGen groundGen;
    private static final List<IBlockState> flowerStates;
    private static final List<IBlockState> mushroomStates;
    private static final List<IBlockState> cactusStates;
    private final IBlockState blockState;
    private final float genChance;
    private final IBeeGenome beeGenome;
    private final IHiveGen hiveGen;
    private final IHiveRegistry.HiveType hiveType;
    
    private HiveDescription(final IHiveRegistry.HiveType hiveType, final float genChance, final BeeDefinition beeTemplate, final IHiveGen hiveGen) {
        this.blockState = ModuleApiculture.getBlocks().beehives.getStateForType(hiveType);
        this.genChance = genChance;
        this.beeGenome = beeTemplate.getGenome();
        this.hiveGen = hiveGen;
        this.hiveType = hiveType;
    }
    
    @Override
    public IHiveGen getHiveGen() {
        return this.hiveGen;
    }
    
    @Override
    public IBlockState getBlockState() {
        return this.blockState;
    }
    
    @Override
    public boolean isGoodBiome(final Biome biome) {
        return !BiomeHelper.isBiomeHellish(biome) && !HiveConfig.isBlacklisted(this.hiveType, biome);
    }
    
    @Override
    public boolean isGoodHumidity(final EnumHumidity humidity) {
        final EnumHumidity idealHumidity = this.beeGenome.getPrimary().getHumidity();
        final EnumTolerance humidityTolerance = this.beeGenome.getToleranceHumid();
        return AlleleManager.climateHelper.isWithinLimits(humidity, idealHumidity, humidityTolerance);
    }
    
    @Override
    public boolean isGoodTemperature(final EnumTemperature temperature) {
        final EnumTemperature idealTemperature = this.beeGenome.getPrimary().getTemperature();
        final EnumTolerance temperatureTolerance = this.beeGenome.getToleranceTemp();
        return AlleleManager.climateHelper.isWithinLimits(temperature, idealTemperature, temperatureTolerance);
    }
    
    @Override
    public float getGenChance() {
        return this.genChance;
    }
    
    @Override
    public void postGen(final World world, final Random rand, final BlockPos pos) {
    }
    
    protected static void postGenFlowers(final World world, final Random rand, final BlockPos hivePos, final List<IBlockState> flowerStates) {
        int plantedCount = 0;
        for (int i = 0; i < 10; ++i) {
            final int xOffset = rand.nextInt(8) - 4;
            final int zOffset = rand.nextInt(8) - 4;
            BlockPos blockPos = hivePos.func_177982_a(xOffset, 0, zOffset);
            if (xOffset != 0 || zOffset != 0) {
                if (world.func_175667_e(blockPos)) {
                    blockPos = HiveDescription.groundGen.getPosForHive(world, blockPos.func_177958_n(), blockPos.func_177952_p());
                    if (blockPos != null) {
                        final IBlockState state = flowerStates.get(rand.nextInt(flowerStates.size()));
                        final Block block = state.func_177230_c();
                        if (block.func_176196_c(world, blockPos)) {
                            world.func_175656_a(blockPos, state);
                            if (++plantedCount >= 3) {
                                break;
                            }
                        }
                    }
                }
            }
        }
    }
    
    static {
        groundGen = HiveManager.genHelper.ground(Blocks.field_150346_d, (Block)Blocks.field_150349_c, Blocks.field_150433_aE, (Block)Blocks.field_150354_m, Blocks.field_150322_A);
        flowerStates = new ArrayList<IBlockState>();
        mushroomStates = new ArrayList<IBlockState>();
        cactusStates = Collections.singletonList(Blocks.field_150434_aF.func_176223_P());
        HiveDescription.flowerStates.addAll((Collection<? extends IBlockState>)Blocks.field_150328_O.func_176194_O().func_177619_a());
        HiveDescription.flowerStates.addAll((Collection<? extends IBlockState>)Blocks.field_150327_N.func_176194_O().func_177619_a());
        HiveDescription.mushroomStates.add(Blocks.field_150337_Q.func_176223_P());
        HiveDescription.mushroomStates.add(Blocks.field_150338_P.func_176223_P());
    }
}
