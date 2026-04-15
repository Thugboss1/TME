// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world;

import net.minecraft.world.gen.layer.GenLayerVoronoiZoom;
import biomesoplenty.common.world.layer.GenLayerRiverMixBOP;
import net.minecraft.world.gen.layer.GenLayerRiver;
import net.minecraft.world.gen.layer.GenLayerSmooth;
import biomesoplenty.common.world.layer.GenLayerShoreBOP;
import net.minecraft.world.gen.layer.GenLayerRiverInit;
import net.minecraft.world.gen.layer.GenLayerDeepOcean;
import biomesoplenty.common.world.layer.GenLayerLargeIsland;
import net.minecraft.world.gen.layer.GenLayerAddMushroomIsland;
import biomesoplenty.common.world.layer.GenLayerSubBiomesBOP;
import biomesoplenty.common.world.layer.GenLayerBiomeEdgeBOP;
import biomesoplenty.common.world.layer.GenLayerBiomeIslands;
import biomesoplenty.common.world.layer.GenLayerBiomeBOP;
import biomesoplenty.common.world.layer.GenLayerRainfallRandom;
import biomesoplenty.common.world.layer.GenLayerRainfallNoise;
import biomesoplenty.common.world.layer.GenLayerTemperatureRandom;
import biomesoplenty.common.world.layer.GenLayerTemperatureNoise;
import biomesoplenty.common.world.layer.GenLayerTemperatureLatitude;
import biomesoplenty.common.world.layer.GenLayerClimate;
import net.minecraft.world.gen.layer.GenLayerRemoveTooMuchOcean;
import net.minecraft.world.gen.layer.GenLayerIsland;
import biomesoplenty.common.world.layer.GenLayerRaggedEdges;
import net.minecraft.world.gen.layer.GenLayerZoom;
import net.minecraft.world.gen.layer.GenLayerFuzzyZoom;
import biomesoplenty.common.world.layer.GenLayerIslandBOP;
import net.minecraft.world.World;
import net.minecraft.world.gen.layer.GenLayer;
import biomesoplenty.api.biome.IExtendedBiome;
import java.util.Iterator;
import biomesoplenty.api.generation.Generators;
import biomesoplenty.api.config.IBOPWorldSettings;
import biomesoplenty.api.biome.BOPBiomes;
import net.minecraft.world.biome.Biome;
import biomesoplenty.common.util.biome.BiomeUtils;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeProvider;

public class BiomeProviderBOP extends BiomeProvider
{
    public BiomeProviderBOP(final long seed, final WorldType worldType, final String chunkProviderSettings) {
        if (!(worldType instanceof WorldTypeBOP)) {
            throw new RuntimeException("WorldChunkManagerBOP requires a world of type WorldTypeBOP");
        }
        System.out.println("settings for world: " + chunkProviderSettings);
        final BOPWorldSettings settings = new BOPWorldSettings(chunkProviderSettings);
        for (final Biome biome : BiomeUtils.getRegisteredBiomes()) {
            if (biome == null) {
                continue;
            }
            final IExtendedBiome extBiome = BOPBiomes.REG_INSTANCE.getExtendedBiome(biome);
            if (extBiome == null) {
                continue;
            }
            extBiome.applySettings(settings);
        }
        GenLayer[] agenlayer = setupBOPGenLayers(seed, settings);
        agenlayer = this.getModdedBiomeGenerators(worldType, seed, agenlayer);
        this.field_76944_d = (Generators.biomeGenLayer = agenlayer[0]);
        this.field_76945_e = (Generators.biomeIndexLayer = agenlayer[1]);
    }
    
    public BiomeProviderBOP(final World world) {
        this(world.func_72905_C(), world.func_72912_H().func_76067_t(), world.func_72912_H().func_82571_y());
    }
    
    public static GenLayer initialLandAndSeaLayer(final BOPWorldSettings.LandMassScheme scheme) {
        System.out.println("Setting up landmass " + scheme.name());
        GenLayer stack = null;
        switch (scheme) {
            case CONTINENTS: {
                stack = new GenLayerIslandBOP(1L, 4);
                stack = (GenLayer)new GenLayerFuzzyZoom(2000L, stack);
                stack = (GenLayer)new GenLayerZoom(2001L, stack);
                stack = new GenLayerIslandBOP(3L, 12, stack);
                stack = (GenLayer)new GenLayerZoom(2002L, stack);
                stack = new GenLayerRaggedEdges(4L, stack);
                break;
            }
            case ARCHIPELAGO: {
                stack = new GenLayerIslandBOP(1L, 5);
                break;
            }
            default: {
                stack = (GenLayer)new GenLayerIsland(1L);
                stack = (GenLayer)new GenLayerFuzzyZoom(2000L, stack);
                stack = new GenLayerRaggedEdges(1L, stack);
                stack = (GenLayer)new GenLayerZoom(2001L, stack);
                stack = new GenLayerRaggedEdges(2L, stack);
                stack = new GenLayerRaggedEdges(50L, stack);
                stack = new GenLayerRaggedEdges(70L, stack);
                stack = (GenLayer)new GenLayerRemoveTooMuchOcean(2L, stack);
                stack = new GenLayerRaggedEdges(3L, stack);
                stack = (GenLayer)new GenLayerZoom(2002L, stack);
                stack = (GenLayer)new GenLayerZoom(2003L, stack);
                stack = new GenLayerRaggedEdges(4L, stack);
                break;
            }
        }
        return stack;
    }
    
