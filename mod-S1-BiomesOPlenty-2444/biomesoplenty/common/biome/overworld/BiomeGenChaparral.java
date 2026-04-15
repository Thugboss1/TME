// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import biomesoplenty.common.world.generator.GeneratorOreBase;
import biomesoplenty.common.world.generator.tree.GeneratorTreeBase;
import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.api.generation.BOPGeneratorBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.ChunkPrimer;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.api.config.IConfigObj;
import biomesoplenty.api.block.IBlockPosQuery;
import biomesoplenty.api.enums.BOPGems;
import biomesoplenty.common.world.generator.GeneratorOreSingle;
import biomesoplenty.api.block.BlockQueries;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockPlanks;
import biomesoplenty.common.world.generator.tree.GeneratorTwigletTree;
import biomesoplenty.api.enums.BOPPlants;
import net.minecraft.block.BlockTallGrass;
import biomesoplenty.common.world.generator.GeneratorGrass;
import net.minecraft.block.BlockFlower;
import biomesoplenty.common.world.generator.GeneratorFlora;
import net.minecraft.block.BlockDoublePlant;
import biomesoplenty.common.world.generator.GeneratorDoubleFlora;
import biomesoplenty.common.world.generator.GeneratorWeighted;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPGrass;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.world.generator.GeneratorSplotches;
import biomesoplenty.common.util.block.BlockQuery;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.common.world.generator.GeneratorWaterside;
import biomesoplenty.api.generation.GeneratorStage;
import net.minecraft.entity.passive.EntityRabbit;
import net.minecraft.entity.passive.EntityDonkey;
import net.minecraft.world.biome.Biome;
import net.minecraft.entity.passive.EntityHorse;
import net.minecraft.init.Blocks;
import biomesoplenty.api.enums.BOPClimates;
import biomesoplenty.common.biome.BOPBiome;
import net.minecraft.block.state.IBlockState;

public class BiomeGenChaparral extends BOPOverworldBiome
{
    public IBlockState usualTopBlock;
    public IBlockState usualFillerBlock;
    public IBlockState alternateTopBlock;
    public IBlockState alternateFillerBlock;
    
