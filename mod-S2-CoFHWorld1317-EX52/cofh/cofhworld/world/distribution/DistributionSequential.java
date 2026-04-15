// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.distribution;

import net.minecraft.world.World;
import java.util.Random;
import cofh.cofhworld.data.biome.BiomeInfoSet;
import cofh.cofhworld.data.biome.BiomeInfo;
import java.util.List;
import cofh.cofhworld.world.IConfigurableFeatureGenerator;

public class DistributionSequential extends Distribution
{
    private final IConfigurableFeatureGenerator[] features;
    
    public DistributionSequential(final String name, final List<IConfigurableFeatureGenerator> features, final boolean regen) {
        super(name, regen);
        this.features = features.toArray(new IConfigurableFeatureGenerator[features.size()]);
    }
    
    @Override
    public Distribution setBiomeRestriction(final IConfigurableFeatureGenerator.GenRestriction restriction) {
        super.setBiomeRestriction(restriction);
        for (final IConfigurableFeatureGenerator feature : this.features) {
            feature.setBiomeRestriction(restriction);
        }
        return this;
    }
    
    @Override
    public Distribution setDimensionRestriction(final IConfigurableFeatureGenerator.GenRestriction restriction) {
        super.setDimensionRestriction(restriction);
        for (final IConfigurableFeatureGenerator feature : this.features) {
            feature.setDimensionRestriction(restriction);
        }
        return this;
    }
    
    @Override
    public Distribution addBiome(final BiomeInfo biome) {
        super.addBiome(biome);
        for (final IConfigurableFeatureGenerator feature : this.features) {
            feature.addBiome(biome);
        }
        return this;
    }
    
    @Override
    public Distribution addBiomes(final BiomeInfoSet biomes) {
        super.addBiomes(biomes);
        for (final IConfigurableFeatureGenerator feature : this.features) {
            feature.addBiomes(biomes);
        }
        return this;
    }
    
    @Override
    public Distribution setWithVillage(final boolean inVillage) {
        super.setWithVillage(inVillage);
        for (final IConfigurableFeatureGenerator feature : this.features) {
            feature.setWithVillage(inVillage);
        }
        return this;
    }
    
    @Override
    public boolean generateFeature(final Random random, final int blockX, final int blockZ, final World world) {
        boolean r = false;
        for (final IConfigurableFeatureGenerator feature : this.features) {
            r |= feature.generateFeature(random, blockX, blockZ, world);
        }
        return false;
    }
}
