// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator.tree;

import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.config.IConfigObj;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockCocoa;
import net.minecraft.init.Blocks;
import java.util.Iterator;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;

public class GeneratorTwigletTree extends GeneratorTreeBase
{
    private float leafChanceEven;
    private float leafChanceOdd;
    
    public GeneratorTwigletTree(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState log, final IBlockState leaves, final IBlockState vine, final IBlockState hanging, final IBlockState trunkFruit, final IBlockState altLeaves, final int minHeight, final int maxHeight, final float leafChanceEven, final float leafChanceOdd, final GeneratorUtils.ScatterYMethod scatterYMethod) {
        super(amountPerChunk, placeOn, replace, log, leaves, vine, hanging, trunkFruit, altLeaves, minHeight, maxHeight, scatterYMethod);
        this.leafChanceEven = leafChanceEven;
        this.leafChanceOdd = leafChanceOdd;
    }
    
    public boolean func_180709_b(final World world, final Random random, BlockPos startPos) {
        while ((startPos.func_177956_o() > 1 && world.func_175623_d(startPos)) || world.func_180495_p(startPos).func_177230_c().isLeaves(world.func_180495_p(startPos), (IBlockAccess)world, startPos)) {
            startPos = startPos.func_177977_b();
        }
        if (!this.placeOn.matches(world, startPos)) {
            return false;
        }
        final int height = this.minHeight + random.nextInt(1 + this.maxHeight - this.minHeight);
        final int baseHeight = height / 3;
        final BlockPos pos = startPos.func_177984_a();
        for (int y = 0; y < height; ++y) {
            if (!this.setLog(world, pos.func_177981_b(y))) {
                return true;
            }
            final float leafChance = ((height - y) % 2 == 0) ? this.leafChanceEven : this.leafChanceOdd;
            if (y > baseHeight) {
                if (random.nextFloat() < leafChance) {
                    this.setLeaves(world, pos.func_177982_a(1, y, 0));
                }
                if (random.nextFloat() < leafChance) {
                    this.setLeaves(world, pos.func_177982_a(-1, y, 0));
                }
                if (random.nextFloat() < leafChance) {
                    this.setLeaves(world, pos.func_177982_a(0, y, 1));
                }
                if (random.nextFloat() < leafChance) {
                    this.setLeaves(world, pos.func_177982_a(0, y, -1));
                }
                if (this.trunkFruit != null && random.nextInt(3) == 0) {
                    for (int l3 = 0; l3 < 2; ++l3) {
                        for (final EnumFacing enumfacing : EnumFacing.Plane.HORIZONTAL) {
                            if (random.nextInt(4 - l3) == 0) {
                                final EnumFacing enumfacing2 = enumfacing.func_176734_d();
                                this.generateTrunkFruit(world, random.nextInt(3), pos.func_177982_a(enumfacing2.func_82601_c(), 0, enumfacing2.func_82599_e()), enumfacing);
                            }
                        }
                    }
                }
            }
        }
        this.setLeaves(world, pos.func_177982_a(0, height, 0));
        return true;
    }
    
    private void generateTrunkFruit(final World world, final int age, final BlockPos pos, final EnumFacing direction) {
        if (this.trunkFruit == Blocks.field_150375_by.func_176223_P()) {
            this.func_175903_a(world, pos, this.trunkFruit.func_177226_a((IProperty)BlockCocoa.field_176501_a, (Comparable)age).func_177226_a((IProperty)BlockCocoa.field_185512_D, (Comparable)direction));
        }
        else {
            this.func_175903_a(world, pos, this.trunkFruit.func_177226_a((IProperty)BlockCocoa.field_185512_D, (Comparable)direction));
        }
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.minHeight = conf.getInt("minHeight", this.minHeight);
        this.maxHeight = conf.getInt("maxHeight", this.maxHeight);
        this.leafChanceEven = conf.getFloat("leafChance", this.leafChanceEven);
        this.log = conf.getBlockState("logState", this.log);
        this.leaves = conf.getBlockState("leavesState", this.leaves);
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorTwigletTree> implements IGenerator.IGeneratorBuilder<GeneratorTwigletTree>
    {
        protected float leafChanceEven;
        protected float leafChanceOdd;
        
        public Builder leafChance(final float a) {
            this.leafChanceEven = a;
            this.leafChanceOdd = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder leafChance(final float a, final float b) {
            this.leafChanceEven = a;
            this.leafChanceOdd = b;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.minHeight = 2;
            this.maxHeight = 6;
            this.placeOn = BlockQueries.fertile;
            this.replace = BlockQueries.airOrLeaves;
            this.log = Blocks.field_150364_r.func_176223_P();
            this.leaves = Blocks.field_150362_t.func_176223_P();
            this.vine = null;
            this.hanging = null;
            this.trunkFruit = null;
            this.altLeaves = null;
            this.leafChanceEven = 0.2f;
            this.leafChanceOdd = 0.9f;
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.AT_SURFACE;
        }
        
        @Override
        public GeneratorTwigletTree create() {
            return new GeneratorTwigletTree(this.amountPerChunk, this.placeOn, this.replace, this.log, this.leaves, this.vine, this.hanging, this.trunkFruit, this.altLeaves, this.minHeight, this.maxHeight, this.leafChanceEven, this.leafChanceOdd, this.scatterYMethod);
        }
    }
}
