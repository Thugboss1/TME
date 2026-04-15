// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import biomesoplenty.common.world.generator.GeneratorOreBase;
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
import biomesoplenty.common.util.biome.GeneratorUtils;
import biomesoplenty.common.block.BlockBOPCoral;
import net.minecraft.block.Block;
import biomesoplenty.common.block.BlockBOPDoublePlant;
import biomesoplenty.common.world.generator.GeneratorDoubleFlora;
import net.minecraft.init.Blocks;
import biomesoplenty.api.enums.BOPPlants;
import net.minecraft.block.BlockTallGrass;
import biomesoplenty.common.world.generator.GeneratorGrass;
import biomesoplenty.api.enums.BOPFlowers;
import biomesoplenty.common.world.generator.GeneratorFlora;
import biomesoplenty.common.world.generator.GeneratorWeighted;
import net.minecraft.world.biome.Biome;
import biomesoplenty.common.world.generator.GeneratorLakes;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.common.world.generator.GeneratorWaterside;
import biomesoplenty.api.generation.GeneratorStage;
import biomesoplenty.api.enums.BOPClimates;
import biomesoplenty.common.block.BlockBOPDirt;
import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPGrass;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.biome.BOPBiome;

public class BiomeGenMoor extends BOPOverworldBiome
{
    public BiomeGenMoor() {
        super("moor", new PropsBuilder("Moor").withGuiColour(6394725).withTemperature(0.6f).withRainfall(1.0f).withWaterColor(5800566));
        this.terrainSettings.avgHeight(88.0).heightVariation(8.0, 10.0).octaves(0.0, 1.0, 1.0, 3.0, 1.0, 0.0);
        this.field_76752_A = BOPBlocks.grass.func_176223_P().func_177226_a((IProperty)BlockBOPGrass.VARIANT, (Comparable)BlockBOPGrass.BOPGrassType.LOAMY);
        this.field_76753_B = BOPBlocks.dirt.func_176223_P().func_177226_a((IProperty)BlockBOPDirt.VARIANT, (Comparable)BlockBOPDirt.BOPDirtType.LOAMY);
        this.canSpawnInBiome = false;
        this.canGenerateVillages = false;
        this.beachBiomeLocation = null;
        this.addWeight(BOPClimates.COLD_SWAMP, 5);
        this.addGenerator("mud", GeneratorStage.SAND_PASS2, ((GeneratorReplacing.InnerBuilder<GeneratorWaterside.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorWaterside.Builder, G>)new GeneratorWaterside.Builder()).amountPerChunk(1.0f).maxRadius(7)).with(BOPBlocks.mud.func_176223_P()).create());
        this.addGenerator("lakes", GeneratorStage.SAND, ((BOPGeneratorBase.InnerBuilder<GeneratorLakes.Builder, G>)new GeneratorLakes.Builder()).amountPerChunk(1.5f).waterLakeForBiome(this).create());
        final GeneratorWeighted flowerGenerator = new GeneratorWeighted(0.6f);
        this.addGenerator("flowers", GeneratorStage.FLOWERS, flowerGenerator);
        flowerGenerator.add("swampflower", 1, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).with(BOPFlowers.SWAMPFLOWER).create());
        final GeneratorWeighted grassGenerator = new GeneratorWeighted(2.0f);
        this.addGenerator("grass", GeneratorStage.GRASS, grassGenerator);
        grassGenerator.add("tallgrass", 1, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BlockTallGrass.EnumType.GRASS).create());
        grassGenerator.add("mediumgrass", 2, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.MEDIUMGRASS).create());
        grassGenerator.add("shortgrass", 3, ((GeneratorFlora.InnerBuilder<GeneratorGrass.Builder, G>)new GeneratorGrass.Builder()).with(BOPPlants.SHORTGRASS).create());
        this.addGenerator("brown_mushrooms", GeneratorStage.SHROOM, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.2f)).generationAttempts(16)).with(Blocks.field_150338_P.func_176223_P()).create());
        this.addGenerator("red_mushrooms", GeneratorStage.SHROOM, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.1f)).generationAttempts(16)).with(Blocks.field_150337_Q.func_176223_P()).create());
        this.addGenerator("koru", GeneratorStage.FLOWERS, ((GeneratorFlora.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(0.6f)).with(BOPPlants.KORU).create());
        this.addGenerator("flax", GeneratorStage.FLOWERS, ((BOPGeneratorBase.InnerBuilder<GeneratorDoubleFlora.Builder, G>)new GeneratorDoubleFlora.Builder()).amountPerChunk(0.1f).with(BlockBOPDoublePlant.DoublePlantType.FLAX).generationAttempts(6).create());
        this.addGenerator("algae", GeneratorStage.LILYPAD, ((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorFlora.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorFlora.Builder, G>)new GeneratorFlora.Builder()).amountPerChunk(5.0f)).replace((Block)Blocks.field_150355_j)).with(BOPBlocks.coral.func_176223_P().func_177226_a((IProperty)BlockBOPCoral.VARIANT, (Comparable)BlockBOPCoral.CoralType.ALGAE))).scatterYMethod(GeneratorUtils.ScatterYMethod.AT_GROUND).create());
        this.addGenerator("malachite", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(BOPGems.MALACHITE).create());
    }
    
    public void func_180624_a(final World worldIn, final Random rand, final BlockPos pos) {
        super.func_180624_a(worldIn, rand, pos);
        if (TerrainGen.decorate(worldIn, rand, pos, DecorateBiomeEvent.Decorate.EventType.FOSSIL) && rand.nextInt(64) == 0) {
            new WorldGenFossils().func_180709_b(worldIn, rand, pos);
        }
    }
    
    public int func_180627_b(final BlockPos pos) {
        return this.getModdedBiomeGrassColor(6394725);
    }
    
    public int func_180625_c(final BlockPos pos) {
        return this.getModdedBiomeFoliageColor(6394725);
    }
}
