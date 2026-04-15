// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world;

import javax.annotation.Nullable;
import java.util.List;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockFalling;
import thecodex6824.thaumicaugmentation.api.TAConfig;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.ITAStoneType;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraftforge.event.terraingen.ChunkGeneratorEvent;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.MapGenBase;
import net.minecraftforge.event.terraingen.InitMapGenEvent;
import net.minecraftforge.event.terraingen.TerrainGen;
import net.minecraftforge.event.terraingen.InitNoiseGensEvent;
import net.minecraft.util.math.MathHelper;
import thecodex6824.thaumicaugmentation.common.world.structure.MapGenEldritchSpire;
import net.minecraft.world.gen.NoiseGeneratorPerlin;
import net.minecraft.world.gen.NoiseGeneratorOctaves;
import java.util.Random;
import net.minecraft.world.World;

public class ChunkGeneratorEmptiness implements ITAChunkGenerator
{
    protected World world;
    protected Random rand;
    protected NoiseGeneratorOctaves min;
    protected NoiseGeneratorOctaves max;
    protected NoiseGeneratorOctaves main;
    protected NoiseGeneratorOctaves scale;
    protected NoiseGeneratorOctaves depth;
    protected NoiseGeneratorPerlin gen4;
    protected double[] biomeWeights;
    protected MapGenEldritchSpire spireGenerator;
    
    public ChunkGeneratorEmptiness(final World w) {
        this.world = w;
        this.rand = new Random(this.world.func_72905_C());
        this.min = new NoiseGeneratorOctaves(this.rand, 16);
        this.max = new NoiseGeneratorOctaves(this.rand, 16);
        this.main = new NoiseGeneratorOctaves(this.rand, 8);
        this.scale = new NoiseGeneratorOctaves(this.rand, 10);
        this.depth = new NoiseGeneratorOctaves(this.rand, 16);
        this.gen4 = new NoiseGeneratorPerlin(this.rand, 4);
        this.biomeWeights = new double[25];
        for (int x = -2; x <= 2; ++x) {
            for (int z = -2; z <= 2; ++z) {
                this.biomeWeights[x + 2 + (z + 2) * 5] = 10.0f / MathHelper.func_76129_c(x * x + z * z + 0.2f);
            }
        }
        InitNoiseGensEvent.Context ctx = new InitNoiseGensEvent.Context(this.min, this.max, this.main, this.scale, this.depth);
        ctx = TerrainGen.getModdedNoiseGenerators(this.world, this.rand, ctx);
        this.min = ctx.getLPerlin1();
        this.max = ctx.getLPerlin2();
        this.main = ctx.getPerlin();
        this.scale = ctx.getScale();
        this.depth = ctx.getDepth();
        this.spireGenerator = (MapGenEldritchSpire)TerrainGen.getModdedMapGen((MapGenBase)new MapGenEldritchSpire(this), InitMapGenEvent.EventType.CUSTOM);
    }
    
