// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.biome.overworld;

import biomesoplenty.common.world.generator.GeneratorOreBase;
import biomesoplenty.common.world.generator.tree.GeneratorTreeBase;
import biomesoplenty.api.generation.BOPGeneratorBase;
import net.minecraft.world.gen.feature.WorldGenFossils;
import net.minecraftforge.event.terraingen.TerrainGen;
import net.minecraftforge.event.terraingen.DecorateBiomeEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.init.Blocks;
import net.minecraft.block.material.Material;
import net.minecraft.world.chunk.ChunkPrimer;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.api.block.IBlockPosQuery;
import biomesoplenty.api.enums.BOPGems;
import biomesoplenty.common.world.generator.GeneratorOreSingle;
import biomesoplenty.api.enums.BOPTrees;
import biomesoplenty.api.enums.BOPWoods;
import biomesoplenty.common.world.generator.tree.GeneratorMangroveTree;
import biomesoplenty.common.world.generator.GeneratorWeighted;
import biomesoplenty.common.util.block.BlockQuery;
import biomesoplenty.api.generation.IGenerator;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.common.world.generator.GeneratorLakes;
import biomesoplenty.api.generation.GeneratorStage;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.api.enums.BOPClimates;
import biomesoplenty.common.biome.BOPBiome;

public class BiomeGenMangrove extends BOPOverworldBiome
{
    public BiomeGenMangrove() {
        super("mangrove", new PropsBuilder("Mangrove").withTemperature(0.85f).withRainfall(0.3f).withGuiColour(7251289).withWaterColor(13500241));
        this.terrainSettings.avgHeight(62.0).heightVariation(8.0, 2.0).octaves(0.0, 1.0, 2.0, 2.0, 1.0, 0.0);
        this.addWeight(BOPClimates.HOT_SWAMP, 7);
        this.seaFloorBlock = BOPBlocks.mud.func_176223_P();
        this.field_76752_A = BOPBlocks.mud.func_176223_P();
        this.field_76753_B = BOPBlocks.mud.func_176223_P();
        this.canSpawnInBiome = false;
        this.canGenerateVillages = false;
        this.canGenerateRivers = false;
        this.field_76762_K.clear();
        this.beachBiomeLocation = null;
        this.addGenerator("quicksand", GeneratorStage.SAND, ((BOPGeneratorBase.InnerBuilder<GeneratorLakes.Builder, G>)new GeneratorLakes.Builder()).amountPerChunk(0.2f).liquid(BOPBlocks.sand).frozenLiquid((IBlockState)null).create());
        final IBlockPosQuery emptyMud = BlockQuery.buildAnd().states(this.field_76752_A).create();
        final GeneratorWeighted treeGenerator = new GeneratorWeighted(5.0f);
        this.addGenerator("trees", GeneratorStage.TREE, treeGenerator);
        treeGenerator.add("mangrove", 1, ((GeneratorTreeBase.InnerBuilder<GeneratorMangroveTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorMangroveTree.Builder, G>)((GeneratorTreeBase.InnerBuilder<GeneratorMangroveTree.Builder, G>)new GeneratorMangroveTree.Builder()).placeOn(emptyMud)).log(BOPWoods.MANGROVE)).leaves(BOPTrees.MANGROVE).create());
        this.addGenerator("sapphire", GeneratorStage.SAND, ((GeneratorOreBase.InnerBuilder<GeneratorOreSingle.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorOreSingle.Builder, G>)new GeneratorOreSingle.Builder()).amountPerChunk(12.0f)).with(BOPGems.SAPPHIRE).create());
    }
    
    @Override
    public void func_180622_a(final World world, final Random rand, final ChunkPrimer primer, final int x, final int z, final double noise) {
        final double d0 = BiomeGenMangrove.field_180281_af.func_151601_a(x * 0.25, z * 0.25);
        if (d0 > 0.0) {
            final int i = x & 0xF;
            final int j = z & 0xF;
            int k = 255;
            while (k >= 0) {
                if (primer.func_177856_a(j, k, i).func_185904_a() != Material.field_151579_a) {
                    if (k == 62 && primer.func_177856_a(j, k, i).func_177230_c() != Blocks.field_150355_j) {
                        primer.func_177855_a(j, k, i, BiomeGenMangrove.field_185372_h);
                        break;
                    }
                    break;
                }
                else {
                    --k;
                }
            }
        }
        this.func_180628_b(world, rand, primer, x, z, noise);
    }
    
    public void func_180624_a(final World worldIn, final Random rand, final BlockPos pos) {
        super.func_180624_a(worldIn, rand, pos);
        if (TerrainGen.decorate(worldIn, rand, pos, DecorateBiomeEvent.Decorate.EventType.FOSSIL) && rand.nextInt(64) == 0) {
            new WorldGenFossils().func_180709_b(worldIn, rand, pos);
        }
    }
}
