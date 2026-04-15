// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world;

import java.util.List;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.world.WorldEntitySpawner;
import net.minecraft.world.gen.feature.WorldGenDungeons;
import biomesoplenty.api.biome.BOPBiomes;
import net.minecraft.block.Block;
import net.minecraft.world.gen.feature.WorldGenLakes;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockFalling;
import net.minecraftforge.common.ForgeModContainer;
import net.minecraft.util.math.MathHelper;
import net.minecraft.init.Biomes;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.chunk.Chunk;
import java.util.Iterator;
import biomesoplenty.common.biome.overworld.BOPOverworldBiome;
import biomesoplenty.common.util.biome.BiomeUtils;
import java.util.HashMap;
import net.minecraft.init.Blocks;
import net.minecraft.world.gen.ChunkGeneratorOverworld;
import net.minecraft.world.gen.MapGenRavine;
import net.minecraftforge.event.terraingen.TerrainGen;
import net.minecraftforge.event.terraingen.InitMapGenEvent;
import net.minecraft.world.gen.MapGenCaves;
import net.minecraft.world.biome.Biome;
import java.util.Map;
import net.minecraft.world.gen.structure.WoodlandMansion;
import net.minecraft.world.gen.structure.StructureOceanMonument;
import net.minecraft.world.gen.structure.MapGenScatteredFeature;
import net.minecraft.world.gen.structure.MapGenMineshaft;
import net.minecraft.world.gen.structure.MapGenVillage;
import net.minecraft.world.gen.structure.MapGenStronghold;
import net.minecraft.world.gen.MapGenBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.world.gen.NoiseGeneratorPerlin;
import net.minecraft.world.gen.NoiseGeneratorOctaves;
import java.util.Random;
import net.minecraft.world.gen.IChunkGenerator;

public class ChunkGeneratorOverworldBOP implements IChunkGenerator
{
    private Random rand;
    private NoiseGeneratorOctaves xyzNoiseGenA;
    private NoiseGeneratorOctaves xyzNoiseGenB;
    private NoiseGeneratorOctaves xyzBalanceNoiseGen;
    private NoiseGeneratorPerlin stoneNoiseGen;
    public NoiseGeneratorBOPByte byteNoiseGen;
    private World world;
    private final boolean mapFeaturesEnabled;
    private BOPWorldSettings settings;
    private IBlockState seaBlockState;
    private IBlockState stoneBlockState;
    private MapGenBase caveGenerator;
    private MapGenStronghold strongholdGenerator;
    private MapGenVillage villageGenerator;
    private MapGenMineshaft mineshaftGenerator;
    private MapGenScatteredFeature scatteredFeatureGenerator;
    private MapGenBase ravineGenerator;
    private StructureOceanMonument oceanMonumentGenerator;
    private WoodlandMansion woodlandMansionGenerator;
    private double[] xyzBalanceNoiseArray;
    private double[] xyzNoiseArrayA;
    private double[] xyzNoiseArrayB;
    private double[] stoneNoiseArray;
    private final double[] noiseArray;
    private Map<Biome, TerrainSettings> biomeTerrainSettings;
    private static float[] radialFalloff5x5;
    private static float[] radialStrongFalloff5x5;
    
