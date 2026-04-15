// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator;

import biomesoplenty.api.generation.BOPGeneratorBase;
import net.minecraft.init.Blocks;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.block.material.Material;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.config.IConfigObj;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;

public class GeneratorColumns extends GeneratorReplacing
{
    protected int minHeight;
    protected int maxHeight;
    protected int generationAttempts;
    protected boolean randomDirection;
    
    public GeneratorColumns(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState with, final GeneratorUtils.ScatterYMethod scatterYMethod, final int minHeight, final int maxHeight, final int generationAttempts, final boolean randomDirection) {
        super(amountPerChunk, placeOn, replace, with, scatterYMethod);
        this.minHeight = minHeight;
        this.maxHeight = maxHeight;
        this.generationAttempts = generationAttempts;
        this.randomDirection = randomDirection;
    }
    
    public boolean func_180709_b(final World world, final Random rand, final BlockPos pos) {
        for (int i = 0; i < this.generationAttempts; ++i) {
            BlockPos genPos = pos.func_177982_a(rand.nextInt(4) - rand.nextInt(4), rand.nextInt(3) - rand.nextInt(3), rand.nextInt(4) - rand.nextInt(4));
            if (this.randomDirection) {
                final int randDirection = rand.nextInt(3);
                if (randDirection == 0) {
                    if (this.placeOn.matches(world, genPos.func_177977_b()) && this.replace.matches(world, genPos)) {
                        int height;
                        for (int targetHeight = height = GeneratorUtils.nextIntBetween(rand, this.minHeight, this.maxHeight); height >= 0 && this.replace.matches(world, genPos); genPos = genPos.func_177984_a(), --height) {
                            if (!this.with.func_177230_c().func_176196_c(world, genPos)) {
                                return false;
                            }
                            world.func_175656_a(genPos, this.with);
                        }
                    }
                }
                else if (this.placeOn.matches(world, genPos.func_177984_a()) && this.replace.matches(world, genPos)) {
                    for (int targetHeight = GeneratorUtils.nextIntBetween(rand, this.minHeight, this.maxHeight), height = 0; height <= targetHeight && this.replace.matches(world, genPos); genPos = genPos.func_177977_b(), ++height) {
                        if (!this.with.func_177230_c().func_176196_c(world, genPos)) {
                            return false;
                        }
                        world.func_175656_a(genPos, this.with);
                    }
                }
            }
            else if (this.placeOn.matches(world, genPos.func_177977_b()) && this.replace.matches(world, genPos)) {
                int height2;
                for (int targetHeight2 = height2 = GeneratorUtils.nextIntBetween(rand, this.minHeight, this.maxHeight); height2 >= 0 && this.replace.matches(world, genPos); genPos = genPos.func_177984_a(), --height2) {
                    if (!this.with.func_177230_c().func_176196_c(world, genPos)) {
                        return false;
                    }
                    world.func_175656_a(genPos, this.with);
                }
            }
        }
        return true;
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.with = conf.getBlockState("with", this.with);
        this.minHeight = conf.getInt("minHeight", this.minHeight);
        this.maxHeight = conf.getInt("maxHeight", this.maxHeight);
        this.generationAttempts = conf.getInt("generationAttempts", this.generationAttempts);
        this.randomDirection = conf.getBool("randomDirection", this.randomDirection);
        this.placeOn = conf.getBlockPosQuery("placeOn", this.placeOn);
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorColumns> implements IGenerator.IGeneratorBuilder<GeneratorColumns>
    {
        protected int minHeight;
        protected int maxHeight;
        protected int generationAttempts;
        protected boolean randomDirection;
        
        public Builder minHeight(final int a) {
            this.minHeight = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder maxHeight(final int a) {
            this.maxHeight = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder generationAttempts(final int a) {
            this.generationAttempts = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder randomDirection(final boolean a) {
            this.randomDirection = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.placeOn = new BlockQuery.BlockQueryMaterial(new Material[] { Material.field_151578_c, Material.field_151577_b });
            this.replace = BlockQueries.airOrLeaves;
            this.with = Blocks.field_150347_e.func_176223_P();
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.AT_SURFACE;
            this.minHeight = 2;
            this.maxHeight = 4;
            this.generationAttempts = 12;
            this.randomDirection = false;
        }
        
        @Override
        public GeneratorColumns create() {
            return new GeneratorColumns(this.amountPerChunk, this.placeOn, this.replace, this.with, this.scatterYMethod, this.minHeight, this.maxHeight, this.generationAttempts, this.randomDirection);
        }
    }
}
