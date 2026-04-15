// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator;

import biomesoplenty.api.generation.BOPGeneratorBase;
import net.minecraft.init.Blocks;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.block.material.Material;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;

public class GeneratorGrass extends GeneratorFlora
{
    public GeneratorGrass(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState with, final GeneratorUtils.ScatterYMethod scatterYMethod, final int generationAttempts) {
        super(amountPerChunk, placeOn, replace, with, scatterYMethod, generationAttempts);
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorGrass> implements IGenerator.IGeneratorBuilder<GeneratorGrass>
    {
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.placeOn = BlockQueries.anything;
            this.replace = new BlockQuery.BlockQueryMaterial(new Material[] { Material.field_151579_a });
            this.with = Blocks.field_150329_H.func_176223_P();
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.AT_SURFACE;
            this.generationAttempts = 96;
        }
        
        @Override
        public GeneratorGrass create() {
            return new GeneratorGrass(this.amountPerChunk, this.placeOn, this.replace, this.with, this.scatterYMethod, this.generationAttempts);
        }
    }
}
