// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.api.biome;

import net.minecraft.world.biome.Biome;
import net.minecraft.util.ResourceLocation;
import biomesoplenty.api.enums.BOPClimates;
import java.util.Map;
import biomesoplenty.api.generation.IGenerationManager;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.generation.GeneratorStage;
import biomesoplenty.api.config.IConfigObj;
import biomesoplenty.api.config.IBOPWorldSettings;

public interface IExtendedBiome
{
    void applySettings(final IBOPWorldSettings p0);
    
    void configure(final IConfigObj p0);
    
    BiomeOwner getBiomeOwner();
    
    void addGenerator(final String p0, final GeneratorStage p1, final IGenerator p2);
    
    IGenerationManager getGenerationManager();
    
    Map<BOPClimates, Integer> getWeightMap();
    
    void clearWeights();
    
    void addWeight(final BOPClimates p0, final int p1);
    
    ResourceLocation getBeachLocation();
    
    Biome getBaseBiome();
    
    ResourceLocation getResourceLocation();
}
