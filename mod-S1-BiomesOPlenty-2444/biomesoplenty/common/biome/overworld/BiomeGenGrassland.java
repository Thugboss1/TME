// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import biomesoplenty.common.world.generator.GeneratorOreBase;
import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.api.generation.BOPGeneratorBase;
import net.minecraft.util.math.BlockPos;
import biomesoplenty.api.enums.BOPGems;
import biomesoplenty.common.world.generator.GeneratorOreSingle;
import net.minecraft.block.BlockTallGrass;
import biomesoplenty.common.world.generator.GeneratorGrass;
import biomesoplenty.common.world.generator.GeneratorWeighted;
import biomesoplenty.common.block.BlockBOPMushroom;
import biomesoplenty.common.world.generator.GeneratorFlora;
import biomesoplenty.common.block.BlockBOPDoublePlant;
import biomesoplenty.common.world.generator.GeneratorDoubleFlora;
import biomesoplenty.api.enums.BOPPlants;
import biomesoplenty.common.block.BlockBOPPlant;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.common.world.generator.GeneratorColumns;
import net.minecraft.init.Blocks;
import biomesoplenty.common.world.generator.GeneratorWaterside;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.common.world.generator.GeneratorLakes;
import biomesoplenty.api.generation.GeneratorStage;
import net.minecraft.entity.passive.EntityDonkey;
import net.minecraft.world.biome.Biome;
import net.minecraft.entity.passive.EntityHorse;
import biomesoplenty.api.biome.BOPBiomes;
import biomesoplenty.api.enums.BOPClimates;
import biomesoplenty.common.biome.BOPBiome;

public class BiomeGenGrassland extends BOPOverworldBiome
{
    public BiomeGenGrassland() {
        super("grassland", new PropsBuilder("Grassland").withGuiColour(8379261).withTemperature(0.6f).withRainfall(0.7f));
        this.terrainSettings.avgHeight(64.0).heightVariation(6.0, 25.0).octaves(0.0, 1.0, 2.0, 2.0, 1.0, 0.0).sidewaysNoise(0.1);
        this.addWeight(BOPClimates.COOL_TEMPERATE, 7);
        this.addWeight(BOPClimates.WET_TEMPERATE, 3);
        if (BOPBiomes.gravel_beach.isPresent()) {
            this.beachBiomeLocation = ((BOPOverworldBiome)BOPBiomes.gravel_beach.get()).getResourceLocation();
        }
        this.canGenerateVillages = true;
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityHorse.class, 5, 2, 6));
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityDonkey.class, 1, 1, 1));
        this.addGenerator("lakes", GeneratorStage.SAND, ((BOPGeneratorBase.InnerBuilder<GeneratorLakes.Builder, G>)new GeneratorLakes.Builder().waterLakeForBiome(this)).amountPerChunk(0.2f).create());
        this.addGenerator("sand", GeneratorStage.SAND_PASS2, ((GeneratorReplacing.InnerBuilder<GeneratorWaterside.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorWaterside.Builder, G>)new GeneratorWaterside.Builder()).amountPerChunk(3.0f).maxRadius(7)).with(Blocks.field_150354_m.func_176223_P()).create());
        this.addGenerator("gravel", GeneratorStage.SAND_PASS2, ((GeneratorReplacing.InnerBuilder<GeneratorWaterside.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorWaterside.Builder, G>)new GeneratorWaterside.Builder()).amountPerChunk(4.0f).maxRadius(7)).with(Blocks.field_150351_n.func_176223_P()).create());
        this.addGenerator("river_cane", GeneratorStage.FLOWERS, ((GeneratorReplacing.InnerBuilder<GeneratorColumns.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorColumns.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorColumns.Builder, G>)new GeneratorColumns.Builder()).amountPerChunk(1.0f).generationAttempts(24)).placeOn(BlockQueries.litFertileWaterside)).with(BlockBOPPlant.paging.getVariantState(BOPPlants.RIVERCANE)).minHeight(1).maxHeight(3).create());
        this.addGenerator("sugar_cane", GeneratorStage.FLOWERS, ((GeneratorReplacing.InnerBuilder<GeneratorColumns.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorColumns.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorColumns.Builder, G>)new GeneratorColumns.Builder()).amountPerChunk(4.0f).generationAttempts(24)).placeOn(BlockQueries.litFertileWaterside)).with(Blocks.field_150436_aH.func_176223_P()).minHeight(1).maxHeight(3).create());
        this.addGenerator("flax", GeneratorStage.FLOWERS, ((BOPGeneratorBase.InnerBuilder<GeneratorDoubleFlora.Builder, G>)new GeneratorDoubleFlora.Builder()).amountPerChunk(0.1f).with(BlockBOPDoublePlant.DoublePlantType.FLAX).generationAttempts(6).create());
        this.addGenerator("water_reeds", GeneratorStage.LILYPAD, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.3f)).with(BOPPlants.REED)).generationAttempts(32).create());
        this.addGenerator("portobellos", GeneratorStage.SHROOM, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.3f)).generationAttempts(16)).with(BlockBOPMushroom.MushroomType.PORTOBELLO).create());
        final GeneratorWeighted grassGenerator = new GeneratorWeighted(0.6f);
        this.addGenerator("grass", GeneratorStage.GRASS, grassGenerator);
        grassGenerator.add("shortgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.SHORTGRASS).create());
        grassGenerator.add("mediumgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.MEDIUMGRASS).create());
        grassGenerator.add("tallgrass", 4, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BlockTallGrass.EnumType.GRASS).create());
        this.addGenerator("peridot", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(BOPGems.PERIDOT).create());
    }
    
    public int func_180627_b(final BlockPos pos) {
        return this.getModdedBiomeGrassColor(8379261);
    }
    
    public int func_180625_c(final BlockPos pos) {
        return this.getModdedBiomeFoliageColor(8379261);
    }
}
