// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import biomesoplenty.common.world.generator.GeneratorOreBase;
import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.common.world.generator.tree.GeneratorTreeBase;
import net.minecraft.world.gen.feature.WorldGenFossils;
import net.minecraftforge.event.terraingen.TerrainGen;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.api.block.IBlockPosQuery;
import biomesoplenty.api.enums.BOPGems;
import biomesoplenty.common.world.generator.GeneratorOreSingle;
import net.minecraft.block.BlockTallGrass;
import biomesoplenty.common.util.biome.GeneratorUtils;
import biomesoplenty.common.block.BlockBOPCoral;
import net.minecraft.block.Block;
import net.minecraft.block.BlockFlower;
import biomesoplenty.common.world.generator.GeneratorColumns;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.api.enums.BOPFlowers;
import biomesoplenty.common.world.generator.GeneratorFlora;
import biomesoplenty.api.enums.BOPPlants;
import biomesoplenty.common.world.generator.GeneratorGrass;
import biomesoplenty.common.world.generator.GeneratorLakes;
import biomesoplenty.common.world.generator.GeneratorWaterside;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPGrass;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.world.generator.GeneratorSplatter;
import biomesoplenty.api.enums.BOPWoods;
import biomesoplenty.common.world.generator.tree.GeneratorTwigletTree;
import net.minecraft.block.BlockPlanks;
import biomesoplenty.common.world.generator.tree.GeneratorBigTree;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.generation.GeneratorStage;
import biomesoplenty.common.world.generator.GeneratorWeighted;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.world.biome.Biome;
import net.minecraft.entity.passive.EntityRabbit;
import biomesoplenty.api.enums.BOPClimates;
import net.minecraft.init.Blocks;
import biomesoplenty.common.biome.BOPBiome;

