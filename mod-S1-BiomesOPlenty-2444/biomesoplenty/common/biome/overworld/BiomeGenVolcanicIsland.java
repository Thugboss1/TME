// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import biomesoplenty.common.world.generator.GeneratorOreBase;
import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.common.world.generator.GeneratorReplacing;
import net.minecraft.world.gen.feature.WorldGenFossils;
import net.minecraftforge.event.terraingen.TerrainGen;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.api.block.IBlockPosQuery;
import biomesoplenty.api.enums.BOPGems;
import biomesoplenty.common.world.generator.GeneratorOreSingle;
import biomesoplenty.common.world.generator.GeneratorLakes;
import biomesoplenty.api.generation.IGenerator;
import net.minecraft.init.Blocks;
import biomesoplenty.common.util.biome.GeneratorUtils;
import biomesoplenty.common.world.generator.GeneratorSplotches;
import biomesoplenty.api.generation.GeneratorStage;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.util.block.BlockQuery;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.biome.BOPBiome;

public class BiomeGenVolcanicIsland extends BOPOverworldBiome
{
    public BiomeGenVolcanicIsland() {
        super("volcanic_island", new PropsBuilder("Volcanic Island").withGuiColour(6645093).withTemperature(1.2f).withRainfall(0.2f));
        this.terrainSettings.avgHeight(120.0).heightVariation(50.0, 50.0).octaves(1.0, 1.0, 2.0, 2.0, 3.0, 2.0).sidewaysNoise(0.1);
        this.field_76752_A = BOPBlocks.ash_block.func_176223_P();
        this.field_76753_B = BOPBlocks.ash_block.func_176223_P();
        this.canSpawnInBiome = false;
        this.canGenerateVillages = false;
        this.canGenerateRivers = false;
        this.field_76760_I.field_76808_K = false;
        this.beachBiomeLocation = null;
        this.avgDirtDepth = 16;
        this.field_76762_K.clear();
        this.field_76761_J.clear();
        this.clearWeights();
        final IBlockPosQuery emptyAshBlock = BlockQuery.buildAnd().withAirAbove().states(this.field_76752_A).create();
        this.addGenerator("lava_flows", GeneratorStage.FLOWERS, ((GeneratorReplacing.InnerBuilder<GeneratorSplotches.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorSplotches.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorSplotches.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorSplotches.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorSplotches.Builder, G>)new GeneratorSplotches.Builder()).placeOn(emptyAshBlock)).replace(BOPBlocks.ash_block)).amountPerChunk(0.1f).splotchSize(12)).scatterYMethod(GeneratorUtils.ScatterYMethod.AT_SURFACE)).with(Blocks.field_150356_k.func_176223_P()).create());
        this.addGenerator("lava_lakes", GeneratorStage.SAND, ((BOPGeneratorBase.InnerBuilder<GeneratorLakes.Builder, G>)new GeneratorLakes.Builder()).amountPerChunk(2.5f).lavaLake().create());
        this.addGenerator("ruby", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(BOPGems.RUBY).create());
    }
    
    public void func_180624_a(final World worldIn, final Random rand, final BlockPos pos) {
        super.func_180624_a(worldIn, rand, pos);
        if (TerrainGen.decorate(worldIn, rand, pos, DecorateBiomeEvent.Decorate.EventType.FOSSIL) && rand.nextInt(64) == 0) {
            new WorldGenFossils().func_180709_b(worldIn, rand, pos);
        }
    }
}
