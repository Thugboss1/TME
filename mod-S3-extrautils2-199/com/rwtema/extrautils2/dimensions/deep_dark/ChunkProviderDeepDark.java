// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.dimensions.deep_dark;

import net.minecraftforge.common.MinecraftForge;
import net.minecraft.entity.EnumCreatureType;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.world.gen.feature.WorldGenDungeons;
import net.minecraft.world.gen.structure.MapGenVillage;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.BlockFalling;
import javax.annotation.Nonnull;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import com.rwtema.extrautils2.utils.helpers.BlockStates;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.chunk.Chunk;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.eventhandler.Event;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.world.gen.MapGenRavine;
import net.minecraftforge.event.terraingen.TerrainGen;
import net.minecraftforge.event.terraingen.InitMapGenEvent;
import net.minecraft.world.gen.MapGenCaves;
import net.minecraft.world.gen.structure.MapGenMineshaft;
import net.minecraft.world.gen.structure.MapGenScatteredFeature;
import com.google.common.collect.Lists;
import net.minecraft.world.gen.feature.WorldGenLakes;
import net.minecraft.world.biome.Biome;
import java.util.Random;
import net.minecraft.world.gen.MapGenBase;
import net.minecraft.world.gen.structure.MapGenStructure;
import java.util.List;
import net.minecraft.world.World;
import net.minecraftforge.event.terraingen.OreGenEvent;
import com.google.common.collect.ImmutableSet;
import com.rwtema.extrautils2.compatibility.ChunkGeneratorCompat;

public class ChunkProviderDeepDark implements ChunkGeneratorCompat
{
    public static final int FLOOR_HEIGHT = 62;
    public static final int CEILING_HEIGHT = 120;
    static ImmutableSet<OreGenEvent.GenerateMinable.EventType> bannedOres;
    private final World world;
    private final List<MapGenStructure> structureGenerators;
    private final List<MapGenBase> generators;
    int seedOffset;
    Random random;
    GenStates[] nextState;
    Biome[] biomes;
    private WorldGenLakes waterLakeGenerator;
    private WorldGenLakes lavaLakeGenerator;
    
    public ChunkProviderDeepDark(final World worldIn, final long seed) {
        this.structureGenerators = Lists.newArrayList();
        this.generators = Lists.newArrayList();
        this.seedOffset = 0;
        this.random = new Random();
        this.biomes = null;
        final int length = GenStates.values().length;
        this.nextState = new GenStates[length - 1];
        System.arraycopy(GenStates.values(), 1, this.nextState, 0, length - 1);
        this.world = worldIn;
        this.structureGenerators.add((MapGenStructure)new MapGenScatteredFeature());
        this.structureGenerators.add((MapGenStructure)new MapGenMineshaft());
        this.generators.add(TerrainGen.getModdedMapGen((MapGenBase)new MapGenCaves(), InitMapGenEvent.EventType.CAVE));
        this.generators.add(TerrainGen.getModdedMapGen((MapGenBase)new MapGenRavine(), InitMapGenEvent.EventType.RAVINE));
        this.waterLakeGenerator = new WorldGenLakes((Block)Blocks.field_150355_j);
        this.lavaLakeGenerator = new WorldGenLakes((Block)Blocks.field_150353_l);
    }
    
    @SubscribeEvent
    public static void preventOres(final OreGenEvent.GenerateMinable event) {
        final OreGenEvent.GenerateMinable.EventType type = event.getType();
        if (ChunkProviderDeepDark.bannedOres.contains((Object)type) && event.getWorld().field_73011_w.func_186058_p() == XU2Entries.deep_dark.value) {
            event.setResult(Event.Result.DENY);
        }
    }
    
