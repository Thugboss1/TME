// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.vanilla;

import biomesoplenty.common.world.generator.GeneratorOreBase;
import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.api.enums.BOPGems;
import biomesoplenty.common.world.generator.GeneratorOreSingle;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.enums.BOPPlants;
import biomesoplenty.common.world.generator.GeneratorFlora;
import biomesoplenty.api.generation.GeneratorStage;
import net.minecraft.init.Biomes;

public class BiomeExtDesertHills extends ExtendedBiomeWrapper
{
    public BiomeExtDesertHills() {
        super(Biomes.field_76786_s);
        this.addGenerator("tiny_cacti", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.25f)).with(BOPPlants.TINYCACTUS)).generationAttempts(16).create());
        this.addGenerator("ruby", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(BOPGems.RUBY).create());
    }
}
