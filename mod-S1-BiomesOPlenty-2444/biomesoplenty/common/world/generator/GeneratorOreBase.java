// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator;

import net.minecraft.block.properties.IProperty;
import biomesoplenty.common.block.BlockBOPGem;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.api.enums.BOPGems;
import net.minecraft.block.state.IBlockState;
import org.apache.commons.lang3.tuple.Pair;
import biomesoplenty.api.config.IConfigObj;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.api.generation.BOPGeneratorBase;

public abstract class GeneratorOreBase extends BOPGeneratorBase
{
    protected int minHeight;
    protected int maxHeight;
    
    protected GeneratorOreBase(final float amountPerChunk, final int minHeight, final int maxHeight) {
        super(amountPerChunk);
        this.minHeight = minHeight;
        this.maxHeight = maxHeight;
    }
    
    @Override
    public BlockPos getScatterY(final World world, final Random random, final int x, final int z) {
        return new BlockPos(x, GeneratorUtils.nextIntBetween(random, this.minHeight, this.maxHeight), z);
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        final int minHeight = conf.getInt("minHeight", this.minHeight);
        final int maxHeight = conf.getInt("maxHeight", this.maxHeight);
        final Pair<Integer, Integer> heights = GeneratorUtils.validateMinMaxHeight(minHeight, maxHeight);
        this.minHeight = (int)heights.getLeft();
        this.maxHeight = (int)heights.getRight();
    }
    
    protected abstract static class InnerBuilder<T extends BOPGeneratorBase.InnerBuilder<T, G>, G extends GeneratorOreBase> extends BOPGeneratorBase.InnerBuilder<T, G>
    {
        protected IBlockState with;
        protected int minHeight;
        protected int maxHeight;
        
        public T with(final IBlockState a) {
            this.with = a;
            return this.self();
        }
        
        public T with(final BOPGems a) {
            this.with = BOPBlocks.gem_ore.func_176223_P().func_177226_a((IProperty)BlockBOPGem.VARIANT, (Comparable)a);
            return this.self();
        }
        
        public T minHeight(final int a) {
            this.minHeight = a;
            return this.self();
        }
        
        public T maxHeight(final int a) {
            this.maxHeight = a;
            return this.self();
        }
    }
}
