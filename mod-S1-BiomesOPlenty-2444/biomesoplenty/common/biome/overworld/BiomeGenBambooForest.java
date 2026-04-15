// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import biomesoplenty.common.world.generator.GeneratorOreBase;
import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.common.world.generator.tree.GeneratorTreeBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.ChunkPrimer;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.api.config.IConfigObj;
import biomesoplenty.api.enums.BOPGems;
import biomesoplenty.common.world.generator.GeneratorOreSingle;
import biomesoplenty.common.util.biome.GeneratorUtils;
import biomesoplenty.common.block.BlockBOPCoral;
import net.minecraft.block.Block;
import biomesoplenty.common.block.BlockBOPPlant;
import biomesoplenty.common.world.generator.GeneratorColumns;
import biomesoplenty.api.block.BlockQueries;
import net.minecraft.block.BlockDoublePlant;
import biomesoplenty.common.world.generator.GeneratorDoubleFlora;
import net.minecraft.block.BlockTallGrass;
import biomesoplenty.api.enums.BOPPlants;
import biomesoplenty.common.world.generator.GeneratorGrass;
import biomesoplenty.common.world.generator.tree.GeneratorTwigletTree;
import biomesoplenty.api.enums.BOPTrees;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.world.generator.tree.GeneratorBulbTree;
import net.minecraft.block.BlockFlower;
import biomesoplenty.common.world.generator.GeneratorFlora;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.generation.GeneratorStage;
import biomesoplenty.common.world.generator.GeneratorWeighted;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDirt;
import net.minecraft.init.Blocks;
import net.minecraft.world.biome.Biome;
import net.minecraft.entity.passive.EntityOcelot;
import biomesoplenty.api.enums.BOPClimates;
import biomesoplenty.common.biome.BOPBiome;
import net.minecraft.block.state.IBlockState;

public class BiomeGenBambooForest extends BOPOverworldBiome
{
    public IBlockState usualTopBlock;
    public IBlockState alternateTopBlock;
    
    public BiomeGenBambooForest() {
        super("bamboo_forest", new PropsBuilder("Bamboo Forest").withGuiColour(10739795).withRainfall(0.85f).withTemperature(0.9f));
        this.terrainSettings.avgHeight(68.0).heightVariation(5.0, 10.0);
        this.canGenerateVillages = false;
        this.addWeight(BOPClimates.TROPICAL, 3);
        this.field_76762_K.clear();
        this.field_76761_J.add(new Biome.SpawnListEntry((Class)EntityOcelot.class, 2, 1, 1));
        this.field_76752_A = Blocks.field_150346_d.func_176223_P().func_177226_a((IProperty)BlockDirt.field_176386_a, (Comparable)BlockDirt.DirtType.PODZOL);
        this.usualTopBlock = this.field_76752_A;
        this.alternateTopBlock = Blocks.field_150349_c.func_176223_P();
        final GeneratorWeighted flowerGenerator = new GeneratorWeighted(0.5f);
        this.addGenerator("flowers", GeneratorStage.FLOWERS, flowerGenerator);
        flowerGenerator.add("dandelion", 1, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BlockFlower.EnumFlowerType.DANDELION).create());
        flowerGenerator.add("poppy", 1, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BlockFlower.EnumFlowerType.POPPY).create());
        final GeneratorWeighted treeGenerator = new GeneratorWeighted(30.0f);
        this.addGenerator("trees", GeneratorStage.TREE, treeGenerator);
        treeGenerator.add("bamboo", 3, ((GeneratorTreeBase.InnerBuilder<GeneratorBulbTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBulbTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBulbTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBulbTree.Builder, G>)new GeneratorBulbTree.Builder()).minHeight(10)).maxHeight(20)).log(BOPBlocks.bamboo.func_176223_P())).leaves(BOPTrees.BAMBOO).create());
        treeGenerator.add("bamboo_thin", 1, ((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)new GeneratorTwigletTree.Builder()).minHeight(5)).maxHeight(10).leafChance(0.3f)).log(BOPBlocks.bamboo.func_176223_P())).leaves(BOPTrees.BAMBOO).create());
        final GeneratorWeighted grassGenerator = new GeneratorWeighted(2.6f);
        this.addGenerator("grass", GeneratorStage.GRASS, grassGenerator);
        grassGenerator.add("shortgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.SHORTGRASS).create());
        grassGenerator.add("mediumgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.MEDIUMGRASS).create());
        grassGenerator.add("tallgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BlockTallGrass.EnumType.GRASS).create());
        grassGenerator.add("doublegrass", 2, new GeneratorDoubleFlora.Builder().with(BlockDoublePlant.EnumPlantType.GRASS).create());
        this.addGenerator("leaf_piles", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(3.0f)).placeOn(BlockQueries.fertile)).with(BOPPlants.LEAFPILE).create());
        this.addGenerator("ferns", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(4.0f)).with(BlockTallGrass.EnumType.FERN).create());
        this.addGenerator("river_cane", GeneratorStage.FLOWERS, ((GeneratorReplacing.InnerBuilder<GeneratorColumns.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorColumns.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorColumns.Builder, G>)new GeneratorColumns.Builder()).amountPerChunk(5.0f).generationAttempts(24)).placeOn(BlockQueries.litFertileWaterside)).with(BlockBOPPlant.paging.getVariantState(BOPPlants.RIVERCANE)).minHeight(1).maxHeight(3).create());
        this.addGenerator("algae", GeneratorStage.LILYPAD, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(4.0f)).replace((Block)Blocks.field_150355_j)).with(BOPBlocks.coral.func_176223_P().func_177226_a((IProperty)BlockBOPCoral.VARIANT, (Comparable)BlockBOPCoral.CoralType.ALGAE))).scatterYMethod(GeneratorUtils.ScatterYMethod.AT_GROUND).create());
        this.addGenerator("bushes", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.5f)).with(BOPPlants.BUSH).create());
        this.addGenerator("topaz", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(BOPGems.TOPAZ).create());
    }
    
    @Override
    public void configure(final IConfigObj conf) {
        super.configure(conf);
        this.usualTopBlock = this.field_76752_A;
        this.alternateTopBlock = conf.getBlockState("alternateTopBlock", this.alternateTopBlock);
    }
    
    @Override
    public void func_180622_a(final World world, final Random rand, final ChunkPrimer primer, final int x, final int z, final double noise) {
        this.field_76752_A = ((noise + rand.nextDouble() * 3.0 > 1.8) ? this.alternateTopBlock : this.usualTopBlock);
        super.func_180622_a(world, rand, primer, x, z, noise);
    }
    
    public int func_180627_b(final BlockPos pos) {
        return this.getModdedBiomeGrassColor(12311892);
    }
    
    public int func_180625_c(final BlockPos pos) {
        return this.getModdedBiomeFoliageColor(12311892);
    }
}
