// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.world.gen;

import net.minecraft.world.gen.feature.WorldGenMinable;
import com.google.common.base.Predicates;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.World;
import java.util.HashSet;
import net.minecraft.init.Blocks;
import net.minecraft.world.biome.Biome;
import java.util.Set;
import net.minecraft.block.state.IBlockState;
import net.minecraftforge.registries.IForgeRegistryEntry;

public class WorldGenFeatureOre extends IForgeRegistryEntry.Impl<WorldGenFeatureOre> implements IWorldGenFeature<WorldGenFeatureOre>
{
    public int minY;
    public int maxY;
    public int maxClusters;
    public int maxCusterSize;
    public boolean enableBiomeWhitelist;
    public boolean enableDimensionWhitelist;
    public final IBlockState oreState;
    public IBlockState sourceState;
    public final Set<Integer> dimensionWhitelist;
    public final Set<Biome> biomes;
    
    public WorldGenFeatureOre(final IBlockState ore) {
        this.minY = 0;
        this.maxY = 64;
        this.maxClusters = 6;
        this.maxCusterSize = 8;
        this.enableBiomeWhitelist = false;
        this.enableDimensionWhitelist = false;
        this.sourceState = Blocks.field_150348_b.func_176223_P();
        this.dimensionWhitelist = new HashSet<Integer>();
        this.biomes = new HashSet<Biome>();
        this.oreState = ore;
    }
    
    public int getMaxChances(final World world, final ChunkPos chunk, final Random rand) {
        return this.maxClusters;
    }
    
    public int getMinY(final World world, final BlockPos pos, final Random rand) {
        return this.minY;
    }
    
    public int getMaxY(final World world, final BlockPos pos, final Random rand) {
        return this.maxY;
    }
    
    public void generate(final World world, final BlockPos pos, final Random rand) {
        boolean dimMatches = !this.enableDimensionWhitelist;
        if (!dimMatches) {
            dimMatches = this.dimensionWhitelist.contains(world.field_73011_w.getDimension());
        }
        boolean biomeMatches = !this.enableBiomeWhitelist;
        if (!biomeMatches) {
            biomeMatches = this.biomes.contains(world.func_180494_b(pos));
        }
        if (biomeMatches && dimMatches) {
            new WorldGenMinable(this.oreState, this.maxCusterSize, Predicates.equalTo((Object)this.sourceState)).func_180709_b(world, rand, pos);
        }
    }
}
