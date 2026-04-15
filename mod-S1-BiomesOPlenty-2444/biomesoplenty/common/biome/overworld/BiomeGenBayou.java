// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import biomesoplenty.common.world.generator.GeneratorOreBase;
import biomesoplenty.common.world.generator.tree.GeneratorTreeBase;
import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.api.generation.BOPGeneratorBase;
import net.minecraft.world.gen.feature.WorldGenFossils;
import net.minecraftforge.event.terraingen.TerrainGen;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.api.block.IBlockPosQuery;
import biomesoplenty.api.enums.BOPGems;
import biomesoplenty.common.world.generator.GeneratorOreSingle;
import biomesoplenty.common.block.BlockBOPMushroom;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPCoral;
import net.minecraft.block.Block;
import biomesoplenty.common.block.BlockBOPLilypad;
import net.minecraft.init.Blocks;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.common.world.generator.GeneratorColumns;
import biomesoplenty.common.block.BlockBOPDoublePlant;
import biomesoplenty.common.world.generator.GeneratorFlora;
import net.minecraft.block.BlockDoublePlant;
import biomesoplenty.common.world.generator.GeneratorDoubleFlora;
import net.minecraft.block.BlockTallGrass;
import biomesoplenty.api.enums.BOPPlants;
import biomesoplenty.common.world.generator.GeneratorGrass;
import biomesoplenty.api.enums.BOPTrees;
import biomesoplenty.api.enums.BOPWoods;
import biomesoplenty.common.world.generator.tree.GeneratorBayouTree;
import biomesoplenty.common.world.generator.GeneratorWeighted;
import biomesoplenty.common.world.generator.GeneratorSplatter;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.common.world.generator.GeneratorWaterside;
import biomesoplenty.api.generation.GeneratorStage;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.world.biome.Biome;
import net.minecraft.entity.monster.EntitySlime;
import biomesoplenty.api.enums.BOPClimates;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.biome.BOPBiome;

