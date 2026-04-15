// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import biomesoplenty.common.world.generator.GeneratorOreBase;
import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.api.generation.BOPGeneratorBase;
import net.minecraft.world.chunk.ChunkPrimer;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.api.config.IConfigObj;
import biomesoplenty.api.block.IBlockPosQuery;
import biomesoplenty.api.enums.BOPGems;
import biomesoplenty.common.world.generator.GeneratorOreSingle;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.world.generator.GeneratorSplatter;
import biomesoplenty.common.world.generator.GeneratorBlobs;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.common.util.biome.GeneratorUtils;
import biomesoplenty.common.world.generator.GeneratorSplotches;
import biomesoplenty.api.generation.GeneratorStage;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.block.Block;
import net.minecraft.world.biome.Biome;
import net.minecraft.entity.monster.EntityPolarBear;
import biomesoplenty.api.enums.BOPClimates;
import net.minecraft.init.Blocks;
import biomesoplenty.api.biome.BOPBiomes;
import biomesoplenty.common.biome.BOPBiome;
import net.minecraft.block.state.IBlockState;

public class BiomeGenColdDesert extends BOPOverworldBiome
{
    public IBlockState usualTopBlock;
    public IBlockState alternateTopBlock;
    
    public BiomeGenColdDesert() {
        super("cold_desert", new PropsBuilder("Cold Desert").withGuiColour(11775899).withTemperature(0.2f).withRainfall(0.0f));
        this.canSpawnInBiome = false;
        this.canGenerateVillages = false;
        if (BOPBiomes.gravel_beach.isPresent()) {
            this.beachBiomeLocation = ((BOPOverworldBiome)BOPBiomes.gravel_beach.get()).getResourceLocation();
        }
        this.terrainSettings.avgHeight(64.0).heightVariation(5.0, 10.0).sidewaysNoise(0.7);
        this.field_76752_A = Blocks.field_150351_n.func_176223_P();
        this.field_76753_B = Blocks.field_150348_b.func_176223_P();
        this.usualTopBlock = this.field_76752_A;
        this.alternateTopBlock = Blocks.field_150433_aE.func_176223_P();
        this.canGenerateRivers = false;
        this.addWeight(BOPClimates.ICE_CAP, 10);
        this.field_76762_K.clear();
        this.field_76762_K.add(new Biome.SpawnListEntry((Class)EntityPolarBear.class, 1, 1, 2));
        final IBlockPosQuery surface = new BlockQuery.BlockQueryBlock(new Block[] { Blocks.field_150348_b, Blocks.field_150351_n });
        this.addGenerator("stone_patches", GeneratorStage.SAND, ((GeneratorReplacing.InnerBuilder<GeneratorSplotches.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorSplotches.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorSplotches.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorSplotches.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorSplotches.Builder, G>)new GeneratorSplotches.Builder()).amountPerChunk(6.0f).splotchSize(24)).placeOn(surface)).replace(surface)).with(Blocks.field_150348_b.func_176223_P())).scatterYMethod(GeneratorUtils.ScatterYMethod.AT_SURFACE).create());
        this.addGenerator("boulders", GeneratorStage.SAND_PASS2, ((GeneratorReplacing.InnerBuilder<GeneratorBlobs.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorBlobs.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorBlobs.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorBlobs.Builder, G>)new GeneratorBlobs.Builder()).amountPerChunk(0.2f)).placeOn(surface)).with(Blocks.field_150347_e.func_176223_P()).minRadius(1.0f).maxRadius(3.0f).numBalls(4)).scatterYMethod(GeneratorUtils.ScatterYMethod.AT_SURFACE).create());
        this.addGenerator("hard_ice_splatter", GeneratorStage.SAND, ((GeneratorReplacing.InnerBuilder<GeneratorSplatter.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorSplatter.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorSplatter.Builder, G>)new GeneratorSplatter.Builder()).amountPerChunk(1.0f)).replace(surface)).with(BOPBlocks.hard_ice.func_176223_P()).create());
        this.addGenerator("tanzanite", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(BOPGems.TANZANITE).create());
    }
    
    @Override
    public void configure(final IConfigObj conf) {
        super.configure(conf);
        this.usualTopBlock = this.field_76752_A;
        this.alternateTopBlock = conf.getBlockState("alternateTopBlock", this.alternateTopBlock);
    }
    
    @Override
    public void func_180622_a(final World world, final Random rand, final ChunkPrimer primer, final int x, final int z, final double noise) {
        this.field_76752_A = ((noise + rand.nextDouble() * 3.0 > 1.8) ? this.alternateTopBlock : this.usualTopBlock);
        super.func_180622_a(world, rand, primer, x, z, noise);
    }
}
