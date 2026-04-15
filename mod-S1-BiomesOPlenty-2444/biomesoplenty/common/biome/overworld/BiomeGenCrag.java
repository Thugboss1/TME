// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import biomesoplenty.common.world.generator.GeneratorOreBase;
import biomesoplenty.common.world.generator.GeneratorFlora;
import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.api.block.IBlockPosQuery;
import biomesoplenty.common.world.generator.GeneratorOreSingle;
import biomesoplenty.api.enums.BOPPlants;
import net.minecraft.block.BlockTallGrass;
import biomesoplenty.common.world.generator.GeneratorGrass;
import biomesoplenty.common.world.generator.GeneratorWeighted;
import biomesoplenty.common.world.generator.GeneratorSplatter;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPGrass;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.world.generator.GeneratorSplotches;
import biomesoplenty.api.generation.GeneratorStage;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.init.Blocks;
import biomesoplenty.api.enums.BOPClimates;
import biomesoplenty.common.biome.BOPBiome;

public class BiomeGenCrag extends BOPOverworldBiome
{
    public BiomeGenCrag() {
        super("crag", new PropsBuilder("Crag").withGuiColour(5209457).withTemperature(0.5f).withRainfall(0.5f));
        this.terrainSettings.avgHeight(100.0).heightVariation(80.0, 200.0).minHeight(40.0).sidewaysNoise(0.699999988079071);
        this.canSpawnInBiome = false;
        this.canGenerateVillages = false;
        this.canGenerateRivers = false;
        this.beachBiomeLocation = null;
        this.addWeight(BOPClimates.COLD_SWAMP, 2);
        this.field_76762_K.clear();
        this.field_76752_A = Blocks.field_150351_n.func_176223_P();
        this.field_76753_B = Blocks.field_150348_b.func_176223_P();
        final IBlockPosQuery surface = BlockQuery.buildAnd().withAirAbove().states(this.field_76752_A).create();
        this.addGenerator("overgrown_stone_patches", GeneratorStage.SAND, ((GeneratorReplacing.InnerBuilder<GeneratorSplotches.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorSplotches.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorSplotches.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorSplotches.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorSplotches.Builder, G>)new GeneratorSplotches.Builder()).amountPerChunk(24.0f).splotchSize(16)).placeOn(surface)).replace(surface)).with(BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.OVERGROWN_STONE))).scatterYMethod(GeneratorUtils.ScatterYMethod.AT_SURFACE).create());
        this.addGenerator("cobblestone_splatter", GeneratorStage.SAND, ((GeneratorReplacing.InnerBuilder<GeneratorSplatter.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorSplatter.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorSplatter.Builder, G>)new GeneratorSplatter.Builder()).amountPerChunk(4.0f)).replace(surface)).with(Blocks.field_150347_e.func_176223_P()).create());
        this.addGenerator("stone_splatter", GeneratorStage.SAND, ((GeneratorReplacing.InnerBuilder<GeneratorSplatter.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorSplatter.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorSplatter.Builder, G>)new GeneratorSplatter.Builder()).amountPerChunk(4.0f)).replace(surface)).with(Blocks.field_150348_b.func_176223_P()).create());
        final GeneratorWeighted grassGenerator = new GeneratorWeighted(4.0f);
        this.addGenerator("grass", GeneratorStage.GRASS, grassGenerator);
        grassGenerator.add("tallgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BlockTallGrass.EnumType.GRASS)).generationAttempts(128).create());
        grassGenerator.add("shortgrass", 2, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.SHORTGRASS).create());
        grassGenerator.add("mediumgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.MEDIUMGRASS).create());
        this.addGenerator("emeralds", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(Blocks.field_150412_bA.func_176223_P()).create());
    }
}