    protected double[] generateHeights(final int posX, final int posY, final int posZ, final int sizeX, final int sizeY, final int sizeZ, final Biome[] biomes) {
        final double[] output = new double[sizeX * sizeY * sizeZ];
        final ChunkGeneratorEvent.InitNoiseField noiseEvent = new ChunkGeneratorEvent.InitNoiseField((IChunkGenerator)this, output, posX, posY, posZ, sizeX, sizeY, sizeZ);
        MinecraftForge.EVENT_BUS.post((Event)noiseEvent);
        if (noiseEvent.getResult() == Event.Result.DENY) {
            return noiseEvent.getNoisefield();
        }
        final double depthScaleX = 200.0;
        final double depthScaleZ = 200.0;
        final double coordScale = 684.412;
        final double heightScale = 684.412;
        final double[] depthNoise = this.depth.func_76305_a((double[])null, posX, posZ, sizeX, sizeZ, depthScaleX, depthScaleZ, 0.5);
        final double[] mainNoise = this.main.func_76304_a((double[])null, posX, posY, posZ, sizeX, sizeY, sizeZ, coordScale / 80.0, heightScale / 160.0, coordScale / 80.0);
        final double[] minNoise = this.min.func_76304_a((double[])null, posX, posY, posZ, sizeX, sizeY, sizeZ, coordScale, heightScale, coordScale);
        final double[] maxNoise = this.max.func_76304_a((double[])null, posX, posY, posZ, sizeX, sizeY, sizeZ, coordScale, heightScale, coordScale);
        int noiseIndex = 0;
        int depthIndex = 0;
        for (int x = 0; x < sizeX; ++x) {
            for (int z = 0; z < sizeZ; ++z) {
                float f2 = 0.0f;
                float f3 = 0.0f;
                float f4 = 0.0f;
                final Biome biome = biomes[x + 2 + (z + 2) * 10];
                for (int bX = -2; bX <= 2; ++bX) {
                    for (int bZ = -2; bZ <= 2; ++bZ) {
                        final Biome biome2 = biomes[x + bX + 2 + (z + bZ + 2) * 10];
                        float f5 = (float)this.biomeWeights[bX + 2 + (bZ + 2) * 5] / (biome2.func_185355_j() + 2.0f);
                        if (biome2.func_185355_j() > biome.func_185355_j()) {
                            f5 /= 2.0f;
                        }
                        f2 += biome2.func_185360_m() * f5;
                        f3 += biome2.func_185355_j() * f5;
                        f4 += f5;
                    }
                }
                f2 /= f4;
                f3 /= f4;
                f2 = f2 * 0.9f + 0.1f;
                f3 = (f3 * 4.0f - 1.0f) / 8.0f;
                double d7 = depthNoise[depthIndex++] / 8000.0;
                if (d7 < 0.0) {
                    d7 = -d7 * 0.3;
                }
                d7 = d7 * 3.0 - 2.0;
                if (d7 < 0.0) {
                    d7 /= 2.0;
                    if (d7 < -1.0) {
                        d7 = -1.0;
                    }
                    d7 /= 1.4;
                    d7 /= 2.0;
                }
                else {
                    if (d7 > 1.0) {
                        d7 = 1.0;
                    }
                    d7 /= 8.0;
                }
                final double depthBase = 0.5;
                final double d8 = (f3 + d7 * 0.2) * (depthBase / 8.0);
                final double d9 = f2;
                final double d10 = depthBase + d8 * 4.0;
                for (int l1 = 0; l1 < 33; ++l1) {
                    double d11 = (l1 - d10) * 12.0 * 128.0 / 256.0 / d9;
                    if (d11 < 0.0) {
                        d11 *= 4.0;
                    }
                    final double d12 = minNoise[noiseIndex] / 512.0;
                    final double d13 = maxNoise[noiseIndex] / 512.0;
                    final double d14 = (mainNoise[noiseIndex] / 10.0 + 1.0) / 2.0;
                    double d15 = MathHelper.func_151238_b(d12, d13, d14) - d11;
                    if (l1 > 29) {
                        final double d16 = (l1 - 29) / 3.0f;
                        d15 = d15 * (1.0 - d16) - 10.0 * d16;
                    }
                    output[noiseIndex++] = d15;
                }
            }
        }
        return output;
    }
    
    @Override
    public void populatePrimerWithHeightmap(final int xPos, final int zPos, final ChunkPrimer primer) {
        final Biome[] biomes = this.world.func_72959_q().func_76937_a((Biome[])null, xPos * 4 - 2, zPos * 4 - 2, 10, 10);
        this.setBlocksInChunk(xPos, zPos, primer, biomes);
    }
    
    protected void setBlocksInChunk(final int xPos, final int zPos, final ChunkPrimer primer, final Biome[] biomes) {
        final IBlockState filler = TABlocks.STONE.func_176223_P().func_177226_a((IProperty)ITAStoneType.STONE_TYPE, (Comparable)ITAStoneType.StoneType.STONE_VOID);
        final int scaleX = 5;
        final int scaleY = 33;
        final int scaleZ = 5;
        final double[] heights = this.generateHeights(xPos * 4, 0, zPos * 4, scaleX, scaleY, scaleZ, biomes);
        for (int i = 0; i < 4; ++i) {
            final int j = i * 5;
            final int k = (i + 1) * 5;
            for (int l = 0; l < 4; ++l) {
                final int i2 = (j + l) * 33;
                final int j2 = (j + l + 1) * 33;
                final int k2 = (k + l) * 33;
                final int l2 = (k + l + 1) * 33;
                for (int i3 = 0; i3 < 32; ++i3) {
                    double d1 = heights[i2 + i3];
                    double d2 = heights[j2 + i3];
                    double d3 = heights[k2 + i3];
                    double d4 = heights[l2 + i3];
                    final double d5 = (heights[i2 + i3 + 1] - d1) * 0.125;
                    final double d6 = (heights[j2 + i3 + 1] - d2) * 0.125;
                    final double d7 = (heights[k2 + i3 + 1] - d3) * 0.125;
                    final double d8 = (heights[l2 + i3 + 1] - d4) * 0.125;
                    for (int j3 = 0; j3 < 8; ++j3) {
                        double d9 = d1;
                        double d10 = d2;
                        final double d11 = (d3 - d1) * 0.25;
                        final double d12 = (d4 - d2) * 0.25;
                        for (int k3 = 0; k3 < 4; ++k3) {
                            final double d13 = (d10 - d9) * 0.25;
                            double lvt_45_1_ = d9 - d13;
                            for (int l3 = 0; l3 < 4; ++l3) {
                                if ((lvt_45_1_ += d13) > 0.0 && i3 * 8 + j3 >= 0) {
                                    primer.func_177855_a(i * 4 + k3, i3 * 8 + j3, l * 4 + l3, filler);
                                }
                            }
                            d9 += d11;
                            d10 += d12;
                        }
                        d1 += d5;
                        d2 += d6;
                        d3 += d7;
                        d4 += d8;
                    }
                }
            }
        }
    }
    