    @Nonnull
    public Chunk func_185932_a(final int x, final int z) {
        final ChunkPrimer chunkprimer = new ChunkPrimer();
        this.random.setSeed(this.world.func_72905_C() + (x >> 2) * 65535 + (z >> 2));
        final int spire_x = (x >> 2) * 64 + (8 + this.random.nextInt(48)) - x * 16;
        final int spire_z = (z >> 2) * 64 + (8 + this.random.nextInt(48)) - z * 16;
        this.random.setSeed(x * 341873128712L + z * 132897987541L);
        final GenStates[] values = GenStates.values();
        for (int dx = 0; dx < 16; ++dx) {
            for (int dz = 0; dz < 16; ++dz) {
                final int rs = (spire_x - dx) * (spire_x - dx) + (spire_z - dz) * (spire_z - dz);
                final double spire_dist = (rs < 256) ? Math.sqrt(rs) : Double.MAX_VALUE;
                GenStates curState = GenStates.FLOOR_BEDROCK;
                for (int dy = 0; dy < 256; ++dy) {
                    IBlockState state = curState.state;
                    if (curState == GenStates.AIR && rs < 256) {
                        final int m = Math.min(dy - 62, 120 - dy);
                        double t = spire_dist;
                        if (m < 9) {
                            t -= Math.sqrt(9 - m);
                        }
                        if (t <= 4.0 || (t <= 5.0 && this.random.nextBoolean())) {
                            state = BlockStates.COBBLESTONE;
                        }
                    }
                    if (dy >= 253) {
                        state = BlockStates.BEDROCK;
                    }
                    chunkprimer.func_177855_a(dx, dy, dz, state);
                    boolean advance = false;
                    switch (curState) {
                        case FLOOR_BEDROCK: {
                            advance = (dy > 2 || (dy > 0 && this.random.nextBoolean()));
                            break;
                        }
                        case GROUND: {
                            advance = (dy >= 64 || (dy >= 62 && this.random.nextInt(4) != 0));
                            break;
                        }
                        case AIR: {
                            advance = (dy >= 90 && (dy >= 120 || this.random.nextInt(1 + 2 * (120 - dy) * (120 - dy)) == 0));
                            break;
                        }
                        case CEILING: {
                            advance = (dy >= 120 && this.random.nextInt(40) == 0);
                            break;
                        }
                        case CEILING_STONE: {
                            advance = (dy >= 253);
                            break;
                        }
                        case CEILING_BEDROCK: {
                            advance = false;
                            break;
                        }
                        default: {
                            throw new RuntimeException("Invalid State " + curState);
                        }
                    }
                    if (advance) {
                        curState = values[curState.ordinal() + 1];
                    }
                }
            }
        }
        for (final MapGenBase generator : this.generators) {
            generator.func_186125_a(this.world, x, z, chunkprimer);
        }
        for (final MapGenBase mapgenbase : this.structureGenerators) {
            mapgenbase.func_186125_a(this.world, x, z, chunkprimer);
        }
        for (int dx = 0; dx < 16; ++dx) {
            for (int dz = 0; dz < 16; ++dz) {
                for (int dy2 = 62; dy2 < 65; ++dy2) {
                    if (chunkprimer.func_177856_a(dx, dy2, dz) == BlockStates.STONE) {
                        chunkprimer.func_177855_a(dx, dy2, dz, BlockStates.COBBLESTONE);
                    }
                }
            }
        }
        final Chunk chunk = new Chunk(this.world, chunkprimer, x, z);
        this.biomes = this.world.func_72959_q().func_76937_a(this.biomes, x * 16, z * 16, 16, 16);
        final byte[] biomeIDs = chunk.func_76605_m();
        for (int l = 0; l < biomeIDs.length; ++l) {
            biomeIDs[l] = (byte)Biome.func_185362_a(this.biomes[l]);
        }
        chunk.func_76603_b();
        return chunk;
    }
    
