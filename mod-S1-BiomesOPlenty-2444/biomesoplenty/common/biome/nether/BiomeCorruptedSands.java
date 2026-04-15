// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.nether;

import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.api.block.IBlockPosQuery;
import biomesoplenty.api.enums.BOPPlants;
import biomesoplenty.common.world.generator.GeneratorFlora;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.common.util.biome.GeneratorUtils;
import biomesoplenty.common.world.generator.GeneratorBramble;
import biomesoplenty.api.generation.GeneratorStage;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.init.Blocks;
import biomesoplenty.api.enums.BOPClimates;
import biomesoplenty.common.biome.BOPBiome;

public class BiomeCorruptedSands extends BOPHellBiome
{
    public BiomeCorruptedSands() {
        super("corrupted_sands", new PropsBuilder("Corrupted Sands").withGuiColour(11091006).withTemperature(2.0f).withRainfall(0.0f).withRainDisabled());
        this.addWeight(BOPClimates.HELL, 5);
        this.field_76752_A = Blocks.field_150425_aM.func_176223_P();
        this.field_76753_B = Blocks.field_150425_aM.func_176223_P();
        this.wallBlock = Blocks.field_150425_aM.func_176223_P();
        this.hasBiomeEssence = false;
        final IBlockPosQuery emptySoulsand = BlockQuery.buildAnd().withAirAbove().states(this.field_76752_A).create();
        this.addGenerator("bramble", GeneratorStage.FLOWERS, ((GeneratorReplacing.InnerBuilder<GeneratorBramble.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorBramble.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorBramble.Builder, G>)new GeneratorBramble.Builder()).amountPerChunk(40.0f)).placeOn(emptySoulsand)).scatterYMethod(GeneratorUtils.ScatterYMethod.NETHER_SURFACE).create());
        this.addGenerator("dead_grass", GeneratorStage.FLOWERS, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(5.0f)).with(BOPPlants.DEADGRASS)).scatterYMethod(GeneratorUtils.ScatterYMethod.NETHER_SURFACE).create());
        this.addGenerator("thorns", GeneratorStage.FLOWERS, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(3.0f)).placeOn(emptySoulsand)).with(BOPPlants.THORN)).scatterYMethod(GeneratorUtils.ScatterYMethod.NETHER_SURFACE).create());
    }
}
