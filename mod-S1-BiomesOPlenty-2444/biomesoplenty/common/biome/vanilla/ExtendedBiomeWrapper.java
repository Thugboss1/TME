// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.vanilla;

import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.api.generation.IGenerationManager;
import biomesoplenty.api.biome.BiomeOwner;
import java.util.Iterator;
import biomesoplenty.common.init.ModBiomes;
import biomesoplenty.core.BiomesOPlenty;
import biomesoplenty.api.config.IConfigObj;
import biomesoplenty.api.config.IBOPWorldSettings;
import biomesoplenty.api.block.IBlockPosQuery;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPMushroom;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.util.biome.GeneratorUtils;
import biomesoplenty.api.enums.BOPFlowers;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import biomesoplenty.common.util.block.BlockQuery;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.enums.BOPPlants;
import biomesoplenty.common.world.generator.GeneratorFlora;
import biomesoplenty.api.generation.GeneratorStage;
import biomesoplenty.common.util.biome.BiomeUtils;
import net.minecraft.init.Biomes;
import java.util.HashMap;
import net.minecraft.util.ResourceLocation;
import biomesoplenty.api.enums.BOPClimates;
import java.util.Map;
import biomesoplenty.common.world.GenerationManager;
import net.minecraft.world.biome.Biome;
import biomesoplenty.api.biome.IExtendedBiome;

public class ExtendedBiomeWrapper implements IExtendedBiome
{
    public final Biome biome;
    private GenerationManager generationManager;
    private Map<BOPClimates, Integer> weightMap;
    public ResourceLocation beachBiomeLocation;
    
    public ExtendedBiomeWrapper(final Biome biome) {
        this.generationManager = new GenerationManager();
        this.weightMap = new HashMap<BOPClimates, Integer>();
        this.beachBiomeLocation = BiomeUtils.getLocForBiome(Biomes.field_76787_r);
        this.biome = biome;
        this.addGenerator("roots", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(4.0f)).with(BOPPlants.ROOT).create());
        final IBlockPosQuery suitableStonePosition = BlockQuery.buildAnd().withAltitudeBetween(0, 55).blocks(Blocks.field_150348_b).create();
        this.addGenerator("miners_delight", GeneratorStage.FLOWERS, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.25f)).generationAttempts(64)).with(BOPFlowers.MINERS_DELIGHT)).placeOn(suitableStonePosition)).scatterYMethod(GeneratorUtils.ScatterYMethod.BELOW_GROUND).create());
        this.addGenerator("glowshrooms", GeneratorStage.FLOWERS, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(1.5f)).generationAttempts(64)).placeOn(suitableStonePosition)).with(BOPBlocks.mushroom.func_176223_P().func_177226_a((IProperty)BlockBOPMushroom.VARIANT, (Comparable)BlockBOPMushroom.MushroomType.GLOWSHROOM))).scatterYMethod(GeneratorUtils.ScatterYMethod.BELOW_GROUND).create());
    }
    
    @Override
    public void applySettings(final IBOPWorldSettings settings) {
        if (!settings.isEnabled(IBOPWorldSettings.GeneratorType.GEMS)) {
            this.removeGenerator("ruby");
            this.removeGenerator("topaz");
            this.removeGenerator("amber");
            this.removeGenerator("peridot");
            this.removeGenerator("malachite");
            this.removeGenerator("sapphire");
            this.removeGenerator("tanzanite");
            this.removeGenerator("amethyst");
        }
        if (!settings.isEnabled(IBOPWorldSettings.GeneratorType.POISON_IVY)) {
            this.removeGenerator("poison_ivy");
        }
        if (!settings.isEnabled(IBOPWorldSettings.GeneratorType.BERRY_BUSHES)) {
            this.removeGenerator("berry_bushes");
        }
        if (!settings.isEnabled(IBOPWorldSettings.GeneratorType.NETHER_HIVES)) {
            this.removeGenerator("hive");
        }
        if (!settings.isEnabled(IBOPWorldSettings.GeneratorType.THORNS)) {
            this.removeGenerator("thorns");
        }
        if (!settings.isEnabled(IBOPWorldSettings.GeneratorType.QUICKSAND)) {
            this.removeGenerator("quicksand");
        }
        if (!settings.isEnabled(IBOPWorldSettings.GeneratorType.HOT_SPRINGS)) {
            this.removeGenerator("hot_springs");
        }
        if (!settings.isEnabled(IBOPWorldSettings.GeneratorType.LIQUID_POISON)) {
            this.removeGenerator("poison_lakes");
        }
    }
    
    @Override
    public void configure(final IConfigObj conf) {
        this.beachBiomeLocation = conf.getResourceLocation("beachBiomeLocation", this.beachBiomeLocation);
        final IConfigObj confGenerators = conf.getObject("generators");
        this.generationManager.configure(confGenerators);
        for (final String msg : conf.flushMessages()) {
            BiomesOPlenty.logger.info(msg);
        }
        ModBiomes.writeDefaultConfigFile(ModBiomes.VANILLA_DEFAULTS_DIR, this.getResourceLocation().func_110623_a(), conf);
    }
    
    @Override
    public BiomeOwner getBiomeOwner() {
        return BiomeOwner.OTHER;
    }
    
    @Override
    public void addGenerator(final String name, final GeneratorStage stage, final IGenerator generator) {
        this.generationManager.addGenerator(name, stage, generator);
    }
    
    public IGenerator getGenerator(final String name) {
        return this.generationManager.getGenerator(name);
    }
    
    public void removeGenerator(final String name) {
        this.generationManager.removeGenerator(name);
    }
    
    @Override
    public GenerationManager getGenerationManager() {
        return this.generationManager;
    }
    
    @Override
    public Map<BOPClimates, Integer> getWeightMap() {
        return this.weightMap;
    }
    
    @Override
    public void addWeight(final BOPClimates climate, final int weight) {
        this.weightMap.put(climate, weight);
    }
    
    @Override
    public void clearWeights() {
        this.weightMap.clear();
    }
    
    @Override
    public ResourceLocation getBeachLocation() {
        return this.beachBiomeLocation;
    }
    
    @Override
    public ResourceLocation getResourceLocation() {
        return BiomeUtils.getLocForBiome(this.biome);
    }
    
    @Override
    public Biome getBaseBiome() {
        return this.biome;
    }
}