    public ChunkGeneratorOverworldBOP(final World worldIn, final long seed, final boolean mapFeaturesEnabled, final String chunkProviderSettingsString) {
        System.out.println("ChunkGeneratorOverworldBOP json: " + chunkProviderSettingsString);
        this.world = worldIn;
        this.mapFeaturesEnabled = mapFeaturesEnabled;
        this.rand = new Random(seed);
        this.settings = new BOPWorldSettings(chunkProviderSettingsString);
        System.out.println("ChunkGeneratorOverworldBOP settings: " + this.settings.toJson());
        this.caveGenerator = TerrainGen.getModdedMapGen((MapGenBase)new MapGenCaves(), InitMapGenEvent.EventType.CAVE);
        this.strongholdGenerator = (MapGenStronghold)TerrainGen.getModdedMapGen((MapGenBase)new MapGenStronghold(), InitMapGenEvent.EventType.STRONGHOLD);
        this.villageGenerator = (MapGenVillage)TerrainGen.getModdedMapGen((MapGenBase)new MapGenVillage(), InitMapGenEvent.EventType.VILLAGE);
        this.mineshaftGenerator = (MapGenMineshaft)TerrainGen.getModdedMapGen((MapGenBase)new MapGenMineshaft(), InitMapGenEvent.EventType.MINESHAFT);
        this.scatteredFeatureGenerator = (MapGenScatteredFeature)TerrainGen.getModdedMapGen((MapGenBase)new BOPMapGenScatteredFeature(), InitMapGenEvent.EventType.SCATTERED_FEATURE);
        this.ravineGenerator = TerrainGen.getModdedMapGen((MapGenBase)new MapGenRavine(), InitMapGenEvent.EventType.RAVINE);
        this.oceanMonumentGenerator = (StructureOceanMonument)TerrainGen.getModdedMapGen((MapGenBase)new StructureOceanMonument(), InitMapGenEvent.EventType.OCEAN_MONUMENT);
        this.woodlandMansionGenerator = new WoodlandMansion((ChunkGeneratorOverworld)new FakeMansionChunkProvider());
        this.xyzNoiseGenA = new NoiseGeneratorOctaves(this.rand, 16);
        this.xyzNoiseGenB = new NoiseGeneratorOctaves(this.rand, 16);
        this.xyzBalanceNoiseGen = new NoiseGeneratorOctaves(this.rand, 8);
        this.stoneNoiseGen = new NoiseGeneratorPerlin(this.rand, 4);
        this.byteNoiseGen = new NoiseGeneratorBOPByte(this.rand, 6, 5, 5);
        this.stoneNoiseArray = new double[256];
        this.noiseArray = new double[825];
        this.stoneBlockState = Blocks.field_150348_b.func_176223_P();
        this.seaBlockState = Blocks.field_150355_j.func_176223_P();
        this.biomeTerrainSettings = new HashMap<Biome, TerrainSettings>();
        for (final Biome biome : BiomeUtils.getRegisteredBiomes()) {
            if (biome == null) {
                continue;
            }
            this.biomeTerrainSettings.put(biome, (biome instanceof BOPOverworldBiome) ? ((BOPOverworldBiome)biome).terrainSettings : TerrainSettings.forVanillaBiome(biome));
        }
    }
    
    public Chunk func_185932_a(final int chunkX, final int chunkZ) {
        this.rand.setSeed(chunkX * 341873128712L + chunkZ * 132897987541L);
        final ChunkPrimer chunkprimer = new ChunkPrimer();
        this.setChunkAirStoneWater(chunkX, chunkZ, chunkprimer);
        final Biome[] biomes = this.world.func_72959_q().func_76933_b((Biome[])null, chunkX * 16, chunkZ * 16, 16, 16);
        this.replaceBlocksForBiome(chunkX, chunkZ, chunkprimer, biomes);
        if (this.settings.useCaves) {
            this.caveGenerator.func_186125_a(this.world, chunkX, chunkZ, chunkprimer);
        }
        if (this.settings.useRavines) {
            this.ravineGenerator.func_186125_a(this.world, chunkX, chunkZ, chunkprimer);
        }
        if (this.mapFeaturesEnabled) {
            if (this.settings.useMineShafts) {
                this.mineshaftGenerator.func_186125_a(this.world, chunkX, chunkZ, chunkprimer);
            }
            if (this.settings.useVillages) {
                this.villageGenerator.func_186125_a(this.world, chunkX, chunkZ, chunkprimer);
            }
            if (this.settings.useStrongholds) {
                this.strongholdGenerator.func_186125_a(this.world, chunkX, chunkZ, chunkprimer);
            }
            if (this.settings.useTemples) {
                this.scatteredFeatureGenerator.func_186125_a(this.world, chunkX, chunkZ, chunkprimer);
            }
            if (this.settings.useMonuments) {
                this.oceanMonumentGenerator.func_186125_a(this.world, chunkX, chunkZ, chunkprimer);
            }
            if (this.settings.useMansions) {
                this.woodlandMansionGenerator.func_186125_a(this.world, chunkX, chunkZ, chunkprimer);
            }
        }
        final Chunk chunk = new Chunk(this.world, chunkprimer, chunkX, chunkZ);
        final byte[] chunkBiomes = chunk.func_76605_m();
        for (int k = 0; k < chunkBiomes.length; ++k) {
            chunkBiomes[k] = (byte)Biome.func_185362_a(biomes[k]);
        }
        chunk.func_76603_b();
        return chunk;
    }
    
