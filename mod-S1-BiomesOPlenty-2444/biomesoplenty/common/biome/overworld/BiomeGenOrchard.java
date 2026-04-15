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
import biomesoplenty.common.block.BlockBOPDoublePlant;
import biomesoplenty.common.world.generator.GeneratorDoubleFlora;
import biomesoplenty.api.block.BlockQueries;
import net.minecraft.block.BlockFlower;
import biomesoplenty.api.enums.BOPFlowers;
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
import net.minecraft.entity.passive.EntityDonkey;
import net.minecraft.world.biome.Biome;
import net.minecraft.entity.passive.EntityHorse;
import biomesoplenty.api.enums.BOPClimates;
import biomesoplenty.common.biome.BOPBiome;

public class BiomeGenOrchard extends BOPOverworldBiome
{
    public BiomeGenOrchard() {
        super("orchard", new PropsBuilder("Orchard").withGuiColour(14024557).withTemperature(0.7f).withRainfall(0.7f));
        this.terrainSettings.avgHeight(64.0).heightVariation(4.0, 15.0);
        this.addWeight(BOPClimates.WARM_TEMPERATE, 3);
        this.canGenerateVillages = true;
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityHorse.class, 1, 2, 6));
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityDonkey.class, 1, 1, 1));
        final GeneratorWeighted treeGenerator = new GeneratorWeighted(3.5f);
        this.addGenerator("trees", GeneratorStage.TREE, treeGenerator);
        treeGenerator.add("oak", 2, ((GeneratorTreeBase.InnerBuilder<GeneratorBasicTree.Builder, G>)new GeneratorBasicTree.Builder()).altLeaves(BOPTrees.FLOWERING).create());
        treeGenerator.add("oak_large", 1, ((GeneratorTreeBase.InnerBuilder<GeneratorBigTree.Builder, G>)new GeneratorBigTree.Builder()).altLeaves(BOPTrees.FLOWERING).create());
        final GeneratorWeighted grassGenerator = new GeneratorWeighted(1.5f);
        this.addGenerator("grass", GeneratorStage.GRASS, grassGenerator);
        grassGenerator.add("shortgrass", 2, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.SHORTGRASS).create());
        grassGenerator.add("mediumgrass", 3, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.MEDIUMGRASS).create());
        grassGenerator.add("tallgrass", 6, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BlockTallGrass.EnumType.GRASS).create());
        final GeneratorWeighted flowerGenerator = new GeneratorWeighted(1.5f);
        this.addGenerator("flowers", GeneratorStage.FLOWERS, flowerGenerator);
        flowerGenerator.add("white_anemones", 1, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BOPFlowers.WHITE_ANEMONE)).generationAttempts(16).create());
        flowerGenerator.add("houstonia", 1, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BlockFlower.EnumFlowerType.HOUSTONIA).create());
        flowerGenerator.add("oxeye_daisy", 1, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BlockFlower.EnumFlowerType.OXEYE_DAISY).create());
        flowerGenerator.add("dandelion", 1, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BlockFlower.EnumFlowerType.DANDELION).create());
        flowerGenerator.add("poppy", 1, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BlockFlower.EnumFlowerType.POPPY).create());
        this.addGenerator("berry_bushes", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.4f)).with(BOPPlants.BERRYBUSH)).generationAttempts(8).create());
        this.addGenerator("water_reeds", GeneratorStage.LILYPAD, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(1.0f)).with(BOPPlants.REED)).generationAttempts(32).create());
        this.addGenerator("leaf_piles", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(1.0f)).placeOn(BlockQueries.fertile)).with(BOPPlants.LEAFPILE)).generationAttempts(32).create());
        this.addGenerator("flax", GeneratorStage.FLOWERS, ((BOPGeneratorBase.InnerBuilder<GeneratorDoubleFlora.Builder, G>)new GeneratorDoubleFlora.Builder()).amountPerChunk(0.2f).with(BlockBOPDoublePlant.DoublePlantType.FLAX).generationAttempts(8).create());
        this.addGenerator("peridot", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(BOPGems.PERIDOT).create());
    }
    
    public int func_180627_b(final BlockPos pos) {
        return this.getModdedBiomeGrassColor(14024557);
    }
    
    public int func_180625_c(final BlockPos pos) {
        return this.getModdedBiomeFoliageColor(14024557);
    }
}
