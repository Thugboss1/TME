// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.vanilla;

import biomesoplenty.common.world.generator.GeneratorOreBase;
import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.api.enums.BOPGems;
import biomesoplenty.common.world.generator.GeneratorOreSingle;
import biomesoplenty.common.world.generator.GeneratorFlora;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.enums.BOPPlants;
import biomesoplenty.common.world.generator.GeneratorGrass;
import biomesoplenty.api.generation.GeneratorStage;
import net.minecraft.init.Biomes;

public class BiomeExtMesaPlateau extends ExtendedBiomeWrapper
{
    public BiomeExtMesaPlateau() {
        super(Biomes.field_150608_ab);
        this.addGenerator("desertgrass", GeneratorStage.GRASS, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).amountPerChunk(0.3f)).with(BOPPlants.DESERTGRASS)).generationAttempts(8).create());
        this.addGenerator("tiny_cacti", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.1f)).with(BOPPlants.TINYCACTUS)).generationAttempts(16).create());
        this.addGenerator("ruby", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(BOPGems.RUBY).create());
    }
}
