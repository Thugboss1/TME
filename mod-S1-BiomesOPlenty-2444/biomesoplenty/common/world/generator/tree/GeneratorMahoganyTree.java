// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator.tree;

import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.api.enums.BOPTrees;
import biomesoplenty.common.block.BlockBOPLeaves;
import biomesoplenty.api.enums.BOPWoods;
import biomesoplenty.common.block.BlockBOPLog;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.block.material.Material;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.api.generation.IGenerator;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;

public class GeneratorMahoganyTree extends GeneratorBasicTree
{
    public GeneratorMahoganyTree(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState log, final IBlockState leaves, final IBlockState vine, final IBlockState hanging, final IBlockState trunkFruit, final IBlockState altLeaves, final int minHeight, final int maxHeight, final boolean updateNeighbours, final int leafLayers, final int leavesOffset, final int minLeavesRadius, final int leavesLayerHeight, final IBlockPosQuery placeVinesOn, final float hangingChance, final GeneratorUtils.ScatterYMethod scatterYMethod) {
        super(amountPerChunk, placeOn, replace, log, leaves, vine, hanging, trunkFruit, altLeaves, minHeight, maxHeight, updateNeighbours, leafLayers, leavesOffset, minLeavesRadius, leavesLayerHeight, placeVinesOn, hangingChance, scatterYMethod);
    }
    
    @Override
    protected void generateTrunk(final World world, final BlockPos start, final int height) {
        final int endHeight = height - this.leafLayers;
        for (int layer = 0; layer <= endHeight - 3; ++layer) {
            final BlockPos middlePos = start.func_177981_b(layer);
            if (this.replace.matches(world, middlePos)) {
                this.setLog(world, middlePos);
            }
        }
        final BlockPos branchStartPos = start.func_177981_b(endHeight - 2);
        final int branchHeight = this.leafLayers - 1 + 1;
        this.generateBranch(world, branchStartPos, EnumFacing.NORTH, branchHeight);
        this.generateBranch(world, branchStartPos, EnumFacing.EAST, branchHeight);
        this.generateBranch(world, branchStartPos, EnumFacing.SOUTH, branchHeight);
        this.generateBranch(world, branchStartPos, EnumFacing.WEST, branchHeight);
    }
    
    private void generateBranch(final World world, final BlockPos middle, final EnumFacing direction, final int height) {
        BlockPos pos;
        if (this.replace.matches(world, pos = middle.func_177972_a(direction))) {
            this.setLog(world, pos, direction.func_176740_k());
        }
        for (int i = 0; i <= height - 1; ++i) {
            if (this.replace.matches(world, pos = middle.func_177967_a(direction, 2).func_177981_b(i + 1))) {
                this.setLog(world, pos, EnumFacing.Axis.Y);
            }
        }
        final EnumFacing logDirection = direction.func_176746_e();
        for (int j = -1; j <= 1; ++j) {
            if (this.replace.matches(world, pos = middle.func_177967_a(direction, 3).func_177967_a(logDirection, j).func_177981_b(height - 1))) {
                this.setLog(world, pos, logDirection.func_176740_k());
            }
        }
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorMahoganyTree> implements IGenerator.IGeneratorBuilder<GeneratorMahoganyTree>
    {
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.placeOn = BlockQueries.anything;
            this.replace = new BlockQuery.BlockQueryMaterial(new Material[] { Material.field_151579_a, Material.field_151584_j });
            this.log = BlockBOPLog.paging.getVariantState(BOPWoods.MAHOGANY);
            this.leaves = BlockBOPLeaves.paging.getVariantState(BOPTrees.MAHOGANY);
            this.vine = null;
            this.hanging = null;
            this.trunkFruit = null;
            this.altLeaves = null;
            this.minHeight = 10;
            this.maxHeight = 15;
            this.leafLayers = 4;
            this.leavesOffset = 1;
            this.maxLeavesRadius = 1;
            this.leavesLayerHeight = 1;
            this.placeVinesOn = BlockQueries.air;
            this.hangingChance = 0.0f;
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.AT_SURFACE;
        }
        
        @Override
        public GeneratorMahoganyTree create() {
            return new GeneratorMahoganyTree(this.amountPerChunk, this.placeOn, this.replace, this.log, this.leaves, this.vine, this.hanging, this.trunkFruit, this.altLeaves, this.minHeight, this.maxHeight, false, this.leafLayers, this.leavesOffset, this.maxLeavesRadius, this.leavesLayerHeight, this.placeVinesOn, this.hangingChance, this.scatterYMethod);
        }
    }
}
