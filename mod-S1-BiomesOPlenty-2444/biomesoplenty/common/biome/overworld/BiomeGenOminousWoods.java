// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import biomesoplenty.common.world.generator.GeneratorOreBase;
import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.common.world.generator.tree.GeneratorTreeBase;
import biomesoplenty.api.generation.BOPGeneratorBase;
import net.minecraft.world.gen.feature.WorldGenFossils;
import net.minecraftforge.event.terraingen.TerrainGen;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.api.enums.BOPGems;
import biomesoplenty.common.world.generator.GeneratorOreSingle;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.common.world.generator.GeneratorBramble;
import biomesoplenty.api.enums.BOPFlowers;
import biomesoplenty.common.world.generator.GeneratorFlora;
import net.minecraft.block.BlockTallGrass;
import biomesoplenty.api.enums.BOPPlants;
import biomesoplenty.common.world.generator.GeneratorGrass;
import net.minecraft.init.Blocks;
import biomesoplenty.common.world.generator.tree.GeneratorBigTree;
import biomesoplenty.common.world.generator.tree.GeneratorTaigaTree;
import net.minecraft.block.BlockOldLeaf;
import biomesoplenty.api.enums.BOPTrees;
import biomesoplenty.common.block.BlockBOPLeaves;
import biomesoplenty.api.enums.BOPWoods;
import biomesoplenty.common.world.generator.tree.GeneratorBasicTree;
import biomesoplenty.common.world.generator.GeneratorWeighted;
import biomesoplenty.api.generation.IGenerator;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.world.generator.GeneratorLakes;
import biomesoplenty.api.generation.GeneratorStage;
import biomesoplenty.api.enums.BOPClimates;
import biomesoplenty.common.block.BlockBOPDirt;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPGrass;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.biome.BOPBiome;

public class BiomeGenOminousWoods extends BOPOverworldBiome
{
    public BiomeGenOminousWoods() {
        super("ominous_woods", new PropsBuilder("Ominous Woods").withGuiColour(4145489).withTemperature(0.6f).withRainfall(0.6f).withWaterColor(1973030));
        this.terrainSettings.avgHeight(66.0).heightVariation(5.0, 10.0);
        this.skyColor = 3687520;
        this.field_76752_A = BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.LOAMY);
        this.field_76753_B = BOPBlocks.dirt.func_176223_P().func_177226_a((IProperty)BlockBOPDirt.VARIANT, (Comparable)BlockBOPDirt.BOPDirtType.LOAMY);
        this.canGenerateRivers = false;
        this.canGenerateVillages = false;
        this.canSpawnInBiome = false;
        this.beachBiomeLocation = null;
        this.fogColor = 3882316;
        this.fogDensity = 0.175f;
        this.addWeight(BOPClimates.COLD_SWAMP, 1);
        this.field_76762_K.clear();
        this.addGenerator("poison_lakes", GeneratorStage.SAND, ((BOPGeneratorBase.InnerBuilder<GeneratorLakes.Builder, G>)new GeneratorLakes.Builder()).amountPerChunk(0.1f).liquid(BOPBlocks.poison).frozenLiquid((IBlockState)null).create());
        final GeneratorWeighted treeGenerator = new GeneratorWeighted(11.0f);
        this.addGenerator("trees", GeneratorStage.TREE, treeGenerator);
        treeGenerator.add("willow_tree", 3, ((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorBasicTree.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)new GeneratorBasicTree.Builder()).log(BOPWoods.WILLOW)).leaves(BlockBOPLeaves.paging.getVariantState(BOPTrees.WILLOW).func_177226_a((IProperty)BlockOldLeaf.field_176236_b, (Comparable)false))).minHeight(5)).maxHeight(9)).maxLeavesRadius(2)).vine(BOPBlocks.willow_vine.func_176223_P()).create());
        treeGenerator.add("umbran_spruce", 4, ((GeneratorTreeBase.InnerBuilder<GeneratorTaigaTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTaigaTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTaigaTree.Builder, G>)new GeneratorTaigaTree.Builder()).log(BOPWoods.UMBRAN)).leaves(BOPTrees.UMBRAN)).maxHeight(20).create());
        treeGenerator.add("dead_tree", 2, ((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)new GeneratorBigTree.Builder()).minHeight(5)).maxHeight(12).foliageHeight(0).foliageDensity(0.5)).log(BOPWoods.DEAD)).leaves(Blocks.field_150350_a.func_176223_P()).create());
        treeGenerator.add("mega_umbran", 5, ((GeneratorTreeBase.InnerBuilder<GeneratorTaigaTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTaigaTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTaigaTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTaigaTree.Builder, G>)new GeneratorTaigaTree.Builder()).log(BOPWoods.UMBRAN)).leaves(BOPTrees.UMBRAN)).minHeight(20)).maxHeight(30).trunkWidth(2).create());
        treeGenerator.add("dying_tree", 1, ((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)new GeneratorBigTree.Builder()).minHeight(5)).maxHeight(12).foliageHeight(1)).log(BOPWoods.DEAD)).leaves(BOPTrees.DEAD).create());
        final GeneratorWeighted grassGenerator = new GeneratorWeighted(3.0f);
        this.addGenerator("grass", GeneratorStage.GRASS, grassGenerator);
        grassGenerator.add("shortgrass", 3, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.SHORTGRASS).create());
        grassGenerator.add("mediumgrass", 2, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.MEDIUMGRASS).create());
        grassGenerator.add("tallgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BlockTallGrass.EnumType.GRASS).create());
        final GeneratorWeighted flowerGenerator = new GeneratorWeighted(0.4f);
        this.addGenerator("flowers", GeneratorStage.FLOWERS, flowerGenerator);
        flowerGenerator.add("deathbloom", 2, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BOPFlowers.DEATHBLOOM).create());
        this.addGenerator("bramble", GeneratorStage.FLOWERS, ((BOPGeneratorBase.InnerBuilder<GeneratorBramble.Builder, G>)new GeneratorBramble.Builder().maxHeight(4).minLength(5).maxLength(15)).amountPerChunk(0.75f).create());
        this.addGenerator("poison_ivy", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.1f)).generationAttempts(16)).with(BOPPlants.POISONIVY).create());
        this.addGenerator("thorns", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.3f)).with(BOPPlants.THORN).create());
        this.addGenerator("dead_leaf_piles", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.3f)).placeOn(BlockQueries.fertile)).with(BOPPlants.DEADLEAFPILE).create());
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
        return this.getModdedBiomeGrassColor(4407643);
    }
    
    public int func_180625_c(final BlockPos pos) {
        return this.getModdedBiomeFoliageColor(5914982);
    }
}