    public void setChunkAirStoneWater(final int chunkX, final int chunkZ, final ChunkPrimer primer) {
        this.populateNoiseArray(chunkX, chunkZ);
        final double oneEighth = 0.125;
        final double oneQuarter = 0.25;
        for (int ix = 0; ix < 4; ++ix) {
            final int k_x0 = ix * 5;
            final int k_x2 = (ix + 1) * 5;
            for (int iz = 0; iz < 4; ++iz) {
                final int k_x0z0 = (k_x0 + iz) * 33;
                final int k_x0z2 = (k_x0 + iz + 1) * 33;
                final int k_x1z0 = (k_x2 + iz) * 33;
                final int k_x1z2 = (k_x2 + iz + 1) * 33;
                for (int iy = 0; iy < 32; ++iy) {
                    final double n_x0y0z0 = this.noiseArray[k_x0z0 + iy];
                    final double n_x0y0z2 = this.noiseArray[k_x0z2 + iy];
                    final double n_x1y0z0 = this.noiseArray[k_x1z0 + iy];
                    final double n_x1y0z2 = this.noiseArray[k_x1z2 + iy];
                    final double n_x0y1z0 = this.noiseArray[k_x0z0 + iy + 1];
                    final double n_x0y1z2 = this.noiseArray[k_x0z2 + iy + 1];
                    final double n_x1y1z0 = this.noiseArray[k_x1z0 + iy + 1];
                    final double n_x1y1z2 = this.noiseArray[k_x1z2 + iy + 1];
                    final double noiseStepY00 = (n_x0y1z0 - n_x0y0z0) * oneEighth;
                    final double noiseStepY2 = (n_x0y1z2 - n_x0y0z2) * oneEighth;
                    final double noiseStepY3 = (n_x1y1z0 - n_x1y0z0) * oneEighth;
                    final double noiseStepY4 = (n_x1y1z2 - n_x1y0z2) * oneEighth;
                    double noiseStartX0 = n_x0y0z0;
                    double noiseStartX2 = n_x0y0z2;
                    double noiseEndX0 = n_x1y0z0;
                    double noiseEndX2 = n_x1y0z2;
                    for (int jy = 0; jy < 8; ++jy) {
                        double noiseStartZ = noiseStartX0;
                        double noiseEndZ = noiseStartX2;
                        final double noiseStepX0 = (noiseEndX0 - noiseStartX0) * oneQuarter;
                        final double noiseStepX2 = (noiseEndX2 - noiseStartX2) * oneQuarter;
                        for (int jx = 0; jx < 4; ++jx) {
                            final double noiseStepZ = (noiseEndZ - noiseStartZ) * oneQuarter;
                            double noiseVal = noiseStartZ;
                            for (int jz = 0; jz < 4; ++jz) {
                                if (noiseVal > 0.0) {
                                    primer.func_177855_a(ix * 4 + jx, iy * 8 + jy, iz * 4 + jz, this.stoneBlockState);
                                }
                                else if (iy * 8 + jy < this.settings.seaLevel) {
                                    primer.func_177855_a(ix * 4 + jx, iy * 8 + jy, iz * 4 + jz, this.seaBlockState);
                                }
                                noiseVal += noiseStepZ;
                            }
                            noiseStartZ += noiseStepX0;
                            noiseEndZ += noiseStepX2;
                        }
                        noiseStartX0 += noiseStepY00;
                        noiseStartX2 += noiseStepY2;
                        noiseEndX0 += noiseStepY3;
                        noiseEndX2 += noiseStepY4;
                    }
                }
            }
        }
    }
    