public class BiomeGenLushDesert extends BOPOverworldBiome
{
    public BiomeGenLushDesert() {
        super("lush_desert", new PropsBuilder("Lush Desert").withGuiColour(9087277).withTemperature(1.2f).withRainfall(0.4f));
        this.terrainSettings.avgHeight(63.0).heightVariation(8.0, 40.0).octaves(2.0, 2.0, 1.0, 0.0, 1.0, 1.0);
        this.field_76752_A = Blocks.field_150405_ch.func_176223_P();
        this.field_76753_B = Blocks.field_150405_ch.func_176223_P();
        this.canSpawnInBiome = false;
        this.canGenerateVillages = true;
        this.addWeight(BOPClimates.SAVANNA, 2);
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityRabbit.class, 4, 2, 3));
        final IBlockPosQuery suitableTreePosition = BlockQuery.buildAnd().withAltitudeBetween(62, 68).states(this.field_76752_A).withAirAbove().create();
        final GeneratorWeighted treeGenerator = new GeneratorWeighted(4.0f);
        this.addGenerator("trees", GeneratorStage.TREE, treeGenerator);
        treeGenerator.add("decaying_tree", 3, ((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)new GeneratorBigTree.Builder()).placeOn(suitableTreePosition)).minHeight(5)).log(BlockPlanks.EnumType.ACACIA)).leaves(BlockPlanks.EnumType.ACACIA)).maxHeight(12).foliageHeight(3).create());
        treeGenerator.add("twiglet", 5, ((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)new GeneratorTwigletTree.Builder()).placeOn(suitableTreePosition)).minHeight(2)).maxHeight(2)).log(BlockPlanks.EnumType.OAK)).leaves(BlockPlanks.EnumType.OAK).create());
        treeGenerator.add("dead_tree", 1, ((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)new GeneratorBigTree.Builder()).placeOn(suitableTreePosition)).minHeight(5)).maxHeight(12).foliageHeight(0).foliageDensity(0.5)).log(BOPWoods.DEAD)).leaves(Blocks.field_150350_a.func_176223_P()).create());
        this.addGenerator("grass_splatter", GeneratorStage.SAND, ((GeneratorReplacing.InnerBuilder<GeneratorSplatter.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorSplatter.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorSplatter.Builder, G>)new GeneratorSplatter.Builder()).amountPerChunk(4.0f).generationAttempts(128)).replace(suitableTreePosition)).with(BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.SANDY)).create());
        this.addGenerator("sand", GeneratorStage.SAND_PASS2, ((GeneratorReplacing.InnerBuilder<GeneratorWaterside.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorWaterside.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorWaterside.Builder, G>)new GeneratorWaterside.Builder()).amountPerChunk(5.0f).maxRadius(7)).replace(Blocks.field_150405_ch.func_176223_P())).with(Blocks.field_150354_m.func_176223_P()).create());
        this.addGenerator("oases", GeneratorStage.SAND_PASS2, ((GeneratorReplacing.InnerBuilder<GeneratorWaterside.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorWaterside.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorWaterside.Builder, G>)new GeneratorWaterside.Builder()).amountPerChunk(10.0f).maxRadius(7)).replace(Blocks.field_150405_ch.func_176223_P())).with(BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.SANDY)).create());
        this.addGenerator("lakes", GeneratorStage.SAND, ((BOPGeneratorBase.InnerBuilder<GeneratorLakes.Builder, G>)new GeneratorLakes.Builder()).amountPerChunk(1.5f).waterLakeForBiome(this).create());
        this.addGenerator("desertgrass", GeneratorStage.GRASS, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).amountPerChunk(1.8f)).with(BOPPlants.DESERTGRASS)).generationAttempts(8).create());
        this.addGenerator("bromeliad", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.2f)).with(BOPFlowers.BROMELIAD)).generationAttempts(8).create());
        this.addGenerator("leaf_piles", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.75f)).placeOn(BlockQueries.fertile)).with(BOPPlants.LEAFPILE)).generationAttempts(32).create());
        this.addGenerator("bushes", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.8f)).with(BOPPlants.BUSH).create());
        this.addGenerator("tiny_cacti", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.5f)).with(BOPPlants.TINYCACTUS).create());
        this.addGenerator("dead_bushes", GeneratorStage.FLOWERS, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.4f)).with(Blocks.field_150330_I.func_176223_P()).create());
        this.addGenerator("cacti", GeneratorStage.FLOWERS, ((GeneratorReplacing.InnerBuilder<GeneratorColumns.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorColumns.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorColumns.Builder, G>)new GeneratorColumns.Builder()).amountPerChunk(0.2f).generationAttempts(3)).placeOn(this.field_76752_A)).with(Blocks.field_150434_aF.func_176223_P()).minHeight(1).maxHeight(2).create());
        final GeneratorWeighted flowerGenerator = new GeneratorWeighted(4.0f);
        this.addGenerator("flowers", GeneratorStage.FLOWERS, flowerGenerator);
        flowerGenerator.add("wildflowers", 4, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BOPFlowers.WILDFLOWER).create());
        flowerGenerator.add("white_anemones", 1, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BOPFlowers.WHITE_ANEMONE).create());
        flowerGenerator.add("dandelion", 1, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BlockFlower.EnumFlowerType.DANDELION).create());
        flowerGenerator.add("poppy", 1, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BlockFlower.EnumFlowerType.POPPY).create());
        this.addGenerator("algae", GeneratorStage.LILYPAD, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.5f)).replace((Block)Blocks.field_150355_j)).with(BOPBlocks.coral.func_176223_P().func_177226_a((IProperty)BlockBOPCoral.VARIANT, (Comparable)BlockBOPCoral.CoralType.ALGAE))).scatterYMethod(GeneratorUtils.ScatterYMethod.AT_GROUND).create());
        this.addGenerator("water_reeds", GeneratorStage.LILYPAD, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.5f)).with(BOPPlants.REED)).generationAttempts(32).create());
        final GeneratorWeighted grassGenerator = new GeneratorWeighted(12.0f);
        this.addGenerator("grass", GeneratorStage.GRASS, grassGenerator);
        grassGenerator.add("shortgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.SHORTGRASS).create());
        grassGenerator.add("mediumgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.MEDIUMGRASS).create());
        grassGenerator.add("tallgrass", 3, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BlockTallGrass.EnumType.GRASS).create());
        this.addGenerator("ruby", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(BOPGems.RUBY).create());
    }
    
    public void func_180624_a(final World worldIn, final Random rand, final BlockPos pos) {
        super.func_180624_a(worldIn, rand, pos);
        if (TerrainGen.decorate(worldIn, rand, pos, DecorateBiomeEvent.Decorate.EventType.FOSSIL) && rand.nextInt(64) == 0) {
            new WorldGenFossils().func_180709_b(worldIn, rand, pos);
        }
    }
}
