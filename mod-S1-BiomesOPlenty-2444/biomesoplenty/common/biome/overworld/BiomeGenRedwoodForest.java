// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import biomesoplenty.common.world.generator.GeneratorOreBase;
import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.common.world.generator.tree.GeneratorTreeBase;
import net.minecraft.world.chunk.ChunkPrimer;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.api.config.IConfigObj;
import biomesoplenty.api.enums.BOPGems;
import biomesoplenty.common.world.generator.GeneratorOreSingle;
import net.minecraft.block.BlockTallGrass;
import biomesoplenty.common.world.generator.GeneratorGrass;
import biomesoplenty.api.enums.BOPPlants;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.common.world.generator.GeneratorFlora;
import net.minecraft.block.BlockDoublePlant;
import biomesoplenty.common.world.generator.GeneratorDoubleFlora;
import biomesoplenty.common.world.generator.tree.GeneratorBigTree;
import biomesoplenty.common.world.generator.tree.GeneratorBush;
import biomesoplenty.api.enums.BOPTrees;
import biomesoplenty.api.enums.BOPWoods;
import biomesoplenty.common.world.generator.tree.GeneratorRedwoodTree;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.generation.GeneratorStage;
import biomesoplenty.common.world.generator.GeneratorWeighted;
import biomesoplenty.api.enums.BOPClimates;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDirt;
import net.minecraft.init.Blocks;
import biomesoplenty.common.biome.BOPBiome;
import com.google.common.base.CaseFormat;
import java.util.Locale;
import net.minecraft.block.state.IBlockState;

public class BiomeGenRedwoodForest extends BOPOverworldBiome
{
    public IBlockState usualTopBlock;
    public IBlockState alternateTopBlock;
    public ForestType type;
    