    public void replaceBlocksForBiome(final int chunkX, final int chunkZ, final ChunkPrimer primer, final Biome[] biomes) {
        if (!ForgeEventFactory.onReplaceBiomeBlocks((IChunkGenerator)this, chunkX, chunkZ, primer, this.world)) {
            return;
        }
        final double d0 = 0.03125;
        this.stoneNoiseArray = this.stoneNoiseGen.func_151599_a(this.stoneNoiseArray, (double)(chunkX * 16), (double)(chunkZ * 16), 16, 16, d0 * 2.0, d0 * 2.0, 1.0);
        for (int localX = 0; localX < 16; ++localX) {
            for (int localZ = 0; localZ < 16; ++localZ) {
                final Biome biome = biomes[localZ + localX * 16];
                biome.func_180622_a(this.world, this.rand, primer, chunkX * 16 + localX, chunkZ * 16 + localZ, this.stoneNoiseArray[localZ + localX * 16]);
            }
        }
    }
    
    private TerrainSettings getWeightedTerrainSettings(final int localX, final int localZ, final Biome[] biomes) {
        final Biome centerBiome = biomes[localX + 2 + (localZ + 2) * 10];
        if (centerBiome == Biomes.field_76781_i || centerBiome == Biomes.field_76777_m || (centerBiome instanceof BOPOverworldBiome && ((BOPOverworldBiome)centerBiome).noNeighborTerrainInfuence)) {
            return this.biomeTerrainSettings.get(centerBiome);
        }
        final TerrainSettings settings = new TerrainSettings();
        for (int i = -2; i <= 2; ++i) {
            for (int j = -2; j <= 2; ++j) {
                final float weight = ChunkGeneratorOverworldBOP.radialFalloff5x5[i + 2 + (j + 2) * 5];
                final TerrainSettings biomeSettings = this.biomeTerrainSettings.get(biomes[localX + i + 2 + (localZ + j + 2) * 10]);
                if (biomeSettings != null) {
                    final TerrainSettings terrainSettings = settings;
                    terrainSettings.avgHeight += weight * biomeSettings.avgHeight;
                    final TerrainSettings terrainSettings2 = settings;
                    terrainSettings2.variationAbove += weight * biomeSettings.variationAbove;
                    final TerrainSettings terrainSettings3 = settings;
                    terrainSettings3.variationBelow += weight * biomeSettings.variationBelow;
                    final TerrainSettings terrainSettings4 = settings;
                    terrainSettings4.minHeight += weight * biomeSettings.minHeight;
                    final TerrainSettings terrainSettings5 = settings;
                    terrainSettings5.maxHeight += weight * biomeSettings.maxHeight;
                    final TerrainSettings terrainSettings6 = settings;
                    terrainSettings6.sidewaysNoiseAmount += weight * biomeSettings.sidewaysNoiseAmount;
                    for (int k = 0; k < settings.octaveWeights.length; ++k) {
                        final double[] octaveWeights = settings.octaveWeights;
                        final int n = k;
                        octaveWeights[n] += weight * biomeSettings.octaveWeights[k];
                    }
                }
            }
        }
        return settings;
    }
    
