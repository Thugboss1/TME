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
import biomesoplenty.api.enums.BOPGems;
import biomesoplenty.common.world.generator.GeneratorOreSingle;
import net.minecraft.block.BlockTallGrass;
import biomesoplenty.api.enums.BOPPlants;
import biomesoplenty.common.world.generator.GeneratorGrass;
import biomesoplenty.common.world.generator.tree.GeneratorBigTree;
import net.minecraft.block.material.Material;
import biomesoplenty.common.world.generator.GeneratorFlora;
import biomesoplenty.api.enums.BOPTrees;
import biomesoplenty.api.enums.BOPWoods;
import biomesoplenty.common.world.generator.tree.GeneratorTwigletTree;
import net.minecraft.block.BlockPlanks;
import biomesoplenty.common.world.generator.tree.GeneratorBasicTree;
import biomesoplenty.common.world.generator.GeneratorWeighted;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.world.generator.GeneratorLakes;
import biomesoplenty.api.generation.IGenerator;
import net.minecraft.init.Blocks;
import biomesoplenty.common.world.generator.GeneratorWaterside;
import biomesoplenty.api.generation.GeneratorStage;
import net.minecraft.world.biome.Biome;
import net.minecraft.entity.passive.EntityRabbit;
import biomesoplenty.api.enums.BOPClimates;
import biomesoplenty.common.block.BlockBOPDirt;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPGrass;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.biome.BOPBiome;

public class BiomeGenBrushland extends BOPOverworldBiome
{
    public BiomeGenBrushland() {
        super("brushland", new PropsBuilder("Brushland").withGuiColour(13025691).withTemperature(1.5f).withRainfall(0.1f).withRainDisabled());
        this.terrainSettings.avgHeight(66.0).heightVariation(3.0, 20.0);
        this.field_76752_A = BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.SANDY);
        this.field_76753_B = BOPBlocks.dirt.func_176223_P().func_177226_a((IProperty)BlockBOPDirt.VARIANT, (Comparable)BlockBOPDirt.BOPDirtType.SANDY);
        this.addWeight(BOPClimates.SAVANNA, 10);
        this.canGenerateVillages = true;
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityRabbit.class, 4, 2, 3));
        this.addGenerator("sand", GeneratorStage.SAND_PASS2, ((GeneratorReplacing.InnerBuilder<GeneratorWaterside.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorWaterside.Builder, G>)new GeneratorWaterside.Builder()).amountPerChunk(4.0f).maxRadius(7)).with(Blocks.field_150354_m.func_176223_P()).create());
        this.addGenerator("quicksand", GeneratorStage.SAND, ((BOPGeneratorBase.InnerBuilder<GeneratorLakes.Builder, G>)new GeneratorLakes.Builder()).amountPerChunk(0.2f).liquid(BOPBlocks.sand).frozenLiquid((IBlockState)null).create());
        final GeneratorWeighted treeGenerator = new GeneratorWeighted(6.0f);
        this.addGenerator("trees", GeneratorStage.TREE, treeGenerator);
        treeGenerator.add("brush", 1, ((GeneratorBasicTree.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)new GeneratorBasicTree.Builder()).log(BlockPlanks.EnumType.ACACIA)).leaves(BlockPlanks.EnumType.ACACIA)).minHeight(3)).maxHeight(5)).leafLayers(2).create());
        treeGenerator.add("brush_twiglet", 2, ((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)new GeneratorTwigletTree.Builder()).minHeight(1)).maxHeight(2)).log(BOPWoods.EBONY)).leaves(BOPTrees.EBONY).create());
        treeGenerator.add("jungle_twiglet", 1, ((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)new GeneratorTwigletTree.Builder()).minHeight(2)).maxHeight(2)).log(BlockPlanks.EnumType.JUNGLE)).leaves(BlockPlanks.EnumType.JUNGLE)).trunkFruit(Blocks.field_150375_by.func_176223_P()).create());
        treeGenerator.add("brush_bush", 3, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).placeOn(this.field_76752_A)).replace(Material.field_151579_a)).withNonDecayingLeaf(BlockPlanks.EnumType.OAK)).generationAttempts(8).create());
        treeGenerator.add("decaying_tree", 2, ((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorBigTree.Builder, G>)new GeneratorBigTree.Builder()).amountPerChunk(1.0f)).log(BOPWoods.EBONY)).leaves(BOPTrees.EBONY)).minHeight(4)).maxHeight(10).foliageHeight(1).create());
        final GeneratorWeighted grassGenerator = new GeneratorWeighted(9.0f);
        this.addGenerator("grass", GeneratorStage.GRASS, grassGenerator);
        grassGenerator.add("shortgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.SHORTGRASS).create());
        grassGenerator.add("mediumgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.MEDIUMGRASS).create());
        grassGenerator.add("tallgrass", 2, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BlockTallGrass.EnumType.GRASS).create());
        this.addGenerator("thorns", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.25f)).with(BOPPlants.THORN).create());
        this.addGenerator("ruby", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(BOPGems.RUBY).create());
    }
    
    public void func_180624_a(final World worldIn, final Random rand, final BlockPos pos) {
        super.func_180624_a(worldIn, rand, pos);
        if (TerrainGen.decorate(worldIn, rand, pos, DecorateBiomeEvent.Decorate.EventType.FOSSIL) && rand.nextInt(64) == 0) {
            new WorldGenFossils().func_180709_b(worldIn, rand, pos);
        }
    }
    
    public int func_180627_b(final BlockPos pos) {
        return this.getModdedBiomeGrassColor(13025691);
    }
    
    public int func_180625_c(final BlockPos pos) {
        return this.getModdedBiomeFoliageColor(11778675);
    }
}
