// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.world;

import java.util.Iterator;
import net.minecraft.world.biome.Biome;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockSand;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import java.util.function.Function;
import net.minecraft.block.Block;
import java.util.HashMap;

public final class BiomeTerrainBlocks
{
    private static final TerrainBlocks NULL_ENTRY;
    private static HashMap<String, TerrainBlocks> terrain;
    private static HashMap<Block, Function<IBlockState, IBlockState>> blockReplacements;
    
    private BiomeTerrainBlocks() {
    }
    
    public static void init() {
        BiomeTerrainBlocks.blockReplacements.put((Block)Blocks.field_150354_m, state -> {
            if (state.func_177229_b((IProperty)BlockSand.field_176504_a) == BlockSand.EnumType.RED_SAND) {
                return Blocks.field_180395_cM.func_176223_P();
            }
            else {
                return Blocks.field_150322_A.func_176223_P();
            }
        });
        BiomeTerrainBlocks.blockReplacements.put(Blocks.field_150351_n, state -> Blocks.field_150347_e.func_176223_P());
        Biome.field_185377_q.forEach(biome -> registerBiomeOverride(biome, biome.field_76752_A, biome.field_76753_B));
    }
    
    private static IBlockState handleReplacements(final IBlockState in) {
        if (BiomeTerrainBlocks.blockReplacements.containsKey(in.func_177230_c())) {
            return BiomeTerrainBlocks.blockReplacements.get(in.func_177230_c()).apply(in);
        }
        return in;
    }
    
    public static void registerBiomeOverride(final Biome biome, IBlockState top, IBlockState filler) {
        top = handleReplacements(top);
        filler = handleReplacements(filler);
        BiomeTerrainBlocks.terrain.put(biome.getRegistryName().toString(), new TerrainBlocks(top, filler));
    }
    
    public static TerrainBlocks getTerrainBlocksForBiome(final Biome biome) {
        return BiomeTerrainBlocks.terrain.getOrDefault(biome.getRegistryName().toString(), BiomeTerrainBlocks.NULL_ENTRY);
    }
    
    private static void updateReplacements() {
        for (final TerrainBlocks blocks : BiomeTerrainBlocks.terrain.values()) {
            boolean noMoreReplacements = true;
            do {
                noMoreReplacements = true;
                final IBlockState newTop = handleReplacements(blocks.top);
                if (newTop != blocks.top) {
                    blocks.top = newTop;
                    noMoreReplacements = false;
                }
                final IBlockState newFiller = handleReplacements(blocks.filler);
                if (newTop != blocks.filler) {
                    blocks.filler = newFiller;
                    noMoreReplacements = false;
                }
            } while (!noMoreReplacements);
        }
    }
    
    public static void registerBlockReplacement(final Block toReplace, final Function<IBlockState, IBlockState> replacer) {
        BiomeTerrainBlocks.blockReplacements.put(toReplace, replacer);
        updateReplacements();
    }
    
    static {
        NULL_ENTRY = new TerrainBlocks(Blocks.field_150349_c.func_176223_P(), Blocks.field_150346_d.func_176223_P());
        BiomeTerrainBlocks.terrain = new HashMap<String, TerrainBlocks>();
        BiomeTerrainBlocks.blockReplacements = new HashMap<Block, Function<IBlockState, IBlockState>>();
    }
    
    public static class TerrainBlocks
    {
        private IBlockState top;
        private IBlockState filler;
        
        public TerrainBlocks(final IBlockState t, final IBlockState f) {
            this.top = t;
            this.filler = f;
        }
        
        public IBlockState getTopState() {
            return this.top;
        }
        
        public IBlockState getFillerState() {
            return this.filler;
        }
    }
}