    private void populateNoiseArray(final int chunkX, final int chunkZ) {
        final Biome[] biomes = this.world.func_72959_q().func_76937_a((Biome[])null, chunkX * 4 - 2, chunkZ * 4 - 2, 10, 10);
        final float coordinateScale = this.settings.coordinateScale;
        final float heightScale = this.settings.heightScale;
        final double upperLimitScale = this.settings.upperLimitScale;
        final double lowerLimitScale = this.settings.lowerLimitScale;
        final float mainNoiseScaleX = this.settings.mainNoiseScaleX;
        final float mainNoiseScaleY = this.settings.mainNoiseScaleY;
        final float mainNoiseScaleZ = this.settings.mainNoiseScaleZ;
        final int subchunkX = chunkX * 4;
        final int subchunkY = 0;
        final int subchunkZ = chunkZ * 4;
        this.byteNoiseGen.generateNoise(subchunkX, subchunkZ);
        this.xyzBalanceNoiseArray = this.xyzBalanceNoiseGen.func_76304_a(this.xyzBalanceNoiseArray, subchunkX, subchunkY, subchunkZ, 5, 33, 5, (double)(coordinateScale / mainNoiseScaleX), (double)(heightScale / mainNoiseScaleY), (double)(coordinateScale / mainNoiseScaleZ));
        this.xyzNoiseArrayA = this.xyzNoiseGenA.func_76304_a(this.xyzNoiseArrayA, subchunkX, subchunkY, subchunkZ, 5, 33, 5, (double)coordinateScale, (double)heightScale, (double)coordinateScale);
        this.xyzNoiseArrayB = this.xyzNoiseGenB.func_76304_a(this.xyzNoiseArrayB, subchunkX, subchunkY, subchunkZ, 5, 33, 5, (double)coordinateScale, (double)heightScale, (double)coordinateScale);
        int xyzCounter = 0;
        int xzCounter = 0;
        for (int ix = 0; ix < 5; ++ix) {
            for (int iz = 0; iz < 5; ++iz) {
                final TerrainSettings settings = this.getWeightedTerrainSettings(ix, iz, biomes);
                final double xzNoiseVal = this.byteNoiseGen.getWeightedDouble(xzCounter, settings.octaveWeights);
                final double xzAmplitude = this.settings.amplitude * ((xzNoiseVal < 0.0) ? settings.variationBelow : settings.variationAbove) * (1.0 - settings.sidewaysNoiseAmount);
                final double xyzAmplitude = this.settings.amplitude * ((xzNoiseVal < 0.0) ? settings.variationBelow : settings.variationAbove) * settings.sidewaysNoiseAmount;
                final double baseLevel = settings.avgHeight + xzNoiseVal * xzAmplitude;
                for (int iy = 0; iy < 33; ++iy) {
                    final int y = iy * 8;
                    if (y < settings.minHeight) {
                        this.noiseArray[xyzCounter] = settings.minHeight - y;
                    }
                    else if (y > settings.maxHeight) {
                        this.noiseArray[xyzCounter] = settings.maxHeight - y;
                    }
                    else {
                        final double xyzNoiseA = this.xyzNoiseArrayA[xyzCounter] / lowerLimitScale;
                        final double xyzNoiseB = this.xyzNoiseArrayB[xyzCounter] / upperLimitScale;
                        final double balance = (this.xyzBalanceNoiseArray[xyzCounter] / 10.0 + 1.0) / 2.0;
                        final double xyzNoiseValue = MathHelper.func_151237_a(xyzNoiseA, xyzNoiseB, balance) / 50.0;
                        double depth = baseLevel - y + xyzAmplitude * xyzNoiseValue;
                        if (iy > 29) {
                            final double closeToTopOfChunkFactor = (iy - 29) / 3.0f;
                            depth = depth * (1.0 - closeToTopOfChunkFactor) + -10.0 * closeToTopOfChunkFactor;
                        }
                        this.noiseArray[xyzCounter] = depth;
                    }
                    ++xyzCounter;
                }
                ++xzCounter;
            }
        }
    }
    
