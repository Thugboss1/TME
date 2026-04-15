// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator;

import net.minecraft.block.material.Material;
import net.minecraft.block.Block;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;
import biomesoplenty.api.generation.BOPGeneratorBase;

public abstract class GeneratorReplacing extends BOPGeneratorBase
{
    protected IBlockPosQuery placeOn;
    protected IBlockPosQuery replace;
    protected IBlockState with;
    protected GeneratorUtils.ScatterYMethod scatterYMethod;
    
    protected GeneratorReplacing(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState with, final GeneratorUtils.ScatterYMethod scatterYMethod) {
        super(amountPerChunk);
        this.placeOn = placeOn;
        this.replace = replace;
        this.with = with;
        this.scatterYMethod = scatterYMethod;
    }
    
    @Override
    public BlockPos getScatterY(final World world, final Random random, final int x, final int z) {
        return this.scatterYMethod.getBlockPos(world, random, x, z);
    }
    
    protected abstract static class InnerBuilder<T extends InnerBuilder<T, G>, G extends GeneratorReplacing> extends BOPGeneratorBase.InnerBuilder<T, G>
    {
        protected IBlockPosQuery placeOn;
        protected IBlockPosQuery replace;
        protected IBlockState with;
        protected GeneratorUtils.ScatterYMethod scatterYMethod;
        
        public T placeOn(final IBlockPosQuery a) {
            this.placeOn = a;
            return this.self();
        }
        
        public T placeOn(final String a) throws BlockQuery.BlockQueryParseException {
            this.placeOn = BlockQuery.parseQueryString(a);
            return this.self();
        }
        
        public T placeOn(final Block a) {
            this.placeOn = new BlockQuery.BlockQueryBlock(new Block[] { a });
            return this.self();
        }
        
        public T placeOn(final IBlockState a) {
            this.placeOn = new BlockQuery.BlockQueryState(new IBlockState[] { a });
            return this.self();
        }
        
        public T placeOn(final Material... a) {
            this.placeOn = new BlockQuery.BlockQueryMaterial(a);
            return this.self();
        }
        
        public T replace(final IBlockPosQuery a) {
            this.replace = a;
            return this.self();
        }
        
        public T replace(final String a) throws BlockQuery.BlockQueryParseException {
            this.replace = BlockQuery.parseQueryString(a);
            return this.self();
        }
        
        public T replace(final Block a) {
            this.replace = new BlockQuery.BlockQueryBlock(new Block[] { a });
            return this.self();
        }
        
        public T replace(final IBlockState a) {
            this.replace = new BlockQuery.BlockQueryState(new IBlockState[] { a });
            return this.self();
        }
        
        public T replace(final Material... a) {
            this.replace = new BlockQuery.BlockQueryMaterial(a);
            return this.self();
        }
        
        public T with(final IBlockState a) {
            this.with = a;
            return this.self();
        }
        
        public T scatterYMethod(final GeneratorUtils.ScatterYMethod a) {
            this.scatterYMethod = a;
            return this.self();
        }
    }
}
