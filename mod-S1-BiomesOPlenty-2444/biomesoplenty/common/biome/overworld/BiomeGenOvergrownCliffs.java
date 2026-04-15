// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import biomesoplenty.common.world.generator.GeneratorOreBase;
import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.common.world.generator.tree.GeneratorTreeBase;
import net.minecraft.world.chunk.ChunkPrimer;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.api.config.IConfigObj;
import biomesoplenty.common.world.generator.GeneratorOreSingle;
import net.minecraft.block.BlockTallGrass;
import biomesoplenty.common.world.generator.GeneratorGrass;
import net.minecraft.block.BlockFlower;
import biomesoplenty.api.enums.BOPFlowers;
import biomesoplenty.api.enums.BOPPlants;
import biomesoplenty.common.world.generator.GeneratorFlora;
import net.minecraft.block.BlockPlanks;
import biomesoplenty.common.world.generator.tree.GeneratorTwigletTree;
import biomesoplenty.common.world.generator.tree.GeneratorBush;
import biomesoplenty.common.world.generator.tree.GeneratorMahoganyTree;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.generation.GeneratorStage;
import biomesoplenty.common.world.generator.GeneratorWeighted;
import net.minecraft.entity.passive.EntityParrot;
import net.minecraft.world.biome.Biome;
import net.minecraft.entity.passive.EntityOcelot;
import biomesoplenty.api.enums.BOPClimates;
import net.minecraft.init.Blocks;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPGrass;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.biome.BOPBiome;
import net.minecraft.block.state.IBlockState;

public class BiomeGenOvergrownCliffs extends BOPOverworldBiome
{
    public IBlockState usualTopBlock;
    public IBlockState usualFillerBlock;
    public IBlockState alternateTopBlock;
    public IBlockState alternateFillerBlock;
    
    public BiomeGenOvergrownCliffs() {
        super("overgrown_cliffs", new PropsBuilder("Overgrown Cliffs").withGuiColour(8373350).withTemperature(0.95f).withRainfall(0.75f));
        this.terrainSettings.avgHeight(70.0).heightVariation(5.0, 100.0).octaves(1.0, 1.0, 1.0, 1.0, 0.0, 0.0).sidewaysNoise(0.0);
        this.canGenerateRivers = false;
        this.canSpawnInBiome = false;
        this.canGenerateVillages = false;
        this.field_76752_A = BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.OVERGROWN_STONE);
        this.field_76753_B = Blocks.field_150348_b.func_176223_P();
        this.usualTopBlock = this.field_76752_A;
        this.usualFillerBlock = this.field_76753_B;
        this.alternateTopBlock = Blocks.field_150349_c.func_176223_P();
        this.alternateFillerBlock = Blocks.field_150346_d.func_176223_P();
        this.addWeight(BOPClimates.TROPICAL, 2);
        this.beachBiomeLocation = null;
        this.field_76762_K.clear();
        this.field_76761_J.add(new Biome.SpawnListEntry((Class)EntityOcelot.class, 2, 1, 1));
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityParrot.class, 40, 1, 2));
        final GeneratorWeighted treeGenerator = new GeneratorWeighted(40.0f);
        this.addGenerator("trees", GeneratorStage.TREE, treeGenerator);
        treeGenerator.add("mahogany", 1, ((GeneratorTreeBase.InnerBuilder<GeneratorMahoganyTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorMahoganyTree.Builder, G>)new GeneratorMahoganyTree.Builder()).minHeight(5)).maxHeight(10).create());
        treeGenerator.add("oak_bush", 8, ((GeneratorTreeBase.InnerBuilder<GeneratorBush.Builder, G>)new GeneratorBush.Builder()).maxHeight(2).create());
        treeGenerator.add("jungle_twiglet", 2, ((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)new GeneratorTwigletTree.Builder()).minHeight(2)).maxHeight(2)).log(BlockPlanks.EnumType.JUNGLE)).leaves(BlockPlanks.EnumType.JUNGLE)).trunkFruit(Blocks.field_150375_by.func_176223_P()).create());
        this.addGenerator("sprouts", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.25f)).with(BOPPlants.SPROUT).create());
        final GeneratorWeighted flowerGenerator = new GeneratorWeighted(1.5f);
        this.addGenerator("flowers", GeneratorStage.FLOWERS, flowerGenerator);
        flowerGenerator.add("orange_cosmos", 4, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BOPFlowers.ORANGE_COSMOS).create());
        flowerGenerator.add("dandelion", 1, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BlockFlower.EnumFlowerType.DANDELION).create());
        flowerGenerator.add("poppy", 1, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BlockFlower.EnumFlowerType.POPPY).create());
        final GeneratorWeighted grassGenerator = new GeneratorWeighted(2.0f);
        this.addGenerator("grass", GeneratorStage.GRASS, grassGenerator);
        grassGenerator.add("shortgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.SHORTGRASS).create());
        grassGenerator.add("mediumgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.MEDIUMGRASS).create());
        grassGenerator.add("tallgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BlockTallGrass.EnumType.GRASS).create());
        this.addGenerator("emeralds", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(Blocks.field_150412_bA.func_176223_P()).create());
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
        this.field_76752_A = ((noise + rand.nextDouble() * 1.0 > 1.8) ? this.alternateTopBlock : this.usualTopBlock);
        this.field_76753_B = ((noise + rand.nextDouble() * 1.0 > 1.8) ? this.alternateFillerBlock : this.usualFillerBlock);
        super.func_180622_a(world, rand, primer, x, z, noise);
    }
}