    public void func_185931_b(final int chunkX, final int chunkZ) {
        final boolean prevLogging = ForgeModContainer.logCascadingWorldGeneration;
        ForgeModContainer.logCascadingWorldGeneration = false;
        BlockFalling.field_149832_M = true;
        final int x = chunkX * 16;
        final int z = chunkZ * 16;
        final BlockPos blockpos = new BlockPos(x, 0, z);
        final Biome Biome = this.world.func_180494_b(blockpos.func_177982_a(16, 0, 16));
        this.rand.setSeed(this.world.func_72905_C());
        final long l0 = this.rand.nextLong() / 2L * 2L + 1L;
        final long l2 = this.rand.nextLong() / 2L * 2L + 1L;
        this.rand.setSeed(chunkX * l0 + chunkZ * l2 ^ this.world.func_72905_C());
        boolean hasVillageGenerated = false;
        final ChunkPos chunkPos = new ChunkPos(chunkX, chunkZ);
        MinecraftForge.EVENT_BUS.post((Event)new PopulateChunkEvent.Pre((IChunkGenerator)this, this.world, this.rand, chunkX, chunkZ, hasVillageGenerated));
        if (this.mapFeaturesEnabled) {
            if (this.settings.useMineShafts) {
                this.mineshaftGenerator.func_175794_a(this.world, this.rand, chunkPos);
            }
            if (this.settings.useVillages) {
                hasVillageGenerated = this.villageGenerator.func_175794_a(this.world, this.rand, chunkPos);
            }
            if (this.settings.useStrongholds) {
                this.strongholdGenerator.func_175794_a(this.world, this.rand, chunkPos);
            }
            if (this.settings.useTemples) {
                this.scatteredFeatureGenerator.func_175794_a(this.world, this.rand, chunkPos);
            }
            if (this.settings.useMonuments) {
                this.oceanMonumentGenerator.func_175794_a(this.world, this.rand, chunkPos);
            }
            if (this.settings.useMansions) {
                this.woodlandMansionGenerator.func_175794_a(this.world, this.rand, chunkPos);
            }
        }
        final BlockPos decorateStart = blockpos.func_177982_a(8, 0, 8);
        if (Biome.func_76727_i() > 0.01f && Biome != Biomes.field_76769_d && Biome != Biomes.field_76786_s && this.settings.useWaterLakes && !hasVillageGenerated && this.rand.nextInt(this.settings.waterLakeChance) == 0 && TerrainGen.populate((IChunkGenerator)this, this.world, this.rand, chunkX, chunkZ, hasVillageGenerated, PopulateChunkEvent.Populate.EventType.LAKE)) {
            final BlockPos target = decorateStart.func_177982_a(this.rand.nextInt(16), this.rand.nextInt(256), this.rand.nextInt(16));
            new WorldGenLakes((Block)Blocks.field_150355_j).func_180709_b(this.world, this.rand, target);
        }
        if (!hasVillageGenerated && BOPBiomes.redwood_forest.isPresent() && Biome != BOPBiomes.redwood_forest.get() && BOPBiomes.redwood_forest_edge.isPresent() && Biome != BOPBiomes.redwood_forest_edge.get() && BOPBiomes.wasteland.isPresent() && Biome != BOPBiomes.wasteland.get() && this.rand.nextInt(this.settings.lavaLakeChance / 10) == 0 && this.settings.useLavaLakes && TerrainGen.populate((IChunkGenerator)this, this.world, this.rand, chunkX, chunkZ, hasVillageGenerated, PopulateChunkEvent.Populate.EventType.LAVA)) {
            final BlockPos target = decorateStart.func_177982_a(this.rand.nextInt(16), this.rand.nextInt(248) + 8, this.rand.nextInt(16));
            if (target.func_177956_o() < 63 || this.rand.nextInt(this.settings.lavaLakeChance / 8) == 0) {
                new WorldGenLakes((Block)Blocks.field_150353_l).func_180709_b(this.world, this.rand, target);
            }
        }
        if (this.settings.useDungeons && TerrainGen.populate((IChunkGenerator)this, this.world, this.rand, chunkX, chunkZ, hasVillageGenerated, PopulateChunkEvent.Populate.EventType.DUNGEON)) {
            for (int i = 0; i < this.settings.dungeonChance; ++i) {
                final BlockPos target = decorateStart.func_177982_a(this.rand.nextInt(16), this.rand.nextInt(256), this.rand.nextInt(16));
                new WorldGenDungeons().func_180709_b(this.world, this.rand, target);
            }
        }
        Biome.func_180624_a(this.world, this.rand, new BlockPos(x, 0, z));
        if (TerrainGen.populate((IChunkGenerator)this, this.world, this.rand, chunkX, chunkZ, hasVillageGenerated, PopulateChunkEvent.Populate.EventType.ANIMALS)) {
            WorldEntitySpawner.func_77191_a(this.world, Biome, x + 8, z + 8, 16, 16, this.rand);
        }
        if (TerrainGen.populate((IChunkGenerator)this, this.world, this.rand, chunkX, chunkZ, hasVillageGenerated, PopulateChunkEvent.Populate.EventType.ICE)) {
            for (int i = 0; i < 16; ++i) {
                for (int j = 0; j < 16; ++j) {
                    final BlockPos target = this.world.func_175725_q(decorateStart.func_177982_a(i, 0, j));
                    final Biome biome = this.world.func_180494_b(target);
                    if (this.world.func_175675_v(target.func_177977_b())) {
                        this.world.func_180501_a(target.func_177977_b(), Blocks.field_150432_aD.func_176223_P(), 2);
                    }
                    if (biome.func_76727_i() > 0.01f && this.world.func_175708_f(target, true)) {
                        this.world.func_180501_a(target, Blocks.field_150431_aC.func_176223_P(), 2);
                    }
                }
            }
        }
        MinecraftForge.EVENT_BUS.post((Event)new PopulateChunkEvent.Post((IChunkGenerator)this, this.world, this.rand, chunkX, chunkZ, hasVillageGenerated));
        BlockFalling.field_149832_M = false;
        ForgeModContainer.logCascadingWorldGeneration = prevLogging;
    }
    