public class BiomeGenBayou extends BOPOverworldBiome
{
    public BiomeGenBayou() {
        super("bayou", new PropsBuilder("Bayou").withGuiColour(8236369).withTemperature(0.95f).withRainfall(0.9f).withWaterColor(16767282));
        this.terrainSettings.avgHeight(62.0).heightVariation(6.0, 3.0).octaves(1.0, 1.0, 1.0, 1.0, 0.0, 0.0).sidewaysNoise(0.0);
        this.seaFloorBlock = BOPBlocks.mud.func_176223_P();
        this.canSpawnInBiome = false;
        this.canGenerateRivers = false;
        this.canGenerateVillages = false;
        this.beachBiomeLocation = null;
        this.addWeight(BOPClimates.HOT_SWAMP, 10);
        this.field_76761_J.add(new Biome.SpawnListEntry((Class)EntitySlime.class, 10, 1, 3));
        final IBlockPosQuery emptyGrassOrDirt = BlockQuery.buildAnd().withAirAbove().states(this.field_76752_A, this.field_76753_B).create();
        this.addGenerator("mud", GeneratorStage.SAND_PASS2, ((GeneratorReplacing.InnerBuilder<GeneratorWaterside.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorWaterside.Builder, G>)new GeneratorWaterside.Builder()).amountPerChunk(1.0f).maxRadius(3)).with(BOPBlocks.mud.func_176223_P()).create());
        this.addGenerator("mud_splatter", GeneratorStage.SAND, ((GeneratorReplacing.InnerBuilder<GeneratorSplatter.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorSplatter.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorSplatter.Builder, G>)new GeneratorSplatter.Builder()).amountPerChunk(0.2f)).replace(emptyGrassOrDirt)).with(BOPBlocks.mud.func_176223_P()).create());
        final GeneratorWeighted treeGenerator = new GeneratorWeighted(8.0f);
        this.addGenerator("trees", GeneratorStage.TREE, treeGenerator);
        treeGenerator.add("willow", 3, ((GeneratorTreeBase.InnerBuilder<GeneratorBayouTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBayouTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBayouTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBayouTree.Builder, G>)new GeneratorBayouTree.Builder()).log(BOPWoods.WILLOW)).leaves(BOPTrees.WILLOW)).minHeight(6)).maxHeight(12).minLeavesRadius(1).leavesGradient(2).create());
        treeGenerator.add("willow_large", 1, ((GeneratorTreeBase.InnerBuilder<GeneratorBayouTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBayouTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBayouTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBayouTree.Builder, G>)new GeneratorBayouTree.Builder()).log(BOPWoods.WILLOW)).leaves(BOPTrees.WILLOW)).minHeight(10)).maxHeight(18).minLeavesRadius(2).leavesGradient(3).create());
        final GeneratorWeighted grassGenerator = new GeneratorWeighted(2.0f);
        this.addGenerator("grass", GeneratorStage.GRASS, grassGenerator);
        grassGenerator.add("shortgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.SHORTGRASS).create());
        grassGenerator.add("mediumgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.MEDIUMGRASS).create());
        grassGenerator.add("tallgrass", 2, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BlockTallGrass.EnumType.GRASS).create());
        grassGenerator.add("doublegrass", 1, new GeneratorDoubleFlora.Builder().with(BlockDoublePlant.EnumPlantType.GRASS).create());
        this.addGenerator("koru", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.3f)).with(BOPPlants.KORU).create());
        this.addGenerator("cattail", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(6.0f)).with(BOPPlants.CATTAIL).create());
        this.addGenerator("double_cattail", GeneratorStage.FLOWERS, ((BOPGeneratorBase.InnerBuilder<GeneratorDoubleFlora.Builder, G>)new GeneratorDoubleFlora.Builder()).amountPerChunk(8.0f).with(BlockBOPDoublePlant.DoublePlantType.TALL_CATTAIL).create());
        this.addGenerator("sugar_cane", GeneratorStage.FLOWERS, ((GeneratorReplacing.InnerBuilder<GeneratorColumns.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorColumns.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorColumns.Builder, G>)new GeneratorColumns.Builder()).amountPerChunk(3.0f).generationAttempts(24)).placeOn(BlockQueries.litFertileWaterside)).with(Blocks.field_150436_aH.func_176223_P()).minHeight(1).maxHeight(3).create());
        this.addGenerator("lily", GeneratorStage.LILYPAD, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(2.5f)).with(Blocks.field_150392_bi.func_176223_P()).create());
        this.addGenerator("medium_lily", GeneratorStage.LILYPAD, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(2.0f)).with(BlockBOPLilypad.LilypadType.MEDIUM).create());
        this.addGenerator("flower_lily", GeneratorStage.LILYPAD, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.25f)).with(BlockBOPLilypad.LilypadType.FLOWER).create());
        this.addGenerator("small_lily", GeneratorStage.LILYPAD, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(1.5f)).with(BlockBOPLilypad.LilypadType.SMALL).create());
        this.addGenerator("tiny_lily", GeneratorStage.LILYPAD, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(1.5f)).with(BlockBOPLilypad.LilypadType.TINY).create());
        this.addGenerator("algae", GeneratorStage.LILYPAD, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(4.0f)).replace((Block)Blocks.field_150355_j)).with(BOPBlocks.coral.func_176223_P().func_177226_a((IProperty)BlockBOPCoral.VARIANT, (Comparable)BlockBOPCoral.CoralType.ALGAE))).scatterYMethod(GeneratorUtils.ScatterYMethod.AT_GROUND).create());
        this.addGenerator("water_reeds", GeneratorStage.LILYPAD, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.8f)).with(BOPPlants.REED)).generationAttempts(32).create());
        this.addGenerator("flat_mushroom", GeneratorStage.SHROOM, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.1f)).generationAttempts(16)).with(BlockBOPMushroom.MushroomType.FLAT_MUSHROOM).create());
        this.addGenerator("red_mushrooms", GeneratorStage.SHROOM, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.3f)).generationAttempts(16)).with(Blocks.field_150337_Q.func_176223_P()).create());
        this.addGenerator("brown_mushrooms", GeneratorStage.SHROOM, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.5f)).generationAttempts(16)).with(Blocks.field_150338_P.func_176223_P()).create());
        this.addGenerator("malachite", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(BOPGems.MALACHITE).create());
    }
    
    public void func_180624_a(final World worldIn, final Random rand, final BlockPos pos) {
        super.func_180624_a(worldIn, rand, pos);
        if (TerrainGen.decorate(worldIn, rand, pos, DecorateBiomeEvent.Decorate.EventType.FOSSIL) && rand.nextInt(64) == 0) {
            new WorldGenFossils().func_180709_b(worldIn, rand, pos);
        }
    }
    
    public int func_180627_b(final BlockPos pos) {
        return this.getModdedBiomeGrassColor(8236369);
    }
    
    public int func_180625_c(final BlockPos pos) {
        return this.getModdedBiomeFoliageColor(10345830);
    }
}
