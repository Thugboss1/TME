// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator.tree;

import biomesoplenty.api.generation.BOPGeneratorBase;
import net.minecraft.init.Blocks;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.config.IConfigObj;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;

public class GeneratorPineTree extends GeneratorTreeBase
{
    public GeneratorPineTree(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState log, final IBlockState leaves, final IBlockState vine, final IBlockState hanging, final IBlockState trunkFruit, final IBlockState altLeaves, final int minHeight, final int maxHeight, final GeneratorUtils.ScatterYMethod scatterYMethod) {
        super(amountPerChunk, placeOn, replace, log, leaves, vine, hanging, trunkFruit, altLeaves, minHeight, maxHeight, scatterYMethod);
    }
    
    public boolean func_180709_b(final World world, final Random random, BlockPos pos) {
        while ((pos.func_177956_o() > 1 && world.func_175623_d(pos)) || world.func_180495_p(pos).func_177230_c().isLeaves(world.func_180495_p(pos), (IBlockAccess)world, pos)) {
            pos = pos.func_177977_b();
        }
        if (!this.placeOn.matches(world, pos)) {
            return false;
        }
        final int height = GeneratorUtils.nextIntBetween(random, this.minHeight, this.maxHeight);
        if (height < 6) {
            return false;
        }
        final int heightMinusTop = height - 3;
        final int numBranches = heightMinusTop / 3;
        final int baseHeight = heightMinusTop - numBranches * 2;
        pos = pos.func_177984_a();
        if (!this.checkSpace(world, pos, baseHeight, height)) {
            return false;
        }
        for (int i = 0; i < baseHeight; ++i) {
            this.setLog(world, pos);
            pos = pos.func_177984_a();
        }
        for (int i = 0; i < numBranches; ++i) {
            this.generateLeafLayer(world, random, pos, i);
            pos = pos.func_177981_b(2);
        }
        this.generateTop(world, pos);
        return true;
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
    
    public void generateTop(final World world, BlockPos pos) {
        for (int x = -1; x <= 1; ++x) {
            for (int z = -1; z <= 1; ++z) {
                this.setLeaves(world, pos.func_177982_a(x, 0, z));
            }
        }
        this.setLog(world, pos);
        pos = pos.func_177984_a();
        this.setLeaves(world, pos);
        this.setLeaves(world, pos.func_177978_c());
        this.setLeaves(world, pos.func_177974_f());
        this.setLeaves(world, pos.func_177968_d());
        this.setLeaves(world, pos.func_177976_e());
        this.setLeaves(world, pos.func_177984_a());
    }
    
    public void generateBranch(final World world, BlockPos pos, final EnumFacing direction, final boolean dropY, final boolean dropCorner) {
        final EnumFacing sideways = direction.func_176746_e();
        if (dropY) {
            pos = pos.func_177977_b();
        }
        this.setLeaves(world, pos.func_177967_a(direction, 1).func_177967_a(sideways, 1));
        this.setLeaves(world, pos.func_177967_a(direction, 2).func_177967_a(sideways, 1));
        this.setLeaves(world, pos.func_177967_a(direction, 1).func_177967_a(sideways, 2));
        this.setLeaves(world, pos.func_177967_a(direction, 2).func_177967_a(sideways, 2));
        if (dropCorner) {
            this.setLeaves(world, pos.func_177967_a(direction, 2).func_177967_a(sideways, 2).func_177977_b());
        }
    }
    
    public void generateLeafLayer(final World world, final Random rand, final BlockPos pos, final int leafLayerNum) {
        for (int x = -1; x <= 1; ++x) {
            for (int z = -1; z <= 1; ++z) {
                this.setLeaves(world, pos.func_177982_a(x, 0, z));
            }
        }
        final EnumFacing direction = (leafLayerNum % 2 == 0) ? EnumFacing.NORTH : EnumFacing.EAST;
        final boolean dropY = rand.nextInt(2) == 0;
        final boolean dropCorner = rand.nextInt(2) == 0;
        if (rand.nextInt(2) == 0) {
            this.generateBranch(world, pos, direction, dropY, dropCorner);
        }
        if (rand.nextInt(2) == 0) {
            this.generateBranch(world, pos, direction.func_176734_d(), dropY, dropCorner);
        }
        this.setLog(world, pos);
        this.setLog(world, pos.func_177984_a());
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.minHeight = conf.getInt("minHeight", this.minHeight);
        this.maxHeight = conf.getInt("minHeight", this.maxHeight);
        this.placeOn = conf.getBlockPosQuery("placeOn", this.placeOn);
        this.replace = conf.getBlockPosQuery("replace", this.replace);
        this.log = conf.getBlockState("logState", this.log);
        this.leaves = conf.getBlockState("leavesState", this.leaves);
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorPineTree> implements IGenerator.IGeneratorBuilder<GeneratorPineTree>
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
            this.hanging = this.hanging;
            this.trunkFruit = null;
            this.altLeaves = null;
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.AT_SURFACE;
        }
        
        @Override
        public GeneratorPineTree create() {
            return new GeneratorPineTree(this.amountPerChunk, this.placeOn, this.replace, this.log, this.leaves, this.vine, this.hanging, this.trunkFruit, this.altLeaves, this.minHeight, this.maxHeight, this.scatterYMethod);
        }
    }
}
