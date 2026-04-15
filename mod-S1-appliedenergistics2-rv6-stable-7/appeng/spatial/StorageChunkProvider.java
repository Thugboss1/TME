// 
// Decompiled by Procyon v0.6.0
// 

package appeng.spatial;

import net.minecraft.block.Block;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import appeng.api.AEApi;
import net.minecraft.world.biome.Biome;
import appeng.core.AppEng;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.World;
import net.minecraft.world.gen.ChunkGeneratorOverworld;

public class StorageChunkProvider extends ChunkGeneratorOverworld
{
    private final World world;
    
    public StorageChunkProvider(final World world, final long i) {
        super(world, i, false, (String)null);
        this.world = world;
    }
    
    public Chunk func_185932_a(final int x, final int z) {
        final Chunk chunk = new Chunk(this.world, x, z);
        final byte[] biomes = chunk.func_76605_m();
        final Biome biome = AppEng.instance().getStorageBiome();
        final byte biomeId = (byte)Biome.func_185362_a(biome);
        for (int k = 0; k < biomes.length; ++k) {
            biomes[k] = biomeId;
        }
        AEApi.instance().definitions().blocks().matrixFrame().maybeBlock().ifPresent(block -> this.fillChunk(chunk, block.func_176223_P()));
        chunk.func_177427_f(false);
        if (!chunk.func_177419_t()) {
            chunk.func_177446_d(true);
            chunk.func_76613_n();
        }
        return chunk;
    }
    
    private void fillChunk(final Chunk chunk, final IBlockState defaultState) {
        for (int cx = 0; cx < 16; ++cx) {
            for (int cz = 0; cz < 16; ++cz) {
                for (int cy = 0; cy < 256; ++cy) {
                    chunk.func_177436_a(new BlockPos(cx, cy, cz), defaultState);
                }
            }
        }
    }
    
    public void func_185931_b(final int par2, final int par3) {
    }
    
    public List func_177458_a(final EnumCreatureType creatureType, final BlockPos pos) {
        return new ArrayList();
    }
    
    public boolean func_185933_a(final Chunk chunkIn, final int x, final int z) {
        return false;
    }
    
    public BlockPos func_180513_a(final World worldIn, final String structureName, final BlockPos position, final boolean p_180513_4_) {
        return null;
    }
    
    public void func_180514_a(final Chunk chunkIn, final int x, final int z) {
    }
}
