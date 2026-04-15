// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world;

import javax.annotation.Nullable;
import java.util.List;
import net.minecraft.entity.EnumCreatureType;
import net.minecraftforge.event.terraingen.OreGenEvent;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraftforge.event.terraingen.PopulateChunkEvent;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockFalling;
import net.minecraftforge.common.ForgeModContainer;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.terraingen.ChunkGeneratorEvent;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.block.material.Material;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraftforge.event.terraingen.InitMapGenEvent;
import net.minecraftforge.event.terraingen.TerrainGen;
import net.minecraftforge.event.terraingen.InitNoiseGensEvent;
import net.minecraft.world.gen.MapGenCavesHell;
import net.minecraft.block.Block;
import com.google.common.base.Predicate;
import net.minecraft.world.gen.feature.WorldGenMinable;
import net.minecraft.block.state.pattern.BlockMatcher;
import net.minecraft.init.Blocks;
import net.minecraft.world.gen.MapGenBase;
import net.minecraft.world.gen.structure.MapGenNetherBridge;
import net.minecraft.world.gen.feature.WorldGenBush;
import net.minecraft.world.gen.feature.WorldGenHellLava;
import net.minecraft.world.gen.feature.WorldGenerator;
import net.minecraft.world.gen.feature.WorldGenGlowStone2;
import net.minecraft.world.gen.feature.WorldGenGlowStone1;
import net.minecraft.world.gen.feature.WorldGenFire;
import net.minecraft.world.gen.NoiseGeneratorPerlin;
import net.minecraft.world.gen.NoiseGeneratorOctaves;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.gen.IChunkGenerator;

public class ChunkGeneratorHellBOP implements IChunkGenerator
{
    protected static final IBlockState AIR;
    protected static final IBlockState NETHERRACK;
    protected static final IBlockState BEDROCK;
    protected static final IBlockState LAVA;
    protected static final IBlockState GRAVEL;
    protected static final IBlockState SOUL_SAND;
    private final World world;
    private final boolean generateStructures;
    private final Random rand;
    private double[] slowsandNoise;
    private double[] gravelNoise;
    private double[] depthBuffer;
    private double[] noiseArray;
    private NoiseGeneratorOctaves lperlinNoise1;
    private NoiseGeneratorOctaves lperlinNoise2;
    private NoiseGeneratorOctaves perlinNoise1;
    private NoiseGeneratorOctaves slowsandGravelNoiseGen;
    private NoiseGeneratorOctaves netherrackExculsivityNoiseGen;
    public NoiseGeneratorOctaves scaleNoise;
    public NoiseGeneratorOctaves depthNoise;
    private NoiseGeneratorPerlin stoneNoiseGen;
    private final WorldGenFire fireFeature;
    private final WorldGenGlowStone1 lightGemGen;
    private final WorldGenGlowStone2 hellPortalGen;
    private final WorldGenerator quartzGen;
    private final WorldGenerator magmaGen;
    private final WorldGenHellLava lavaTrapGen;
    private final WorldGenHellLava hellSpringGen;
    private final WorldGenBush brownMushroomFeature;
    private final WorldGenBush redMushroomFeature;
    private MapGenNetherBridge genNetherBridge;
    private MapGenBase genNetherCaves;
    private double[] xyzBalanceNoiseArray;
    private double[] xyzNoiseArrayA;
    private double[] xyzNoiseArrayB;
    private double[] noiseData4;
    private double[] depthRegion;
    private double[] stoneNoiseArray;
    