    public BiomeGenRedwoodForest(final ForestType type) {
        super(type.name().toLowerCase(Locale.ENGLISH), new PropsBuilder(CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.UPPER_CAMEL, type.toString())).withGuiColour(7187004).withTemperature(0.7f).withRainfall(0.7f));
        this.type = type;
        this.terrainSettings.avgHeight(70.0).heightVariation(4.0, 10.0);
        this.field_76752_A = Blocks.field_150346_d.func_176223_P().func_177226_a((IProperty)BlockDirt.field_176386_a, (Comparable)BlockDirt.DirtType.PODZOL);
        this.usualTopBlock = this.field_76752_A;
        this.alternateTopBlock = this.field_76752_A;
        this.canSpawnInBiome = false;
        this.canGenerateVillages = false;
        this.canGenerateRivers = false;
        if (type == ForestType.REDWOOD_FOREST) {
            this.addWeight(BOPClimates.WARM_TEMPERATE, 7);
            final GeneratorWeighted treeGenerator = new GeneratorWeighted(15.0f);
            this.addGenerator("trees", GeneratorStage.TREE, treeGenerator);
            treeGenerator.add("redwood", 6, ((GeneratorTreeBase.InnerBuilder<GeneratorRedwoodTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorRedwoodTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorRedwoodTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorRedwoodTree.Builder, G>)new GeneratorRedwoodTree.Builder()).log(BOPWoods.REDWOOD)).leaves(BOPTrees.REDWOOD)).minHeight(45)).maxHeight(60).trunkWidth(3).create());
            treeGenerator.add("redwood_medium", 4, ((GeneratorTreeBase.InnerBuilder<GeneratorRedwoodTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorRedwoodTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorRedwoodTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorRedwoodTree.Builder, G>)new GeneratorRedwoodTree.Builder()).log(BOPWoods.REDWOOD)).leaves(BOPTrees.REDWOOD)).minHeight(25)).maxHeight(40).trunkWidth(2).create());
            treeGenerator.add("redwood_small", 2, ((GeneratorTreeBase.InnerBuilder<GeneratorRedwoodTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorRedwoodTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorRedwoodTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorRedwoodTree.Builder, G>)new GeneratorRedwoodTree.Builder()).log(BOPWoods.REDWOOD)).leaves(BOPTrees.REDWOOD)).minHeight(10)).maxHeight(30).trunkWidth(1).create());
            treeGenerator.add("oak_bush", 1, ((GeneratorTreeBase.InnerBuilder<GeneratorBush.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorBush.Builder, G>)new GeneratorBush.Builder()).amountPerChunk(3.0f)).maxHeight(2).create());
            treeGenerator.add("oak_tree", 1, ((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorBigTree.Builder, G>)new GeneratorBigTree.Builder()).amountPerChunk(1.0f)).minHeight(4)).maxHeight(10).foliageHeight(1).create());
            this.addGenerator("double_fern", GeneratorStage.FLOWERS, ((BOPGeneratorBase.InnerBuilder<GeneratorDoubleFlora.Builder, G>)new GeneratorDoubleFlora.Builder()).amountPerChunk(5.0f).with(BlockDoublePlant.EnumPlantType.FERN).create());
        }
        if (type == ForestType.REDWOOD_FOREST_EDGE) {
            this.hasBiomeEssence = false;
            this.alternateTopBlock = Blocks.field_150349_c.func_176223_P();
            final GeneratorWeighted treeGenerator = new GeneratorWeighted(8.0f);
            this.addGenerator("trees", GeneratorStage.TREE, treeGenerator);
            treeGenerator.add("redwood_small", 6, ((GeneratorTreeBase.InnerBuilder<GeneratorRedwoodTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorRedwoodTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorRedwoodTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorRedwoodTree.Builder, G>)new GeneratorRedwoodTree.Builder()).log(BOPWoods.REDWOOD)).leaves(BOPTrees.REDWOOD)).minHeight(10)).maxHeight(30).trunkWidth(1).create());
            treeGenerator.add("redwood_medium", 1, ((GeneratorTreeBase.InnerBuilder<GeneratorRedwoodTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorRedwoodTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorRedwoodTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorRedwoodTree.Builder, G>)new GeneratorRedwoodTree.Builder()).log(BOPWoods.REDWOOD)).leaves(BOPTrees.REDWOOD)).minHeight(25)).maxHeight(40).trunkWidth(2).create());
            treeGenerator.add("oak_bush", 2, ((GeneratorTreeBase.InnerBuilder<GeneratorBush.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorBush.Builder, G>)new GeneratorBush.Builder()).amountPerChunk(3.0f)).maxHeight(2).create());
            treeGenerator.add("oak_tree", 1, ((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorBigTree.Builder, G>)new GeneratorBigTree.Builder()).amountPerChunk(1.0f)).minHeight(4)).maxHeight(10).foliageHeight(1).create());
        }
        this.addGenerator("dead_leaf_piles", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.1f)).placeOn(BlockQueries.fertile)).with(BOPPlants.DEADLEAFPILE).create());
        this.addGenerator("leaf_piles", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.2f)).placeOn(BlockQueries.fertile)).with(BOPPlants.LEAFPILE)).generationAttempts(64).create());
        this.addGenerator("sprouts", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.25f)).with(BOPPlants.SPROUT).create());
        this.addGenerator("brown_mushrooms", GeneratorStage.SHROOM, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.2f)).generationAttempts(16)).with(Blocks.field_150338_P.func_176223_P()).create());
        this.addGenerator("red_mushrooms", GeneratorStage.SHROOM, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.1f)).generationAttempts(16)).with(Blocks.field_150337_Q.func_176223_P()).create());
        final GeneratorWeighted grassGenerator = new GeneratorWeighted(4.0f);
        this.addGenerator("grass", GeneratorStage.GRASS, grassGenerator);
        grassGenerator.add("fern", 8, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BlockTallGrass.EnumType.FERN).create());
        grassGenerator.add("tallgrass", 2, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BlockTallGrass.EnumType.GRASS)).generationAttempts(128).create());
        this.addGenerator("amber", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(BOPGems.AMBER).create());
    }
    
    @Override
    public void configure(final IConfigObj conf) {
        super.configure(conf);
        this.usualTopBlock = this.field_76752_A;
        this.alternateTopBlock = conf.getBlockState("alternateTopBlock", this.alternateTopBlock);
    }
    
    @Override
    public void func_180622_a(final World world, final Random rand, final ChunkPrimer primer, final int x, final int z, final double noise) {
        this.field_76752_A = ((noise + rand.nextDouble() * 3.0 > 1.5) ? this.alternateTopBlock : this.usualTopBlock);
        super.func_180622_a(world, rand, primer, x, z, noise);
    }
    
    public enum ForestType
    {
        REDWOOD_FOREST, 
        REDWOOD_FOREST_EDGE;
    }
}
