// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator.tree;

import biomesoplenty.common.world.generator.GeneratorReplacing;
import biomesoplenty.api.generation.BOPGeneratorBase;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockOldLeaf;
import biomesoplenty.api.enums.BOPTrees;
import biomesoplenty.common.block.BlockBOPLeaves;
import biomesoplenty.api.enums.BOPWoods;
import biomesoplenty.common.block.BlockBOPLog;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.config.IConfigObj;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.common.world.generator.GeneratorSpike;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import java.util.Random;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;

public class GeneratorRedwoodTreeThin extends GeneratorTreeBase
{
    protected GeneratorRedwoodTreeThin(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState log, final IBlockState leaves, final IBlockState vine, final IBlockState hanging, final IBlockState trunkFruit, final IBlockState altLeaves, final int minHeight, final int maxHeight, final GeneratorUtils.ScatterYMethod scatterYMethod) {
        super(amountPerChunk, placeOn, replace, log, leaves, vine, hanging, trunkFruit, altLeaves, minHeight, maxHeight, scatterYMethod);
    }
    
    public boolean canPlaceHere(final World world, final BlockPos pos, final int height, final int radius) {
        if (pos.func_177956_o() < 1 || pos.func_177956_o() + height > 255) {
            return false;
        }
        for (int y = pos.func_177956_o(); y <= pos.func_177956_o() + height; ++y) {
            for (int x = pos.func_177958_n() - radius; x <= pos.func_177958_n() + radius; ++x) {
                for (int z = pos.func_177952_p() - radius; z <= pos.func_177952_p() + radius; ++z) {
                    if (y == pos.func_177956_o() && !this.placeOn.matches(world, new BlockPos(x, y - 1, z))) {
                        return false;
                    }
                    if (!this.replace.matches(world, new BlockPos(x, y, z))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    public void generateTrunk(final World world, final Random random, BlockPos pos, final int trunkHeight) {
        for (int i = 0; i < trunkHeight; ++i) {
            this.setLog(world, pos);
            pos = pos.func_177984_a();
        }
    }
    
    public void generateBranches(final World world, final Random rand, final BlockPos pos, final int length) {
        for (EnumFacing direction = EnumFacing.NORTH; direction.ordinal() < 5; direction = EnumFacing.values()[direction.ordinal() + 1]) {
            final EnumFacing.Axis axis = direction.func_176740_k();
            final EnumFacing sideways = direction.func_176746_e();
            for (int i = 1; i <= length; ++i) {
                final BlockPos pos2 = pos.func_177967_a(direction, i);
                this.setLog(world, pos2, axis);
            }
        }
    }
    
    public void generateLeafLayer(final World world, final Random rand, final BlockPos pos, final int leafLayerNum) {
        final int index = leafLayerNum % 7;
        int leavesRadius;
        if (index < 2) {
            leavesRadius = 1;
        }
        else {
            leavesRadius = 2;
        }
        final double increment = 0.05;
        for (int radius = leavesRadius; radius >= 0; --radius) {
            for (double angle = 0.0; angle <= 6.283185307179586; angle += increment) {
                final BlockPos leavesPos = pos.func_177963_a((double)Math.round(radius * Math.cos(angle)), 0.0, (double)Math.round(radius * Math.sin(angle)));
                if (radius < leavesRadius || index < 2 || rand.nextInt(4) == 0) {
                    this.setLeaves(world, leavesPos);
                }
            }
        }
    }
    
    public boolean func_180709_b(final World world, final Random random, BlockPos pos) {
        while ((pos.func_177956_o() > 1 && world.func_175623_d(pos)) || world.func_180495_p(pos).func_177230_c().isLeaves(world.func_180495_p(pos), (IBlockAccess)world, pos)) {
            pos = pos.func_177977_b();
        }
        final int height = GeneratorUtils.nextIntBetween(random, this.minHeight, this.maxHeight);
        if (height < 20) {
            return false;
        }
        pos = pos.func_177984_a();
        final GeneratorSpike spikeGenerator = ((GeneratorReplacing.InnerBuilder<GeneratorSpike.Builder, G>)((GeneratorReplacing.InnerBuilder<GeneratorSpike.Builder, G>)new GeneratorSpike.Builder()).with(this.log)).replace(BlockQueries.anything).minRadius(2).maxRadius(2).minHeight(2).maxHeight(4).create();
        if (!spikeGenerator.canPlaceHere(world, pos, height, 2)) {
            return false;
        }
        spikeGenerator.func_180709_b(world, random, pos);
        BlockPos trunkTop;
        for (trunkTop = pos; !world.func_175623_d(trunkTop.func_177984_a()); trunkTop = trunkTop.func_177984_a()) {
            if (trunkTop.func_177956_o() >= 255) {
                return false;
            }
        }
        final int baseHeight = trunkTop.func_177956_o() - pos.func_177956_o();
        final int trunkHeight = height - baseHeight;
        this.generateTrunk(world, random, pos, height - 1);
        for (int i = 0; i < trunkHeight * 0.75f; ++i) {
            this.generateLeafLayer(world, random, pos.func_177981_b(height - i), i);
        }
        final GeneratorBush bushGenerator = ((InnerBuilder<GeneratorBush.Builder, G>)((InnerBuilder<GeneratorBush.Builder, G>)((InnerBuilder<GeneratorBush.Builder, G>)((InnerBuilder<GeneratorBush.Builder, G>)((BOPGeneratorBase.InnerBuilder<GeneratorBush.Builder, G>)new GeneratorBush.Builder()).amountPerChunk(2.0f)).log(this.log)).leaves(this.leaves)).placeOn(this.log)).maxHeight(2).create();
        for (int j = 0; j < 10; ++j) {
            bushGenerator.func_180709_b(world, random, pos.func_177982_a(random.nextInt(5) - 5, baseHeight, random.nextInt(5) - 5));
        }
        return true;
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
    
    public static class Builder extends InnerBuilder<Builder, GeneratorRedwoodTreeThin> implements IGenerator.IGeneratorBuilder<GeneratorRedwoodTreeThin>
    {
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.minHeight = 30;
            this.maxHeight = 50;
            this.placeOn = BlockQueries.fertile;
            this.replace = BlockQueries.replaceable;
            this.log = BlockBOPLog.paging.getVariantState(BOPWoods.REDWOOD);
            this.leaves = BlockBOPLeaves.paging.getVariantState(BOPTrees.REDWOOD).func_177226_a((IProperty)BlockOldLeaf.field_176236_b, (Comparable)false);
            this.vine = null;
            this.hanging = null;
            this.trunkFruit = null;
            this.altLeaves = null;
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.AT_SURFACE;
        }
        
        @Override
        public GeneratorRedwoodTreeThin create() {
            return new GeneratorRedwoodTreeThin(this.amountPerChunk, this.placeOn, this.replace, this.log, this.leaves, this.vine, this.hanging, this.trunkFruit, this.altLeaves, this.minHeight, this.maxHeight, this.scatterYMethod);
        }
    }
}