    public ChunkGeneratorHellBOP(final World worldIn, final boolean p_i45637_2_, final long seed) {
        this.slowsandNoise = new double[256];
        this.gravelNoise = new double[256];
        this.depthBuffer = new double[256];
        this.fireFeature = new WorldGenFire();
        this.lightGemGen = new WorldGenGlowStone1();
        this.hellPortalGen = new WorldGenGlowStone2();
        this.quartzGen = (WorldGenerator)new WorldGenMinable(Blocks.field_150449_bY.func_176223_P(), 14, (Predicate)BlockMatcher.func_177642_a(Blocks.field_150424_aL));
        this.magmaGen = (WorldGenerator)new WorldGenMinable(Blocks.field_189877_df.func_176223_P(), 33, (Predicate)BlockMatcher.func_177642_a(Blocks.field_150424_aL));
        this.lavaTrapGen = new WorldGenHellLava((Block)Blocks.field_150356_k, true);
        this.hellSpringGen = new WorldGenHellLava((Block)Blocks.field_150356_k, false);
        this.brownMushroomFeature = new WorldGenBush(Blocks.field_150338_P);
        this.redMushroomFeature = new WorldGenBush(Blocks.field_150337_Q);
        this.genNetherBridge = new MapGenNetherBridge();
        this.genNetherCaves = (MapGenBase)new MapGenCavesHell();
        this.world = worldIn;
        this.generateStructures = p_i45637_2_;
        this.rand = new Random(seed);
        this.lperlinNoise1 = new NoiseGeneratorOctaves(this.rand, 16);
        this.lperlinNoise2 = new NoiseGeneratorOctaves(this.rand, 16);
        this.perlinNoise1 = new NoiseGeneratorOctaves(this.rand, 8);
        this.slowsandGravelNoiseGen = new NoiseGeneratorOctaves(this.rand, 4);
        this.netherrackExculsivityNoiseGen = new NoiseGeneratorOctaves(this.rand, 4);
        this.scaleNoise = new NoiseGeneratorOctaves(this.rand, 10);
        this.depthNoise = new NoiseGeneratorOctaves(this.rand, 16);
        this.stoneNoiseGen = new NoiseGeneratorPerlin(this.rand, 4);
        worldIn.func_181544_b(63);
        InitNoiseGensEvent.ContextHell ctx = new InitNoiseGensEvent.ContextHell(this.lperlinNoise1, this.lperlinNoise2, this.perlinNoise1, this.slowsandGravelNoiseGen, this.netherrackExculsivityNoiseGen, this.scaleNoise, this.depthNoise);
        ctx = (InitNoiseGensEvent.ContextHell)TerrainGen.getModdedNoiseGenerators(worldIn, this.rand, (InitNoiseGensEvent.Context)ctx);
        this.lperlinNoise1 = ctx.getLPerlin1();
        this.lperlinNoise2 = ctx.getLPerlin2();
        this.perlinNoise1 = ctx.getPerlin();
        this.slowsandGravelNoiseGen = ctx.getPerlin2();
        this.netherrackExculsivityNoiseGen = ctx.getPerlin3();
        this.scaleNoise = ctx.getScale();
        this.depthNoise = ctx.getDepth();
        this.stoneNoiseArray = new double[256];
        this.genNetherBridge = (MapGenNetherBridge)TerrainGen.getModdedMapGen((MapGenBase)this.genNetherBridge, InitMapGenEvent.EventType.NETHER_BRIDGE);
        this.genNetherCaves = TerrainGen.getModdedMapGen(this.genNetherCaves, InitMapGenEvent.EventType.NETHER_CAVE);
    }
    
