// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import biomesoplenty.common.world.generator.GeneratorOreBase;
import biomesoplenty.common.world.generator.tree.GeneratorTreeBase;
import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.api.generation.BOPGeneratorBase;
import net.minecraft.util.math.BlockPos;
import biomesoplenty.api.enums.BOPGems;
import biomesoplenty.common.world.generator.GeneratorOreSingle;
import net.minecraft.block.BlockTallGrass;
import biomesoplenty.common.world.generator.GeneratorGrass;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.api.enums.BOPPlants;
import biomesoplenty.common.world.generator.GeneratorFlora;
import biomesoplenty.api.enums.BOPWoods;
import biomesoplenty.common.world.generator.tree.GeneratorBasicTree;
import biomesoplenty.api.enums.BOPTrees;
import biomesoplenty.common.world.generator.tree.GeneratorBigTree;
import biomesoplenty.common.world.generator.tree.GeneratorTaigaTree;
import biomesoplenty.common.world.generator.GeneratorWeighted;
import biomesoplenty.api.generation.IGenerator;
import net.minecraft.init.Blocks;
import biomesoplenty.common.world.generator.GeneratorWaterside;
import biomesoplenty.api.generation.GeneratorStage;
import biomesoplenty.api.enums.BOPClimates;
import biomesoplenty.api.biome.BOPBiomes;
import biomesoplenty.common.block.BlockBOPDirt;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPGrass;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.biome.BOPBiome;

public class BiomeGenDeadForest extends BOPOverworldBiome
{
    public BiomeGenDeadForest() {
        super("dead_forest", new PropsBuilder("Dead Forest").withGuiColour(12362085).withTemperature(0.3f).withRainfall(0.3f));
        this.terrainSettings.avgHeight(68.0).heightVariation(8.0, 25.0);
        this.field_76752_A = BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.LOAMY);
        this.field_76753_B = BOPBlocks.dirt.func_176223_P().func_177226_a((IProperty)BlockBOPDirt.VARIANT, (Comparable)BlockBOPDirt.BOPDirtType.LOAMY);
        this.canSpawnInBiome = false;
        this.canGenerateVillages = false;
        if (BOPBiomes.gravel_beach.isPresent()) {
            this.beachBiomeLocation = ((BOPOverworldBiome)BOPBiomes.gravel_beach.get()).getResourceLocation();
        }
        this.addWeight(BOPClimates.BOREAL, 3);
        this.addGenerator("gravel", GeneratorStage.SAND_PASS2, ((GeneratorReplacing.InnerBuilder<GeneratorWaterside.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorWaterside.Builder, G>)new GeneratorWaterside.Builder()).amountPerChunk(4.0f).maxRadius(7)).with(Blocks.field_150351_n.func_176223_P()).create());
        final GeneratorWeighted treeGenerator = new GeneratorWeighted(2.5f);
        this.addGenerator("trees", GeneratorStage.TREE, treeGenerator);
        treeGenerator.add("spruce", 3, ((GeneratorTreeBase.InnerBuilder<GeneratorTaigaTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTaigaTree.Builder, G>)new GeneratorTaigaTree.Builder()).minHeight(6)).maxHeight(16).create());
        treeGenerator.add("dying_tree", 5, ((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)new GeneratorBigTree.Builder()).minHeight(5)).maxHeight(12).foliageHeight(2)).leaves(BOPTrees.DEAD).create());
        treeGenerator.add("oak", 3, ((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)new GeneratorBasicTree.Builder()).leaves(BOPTrees.DEAD).create());
        treeGenerator.add("dead_tree", 1, ((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)new GeneratorBigTree.Builder()).minHeight(5)).maxHeight(12).foliageHeight(0).foliageDensity(0.5)).log(BOPWoods.DEAD)).leaves(Blocks.field_150350_a.func_176223_P()).create());
        this.addGenerator("thorns", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.3f)).with(BOPPlants.THORN).create());
        this.addGenerator("water_reeds", GeneratorStage.LILYPAD, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.8f)).with(BOPPlants.REED)).generationAttempts(32).create());
        this.addGenerator("dead_leaf_piles", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(3.5f)).placeOn(BlockQueries.fertile)).with(BOPPlants.DEADLEAFPILE)).generationAttempts(64).create());
        final GeneratorWeighted grassGenerator = new GeneratorWeighted(1.0f);
        this.addGenerator("grass", GeneratorStage.GRASS, grassGenerator);
        grassGenerator.add("shortgrass", 4, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.SHORTGRASS).create());
        grassGenerator.add("mediumgrass", 3, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.MEDIUMGRASS).create());
        grassGenerator.add("dead_bushes", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BlockTallGrass.EnumType.DEAD_BUSH).create());
        this.addGenerator("tanzanite", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(BOPGems.TANZANITE).create());
    }
    
    public int func_180627_b(final BlockPos pos) {
        return this.getModdedBiomeGrassColor(12362085);
    }
    
    public int func_180625_c(final BlockPos pos) {
        return this.getModdedBiomeFoliageColor(12362085);
    }
}
