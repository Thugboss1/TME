// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.nether;

import biomesoplenty.common.world.generator.tree.GeneratorTreeBase;
import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.api.block.IBlockPosQuery;
import biomesoplenty.common.block.BlockBOPMushroom;
import biomesoplenty.api.enums.BOPPlants;
import biomesoplenty.common.world.generator.GeneratorGrass;
import biomesoplenty.api.enums.BOPTrees;
import biomesoplenty.common.block.BlockBOPLeaves;
import biomesoplenty.api.enums.BOPWoods;
import biomesoplenty.common.block.BlockBOPLog;
import biomesoplenty.common.world.generator.tree.GeneratorTwigletTree;
import biomesoplenty.api.enums.BOPFlowers;
import biomesoplenty.common.world.generator.GeneratorFlora;
import biomesoplenty.common.world.generator.GeneratorWeighted;
import biomesoplenty.common.world.generator.GeneratorVines;
import biomesoplenty.api.generation.IGenerator;
import net.minecraft.init.Blocks;
import biomesoplenty.common.util.biome.GeneratorUtils;
import biomesoplenty.common.world.generator.GeneratorSplatter;
import biomesoplenty.api.generation.GeneratorStage;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPGrass;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.api.enums.BOPClimates;
import biomesoplenty.common.biome.BOPBiome;

public class BiomeUndergarden extends BOPHellBiome
{
    public BiomeUndergarden() {
        super("undergarden", new PropsBuilder("Undergarden").withGuiColour(11091006).withTemperature(2.0f).withRainfall(0.0f).withRainDisabled());
        this.addWeight(BOPClimates.HELL, 5);
        this.hasBiomeEssence = false;
        this.field_76752_A = BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.OVERGROWN_NETHERRACK);
        final IBlockPosQuery emptyOvergrownNetherrack = BlockQuery.buildAnd().withAirAbove().states(this.field_76752_A).create();
        this.addGenerator("netherrack_splatter", GeneratorStage.SAND, ((GeneratorReplacing.InnerBuilder<GeneratorSplatter.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorSplatter.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorSplatter.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorSplatter.Builder, G>)new GeneratorSplatter.Builder()).amountPerChunk(7.0f).generationAttempts(128)).scatterYMethod(GeneratorUtils.ScatterYMethod.NETHER_SURFACE)).replace(emptyOvergrownNetherrack)).with(Blocks.field_150424_aL.func_176223_P()).create());
        final IBlockPosQuery suitableNetherrackPosition = BlockQuery.buildAnd().withAltitudeBetween(70, 120).states(Blocks.field_150424_aL.func_176223_P()).create();
        this.addGenerator("ivy", GeneratorStage.FLOWERS, ((GeneratorReplacing.InnerBuilder<GeneratorVines.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorVines.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorVines.Builder, G>)new GeneratorVines.Builder()).amountPerChunk(25.0f).generationAttempts(128)).placeOn(suitableNetherrackPosition)).with(BOPBlocks.ivy.func_176223_P()).minHeight(8).maxHeight(20).create());
        final GeneratorWeighted flowerGenerator = new GeneratorWeighted(1.0f);
        this.addGenerator("flowers", GeneratorStage.FLOWERS, flowerGenerator);
        flowerGenerator.add("burning_blossom", 4, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).scatterYMethod(GeneratorUtils.ScatterYMethod.NETHER_SURFACE)).with(BOPFlowers.BURNING_BLOSSOM).create());
        final IBlockPosQuery surfaceBlocks = BlockQuery.buildOr().states(this.field_76752_A, BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.OVERGROWN_NETHERRACK)).create();
        final GeneratorWeighted treeGenerator = new GeneratorWeighted(15.0f);
        this.addGenerator("trees", GeneratorStage.TREE, treeGenerator);
        treeGenerator.add("twiglet", 5, ((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)new GeneratorTwigletTree.Builder()).scatterYMethod(GeneratorUtils.ScatterYMethod.NETHER_SURFACE)).placeOn(surfaceBlocks)).minHeight(2)).maxHeight(2)).log(BlockBOPLog.paging.getVariantState(BOPWoods.HELLBARK))).leaves(BlockBOPLeaves.paging.getVariantState(BOPTrees.HELLBARK)).create());
        final GeneratorWeighted grassGenerator = new GeneratorWeighted(15.0f);
        this.addGenerator("grass", GeneratorStage.GRASS, grassGenerator);
        grassGenerator.add("devilweed", 5, ((GeneratorReplacing.InnerBuilder<GeneratorGrass.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.DEVILWEED)).scatterYMethod(GeneratorUtils.ScatterYMethod.NETHER_SURFACE).create());
        this.addGenerator("flat_mushroom", GeneratorStage.SHROOM, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.5f)).generationAttempts(16)).scatterYMethod(GeneratorUtils.ScatterYMethod.NETHER_SURFACE)).with(BlockBOPMushroom.MushroomType.FLAT_MUSHROOM).create());
        this.addGenerator("toadstools", GeneratorStage.SHROOM, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(1.5f)).generationAttempts(16)).scatterYMethod(GeneratorUtils.ScatterYMethod.NETHER_SURFACE)).with(BlockBOPMushroom.MushroomType.TOADSTOOL).create());
        this.addGenerator("red_mushrooms", GeneratorStage.SHROOM, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(2.0f)).generationAttempts(16)).scatterYMethod(GeneratorUtils.ScatterYMethod.NETHER_SURFACE)).with(Blocks.field_150337_Q.func_176223_P()).create());
        this.addGenerator("brown_mushrooms", GeneratorStage.SHROOM, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(1.0f)).generationAttempts(16)).scatterYMethod(GeneratorUtils.ScatterYMethod.NETHER_SURFACE)).with(Blocks.field_150338_P.func_176223_P()).create());
    }
}
