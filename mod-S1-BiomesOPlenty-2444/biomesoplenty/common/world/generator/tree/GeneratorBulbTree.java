// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator.tree;

import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.config.IConfigObj;
import net.minecraft.world.IBlockAccess;
import java.util.Iterator;
import java.util.Random;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDirectional;
import net.minecraft.init.Blocks;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;

public class GeneratorBulbTree extends GeneratorTreeBase
{
    public GeneratorBulbTree(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState log, final IBlockState leaves, final IBlockState vine, final IBlockState hanging, final IBlockState trunkFruit, final IBlockState altLeaves, final int minHeight, final int maxHeight, final GeneratorUtils.ScatterYMethod scatterYMethod) {
        super(amountPerChunk, placeOn, replace, log, leaves, vine, hanging, trunkFruit, altLeaves, minHeight, maxHeight, scatterYMethod);
    }
    
    public boolean setCocoa(final World world, final BlockPos pos, final EnumFacing side) {
        final IBlockState cocoaState = Blocks.field_150375_by.func_176223_P().func_177226_a((IProperty)BlockDirectional.field_176387_N, (Comparable)side);
        if (this.replace.matches(world, pos)) {
            world.func_175656_a(pos, cocoaState);
            return true;
        }
        return false;
    }
    
    public boolean checkSpace(final World world, final BlockPos pos, final int baseHeight, final int height) {
        for (int y = 0; y <= height; ++y) {
            for (int radius = (y > baseHeight) ? 1 : 0, x = -radius; x <= radius; ++x) {
                for (int z = -radius; z <= radius; ++z) {
                    final BlockPos pos2 = pos.func_177982_a(x, y, z);
                    if (pos2.func_177956_o() >= 255 || !this.replace.matches(world, pos2)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    public void generateBranch(final World world, final Random random, final BlockPos pos, final EnumFacing direction) {
        final EnumFacing sideways = direction.func_176746_e();
        this.setLeaves(world, pos.func_177967_a(direction, 1));
        this.setLeaves(world, pos.func_177984_a().func_177967_a(direction, 1));
        if (random.nextInt(3) > 0) {
            this.setLeaves(world, pos.func_177984_a().func_177967_a(direction, 1).func_177967_a(sideways, 1));
        }
    }
    
    public void generateLeafLayer(final World world, final Random random, final BlockPos pos) {
        for (final EnumFacing direction : EnumFacing.Plane.HORIZONTAL) {
            this.generateBranch(world, random, pos, direction);
        }
        this.setLog(world, pos);
        this.setLog(world, pos.func_177984_a());
    }
    
    public void generateTop(final World world, final Random random, final BlockPos pos, final int topHeight) {
        for (int y = 0; y < topHeight; ++y) {
            for (int radius = topHeight - 1 - y, x = -radius; x <= radius; ++x) {
                for (int z = -radius; z <= radius; ++z) {
                    if (Math.abs(x) < radius || Math.abs(z) < radius || random.nextInt(2) == 0) {
                        this.setLeaves(world, pos.func_177982_a(x, y, z));
                    }
                }
            }
            if (y < topHeight - 1) {
                this.setLog(world, pos.func_177982_a(0, y, 0));
            }
            else {
                this.setLeaves(world, pos.func_177982_a(0, y, 0));
            }
        }
    }
    
    public boolean func_180709_b(final World world, final Random random, BlockPos startPos) {
        while ((startPos.func_177956_o() > 1 && world.func_175623_d(startPos)) || world.func_180495_p(startPos).func_177230_c().isLeaves(world.func_180495_p(startPos), (IBlockAccess)world, startPos)) {
            startPos = startPos.func_177977_b();
        }
        if (!this.placeOn.matches(world, startPos)) {
            return false;
        }
        final int height = GeneratorUtils.nextIntBetween(random, this.minHeight, this.maxHeight);
        if (height < 6) {
            return false;
        }
        final int topHeight = 3;
        final int heightMinusTop = height - topHeight;
        final int numBranches = heightMinusTop / 5;
        final int baseHeight = heightMinusTop - numBranches * 2;
        BlockPos pos = startPos.func_177984_a();
        if (!this.checkSpace(world, pos, baseHeight, height)) {
            return false;
        }
        for (int i = 0; i < baseHeight; ++i) {
            this.setLog(world, pos);
            pos = pos.func_177984_a();
        }
        for (int i = 0; i < numBranches; ++i) {
            this.generateLeafLayer(world, random, pos);
            pos = pos.func_177981_b(2);
        }
        this.generateTop(world, random, pos, topHeight);
        this.addVines(world, random, startPos, baseHeight, height, 3, 10);
        return true;
    }
    
    protected void addVines(final World world, final Random rand, final BlockPos startPos, final int baseHeight, final int height, final int leavesRadius, final int generationAttempts) {
        if (this.vine == null) {
            return;
        }
        for (int i = 0; i < generationAttempts; ++i) {
            final EnumFacing direction = EnumFacing.Plane.HORIZONTAL.func_179518_a(rand);
            final EnumFacing back = direction.func_176734_d();
            final EnumFacing sideways = direction.func_176746_e();
            final BlockPos pos = startPos.func_177981_b(GeneratorUtils.nextIntBetween(rand, baseHeight + 1, height)).func_177967_a(direction, leavesRadius + 1).func_177967_a(sideways, GeneratorUtils.nextIntBetween(rand, -leavesRadius, leavesRadius));
            for (int l = 0; l < leavesRadius; ++l) {
                if (world.func_180495_p(pos.func_177967_a(back, 1 + l)) == this.leaves) {
                    this.setVine(world, rand, pos.func_177967_a(back, l), back, 4);
                    break;
                }
            }
        }
    }
    
    protected void addCocoa(final World world, final Random rand, final BlockPos startPos, final int baseHeight, final int generationAttempts) {
        for (int i = 0; i < generationAttempts; ++i) {
            final EnumFacing direction = EnumFacing.Plane.HORIZONTAL.func_179518_a(rand);
            final EnumFacing back = direction.func_176734_d();
            final BlockPos pos = startPos.func_177981_b(GeneratorUtils.nextIntBetween(rand, 1, baseHeight)).func_177967_a(direction, 1);
            this.setCocoa(world, pos, back);
        }
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.minHeight = conf.getInt("minHeight", this.minHeight);
        this.maxHeight = conf.getInt("minHeight", this.maxHeight);
        this.placeOn = conf.getBlockPosQuery("placeOn", this.placeOn);
        this.replace = conf.getBlockPosQuery("replace", this.replace);
        this.log = conf.getBlockState("logState", this.log);
        this.leaves = conf.getBlockState("leavesState", this.leaves);
        this.vine = conf.getBlockState("vinesState", this.vine);
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorBulbTree> implements IGenerator.IGeneratorBuilder<GeneratorBulbTree>
    {
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.minHeight = 6;
            this.maxHeight = 12;
            this.placeOn = BlockQueries.fertile;
            this.replace = BlockQueries.airOrLeaves;
            this.log = Blocks.field_150364_r.func_176223_P();
            this.leaves = Blocks.field_150362_t.func_176223_P();
            this.vine = null;
            this.hanging = null;
            this.trunkFruit = null;
            this.altLeaves = null;
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.AT_SURFACE;
        }
        
        @Override
        public GeneratorBulbTree create() {
            return new GeneratorBulbTree(this.amountPerChunk, this.placeOn, this.replace, this.log, this.leaves, this.vine, this.hanging, this.trunkFruit, this.altLeaves, this.minHeight, this.maxHeight, this.scatterYMethod);
        }
    }
}
