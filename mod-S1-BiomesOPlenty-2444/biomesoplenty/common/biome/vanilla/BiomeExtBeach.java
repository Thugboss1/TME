// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.vanilla;

import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.common.block.BlockBOPDoublePlant;
import net.minecraft.init.Blocks;
import biomesoplenty.common.world.generator.GeneratorDoubleFlora;
import biomesoplenty.api.generation.GeneratorStage;
import net.minecraft.init.Biomes;

public class BiomeExtBeach extends ExtendedBiomeWrapper
{
    public BiomeExtBeach() {
        super(Biomes.field_76787_r);
        this.addGenerator("sea_oats", GeneratorStage.FLOWERS, ((GeneratorReplacing.InnerBuilder<GeneratorDoubleFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorDoubleFlora.Builder, G>)new GeneratorDoubleFlora.Builder()).amountPerChunk(6.0f)).placeOn(Blocks.field_150354_m.func_176223_P()).with(BlockBOPDoublePlant.DoublePlantType.SEA_OATS).generationAttempts(96).create());
    }
}