    public boolean func_185933_a(final Chunk chunkIn, final int x, final int z) {
        boolean flag = false;
        if (this.settings.useMonuments && this.mapFeaturesEnabled && chunkIn.func_177416_w() < 3600L) {
            flag |= this.oceanMonumentGenerator.func_175794_a(this.world, this.rand, new ChunkPos(x, z));
        }
        return flag;
    }
    
    public List<Biome.SpawnListEntry> func_177458_a(final EnumCreatureType creatureType, final BlockPos pos) {
        final Biome Biome = this.world.func_180494_b(pos);
        if (this.mapFeaturesEnabled) {
            if (creatureType == EnumCreatureType.MONSTER && this.scatteredFeatureGenerator.func_175798_a(pos)) {
                return this.scatteredFeatureGenerator.func_82667_a();
            }
            if (creatureType == EnumCreatureType.MONSTER && this.settings.useMonuments && this.oceanMonumentGenerator.func_175796_a(this.world, pos)) {
                return this.oceanMonumentGenerator.func_175799_b();
            }
        }
        return Biome.func_76747_a(creatureType);
    }
    
    public BlockPos func_180513_a(final World world, final String structureName, final BlockPos pos, final boolean findUnexplored) {
        return this.mapFeaturesEnabled ? (("Stronghold".equals(structureName) && this.strongholdGenerator != null) ? this.strongholdGenerator.func_180706_b(world, pos, findUnexplored) : (("Mansion".equals(structureName) && this.woodlandMansionGenerator != null) ? this.woodlandMansionGenerator.func_180706_b(world, pos, findUnexplored) : (("Monument".equals(structureName) && this.oceanMonumentGenerator != null) ? this.oceanMonumentGenerator.func_180706_b(world, pos, findUnexplored) : (("Village".equals(structureName) && this.villageGenerator != null) ? this.villageGenerator.func_180706_b(world, pos, findUnexplored) : (("Mineshaft".equals(structureName) && this.mineshaftGenerator != null) ? this.mineshaftGenerator.func_180706_b(world, pos, findUnexplored) : (("Temple".equals(structureName) && this.scatteredFeatureGenerator != null) ? this.scatteredFeatureGenerator.func_180706_b(world, pos, findUnexplored) : null)))))) : null;
    }
    