    protected void replaceBlocksForBiome(final int x, final int z, final ChunkPrimer primer, final Biome[] biomes) {
        if (!ForgeEventFactory.onReplaceBiomeBlocks((IChunkGenerator)this, x, z, primer, this.world)) {
            return;
        }
        final double[] noise = this.gen4.func_151599_a((double[])null, (double)(x * 16), (double)(z * 16), 16, 16, 0.0625, 0.0625, 1.0);
        for (int cX = 0; cX < 16; ++cX) {
            for (int cZ = 0; cZ < 16; ++cZ) {
                final Biome biome = biomes[cZ + cX * 16];
                biome.func_180622_a(this.world, this.rand, primer, x * 16 + cX, z * 16 + cZ, noise[cZ + cX * 16]);
            }
        }
    }
    
    public Chunk func_185932_a(final int x, final int z) {
        this.rand.setSeed(x * 341873128712L + z * 132897987541L);
        final ChunkPrimer primer = new ChunkPrimer();
        Biome[] biomes = this.world.func_72959_q().func_76937_a((Biome[])null, x * 4 - 2, z * 4 - 2, 10, 10);
        this.setBlocksInChunk(x, z, primer, biomes);
        biomes = this.world.func_72959_q().func_76933_b(biomes, x * 16, z * 16, 16, 16);
        this.replaceBlocksForBiome(x, z, primer, biomes);
        if (this.world.func_72912_H().func_76089_r() && TAConfig.generateSpires.getValue()) {
            this.spireGenerator.func_186125_a(this.world, x, z, primer);
        }
        final Chunk chunk = new Chunk(this.world, primer, x, z);
        for (int i = 0; i < chunk.func_76605_m().length; ++i) {
            chunk.func_76605_m()[i] = (byte)Biome.func_185362_a(biomes[i]);
        }
        chunk.func_76603_b();
        return chunk;
    }
    
    public void func_185931_b(final int x, final int z) {
        BlockFalling.field_149832_M = true;
        final BlockPos pos = new BlockPos(x * 16, 0, z * 16);
        final Biome biome = this.world.func_180494_b(pos.func_177982_a(16, 0, 16));
        this.rand.setSeed(this.world.func_72905_C());
        final long xSeed = this.rand.nextLong() + 1L;
        final long zSeed = this.rand.nextLong() + 1L;
        this.rand.setSeed(x * xSeed + z * zSeed ^ this.world.func_72905_C());
        ForgeEventFactory.onChunkPopulate(true, (IChunkGenerator)this, this.world, this.rand, x, z, false);
        if (this.world.func_72912_H().func_76089_r() && TAConfig.generateSpires.getValue()) {
            this.spireGenerator.func_175794_a(this.world, this.rand, new ChunkPos(x, z));
            this.world.func_72964_e(x, z).func_76613_n();
        }
        biome.func_180624_a(this.world, this.rand, pos);
        ForgeEventFactory.onChunkPopulate(false, (IChunkGenerator)this, this.world, this.rand, x, z, false);
        BlockFalling.field_149832_M = false;
    }
    
    public boolean func_185933_a(final Chunk chunkIn, final int x, final int z) {
        return false;
    }
    
    public BlockPos func_180513_a(final World worldIn, final String structureName, final BlockPos position, final boolean findUnexplored) {
        if (this.world.func_72912_H().func_76089_r() && TAConfig.generateSpires.getValue() && this.spireGenerator.func_143025_a().equals(structureName)) {
            return this.spireGenerator.func_180706_b(worldIn, position, findUnexplored);
        }
        return null;
    }
    
    public List<Biome.SpawnListEntry> func_177458_a(final EnumCreatureType creatureType, final BlockPos pos) {
        if (this.world.func_72912_H().func_76089_r() && TAConfig.generateSpires.getValue() && this.spireGenerator.func_175795_b(pos)) {
            return this.spireGenerator.getSpawnableCreatures(creatureType, pos);
        }
        return this.world.func_180494_b(pos).func_76747_a(creatureType);
    }
    
    public boolean func_193414_a(final World worldIn, final String structureName, final BlockPos pos) {
        return this.world.func_72912_H().func_76089_r() && TAConfig.generateSpires.getValue() && this.spireGenerator != null && this.spireGenerator.func_143025_a().equals(structureName) && this.spireGenerator.func_175795_b(pos);
    }
    
    public void func_180514_a(final Chunk chunkIn, final int x, final int z) {
        if (this.world.func_72912_H().func_76089_r() && TAConfig.generateSpires.getValue()) {
            this.spireGenerator.func_186125_a(this.world, x, z, (ChunkPrimer)null);
        }
    }
    
    @Nullable
    public MapGenEldritchSpire.Start getSpireStart(final BlockPos pos) {
        return (MapGenEldritchSpire.Start)this.spireGenerator.func_175797_c(pos);
    }
}
