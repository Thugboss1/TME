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
import net.minecraft.world.gen.feature.WorldGenMinable;

public class GeneratorOreCluster extends GeneratorOreBase
{
    private WorldGenMinable generator;
    private IBlockState with;
    private IBlockPosQuery replace;
    
    public GeneratorOreCluster(final float amountPerChunk, final int minHeight, final int maxHeight, final IBlockState with, final int clusterSize, final IBlockPosQuery replace) {
        super(amountPerChunk, minHeight, maxHeight);
        this.generator = new WorldGenMinable(with, clusterSize);
        this.with = with;
        this.replace = replace;
    }
    
    public boolean func_180709_b(final World world, final Random random, final BlockPos pos) {
        return this.replace.matches(world, pos) && this.generator.func_180709_b(world, random, pos);
    }
    
    @Override
    public void configure(final IConfigObj conf) {
        super.configure(conf);
        this.generator.field_175920_a = conf.getBlockState("with", this.generator.field_175920_a);
        this.generator.field_76541_b = conf.getInt("clusterSize", this.generator.field_76541_b);
        this.replace = conf.getBlockPosQuery("replace", this.replace);
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorOreCluster> implements IGenerator.IGeneratorBuilder<GeneratorOreCluster>
    {
        protected int clusterSize;
        protected IBlockPosQuery replace;
        
        public Builder clusterSize(final int a) {
            this.clusterSize = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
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
            this.with = Blocks.field_150412_bA.func_176223_P();
            this.minHeight = 4;
            this.maxHeight = 32;
            this.clusterSize = 4;
            this.replace = new BlockQuery.BlockQueryBlock(new Block[] { Blocks.field_150348_b });
        }
        
        @Override
        public GeneratorOreCluster create() {
            return new GeneratorOreCluster(this.amountPerChunk, this.minHeight, this.maxHeight, this.with, this.clusterSize, this.replace);
        }
    }
}