    public void func_180514_a(final Chunk chunk, final int chunkX, final int chunkZ) {
        if (this.mapFeaturesEnabled) {
            if (this.settings.useMineShafts) {
                this.mineshaftGenerator.func_186125_a(this.world, chunkX, chunkZ, (ChunkPrimer)null);
            }
            if (this.settings.useVillages) {
                this.villageGenerator.func_186125_a(this.world, chunkX, chunkZ, (ChunkPrimer)null);
            }
            if (this.settings.useStrongholds) {
                this.strongholdGenerator.func_186125_a(this.world, chunkX, chunkZ, (ChunkPrimer)null);
            }
            if (this.settings.useTemples) {
                this.scatteredFeatureGenerator.func_186125_a(this.world, chunkX, chunkZ, (ChunkPrimer)null);
            }
            if (this.settings.useMonuments) {
                this.oceanMonumentGenerator.func_186125_a(this.world, chunkX, chunkZ, (ChunkPrimer)null);
            }
            if (this.settings.useMansions) {
                this.woodlandMansionGenerator.func_186125_a(this.world, chunkX, chunkZ, (ChunkPrimer)null);
            }
        }
    }
    
    public boolean func_193414_a(final World world, final String structureName, final BlockPos pos) {
        if (!this.mapFeaturesEnabled) {
            return false;
        }
        if ("Stronghold".equals(structureName) && this.strongholdGenerator != null) {
            return this.strongholdGenerator.func_175795_b(pos);
        }
        if ("Mansion".equals(structureName) && this.woodlandMansionGenerator != null) {
            return this.woodlandMansionGenerator.func_175795_b(pos);
        }
        if ("Monument".equals(structureName) && this.oceanMonumentGenerator != null) {
            return this.oceanMonumentGenerator.func_175795_b(pos);
        }
        if ("Village".equals(structureName) && this.villageGenerator != null) {
            return this.villageGenerator.func_175795_b(pos);
        }
        if ("Mineshaft".equals(structureName) && this.mineshaftGenerator != null) {
            return this.mineshaftGenerator.func_175795_b(pos);
        }
        return "Temple".equals(structureName) && this.scatteredFeatureGenerator != null && this.scatteredFeatureGenerator.func_175795_b(pos);
    }
    
    static {
        ChunkGeneratorOverworldBOP.radialFalloff5x5 = new float[25];
        ChunkGeneratorOverworldBOP.radialStrongFalloff5x5 = new float[25];
        for (int j = -2; j <= 2; ++j) {
            for (int k = -2; k <= 2; ++k) {
                ChunkGeneratorOverworldBOP.radialFalloff5x5[j + 2 + (k + 2) * 5] = 0.064761624f / MathHelper.func_76129_c(j * j + k * k + 0.2f);
                ChunkGeneratorOverworldBOP.radialStrongFalloff5x5[j + 2 + (k + 2) * 5] = 0.07616052f / (j * j + k * k + 0.2f);
            }
        }
    }
    
    private class FakeMansionChunkProvider extends ChunkGeneratorOverworld
    {
        public FakeMansionChunkProvider() {
            super(ChunkGeneratorOverworldBOP.this.world, 0L, true, "");
        }
        
        public void func_185976_a(final int x, final int z, final ChunkPrimer primer) {
            ChunkGeneratorOverworldBOP.this.setChunkAirStoneWater(x, z, primer);
        }
    }
}