    public void func_185931_b(final int x, final int z) {
        BlockFalling.field_149832_M = true;
        final int i = x * 16;
        final int j = z * 16;
        final BlockPos blockpos = new BlockPos(i, 0, j);
        final Biome biome = this.world.getBiomeForCoordsBody(new BlockPos(i + 16, 0, j + 16));
        boolean flag = false;
        this.random.setSeed(this.world.func_72905_C());
        final long k = this.random.nextLong() / 2L * 2L + 1L;
        final long l = this.random.nextLong() / 2L * 2L + 1L;
        this.random.setSeed(x * k + z * l ^ this.world.func_72905_C());
        final ChunkPos chunkpos = new ChunkPos(x, z);
        ForgeEventFactory.onChunkPopulate(true, (IChunkGenerator)this, this.world, this.random, x, z, false);
        biome.func_180624_a(this.world, this.random, new BlockPos(i, 0, j));
        for (final MapGenStructure mapgenstructure : this.structureGenerators) {
            final boolean flag2 = mapgenstructure.func_175794_a(this.world, this.random, chunkpos);
            if (mapgenstructure instanceof MapGenVillage) {
                flag |= flag2;
            }
        }
        if (this.waterLakeGenerator != null && !flag && this.random.nextInt(4) == 0) {
            this.waterLakeGenerator.func_180709_b(this.world, this.random, blockpos.func_177982_a(this.random.nextInt(16) + 8, this.random.nextInt(256), this.random.nextInt(16) + 8));
        }
        if (this.lavaLakeGenerator != null && !flag && this.random.nextInt(8) == 0) {
            final BlockPos blockpos2 = blockpos.func_177982_a(this.random.nextInt(16) + 8, this.random.nextInt(this.random.nextInt(248) + 8), this.random.nextInt(16) + 8);
            if (blockpos2.func_177956_o() < this.world.func_181545_F() || this.random.nextInt(10) == 0) {
                this.lavaLakeGenerator.func_180709_b(this.world, this.random, blockpos2);
            }
        }
        for (int i2 = 0; i2 < 8; ++i2) {
            new WorldGenDungeons().func_180709_b(this.world, this.random, blockpos.func_177982_a(this.random.nextInt(16) + 8, this.random.nextInt(256), this.random.nextInt(16) + 8));
        }
        if (this.seedOffset != 0) {
            return;
        }
        this.seedOffset = 1;
        biome.func_180624_a(this.world, this.random, blockpos);
        ForgeEventFactory.onChunkPopulate(false, (IChunkGenerator)this, this.world, this.random, x, z, flag);
        BlockFalling.field_149832_M = false;
        GameRegistry.generateWorld(x, z, this.world, (IChunkGenerator)this, this.world.func_72863_F());
        this.seedOffset = 0;
    }
    
    public boolean func_185933_a(@Nonnull final Chunk chunkIn, final int x, final int z) {
        return false;
    }
    
    @Nonnull
    public List<Biome.SpawnListEntry> func_177458_a(@Nonnull final EnumCreatureType creatureType, @Nonnull final BlockPos pos) {
        final Biome biome = this.world.getBiomeForCoordsBody(pos);
        return biome.func_76747_a(creatureType);
    }
    
    public void func_180514_a(@Nonnull final Chunk chunkIn, final int x, final int z) {
        for (final MapGenStructure mapgenstructure : this.structureGenerators) {
            mapgenstructure.func_186125_a(this.world, x, z, (ChunkPrimer)null);
        }
    }
    
    static {
        ChunkProviderDeepDark.bannedOres = (ImmutableSet<OreGenEvent.GenerateMinable.EventType>)ImmutableSet.of((Object)OreGenEvent.GenerateMinable.EventType.DIRT, (Object)OreGenEvent.GenerateMinable.EventType.GRAVEL, (Object)OreGenEvent.GenerateMinable.EventType.ANDESITE, (Object)OreGenEvent.GenerateMinable.EventType.DIORITE, (Object)OreGenEvent.GenerateMinable.EventType.GRANITE);
        MinecraftForge.ORE_GEN_BUS.register((Object)ChunkProviderDeepDark.class);
    }
    
    enum GenStates
    {
        FLOOR_BEDROCK(BlockStates.BEDROCK), 
        GROUND(BlockStates.STONE), 
        AIR(BlockStates.AIR), 
        CEILING(BlockStates.COBBLESTONE), 
        CEILING_STONE(BlockStates.STONE), 
        CEILING_BEDROCK(BlockStates.BEDROCK);
        
        final IBlockState state;
        
        private GenStates(final IBlockState state) {
            this.state = state;
        }
    }
}
