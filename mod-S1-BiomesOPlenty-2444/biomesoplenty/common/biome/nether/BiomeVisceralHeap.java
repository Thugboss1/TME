// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.nether;

import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.api.block.IBlockPosQuery;
import biomesoplenty.common.block.BlockBOPDoublePlant;
import biomesoplenty.common.world.generator.GeneratorDoubleFlora;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.EnumFacing;
import net.minecraft.block.BlockBone;
import net.minecraft.init.Blocks;
import biomesoplenty.common.world.generator.GeneratorColumns;
import biomesoplenty.common.util.block.BlockQuery;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.world.generator.GeneratorLakes;
import biomesoplenty.api.generation.GeneratorStage;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.api.enums.BOPClimates;
import biomesoplenty.common.biome.BOPBiome;

public class BiomeVisceralHeap extends BOPHellBiome
{
    public BiomeVisceralHeap() {
        super("visceral_heap", new PropsBuilder("Visceral Heap").withGuiColour(11091006).withTemperature(2.0f).withRainfall(0.0f).withRainDisabled());
        this.addWeight(BOPClimates.HELL, 5);
        this.hasBiomeEssence = false;
        this.field_76752_A = BOPBlocks.flesh.func_176223_P();
        this.field_76753_B = BOPBlocks.flesh.func_176223_P();
        this.wallBlock = BOPBlocks.flesh.func_176223_P();
        this.addGenerator("blood_pools", GeneratorStage.SAND, ((BOPGeneratorBase.InnerBuilder<GeneratorLakes.Builder, G>)new GeneratorLakes.Builder()).amountPerChunk(6.0f).liquid(BOPBlocks.blood).frozenLiquid((IBlockState)null).scatterYMethod(GeneratorUtils.ScatterYMethod.NETHER_SURFACE).create());
        final IBlockPosQuery emptyFlesh = BlockQuery.buildAnd().withAirAbove().states(this.field_76752_A).create();
        this.addGenerator("bones", GeneratorStage.FLOWERS, ((GeneratorReplacing.InnerBuilder<GeneratorColumns.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorColumns.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorColumns.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorColumns.Builder, G>)new GeneratorColumns.Builder()).amountPerChunk(1.5f)).placeOn(emptyFlesh)).scatterYMethod(GeneratorUtils.ScatterYMethod.NETHER_SURFACE)).with(Blocks.field_189880_di.func_176223_P().func_177226_a((IProperty)BlockBone.field_176298_M, (Comparable)EnumFacing.Axis.Y)).minHeight(1).maxHeight(4).create());
        this.addGenerator("eyebulbs", GeneratorStage.FLOWERS, ((GeneratorReplacing.InnerBuilder<GeneratorDoubleFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorDoubleFlora.Builder, G>)new GeneratorDoubleFlora.Builder().generationAttempts(16)).amountPerChunk(1.0f)).scatterYMethod(GeneratorUtils.ScatterYMethod.NETHER_SURFACE).with(BlockBOPDoublePlant.DoublePlantType.EYEBULB).create());
    }
}
