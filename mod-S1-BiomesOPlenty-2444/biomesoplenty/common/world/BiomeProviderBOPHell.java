// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world;

import net.minecraft.world.gen.layer.GenLayerVoronoiZoom;
import net.minecraft.world.gen.layer.GenLayerSmooth;
import biomesoplenty.common.world.layer.GenLayerRaggedEdges;
import net.minecraft.world.gen.layer.GenLayerRiverInit;
import biomesoplenty.common.world.layer.GenLayerIslandBOP;
import biomesoplenty.common.world.layer.GenLayerSubBiomesBOPHell;
import net.minecraft.world.gen.layer.GenLayerZoom;
import biomesoplenty.common.world.layer.GenLayerBiomeBOPHell;
import net.minecraft.world.World;
import net.minecraft.crash.CrashReportCategory;
import net.minecraft.util.ReportedException;
import net.minecraft.crash.CrashReport;
import net.minecraft.init.Biomes;
import net.minecraft.world.gen.layer.IntCache;
import net.minecraft.world.biome.Biome;
import net.minecraft.world.gen.layer.GenLayer;
import net.minecraft.world.WorldType;
import net.minecraft.world.biome.BiomeProvider;

public class BiomeProviderBOPHell extends BiomeProvider
{
    public BiomeProviderBOPHell(final long seed, final WorldType worldType, final String chunkProviderSettings) {
        System.out.println("settings for hell world: " + chunkProviderSettings);
        final BOPWorldSettings settings = new BOPWorldSettings(chunkProviderSettings);
        final GenLayer[] genlayers = setupBOPGenLayers(seed, settings);
        this.field_76944_d = genlayers[0];
        this.field_76945_e = genlayers[1];
    }
    
    public Biome[] func_76937_a(Biome[] biomes, final int x, final int z, final int width, final int height) {
        IntCache.func_76446_a();
        if (biomes == null || biomes.length < width * height) {
            biomes = new Biome[width * height];
        }
        final int[] aint = this.field_76944_d.func_75904_a(x, z, width, height);
        try {
            for (int i = 0; i < width * height; ++i) {
                biomes[i] = Biome.func_180276_a(aint[i], Biomes.field_76778_j);
            }
            return biomes;
        }
        catch (final Throwable throwable) {
            final CrashReport crashreport = CrashReport.func_85055_a(throwable, "Invalid Biome id");
            final CrashReportCategory crashreportcategory = crashreport.func_85058_a("RawBiomeBlock");
            crashreportcategory.func_71507_a("biomes[] size", (Object)biomes.length);
            crashreportcategory.func_71507_a("x", (Object)x);
            crashreportcategory.func_71507_a("z", (Object)z);
            crashreportcategory.func_71507_a("w", (Object)width);
            crashreportcategory.func_71507_a("h", (Object)height);
            throw new ReportedException(crashreport);
        }
    }
    
    public BiomeProviderBOPHell(final World world) {
        this(world.func_72905_C(), world.func_72912_H().func_76067_t(), world.func_72912_H().func_82571_y());
    }
    
    public static GenLayer allocateBiomes(final long worldSeed, final BOPWorldSettings settings, GenLayer subBiomesInit) {
        GenLayer biomesLayer = new GenLayerBiomeBOPHell(200L, settings);
        biomesLayer = (GenLayer)new GenLayerZoom(1000L, biomesLayer);
        subBiomesInit = (GenLayer)new GenLayerZoom(1000L, subBiomesInit);
        biomesLayer = (GenLayer)new GenLayerZoom(1000L, biomesLayer);
        subBiomesInit = (GenLayer)new GenLayerZoom(1000L, subBiomesInit);
        biomesLayer = new GenLayerSubBiomesBOPHell(1000L, biomesLayer, subBiomesInit);
        return biomesLayer;
    }
    
    public static GenLayer[] setupBOPGenLayers(final long worldSeed, final BOPWorldSettings settings) {
        final int biomeSize = 3;
        GenLayer mainBranch = new GenLayerIslandBOP(1L, 1);
        final GenLayer riversAndSubBiomesInit = (GenLayer)new GenLayerRiverInit(100L, mainBranch);
        mainBranch = allocateBiomes(worldSeed, settings, riversAndSubBiomesInit);
        for (int i = 0; i < biomeSize; ++i) {
            mainBranch = (GenLayer)new GenLayerZoom((long)(1000 + i), mainBranch);
            if (i == 0) {
                mainBranch = new GenLayerRaggedEdges(3L, mainBranch);
            }
        }
        mainBranch = (GenLayer)new GenLayerSmooth(1000L, mainBranch);
        final GenLayer biomesFinal = (GenLayer)new GenLayerVoronoiZoom(10L, mainBranch);
        mainBranch.func_75905_a(worldSeed);
        biomesFinal.func_75905_a(worldSeed);
        return new GenLayer[] { mainBranch, biomesFinal };
    }
}
