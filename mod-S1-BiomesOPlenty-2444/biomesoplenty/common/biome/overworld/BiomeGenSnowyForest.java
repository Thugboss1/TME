// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import biomesoplenty.common.world.generator.GeneratorOreBase;
import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.common.world.generator.tree.GeneratorTreeBase;
import net.minecraft.util.math.BlockPos;
import biomesoplenty.api.enums.BOPGems;
import biomesoplenty.common.world.generator.GeneratorOreSingle;
import biomesoplenty.api.enums.BOPFlowers;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.common.world.generator.GeneratorFlora;
import net.minecraft.block.BlockTallGrass;
import biomesoplenty.api.enums.BOPPlants;
import biomesoplenty.common.world.generator.GeneratorGrass;
import biomesoplenty.common.world.generator.tree.GeneratorBigTree;
import biomesoplenty.api.enums.BOPTrees;
import biomesoplenty.common.world.generator.tree.GeneratorBasicTree;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.generation.GeneratorStage;
import biomesoplenty.common.world.generator.GeneratorWeighted;
import biomesoplenty.api.enums.BOPClimates;
import net.minecraft.world.biome.Biome;
import net.minecraft.entity.passive.EntityRabbit;
import biomesoplenty.common.block.BlockBOPDirt;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPGrass;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.biome.BOPBiome;

public class BiomeGenSnowyForest extends BOPOverworldBiome
{
    public BiomeGenSnowyForest() {
        super("snowy_forest", new PropsBuilder("Snowy Forest").withGuiColour(11261628).withSnowEnabled().withTemperature(-0.25f).withRainfall(0.5f));
        this.terrainSettings.avgHeight(66.0).heightVariation(6.0, 21.0);
        this.field_76752_A = BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.SILTY);
        this.field_76753_B = BOPBlocks.dirt.func_176223_P().func_177226_a((IProperty)BlockBOPDirt.VARIANT, (Comparable)BlockBOPDirt.BOPDirtType.SILTY);
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityRabbit.class, 4, 2, 3));
        this.canGenerateVillages = false;
        this.addWeight(BOPClimates.TUNDRA, 7);
        final GeneratorWeighted treeGenerator = new GeneratorWeighted(3.0f);
        this.addGenerator("trees", GeneratorStage.TREE, treeGenerator);
        treeGenerator.add("oak", 3, ((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)new GeneratorBasicTree.Builder()).leaves(BOPTrees.DEAD).create());
        treeGenerator.add("dying_tree", 1, ((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)new GeneratorBigTree.Builder()).minHeight(5)).maxHeight(12).foliageHeight(2)).leaves(BOPTrees.DEAD).create());
        final GeneratorWeighted grassGenerator = new GeneratorWeighted(1.0f);
        this.addGenerator("grass", GeneratorStage.GRASS, grassGenerator);
        grassGenerator.add("shortgrass", 2, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.SHORTGRASS).create());
        grassGenerator.add("mediumgrass", 2, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.MEDIUMGRASS).create());
        grassGenerator.add("tallgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BlockTallGrass.EnumType.GRASS).create());
        this.addGenerator("leaf_piles", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.1f)).placeOn(BlockQueries.fertile)).with(BOPPlants.LEAFPILE).create());
        this.addGenerator("dead_leaf_piles", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.4f)).placeOn(BlockQueries.fertile)).with(BOPPlants.DEADLEAFPILE).create());
        final GeneratorWeighted flowerGenerator = new GeneratorWeighted(0.3f);
        this.addGenerator("flowers", GeneratorStage.FLOWERS, flowerGenerator);
        flowerGenerator.add("violets", 1, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BOPFlowers.VIOLET).create());
        this.addGenerator("tanzanite", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(BOPGems.TANZANITE).create());
    }
    
    public int func_180627_b(final BlockPos pos) {
        return this.getModdedBiomeGrassColor(12362085);
    }
    
    public int func_180625_c(final BlockPos pos) {
        return this.getModdedBiomeFoliageColor(12362085);
    }
}
