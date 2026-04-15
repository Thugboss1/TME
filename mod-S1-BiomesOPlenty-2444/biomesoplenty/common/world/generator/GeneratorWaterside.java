// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator;

import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.block.Block;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.config.IConfigObj;
import biomesoplenty.common.block.BlockBOPGrass;
import biomesoplenty.api.block.BOPBlocks;
import net.minecraft.init.Blocks;
import net.minecraft.block.material.Material;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;

public class GeneratorWaterside extends GeneratorReplacing
{
    protected int maxRadius;
    
    public GeneratorWaterside(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState with, final GeneratorUtils.ScatterYMethod scatterYMethod, final int maxRadius) {
        super(amountPerChunk, placeOn, replace, with, scatterYMethod);
        this.maxRadius = maxRadius;
    }
    
    public boolean func_180709_b(final World world, final Random random, final BlockPos pos) {
        if (world.func_180495_p(pos).func_185904_a() != Material.field_151586_h) {
            return false;
        }
        final int radius = random.nextInt(this.maxRadius - 2) + 2;
        final byte heightRadius = 2;
        for (int x = pos.func_177958_n() - radius; x <= pos.func_177958_n() + radius; ++x) {
            for (int z = pos.func_177952_p() - radius; z <= pos.func_177952_p() + radius; ++z) {
                final int xDiff = x - pos.func_177958_n();
                final int zDiff = z - pos.func_177952_p();
                if (xDiff * xDiff + zDiff * zDiff <= radius * radius) {
                    for (int y = pos.func_177956_o() - heightRadius; y <= pos.func_177956_o() + heightRadius; ++y) {
                        final BlockPos posToReplace = new BlockPos(x, y, z);
                        if (this.replace.matches(world, posToReplace)) {
                            IBlockState dirt = this.with;
                            if (this.with.func_177230_c() == Blocks.field_150349_c) {
                                dirt = Blocks.field_150346_d.func_176223_P();
                            }
                            if (this.with.func_177230_c() == BOPBlocks.grass) {
                                dirt = BlockBOPGrass.getDirtBlockState(this.with);
                            }
                            if (world.func_180495_p(posToReplace.func_177984_a()).func_177230_c() != Blocks.field_150350_a) {
                                world.func_180501_a(posToReplace, dirt, 2);
                            }
                            else {
                                world.func_180501_a(posToReplace, this.with, 2);
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.replace = conf.getBlockPosQuery("replace", this.replace);
        this.with = conf.getBlockState("with", this.with);
        this.maxRadius = conf.getInt("maxRadius", this.maxRadius);
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorWaterside> implements IGenerator.IGeneratorBuilder<GeneratorWaterside>
    {
        protected int maxRadius;
        
        public Builder maxRadius(final int a) {
            this.maxRadius = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.placeOn = BlockQueries.anything;
            this.replace = new BlockQuery.BlockQueryBlock(new Block[] { (Block)Blocks.field_150349_c, Blocks.field_150346_d, BOPBlocks.grass, BOPBlocks.dirt });
            this.with = Blocks.field_150351_n.func_176223_P();
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.AT_GROUND;
            this.maxRadius = 7;
        }
        
        @Override
        public GeneratorWaterside create() {
            return new GeneratorWaterside(this.amountPerChunk, this.placeOn, this.replace, this.with, this.scatterYMethod, this.maxRadius);
        }
    }
}
