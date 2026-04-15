// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import biomesoplenty.common.world.generator.GeneratorOreBase;
import biomesoplenty.common.world.generator.tree.GeneratorTreeBase;
import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.api.block.IBlockPosQuery;
import biomesoplenty.common.world.generator.GeneratorOreSingle;
import biomesoplenty.common.block.BlockBOPDoublePlant;
import biomesoplenty.common.world.generator.GeneratorDoubleFlora;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.common.world.generator.GeneratorFlora;
import biomesoplenty.api.enums.BOPPlants;
import net.minecraft.block.BlockTallGrass;
import biomesoplenty.common.world.generator.GeneratorGrass;
import biomesoplenty.common.world.generator.tree.GeneratorBasicTree;
import biomesoplenty.api.enums.BOPTrees;
import biomesoplenty.api.enums.BOPWoods;
import biomesoplenty.common.world.generator.tree.GeneratorPineTree;
import biomesoplenty.common.world.generator.GeneratorWeighted;
import net.minecraft.block.material.Material;
import biomesoplenty.common.util.block.BlockQuery;
import biomesoplenty.common.world.generator.GeneratorLakes;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.common.world.generator.GeneratorWaterside;
import biomesoplenty.api.generation.GeneratorStage;
import net.minecraft.init.Blocks;
import net.minecraft.entity.passive.EntityLlama;
import net.minecraft.entity.passive.EntityWolf;
import net.minecraft.world.biome.Biome;
import net.minecraft.entity.passive.EntitySheep;
import biomesoplenty.api.enums.BOPClimates;
import biomesoplenty.common.biome.BOPBiome;
import com.google.common.base.CaseFormat;
import java.util.Locale;
import net.minecraft.block.state.IBlockState;

public class BiomeGenMountain extends BOPOverworldBiome
{
    public MountainType type;
    public IBlockState grassBlock;
    public IBlockState dirtBlock;
    public IBlockState coarseDirtBlock;
    public IBlockState stoneBlock;
    
    public BiomeGenMountain(final MountainType type) {
        super(type.name().toLowerCase(Locale.ENGLISH), new PropsBuilder(CaseFormat.UPPER_UNDERSCORE.to(CaseFormat.UPPER_CAMEL, type.toString())).withGuiColour(8430421).withTemperature(0.5f).withRainfall(0.1f));
        this.type = type;
        this.canSpawnInBiome = false;
        switch (type) {
            case MOUNTAIN: {
                this.terrainSettings.avgHeight(140.0).heightVariation(30.0, 60.0).octaves(1.0, 1.0, 2.0, 2.0, 3.0, 3.0).sidewaysNoise(0.1);
                break;
            }
            case MOUNTAIN_FOOTHILLS: {
                this.terrainSettings.avgHeight(100.0).heightVariation(15.0, 30.0).octaves(0.0, 1.0, 1.0, 3.0, 1.0, 0.0).sidewaysNoise(0.1);
                this.hasBiomeEssence = false;
                break;
            }
        }
        this.canGenerateRivers = false;
        this.canSpawnInBiome = false;
        this.canGenerateVillages = false;
        this.beachBiomeLocation = null;
        if (type == MountainType.MOUNTAIN) {
            this.canGenerateVillages = false;
            this.addWeight(BOPClimates.DRY_TEMPERATE, 3);
            this.field_76762_K.clear();
            this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntitySheep.class, 12, 4, 6));
            this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityWolf.class, 4, 4, 4));
            this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityLlama.class, 5, 4, 6));
        }
        this.field_76752_A = Blocks.field_150349_c.func_176223_P();
        this.field_76753_B = Blocks.field_150346_d.func_176223_P();
        this.addGenerator("gravel", GeneratorStage.SAND_PASS2, ((GeneratorReplacing.InnerBuilder<GeneratorWaterside.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorWaterside.Builder, G>)new GeneratorWaterside.Builder()).amountPerChunk(6.0f).maxRadius(7)).with(Blocks.field_150351_n.func_176223_P()).create());
        this.addGenerator("lakes", GeneratorStage.SAND, ((BOPGeneratorBase.InnerBuilder<GeneratorLakes.Builder, G>)new GeneratorLakes.Builder()).amountPerChunk(1.8f).waterLakeForBiome(this).create());
        final IBlockPosQuery suitableTreePosition = BlockQuery.buildAnd().withAltitudeBetween(64, 140).materials(Material.field_151578_c, Material.field_151577_b).create();
        final GeneratorWeighted treeGenerator = new GeneratorWeighted(3.0f);
        this.addGenerator("trees", GeneratorStage.TREE, treeGenerator);
        treeGenerator.add("pine", 2, ((GeneratorTreeBase.InnerBuilder<GeneratorPineTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorPineTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorPineTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorPineTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorPineTree.Builder, G>)new GeneratorPineTree.Builder()).minHeight(6)).maxHeight(18)).log(BOPWoods.PINE)).leaves(BOPTrees.PINE)).placeOn(suitableTreePosition).create());
        treeGenerator.add("oak", 1, new GeneratorBasicTree.Builder().create());
        final GeneratorWeighted grassGenerator = new GeneratorWeighted(1.5f);
        this.addGenerator("grass", GeneratorStage.GRASS, grassGenerator);
        grassGenerator.add("tallgrass", 2, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BlockTallGrass.EnumType.GRASS)).generationAttempts(128).create());
        grassGenerator.add("mediumgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.MEDIUMGRASS)).generationAttempts(128).create());
        grassGenerator.add("shortgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.SHORTGRASS)).generationAttempts(128).create());
        this.addGenerator("leaf_piles", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.8f)).placeOn(BlockQueries.fertile)).with(BOPPlants.LEAFPILE).create());
        this.addGenerator("dead_leaf_piles", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(1.2f)).placeOn(BlockQueries.fertile)).with(BOPPlants.DEADLEAFPILE).create());
        if (type == MountainType.MOUNTAIN_FOOTHILLS) {
            this.addGenerator("flax", GeneratorStage.FLOWERS, ((BOPGeneratorBase.InnerBuilder<GeneratorDoubleFlora.Builder, G>)new GeneratorDoubleFlora.Builder()).amountPerChunk(0.1f).with(BlockBOPDoublePlant.DoublePlantType.FLAX).create());
            this.addGenerator("berry_bushes", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.2f)).with(BOPPlants.BERRYBUSH).create());
            this.addGenerator("water_reeds", GeneratorStage.LILYPAD, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.4f)).with(BOPPlants.REED)).generationAttempts(32).create());
        }
        this.addGenerator("emeralds", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(Blocks.field_150412_bA.func_176223_P()).create());
    }
    
    public enum MountainType
    {
        MOUNTAIN, 
        MOUNTAIN_FOOTHILLS;
    }
}
