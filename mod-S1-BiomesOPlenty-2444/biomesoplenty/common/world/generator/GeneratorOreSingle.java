// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator;

import biomesoplenty.api.generation.BOPGeneratorBase;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import biomesoplenty.common.util.block.BlockQuery;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.config.IConfigObj;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.api.block.IBlockPosQuery;
import net.minecraft.block.state.IBlockState;

public class GeneratorOreSingle extends GeneratorOreBase
{
    private IBlockState with;
    private IBlockPosQuery replace;
    
    public GeneratorOreSingle(final float amountPerChunk, final int minHeight, final int maxHeight, final IBlockState with, final IBlockPosQuery replace) {
        super(amountPerChunk, minHeight, maxHeight);
        this.with = with;
        this.replace = replace;
    }
    
    public boolean func_180709_b(final World world, final Random random, final BlockPos pos) {
        return this.replace.matches(world, pos) && world.func_180501_a(pos, this.with, 2);
    }
    
    @Override
    public void configure(final IConfigObj conf) {
        super.configure(conf);
        this.with = conf.getBlockState("with", this.with);
        this.replace = conf.getBlockPosQuery("replace", this.replace);
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorOreSingle> implements IGenerator.IGeneratorBuilder<GeneratorOreSingle>
    {
        protected IBlockPosQuery replace;
        
        public Builder replace(final IBlockPosQuery a) {
            this.replace = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder replace(final String a) throws BlockQuery.BlockQueryParseException {
            this.replace = BlockQuery.parseQueryString(a);
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder replace(final Block a) {
            this.replace = new BlockQuery.BlockQueryBlock(new Block[] { a });
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder replace(final IBlockState a) {
            this.replace = new BlockQuery.BlockQueryState(new IBlockState[] { a });
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.minHeight = 4;
            this.maxHeight = 32;
            this.with = Blocks.field_150412_bA.func_176223_P();
            this.replace = new BlockQuery.BlockQueryBlock(new Block[] { Blocks.field_150348_b });
        }
        
        @Override
        public GeneratorOreSingle create() {
            return new GeneratorOreSingle(this.amountPerChunk, this.minHeight, this.maxHeight, this.with, this.replace);
        }
    }
}