    public void setChunkLavaNetherrack(final int chunkX, final int chunkZ, final ChunkPrimer primer) {
        final int seaLevel = this.world.func_181545_F() / 2 + 1;
        this.noiseArray = this.getHeights(this.noiseArray, chunkX * 4, 0, chunkZ * 4, 5, 17, 5);
        final double oneEighth = 0.125;
        final double oneQuarter = 0.25;
        for (int ix = 0; ix < 4; ++ix) {
            final int k_x0 = ix * 5;
            final int k_x2 = (ix + 1) * 5;
            for (int iz = 0; iz < 4; ++iz) {
                final int k_x0z0 = (k_x0 + iz) * 17;
                final int k_x0z2 = (k_x0 + iz + 1) * 17;
                final int k_x1z0 = (k_x2 + iz) * 17;
                final int k_x1z2 = (k_x2 + iz + 1) * 17;
                for (int iy = 0; iy < 16; ++iy) {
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
                                    primer.func_177855_a(ix * 4 + jx, iy * 8 + jy, iz * 4 + jz, ChunkGeneratorHellBOP.NETHERRACK);
                                }
                                else if (iy * 8 + jy < seaLevel) {
                                    primer.func_177855_a(ix * 4 + jx, iy * 8 + jy, iz * 4 + jz, ChunkGeneratorHellBOP.LAVA);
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
    
    public void buildSurfaces(final int chunkX, final int chunkZ, final ChunkPrimer primer) {
        if (!ForgeEventFactory.onReplaceBiomeBlocks((IChunkGenerator)this, chunkX, chunkZ, primer, this.world)) {
            return;
        }
        final int i = this.world.func_181545_F() + 1;
        final double d0 = 0.03125;
        this.slowsandNoise = this.slowsandGravelNoiseGen.func_76304_a(this.slowsandNoise, chunkX * 16, chunkZ * 16, 0, 16, 16, 1, 0.03125, 0.03125, 1.0);
        this.gravelNoise = this.slowsandGravelNoiseGen.func_76304_a(this.gravelNoise, chunkX * 16, 109, chunkZ * 16, 16, 1, 16, 0.03125, 1.0, 0.03125);
        this.depthBuffer = this.netherrackExculsivityNoiseGen.func_76304_a(this.depthBuffer, chunkX * 16, chunkZ * 16, 0, 16, 16, 1, 0.0625, 0.0625, 0.0625);
        for (int ix = 0; ix < 16; ++ix) {
            for (int iz = 0; iz < 16; ++iz) {
                final boolean flag = this.slowsandNoise[ix + iz * 16] + this.rand.nextDouble() * 0.2 > 0.0;
                final boolean flag2 = this.gravelNoise[ix + iz * 16] + this.rand.nextDouble() * 0.2 > 0.0;
                final int l = (int)(this.depthBuffer[ix + iz * 16] / 3.0 + 3.0 + this.rand.nextDouble() * 0.25);
                int i2 = -1;
                IBlockState iblockstate = ChunkGeneratorHellBOP.NETHERRACK;
                IBlockState iblockstate2 = ChunkGeneratorHellBOP.NETHERRACK;
                for (int iy = 127; iy >= 0; --iy) {
                    if (iy < 127 - this.rand.nextInt(5) && iy > this.rand.nextInt(5)) {
                        final IBlockState iblockstate3 = primer.func_177856_a(iz, iy, ix);
                        if (iblockstate3.func_177230_c() != null && iblockstate3.func_185904_a() != Material.field_151579_a) {
                            if (iblockstate3.func_177230_c() == Blocks.field_150424_aL) {
                                if (i2 == -1) {
                                    if (l <= 0) {
                                        iblockstate = ChunkGeneratorHellBOP.AIR;
                                        iblockstate2 = ChunkGeneratorHellBOP.NETHERRACK;
                                    }
                                    else if (iy >= i - 4 && iy <= i + 1) {
                                        iblockstate = ChunkGeneratorHellBOP.NETHERRACK;
                                        iblockstate2 = ChunkGeneratorHellBOP.NETHERRACK;
                                        if (flag2) {
                                            iblockstate = ChunkGeneratorHellBOP.GRAVEL;
                                            iblockstate2 = ChunkGeneratorHellBOP.NETHERRACK;
                                        }
                                        if (flag) {
                                            iblockstate = ChunkGeneratorHellBOP.SOUL_SAND;
                                            iblockstate2 = ChunkGeneratorHellBOP.SOUL_SAND;
                                        }
                                    }
                                    if (iy < i && (iblockstate == null || iblockstate.func_185904_a() == Material.field_151579_a)) {
                                        iblockstate = ChunkGeneratorHellBOP.LAVA;
                                    }
                                    i2 = l;
                                    if (iy >= i - 1) {
                                        primer.func_177855_a(iz, iy, ix, iblockstate);
                                    }
                                    else {
                                        primer.func_177855_a(iz, iy, ix, iblockstate2);
                                    }
                                }
                                else if (i2 > 0) {
                                    --i2;
                                    primer.func_177855_a(iz, iy, ix, iblockstate2);
                                }
                            }
                        }
                        else {
                            i2 = -1;
                        }
                    }
                    else {
                        primer.func_177855_a(iz, iy, ix, ChunkGeneratorHellBOP.BEDROCK);
                    }
                }
            }
        }
    }
    
    public Chunk func_185932_a(final int chunkX, final int chunkZ) {
        this.rand.setSeed(chunkX * 341873128712L + chunkZ * 132897987541L);
        final ChunkPrimer chunkprimer = new ChunkPrimer();
        this.setChunkLavaNetherrack(chunkX, chunkZ, chunkprimer);
        this.buildSurfaces(chunkX, chunkZ, chunkprimer);
        this.genNetherCaves.func_186125_a(this.world, chunkX, chunkZ, chunkprimer);
        if (this.generateStructures) {
            this.genNetherBridge.func_186125_a(this.world, chunkX, chunkZ, chunkprimer);
        }
        final Biome[] biomes = this.world.func_72959_q().func_76933_b((Biome[])null, chunkX * 16, chunkZ * 16, 16, 16);
        this.replaceBlocksForBiome(chunkX, chunkZ, chunkprimer, biomes);
        final Chunk chunk = new Chunk(this.world, chunkprimer, chunkX, chunkZ);
        final byte[] chunkBiomes = chunk.func_76605_m();
        for (int i = 0; i < chunkBiomes.length; ++i) {
            chunkBiomes[i] = (byte)Biome.func_185362_a(biomes[i]);
        }
        chunk.func_76613_n();
        return chunk;
    }
    
    private double[] getHeights(double[] noiseArray, final int subchunkX, final int subchunkY, final int subchunkZ, final int sizeX, final int sizeY, final int sizeZ) {
        if (noiseArray == null) {
            noiseArray = new double[sizeX * sizeY * sizeZ];
        }
        final ChunkGeneratorEvent.InitNoiseField event = new ChunkGeneratorEvent.InitNoiseField((IChunkGenerator)this, noiseArray, subchunkX, subchunkY, subchunkZ, sizeX, sizeY, sizeZ);
        MinecraftForge.EVENT_BUS.post((Event)event);
        if (event.getResult() == Event.Result.DENY) {
            return event.getNoisefield();
        }
        this.depthRegion = this.depthNoise.func_76304_a(this.depthRegion, subchunkX, subchunkY, subchunkZ, sizeX, 1, sizeZ, 100.0, 0.0, 100.0);
        final double coordinateScale = 684.412;
        final double heightScale = 2053.236;
        final double mainNoiseScaleX = 80.0;
        final double mainNoiseScaleY = 60.0;
        final double mainNoiseScaleZ = 80.0;
        this.xyzBalanceNoiseArray = this.perlinNoise1.func_76304_a(this.xyzBalanceNoiseArray, subchunkX, subchunkY, subchunkZ, sizeX, sizeY, sizeZ, coordinateScale / mainNoiseScaleX, heightScale / mainNoiseScaleY, coordinateScale / mainNoiseScaleZ);
        this.xyzNoiseArrayA = this.lperlinNoise1.func_76304_a(this.xyzNoiseArrayA, subchunkX, subchunkY, subchunkZ, sizeX, sizeY, sizeZ, coordinateScale, heightScale, coordinateScale);
        this.xyzNoiseArrayB = this.lperlinNoise2.func_76304_a(this.xyzNoiseArrayB, subchunkX, subchunkY, subchunkZ, sizeX, sizeY, sizeZ, coordinateScale, heightScale, coordinateScale);
        int xyzCounter = 0;
        final double[] yBalanceArray = new double[sizeY];
        for (int iy = 0; iy < sizeY; ++iy) {
            yBalanceArray[iy] = Math.cos(iy * 3.141592653589793 * 6.0 / sizeY) * 2.0;
            double jy = iy;
            if (iy > sizeY / 2) {
                jy = sizeY - 1 - iy;
            }
            if (jy < 4.0) {
                jy = 4.0 - jy;
                final double[] array = yBalanceArray;
                final int n = iy;
                array[n] -= jy * jy * jy * 10.0;
            }
        }
        for (int ix = 0; ix < sizeX; ++ix) {
            for (int iz = 0; iz < sizeZ; ++iz) {
                for (int iy2 = 0; iy2 < sizeY; ++iy2) {
                    final double yBalance = yBalanceArray[iy2];
                    final double xyzNoiseA = this.xyzNoiseArrayA[xyzCounter] / 512.0;
                    final double xyzNoiseB = this.xyzNoiseArrayB[xyzCounter] / 512.0;
                    final double balance = (this.xyzBalanceNoiseArray[xyzCounter] / 10.0 + 1.0) / 2.0;
                    double xyzNoiseValue;
                    if (balance < 0.0) {
                        xyzNoiseValue = xyzNoiseA;
                    }
                    else if (balance > 1.0) {
                        xyzNoiseValue = xyzNoiseB;
                    }
                    else {
                        xyzNoiseValue = xyzNoiseA + (xyzNoiseB - xyzNoiseA) * balance;
                    }
                    xyzNoiseValue -= yBalance;
                    if (iy2 > sizeY - 4) {
                        final double closeToTopOfChunkFactor = (iy2 - (sizeY - 4)) / 3.0f;
                        xyzNoiseValue = xyzNoiseValue * (1.0 - closeToTopOfChunkFactor) + -10.0 * closeToTopOfChunkFactor;
                    }
                    noiseArray[xyzCounter] = xyzNoiseValue;
                    ++xyzCounter;
                }
            }
        }
        return noiseArray;
    }
    
    public void func_185931_b(final int chunkX, final int chunkZ) {
        final boolean prevLogging = ForgeModContainer.logCascadingWorldGeneration;
        ForgeModContainer.logCascadingWorldGeneration = false;
        ForgeEventFactory.onChunkPopulate(BlockFalling.field_149832_M = true, (IChunkGenerator)this, this.world, this.rand, chunkX, chunkZ, false);
        final int x = chunkX * 16;
        final int z = chunkZ * 16;
        final BlockPos blockpos = new BlockPos(x, 0, z);
        final Biome biome = this.world.func_180494_b(blockpos.func_177982_a(16, 0, 16));
        final ChunkPos chunkpos = new ChunkPos(chunkX, chunkZ);
        this.genNetherBridge.func_175794_a(this.world, this.rand, chunkpos);
        if (TerrainGen.populate((IChunkGenerator)this, this.world, this.rand, chunkX, chunkZ, false, PopulateChunkEvent.Populate.EventType.NETHER_LAVA)) {
            for (int k = 0; k < 8; ++k) {
                this.hellSpringGen.func_180709_b(this.world, this.rand, blockpos.func_177982_a(this.rand.nextInt(16) + 8, this.rand.nextInt(120) + 4, this.rand.nextInt(16) + 8));
            }
        }
        biome.func_180624_a(this.world, this.rand, new BlockPos(x, 0, z));
        if (TerrainGen.populate((IChunkGenerator)this, this.world, this.rand, chunkX, chunkZ, false, PopulateChunkEvent.Populate.EventType.FIRE)) {
            for (int i1 = 0; i1 < this.rand.nextInt(this.rand.nextInt(10) + 1) + 1; ++i1) {
                this.fireFeature.func_180709_b(this.world, this.rand, blockpos.func_177982_a(this.rand.nextInt(16) + 8, this.rand.nextInt(120) + 4, this.rand.nextInt(16) + 8));
            }
        }
        if (TerrainGen.populate((IChunkGenerator)this, this.world, this.rand, chunkX, chunkZ, false, PopulateChunkEvent.Populate.EventType.GLOWSTONE)) {
            for (int j1 = 0; j1 < this.rand.nextInt(this.rand.nextInt(10) + 1); ++j1) {
                this.lightGemGen.func_180709_b(this.world, this.rand, blockpos.func_177982_a(this.rand.nextInt(16) + 8, this.rand.nextInt(120) + 4, this.rand.nextInt(16) + 8));
            }
            for (int k2 = 0; k2 < 10; ++k2) {
                this.hellPortalGen.func_180709_b(this.world, this.rand, blockpos.func_177982_a(this.rand.nextInt(16) + 8, this.rand.nextInt(128), this.rand.nextInt(16) + 8));
            }
        }
        ForgeEventFactory.onChunkPopulate(false, (IChunkGenerator)this, this.world, this.rand, chunkX, chunkZ, false);
        if (TerrainGen.decorate(this.world, this.rand, blockpos, DecorateBiomeEvent.Decorate.EventType.SHROOM)) {
            if (this.rand.nextBoolean()) {
                this.brownMushroomFeature.func_180709_b(this.world, this.rand, blockpos.func_177982_a(this.rand.nextInt(16) + 8, this.rand.nextInt(128), this.rand.nextInt(16) + 8));
            }
            if (this.rand.nextBoolean()) {
                this.redMushroomFeature.func_180709_b(this.world, this.rand, blockpos.func_177982_a(this.rand.nextInt(16) + 8, this.rand.nextInt(128), this.rand.nextInt(16) + 8));
            }
        }
        if (TerrainGen.generateOre(this.world, this.rand, this.quartzGen, blockpos, OreGenEvent.GenerateMinable.EventType.QUARTZ)) {
            for (int l1 = 0; l1 < 16; ++l1) {
                this.quartzGen.func_180709_b(this.world, this.rand, blockpos.func_177982_a(this.rand.nextInt(16), this.rand.nextInt(108) + 10, this.rand.nextInt(16)));
            }
        }
        final int i2 = this.world.func_181545_F() / 2 + 1;
        if (TerrainGen.populate((IChunkGenerator)this, this.world, this.rand, chunkX, chunkZ, false, PopulateChunkEvent.Populate.EventType.NETHER_MAGMA)) {
            for (int m = 0; m < 4; ++m) {
                this.magmaGen.func_180709_b(this.world, this.rand, blockpos.func_177982_a(this.rand.nextInt(16), i2 - 5 + this.rand.nextInt(10), this.rand.nextInt(16)));
            }
        }
        if (TerrainGen.populate((IChunkGenerator)this, this.world, this.rand, chunkX, chunkZ, false, PopulateChunkEvent.Populate.EventType.NETHER_LAVA2)) {
            for (int j2 = 0; j2 < 16; ++j2) {
                this.lavaTrapGen.func_180709_b(this.world, this.rand, blockpos.func_177982_a(this.rand.nextInt(16), this.rand.nextInt(108) + 10, this.rand.nextInt(16)));
            }
        }
        BlockFalling.field_149832_M = false;
        ForgeModContainer.logCascadingWorldGeneration = prevLogging;
    }
    
    public boolean func_185933_a(final Chunk chunkIn, final int x, final int z) {
        return false;
    }
    
    public List<Biome.SpawnListEntry> func_177458_a(final EnumCreatureType creatureType, final BlockPos pos) {
        if (creatureType == EnumCreatureType.MONSTER) {
            if (this.genNetherBridge.func_175795_b(pos)) {
                return this.genNetherBridge.func_75059_a();
            }
            if (this.genNetherBridge.func_175796_a(this.world, pos) && this.world.func_180495_p(pos.func_177977_b()).func_177230_c() == Blocks.field_150385_bj) {
                return this.genNetherBridge.func_75059_a();
            }
        }
        final Biome biome = this.world.func_180494_b(pos);
        return biome.func_76747_a(creatureType);
    }
    
    @Nullable
    public BlockPos func_180513_a(final World worldIn, final String structureName, final BlockPos position, final boolean p_180513_4_) {
        return ("Fortress".equals(structureName) && this.genNetherBridge != null) ? this.genNetherBridge.func_180706_b(worldIn, position, p_180513_4_) : null;
    }
    
    public boolean func_193414_a(final World world, final String structureName, final BlockPos pos) {
        return "Fortress".equals(structureName) && this.genNetherBridge != null && this.genNetherBridge.func_175795_b(pos);
    }
    
    public void func_180514_a(final Chunk chunkIn, final int x, final int z) {
        this.genNetherBridge.func_186125_a(this.world, x, z, (ChunkPrimer)null);
    }
    
    static {
        AIR = Blocks.field_150350_a.func_176223_P();
        NETHERRACK = Blocks.field_150424_aL.func_176223_P();
        BEDROCK = Blocks.field_150357_h.func_176223_P();
        LAVA = Blocks.field_150353_l.func_176223_P();
        GRAVEL = Blocks.field_150351_n.func_176223_P();
        SOUL_SAND = Blocks.field_150425_aM.func_176223_P();
    }
}
