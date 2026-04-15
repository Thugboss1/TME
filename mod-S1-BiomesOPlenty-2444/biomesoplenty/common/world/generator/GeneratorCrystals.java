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
import biomesoplenty.api.config.IConfigObj;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;

public class GeneratorCrystals extends GeneratorReplacing
{
    protected int generationAttempts;
    protected int maxRadius;
    protected int maxDepth;
    
    public GeneratorCrystals(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState with, final GeneratorUtils.ScatterYMethod scatterYMethod, final int generationAttempts, final int maxRadius, final int maxDepth) {
        super(amountPerChunk, placeOn, replace, with, scatterYMethod);
        this.generationAttempts = generationAttempts;
        this.maxRadius = maxRadius;
        this.maxDepth = maxDepth;
    }
    
    public boolean func_180709_b(final World world, final Random rand, final BlockPos pos) {
        if (this.replace.matches(world, pos)) {
            return false;
        }
        if (this.placeOn.matches(world, pos.func_177984_a())) {
            return false;
        }
        world.func_180501_a(pos, this.with, 2);
        for (int i = 0; i < this.generationAttempts; ++i) {
            final BlockPos randPos = pos.func_177982_a(rand.nextInt(this.maxRadius + 1) - rand.nextInt(this.maxRadius + 1), -rand.nextInt(this.maxDepth + 1), rand.nextInt(this.maxRadius + 1) - rand.nextInt(this.maxRadius + 1));
            if (this.replace.matches(world, randPos)) {
                boolean adjacentCrystals = false;
                for (final EnumFacing face : EnumFacing.values()) {
                    if (world.func_180495_p(randPos.func_177972_a(face)) == this.with) {
                        adjacentCrystals = true;
                        break;
                    }
                }
                if (adjacentCrystals) {
                    world.func_180501_a(randPos, this.with, 2);
                }
            }
        }
        return true;
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.placeOn = conf.getBlockPosQuery("placeUnder", this.placeOn);
        this.replace = conf.getBlockPosQuery("replace", this.replace);
        this.with = conf.getBlockState("with", this.with);
        this.generationAttempts = conf.getInt("generationAttempts", this.generationAttempts);
        this.scatterYMethod = conf.getEnum("scatterYMethod", this.scatterYMethod, GeneratorUtils.ScatterYMethod.class);
        this.maxRadius = conf.getInt("maxRadius", this.maxRadius);
        this.maxDepth = conf.getInt("maxDepth", this.maxDepth);
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorCrystals> implements IGenerator.IGeneratorBuilder<GeneratorCrystals>
    {
        protected int generationAttempts;
        protected int maxRadius;
        protected int maxDepth;
        
        public Builder generationAttempts(final int a) {
            this.generationAttempts = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder maxRadius(final int a) {
            this.maxRadius = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder maxDepth(final int a) {
            this.maxDepth = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.placeOn = BlockQueries.hellish;
            this.replace = new BlockQuery.BlockQueryMaterial(new Material[] { Material.field_151579_a });
            this.with = Blocks.field_150426_aN.func_176223_P();
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.BELOW_GROUND;
            this.generationAttempts = 1500;
            this.maxRadius = 7;
            this.maxDepth = 11;
        }
        
        @Override
        public GeneratorCrystals create() {
            return new GeneratorCrystals(this.amountPerChunk, this.placeOn, this.replace, this.with, this.scatterYMethod, this.generationAttempts, this.maxRadius, this.maxDepth);
        }
    }
}
