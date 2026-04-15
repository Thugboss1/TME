// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.dimensions.dream_dimension;

import javax.annotation.Nullable;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.world.gen.IChunkGenerator;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.block.BlockFalling;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.biome.Biome;
import net.minecraft.init.Biomes;
import com.rwtema.extrautils2.utils.helpers.BlockStates;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.gen.NoiseGeneratorPerlin;
import net.minecraft.world.gen.NoiseGeneratorOctaves;
import java.util.Random;
import net.minecraft.world.World;
import com.rwtema.extrautils2.compatibility.ChunkGeneratorCompat;

public class ChunkProviderDream implements ChunkGeneratorCompat
{
    static final int base = 33554431;
    static final int GROUND_HEIGHT = 16;
    private final World world;
    Random rand;
    NoiseGeneratorOctaves depthNoise;
    double[] depthRegion;
    private NoiseGeneratorPerlin surfaceNoise;
    
    public ChunkProviderDream(final World worldObj) {
        this.rand = new Random();
        this.depthNoise = new NoiseGeneratorOctaves(this.rand, 16);
        this.surfaceNoise = new NoiseGeneratorPerlin(this.rand, 4);
        this.world = worldObj;
    }
    
    public boolean getValue(int x, int y) {
        int r = 33554431;
        x %= r;
        y %= r;
        while (r > 0) {
            if (x == 0) {
                return y == 1;
            }
            if (y == 0) {
                return x == r || x == -r;
            }
            r = r - 1 >> 1;
            final int rc = r + 1;
            if (y > 0) {
                if (x < 0) {
                    x = -x - rc;
                }
                else {
                    x -= rc;
                }
                y -= rc;
            }
            else {
                final int x2 = x;
                final int y2 = y;
                if (x < 0) {
                    x = -y2 - rc;
                    y = x2 + rc;
                }
                else {
                    y = -x2 + rc;
                    x = y2 + rc;
                }
            }
        }
        return true;
    }
    
    @Nonnull
    public Chunk func_185932_a(final int chunk_x, final int chunk_z) {
        final ChunkPrimer chunkprimer = new ChunkPrimer();
        this.rand.setSeed(chunk_x * 341873128712L + chunk_z * 132897987541L);
        for (int dx = 0; dx < 16; ++dx) {
            for (int dz = 0; dz < 16; ++dz) {
                final int x = (chunk_x << 4) + dx;
                final int z = (chunk_z << 4) + dz;
                final boolean value = this.getValue(x, z);
                final IBlockState state = value ? BlockStates.RED_SANDSTONE : BlockStates.SANDSTONE;
                for (int y = 0; y <= 16; ++y) {
                    chunkprimer.func_177855_a(dx, y, dz, (y <= 1) ? BlockStates.BEDROCK : state);
                }
            }
        }
        final Chunk chunk = new Chunk(this.world, chunkprimer, chunk_x, chunk_z);
        final byte b = (byte)Biome.func_185362_a(Biomes.field_76769_d);
        final byte[] biomeIDs = chunk.func_76605_m();
        for (int l = 0; l < biomeIDs.length; ++l) {
            biomeIDs[l] = b;
        }
        chunk.func_76603_b();
        return chunk;
    }
    
    public void func_185931_b(final int x, final int z) {
        BlockFalling.field_149832_M = true;
        this.rand.setSeed(this.world.func_72905_C());
        final long k = this.rand.nextLong() / 2L * 2L + 1L;
        final long l = this.rand.nextLong() / 2L * 2L + 1L;
        this.rand.setSeed(x * k + z * l ^ this.world.func_72905_C());
        ForgeEventFactory.onChunkPopulate(true, (IChunkGenerator)this, this.world, this.rand, x, z, false);
        BlockFalling.field_149832_M = false;
    }
    
    public boolean func_185933_a(final Chunk chunkIn, final int x, final int z) {
        return false;
    }
    
    public List<Biome.SpawnListEntry> func_177458_a(final EnumCreatureType creatureType, final BlockPos pos) {
        final Biome biome = this.world.func_180494_b(pos);
        return biome.func_76747_a(creatureType);
    }
    
    @Nullable
    @Override
    public BlockPos getStrongholdGen(final World worldIn, final String structureName, final BlockPos position) {
        return null;
    }
    
    public void func_180514_a(final Chunk chunkIn, final int x, final int z) {
    }
    
    private void generateHeightmap(final int p_185978_1_, final int p_185978_2_, final int p_185978_3_) {
    }
}
