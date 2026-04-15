// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.nether;

import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.api.block.IBlockPosQuery;
import biomesoplenty.common.world.generator.GeneratorFlora;
import biomesoplenty.common.util.block.BlockQuery;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import biomesoplenty.common.world.generator.GeneratorLakes;
import biomesoplenty.api.generation.GeneratorStage;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.api.enums.BOPClimates;
import biomesoplenty.common.biome.BOPBiome;

public class BiomePhantasmagoricInferno extends BOPHellBiome
{
    public BiomePhantasmagoricInferno() {
        super("phantasmagoric_inferno", new PropsBuilder("Phantasmagoric Inferno").withGuiColour(11091006).withTemperature(2.0f).withRainfall(0.0f).withRainDisabled());
        this.addWeight(BOPClimates.HELL, 5);
        this.hasBiomeEssence = false;
        this.field_76752_A = BOPBlocks.ash_block.func_176223_P();
        this.field_76753_B = BOPBlocks.ash_block.func_176223_P();
        this.addGenerator("lava_lakes", GeneratorStage.SAND, ((BOPGeneratorBase.InnerBuilder<GeneratorLakes.Builder, G>)new GeneratorLakes.Builder()).amountPerChunk(4.0f).liquid((Block)Blocks.field_150353_l).frozenLiquid((IBlockState)null).scatterYMethod(GeneratorUtils.ScatterYMethod.NETHER_SURFACE).create());
        final IBlockPosQuery emptyAsh = BlockQuery.buildAnd().withAirAbove().states(this.field_76752_A).create();
        this.addGenerator("fire", GeneratorStage.FLOWERS, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(2.5f)).with(Blocks.field_150480_ab.func_176223_P())).placeOn(emptyAsh)).scatterYMethod(GeneratorUtils.ScatterYMethod.NETHER_SURFACE).create());
        this.addGenerator("blue_fire", GeneratorStage.FLOWERS, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(2.5f)).with(BOPBlocks.blue_fire.func_176223_P())).placeOn(emptyAsh)).scatterYMethod(GeneratorUtils.ScatterYMethod.NETHER_SURFACE).create());
    }
}