    public static GenLayerClimate climateLayer(final BOPWorldSettings settings, final long worldSeed) {
        GenLayer temperature = null;
        switch (settings.tempScheme) {
            default: {
                temperature = new GenLayerTemperatureLatitude(2L, 16.0, worldSeed);
                break;
            }
            case SMALL_ZONES: {
                temperature = new GenLayerTemperatureNoise(3L, worldSeed, 0.14);
                break;
            }
            case MEDIUM_ZONES: {
                temperature = new GenLayerTemperatureNoise(4L, worldSeed, 0.08);
                break;
            }
            case LARGE_ZONES: {
                temperature = new GenLayerTemperatureNoise(5L, worldSeed, 0.04);
                break;
            }
            case RANDOM: {
                temperature = new GenLayerTemperatureRandom(6L);
                break;
            }
        }
        GenLayer rainfall = null;
        switch (settings.rainScheme) {
            case SMALL_ZONES: {
                rainfall = new GenLayerRainfallNoise(7L, worldSeed, 0.14);
                break;
            }
            default: {
                rainfall = new GenLayerRainfallNoise(8L, worldSeed, 0.08);
                break;
            }
            case LARGE_ZONES: {
                rainfall = new GenLayerRainfallNoise(9L, worldSeed, 0.04);
                break;
            }
            case RANDOM: {
                rainfall = new GenLayerRainfallRandom(10L);
                break;
            }
        }
        final GenLayerClimate climate = new GenLayerClimate(103L, temperature, rainfall);
        return climate;
    }
    
    public static GenLayer allocateBiomes(final long worldSeed, final BOPWorldSettings settings, final GenLayer mainBranch, GenLayer subBiomesInit, final GenLayerClimate climateLayer) {
        GenLayer biomesLayer = new GenLayerBiomeBOP(200L, mainBranch, climateLayer, settings);
        biomesLayer = (GenLayer)new GenLayerZoom(1000L, biomesLayer);
        subBiomesInit = (GenLayer)new GenLayerZoom(1000L, subBiomesInit);
        GenLayer climateLayerZoomed = (GenLayer)new GenLayerZoom(1000L, (GenLayer)climateLayer);
        switch (settings.landScheme) {
            case ARCHIPELAGO: {
                biomesLayer = new GenLayerBiomeIslands(15L, biomesLayer, climateLayerZoomed, 4);
                break;
            }
            case CONTINENTS: {
                biomesLayer = new GenLayerBiomeIslands(15L, biomesLayer, climateLayerZoomed, 60);
                break;
            }
        }
        biomesLayer = (GenLayer)new GenLayerZoom(1000L, biomesLayer);
        subBiomesInit = (GenLayer)new GenLayerZoom(1000L, subBiomesInit);
        climateLayerZoomed = (GenLayer)new GenLayerZoom(1000L, climateLayerZoomed);
        biomesLayer = new GenLayerBiomeEdgeBOP(1000L, biomesLayer);
        biomesLayer = new GenLayerSubBiomesBOP(1000L, biomesLayer, subBiomesInit);
        switch (settings.landScheme) {
            case ARCHIPELAGO: {
                biomesLayer = new GenLayerBiomeIslands(15L, biomesLayer, climateLayerZoomed, 8);
                break;
            }
            case CONTINENTS: {
                biomesLayer = new GenLayerBiomeIslands(15L, biomesLayer, climateLayerZoomed, 60);
                break;
            }
            default: {
                biomesLayer = new GenLayerBiomeIslands(15L, biomesLayer, climateLayerZoomed, 12);
                break;
            }
        }
        return biomesLayer;
    }
    
    public static GenLayer[] setupBOPGenLayers(final long worldSeed, final BOPWorldSettings settings) {
        final int biomeSize = settings.biomeSize.getValue();
        final int riverSize = 4;
        GenLayer mainBranch = initialLandAndSeaLayer(settings.landScheme);
        mainBranch = (GenLayer)new GenLayerAddMushroomIsland(5L, mainBranch);
        mainBranch = new GenLayerLargeIsland(5L, mainBranch);
        mainBranch = (GenLayer)new GenLayerDeepOcean(4L, mainBranch);
        final GenLayer riversAndSubBiomesInit = (GenLayer)new GenLayerRiverInit(100L, mainBranch);
        final GenLayerClimate climateLayer = climateLayer(settings, worldSeed);
        mainBranch = allocateBiomes(worldSeed, settings, mainBranch, riversAndSubBiomesInit, climateLayer);
        for (int i = 0; i < biomeSize; ++i) {
            mainBranch = (GenLayer)new GenLayerZoom((long)(1000 + i), mainBranch);
            if (i == 0) {
                mainBranch = new GenLayerRaggedEdges(3L, mainBranch);
            }
            if (i == 1 || biomeSize == 1) {
                mainBranch = new GenLayerShoreBOP(1000L, mainBranch);
            }
        }
        mainBranch = (GenLayer)new GenLayerSmooth(1000L, mainBranch);
        GenLayer riversBranch = GenLayerZoom.func_75915_a(1000L, riversAndSubBiomesInit, 2);
        riversBranch = GenLayerZoom.func_75915_a(1000L, riversBranch, riverSize);
        riversBranch = (GenLayer)new GenLayerRiver(1L, riversBranch);
        riversBranch = (GenLayer)new GenLayerSmooth(1000L, riversBranch);
        final GenLayer riverMixFinal = new GenLayerRiverMixBOP(100L, mainBranch, riversBranch);
        final GenLayer biomesFinal = (GenLayer)new GenLayerVoronoiZoom(10L, riverMixFinal);
        riverMixFinal.func_75905_a(worldSeed);
        biomesFinal.func_75905_a(worldSeed);
        return new GenLayer[] { riverMixFinal, biomesFinal, riverMixFinal };
    }
}