    public BiomeGenChaparral() {
        super("chaparral", new PropsBuilder("Chaparral").withGuiColour(12899957).withTemperature(0.8f).withRainfall(0.4f));
        this.terrainSettings.avgHeight(80.0).heightVariation(10.0, 20.0);
        this.addWeight(BOPClimates.MEDITERANEAN, 10);
        this.usualTopBlock = this.field_76752_A;
        this.usualFillerBlock = this.field_76753_B;
        this.alternateTopBlock = Blocks.field_150348_b.func_176223_P();
        this.alternateFillerBlock = Blocks.field_150348_b.func_176223_P();
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityHorse.class, 1, 2, 6));
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityDonkey.class, 1, 1, 1));
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityRabbit.class, 4, 2, 3));
        this.canGenerateVillages = true;
        this.addGenerator("sand", GeneratorStage.SAND_PASS2, ((GeneratorReplacing.InnerBuilder<GeneratorWaterside.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorWaterside.Builder, G>)new GeneratorWaterside.Builder()).amountPerChunk(3.0f).maxRadius(7)).with(Blocks.field_150354_m.func_176223_P()).create());
        final IBlockPosQuery emptyStoneOrGrass = BlockQuery.buildAnd().withAirAbove().states(this.field_76752_A, Blocks.field_150348_b.func_176223_P()).create();
        this.addGenerator("stone_patches", GeneratorStage.SAND, ((GeneratorReplacing.InnerBuilder<GeneratorSplotches.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorSplotches.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorSplotches.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorSplotches.Builder, G>)new GeneratorSplotches.Builder()).amountPerChunk(4.0f).splotchSize(15)).replace(emptyStoneOrGrass)).with(BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.OVERGROWN_STONE))).scatterYMethod(GeneratorUtils.ScatterYMethod.AT_SURFACE).create());
        final GeneratorWeighted flowerGenerator = new GeneratorWeighted(0.5f);
        this.addGenerator("flowers", GeneratorStage.FLOWERS, flowerGenerator);
        flowerGenerator.add("rose", 8, ((BOPGeneratorBase.InnerBuilder<GeneratorDoubleFlora.Builder, G>)new GeneratorDoubleFlora.Builder()).amountPerChunk(1.0f).with(BlockDoublePlant.EnumPlantType.ROSE).create());
        flowerGenerator.add("syringa", 4, ((BOPGeneratorBase.InnerBuilder<GeneratorDoubleFlora.Builder, G>)new GeneratorDoubleFlora.Builder()).amountPerChunk(1.0f).with(BlockDoublePlant.EnumPlantType.SYRINGA).create());
        flowerGenerator.add("dandelion", 1, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BlockFlower.EnumFlowerType.DANDELION).create());
        flowerGenerator.add("poppy", 1, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BlockFlower.EnumFlowerType.POPPY).create());
        final GeneratorWeighted grassGenerator = new GeneratorWeighted(1.5f);
        this.addGenerator("grass", GeneratorStage.GRASS, grassGenerator);
        grassGenerator.add("tallgrass", 2, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BlockTallGrass.EnumType.GRASS).create());
        grassGenerator.add("shortgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.SHORTGRASS).create());
        grassGenerator.add("mediumgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.MEDIUMGRASS).create());
        final GeneratorWeighted treeGenerator = new GeneratorWeighted(7.0f);
        this.addGenerator("trees", GeneratorStage.TREE, treeGenerator);
        treeGenerator.add("twiglet", 3, ((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)new GeneratorTwigletTree.Builder()).minHeight(2)).maxHeight(2)).log(BlockPlanks.EnumType.OAK)).leaves(BlockPlanks.EnumType.OAK).create());
        treeGenerator.add("small_bush", 1, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).placeOn(this.field_76752_A)).replace(Material.field_151579_a)).withNonDecayingLeaf(BlockPlanks.EnumType.OAK).create());
        this.addGenerator("berry_bushes", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.1f)).with(BOPPlants.BERRYBUSH).create());
        this.addGenerator("bushes", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.75f)).with(BOPPlants.BUSH).create());
        this.addGenerator("leaf_piles", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(1.0f)).placeOn(BlockQueries.fertile)).with(BOPPlants.LEAFPILE).create());
        this.addGenerator("dead_leaf_piles", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.5f)).placeOn(BlockQueries.fertile)).with(BOPPlants.DEADLEAFPILE).create());
        this.addGenerator("water_reeds", GeneratorStage.LILYPAD, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.2f)).with(BOPPlants.REED)).generationAttempts(32).create());
        this.addGenerator("peridot", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(BOPGems.PERIDOT).create());
    }
    
    @Override
    public void configure(final IConfigObj conf) {
        super.configure(conf);
        this.usualTopBlock = this.field_76752_A;
        this.usualFillerBlock = this.field_76753_B;
        this.alternateTopBlock = conf.getBlockState("alternateTopBlock", this.alternateTopBlock);
        this.alternateFillerBlock = conf.getBlockState("alternateFillerBlock", this.alternateFillerBlock);
    }
    
    @Override
    public void func_180622_a(final World world, final Random rand, final ChunkPrimer primer, final int x, final int z, final double noise) {
        this.field_76752_A = ((noise + rand.nextDouble() * 1.0 > 2.0) ? this.alternateTopBlock : this.usualTopBlock);
        this.field_76753_B = ((noise + rand.nextDouble() * 1.0 > 2.0) ? this.alternateFillerBlock : this.usualFillerBlock);
        super.func_180622_a(world, rand, primer, x, z, noise);
    }
    
    public int func_180627_b(final BlockPos pos) {
        return this.getModdedBiomeGrassColor(12899957);
    }
}
