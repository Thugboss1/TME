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
import biomesoplenty.api.enums.BOPPlants;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.api.enums.BOPTrees;
import net.minecraft.block.BlockPlanks;
import biomesoplenty.common.world.generator.tree.GeneratorTwigletTree;
import biomesoplenty.common.world.generator.GeneratorWeighted;
import biomesoplenty.common.world.generator.GeneratorLakes;
import biomesoplenty.common.world.generator.GeneratorWaterside;
import net.minecraft.block.material.Material;
import biomesoplenty.common.world.generator.GeneratorFlora;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.init.Blocks;
import biomesoplenty.common.world.generator.GeneratorBlobs;
import biomesoplenty.api.generation.GeneratorStage;
import net.minecraft.world.biome.Biome;
import net.minecraft.entity.passive.EntityRabbit;
import biomesoplenty.api.biome.BOPBiomes;
import biomesoplenty.api.enums.BOPClimates;
import biomesoplenty.common.block.BlockBOPDirt;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPGrass;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.biome.BOPBiome;
import com.google.common.base.CaseFormat;
import java.util.Locale;

public class BiomeGenTundra extends BOPOverworldBiome
{
    public TundraType type;
    
    public BiomeGenTundra(final TundraType type) {
        super(type.name().toLowerCase(Locale.ENGLISH), new PropsBuilder(CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.UPPER_CAMEL, type.toString())).withGuiColour(10523734).withTemperature((type == TundraType.TUNDRA) ? 0.2f : 0.0f).withRainfall(0.5f));
        this.type = type;
        this.terrainSettings.avgHeight(64.0).heightVariation(5.0, 10.0).minHeight(59.0);
        this.field_76752_A = BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.SILTY);
        this.field_76753_B = BOPBlocks.dirt.func_176223_P().func_177226_a((IProperty)BlockBOPDirt.VARIANT, (Comparable)BlockBOPDirt.BOPDirtType.SILTY);
        if (type == TundraType.TUNDRA) {
            this.addWeight(BOPClimates.TUNDRA, 10);
        }
        this.canGenerateRivers = false;
        this.canSpawnInBiome = false;
        this.canGenerateVillages = false;
        if (BOPBiomes.gravel_beach.isPresent()) {
            this.beachBiomeLocation = ((BOPOverworldBiome)BOPBiomes.gravel_beach.get()).getResourceLocation();
        }
        this.field_76762_K.clear();
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityRabbit.class, 4, 2, 3));
        this.addGenerator("large_boulders", GeneratorStage.SAND, ((GeneratorReplacing.InnerBuilder<GeneratorBlobs.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorBlobs.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorBlobs.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorBlobs.Builder, G>)new GeneratorBlobs.Builder()).amountPerChunk(0.15f)).placeOn(this.field_76752_A)).with(Blocks.field_150347_e.func_176223_P()).minRadius(1.0f).maxRadius(3.0f).numBalls(3)).scatterYMethod(GeneratorUtils.ScatterYMethod.AT_SURFACE).create());
        this.addGenerator("small_boulders", GeneratorStage.SAND, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.3f)).replace(Material.field_151579_a)).placeOn(this.field_76752_A)).with(Blocks.field_150347_e.func_176223_P())).scatterYMethod(GeneratorUtils.ScatterYMethod.AT_SURFACE).create());
        this.addGenerator("gravel", GeneratorStage.SAND_PASS2, ((GeneratorReplacing.InnerBuilder<GeneratorWaterside.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorWaterside.Builder, G>)new GeneratorWaterside.Builder()).amountPerChunk(12.0f).maxRadius(7)).with(Blocks.field_150351_n.func_176223_P()).create());
        this.addGenerator("lakes", GeneratorStage.SAND, ((BOPGeneratorBase.InnerBuilder<GeneratorLakes.Builder, G>)new GeneratorLakes.Builder()).amountPerChunk(0.1f).waterLakeForBiome(this).create());
        final GeneratorWeighted treeGenerator = new GeneratorWeighted(4.0f);
        this.addGenerator("trees", GeneratorStage.TREE, treeGenerator);
        treeGenerator.add("twiglet", 1, ((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorTwigletTree.Builder, G>)new GeneratorTwigletTree.Builder()).minHeight(2)).maxHeight(2)).log(BlockPlanks.EnumType.OAK)).leaves(BOPTrees.MAPLE).create());
        treeGenerator.add("small_bush", 2, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).placeOn(this.field_76752_A)).replace(Material.field_151579_a)).withNonDecayingLeaf(BOPTrees.DEAD).create());
        this.addGenerator("dead_leaf_piles", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.3f)).placeOn(BlockQueries.fertile)).with(BOPPlants.DEADLEAFPILE)).generationAttempts(64).create());
        this.addGenerator("water_reeds", GeneratorStage.LILYPAD, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.2f)).with(BOPPlants.REED)).generationAttempts(32).create());
        final GeneratorWeighted grassGenerator = new GeneratorWeighted(1.5f);
        this.addGenerator("grass", GeneratorStage.GRASS, grassGenerator);
        grassGenerator.add("shortgrass", 4, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.SHORTGRASS).create());
        grassGenerator.add("mediumgrass", 2, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.MEDIUMGRASS).create());
        grassGenerator.add("tallgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BlockTallGrass.EnumType.GRASS).create());
        this.addGenerator("tanzanite", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(BOPGems.TANZANITE).create());
    }
    
    public int func_180627_b(final BlockPos pos) {
        return this.getModdedBiomeGrassColor(12027480);
    }
    
    public int func_180625_c(final BlockPos pos) {
        return this.getModdedBiomeFoliageColor(12686669);
    }
    
    public enum TundraType
    {
        TUNDRA, 
        SNOWY_TUNDRA;
    }
}
