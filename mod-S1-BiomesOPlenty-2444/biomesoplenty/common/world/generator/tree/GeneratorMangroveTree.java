// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator.tree;

import biomesoplenty.api.generation.BOPGeneratorBase;
import net.minecraft.init.Blocks;
import biomesoplenty.api.block.BlockQueries;
import net.minecraft.block.Block;
import biomesoplenty.common.util.block.BlockQuery;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.config.IConfigObj;
import java.util.Iterator;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;

public class GeneratorMangroveTree extends GeneratorTreeBase
{
    private int minLeavesRadius;
    private int leavesGradient;
    private int vineAttempts;
    private int maxVineLength;
    private IBlockPosQuery rootsReplace;
    
    public GeneratorMangroveTree(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState log, final IBlockState leaves, final IBlockState vine, final IBlockState hanging, final IBlockState trunkFruit, final IBlockState altLeaves, final int minHeight, final int maxHeight, final int minLeavesRadius, final int leavesGradient, final int vineAttempts, final int maxVineLength, final IBlockPosQuery rootsReplace, final GeneratorUtils.ScatterYMethod scatterYMethod) {
        super(amountPerChunk, placeOn, replace, log, leaves, vine, hanging, trunkFruit, altLeaves, minHeight, maxHeight, scatterYMethod);
        this.minLeavesRadius = minLeavesRadius;
        this.leavesGradient = leavesGradient;
        this.vineAttempts = vineAttempts;
        this.maxVineLength = maxVineLength;
        this.rootsReplace = rootsReplace;
    }
    
    @Override
    public BlockPos getScatterY(final World world, final Random random, final int x, final int z) {
        return GeneratorUtils.ScatterYMethod.AT_GROUND.getBlockPos(world, random, x, z);
    }
    
    public boolean setRoot(final World world, final BlockPos pos) {
        if (this.rootsReplace.matches(world, pos)) {
            world.func_180501_a(pos, this.log, 2);
            return true;
        }
        return false;
    }
    
    public boolean checkRootViable(final World world, BlockPos pos, final int rootHeight, final EnumFacing direction) {
        pos = pos.func_177972_a(direction).func_177981_b(rootHeight - 1);
        for (int i = 0; i < rootHeight; ++i) {
            if (!this.rootsReplace.matches(world, pos)) {
                return false;
            }
            pos = pos.func_177977_b();
            if (this.placeOn.matches(world, pos)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean checkSpace(final World world, final BlockPos pos, final int rootHeight, final int middleHeight, final int height) {
        int rootsOk = 0;
        for (final EnumFacing direction : EnumFacing.Plane.HORIZONTAL) {
            if (this.checkRootViable(world, pos, rootHeight, direction)) {
                ++rootsOk;
            }
        }
        if (rootsOk < 2) {
            return false;
        }
        for (int y = rootHeight; y <= height; ++y) {
            for (int radius = (y <= rootHeight + middleHeight) ? 1 : 2, x = -radius; x <= radius; ++x) {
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
    
    public void generateTop(final World world, final Random random, final BlockPos pos, final int topHeight) {
        for (int y = 0; y < topHeight; ++y) {
            for (int radius = Math.min(3, this.minLeavesRadius + (topHeight - y) / this.leavesGradient), x = -radius; x <= radius; ++x) {
                for (int z = -radius; z <= radius; ++z) {
                    final int dist = Math.abs(x) + Math.abs(z);
                    if (dist < 4 || (dist == 4 && random.nextInt(2) == 0)) {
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
    
    public void generateRoots(final World world, final Random random, BlockPos pos, final int rootHeight) {
        this.setRoot(world, pos.func_177978_c().func_177982_a(0, rootHeight, 0));
        this.setRoot(world, pos.func_177974_f().func_177982_a(0, rootHeight, 0));
        this.setRoot(world, pos.func_177968_d().func_177982_a(0, rootHeight, 0));
        this.setRoot(world, pos.func_177976_e().func_177982_a(0, rootHeight, 0));
        for (int i = 0; i < rootHeight; ++i) {
            this.setRoot(world, pos.func_177978_c().func_177978_c());
            this.setRoot(world, pos.func_177974_f().func_177974_f());
            this.setRoot(world, pos.func_177968_d().func_177968_d());
            this.setRoot(world, pos.func_177976_e().func_177976_e());
            pos = pos.func_177984_a();
        }
    }
    
    public boolean func_180709_b(final World world, final Random random, final BlockPos startPos) {
        if (!this.placeOn.matches(world, startPos.func_177977_b())) {
            return false;
        }
        final int height = GeneratorUtils.nextIntBetween(random, this.minHeight, this.maxHeight);
        final int topHeight = Math.min(6, GeneratorUtils.nextIntBetween(random, height / 5, height / 3));
        final int rootHeight = Math.min(5, GeneratorUtils.nextIntBetween(random, height / 3, height / 2));
        final int middleHeight = height - topHeight - rootHeight;
        if (middleHeight < 1) {
            return false;
        }
        BlockPos pos = startPos.func_177977_b();
        if (!this.checkSpace(world, pos, rootHeight, middleHeight, height)) {
            return false;
        }
        this.generateRoots(world, random, pos, rootHeight);
        pos = pos.func_177981_b(rootHeight);
        for (int i = 0; i < middleHeight; ++i) {
            this.setLog(world, pos);
            pos = pos.func_177984_a();
        }
        this.generateTop(world, random, pos, topHeight);
        if (this.vine != null) {
            final int maxLeavesRadius = this.minLeavesRadius + topHeight / this.leavesGradient;
            this.addVines(world, random, startPos, height, maxLeavesRadius, this.vineAttempts);
        }
        return true;
    }
    
    protected void addVines(final World world, final Random rand, final BlockPos startPos, final int height, final int leavesRadius, final int generationAttempts) {
        for (int i = 0; i < generationAttempts; ++i) {
            final EnumFacing direction = EnumFacing.Plane.HORIZONTAL.func_179518_a(rand);
            final EnumFacing back = direction.func_176734_d();
            final EnumFacing sideways = direction.func_176746_e();
            final BlockPos pos = startPos.func_177981_b(GeneratorUtils.nextIntBetween(rand, 2, height)).func_177967_a(direction, leavesRadius).func_177967_a(sideways, GeneratorUtils.nextIntBetween(rand, -leavesRadius, leavesRadius));
            for (int l = 0; l < leavesRadius; ++l) {
                final IBlockState state = world.func_180495_p(pos.func_177967_a(back, 1 + l));
                if (state == this.leaves || state == this.log) {
                    this.setVine(world, rand, pos.func_177967_a(back, l), back, this.maxVineLength);
                    break;
                }
            }
        }
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.minHeight = conf.getInt("minHeight", this.minHeight);
        this.minLeavesRadius = conf.getInt("minLeavesRadius", this.minLeavesRadius);
        this.leavesGradient = conf.getInt("leavesGradient", this.leavesGradient);
        this.vineAttempts = conf.getInt("vineAttempts", this.vineAttempts);
        this.maxVineLength = conf.getInt("maxVineLength", this.maxVineLength);
        this.placeOn = conf.getBlockPosQuery("placeOn", this.placeOn);
        this.replace = conf.getBlockPosQuery("replace", this.replace);
        this.rootsReplace = conf.getBlockPosQuery("rootsReplace", this.rootsReplace);
        this.log = conf.getBlockState("logState", this.log);
        this.leaves = conf.getBlockState("leavesState", this.leaves);
        this.vine = conf.getBlockState("vinesState", this.vine);
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorMangroveTree> implements IGenerator.IGeneratorBuilder<GeneratorMangroveTree>
    {
        protected int minLeavesRadius;
        protected int leavesGradient;
        protected int vineAttempts;
        protected int maxVineLength;
        protected IBlockPosQuery rootsReplace;
        
        public Builder minLeavesRadius(final int a) {
            this.minLeavesRadius = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder leavesGradient(final int a) {
            this.leavesGradient = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder vineAttempts(final int a) {
            this.vineAttempts = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder maxVineLength(final int a) {
            this.maxVineLength = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder rootsReplace(final IBlockPosQuery a) {
            this.replace = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder rootsReplace(final String a) throws BlockQuery.BlockQueryParseException {
            this.replace = BlockQuery.parseQueryString(a);
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder rootsReplace(final Block a) {
            this.replace = new BlockQuery.BlockQueryBlock(new Block[] { a });
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder rootsReplace(final IBlockState a) {
            this.replace = new BlockQuery.BlockQueryState(new IBlockState[] { a });
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.placeOn = BlockQueries.fertileOrSand;
            this.replace = BlockQueries.airOrLeaves;
            this.rootsReplace = BlockQueries.rootsCanDigThrough;
            this.log = Blocks.field_150364_r.func_176223_P();
            this.leaves = Blocks.field_150362_t.func_176223_P();
            this.vine = null;
            this.hanging = null;
            this.trunkFruit = null;
            this.altLeaves = null;
            this.minHeight = 8;
            this.maxHeight = 10;
            this.minLeavesRadius = 4;
            this.leavesGradient = 4;
            this.vineAttempts = 20;
            this.maxVineLength = 2;
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.AT_SURFACE;
        }
        
        @Override
        public GeneratorMangroveTree create() {
            return new GeneratorMangroveTree(this.amountPerChunk, this.placeOn, this.replace, this.log, this.leaves, this.vine, this.hanging, this.trunkFruit, this.altLeaves, this.minHeight, this.maxHeight, this.minLeavesRadius, this.leavesGradient, this.vineAttempts, this.maxVineLength, this.rootsReplace, this.scatterYMethod);
        }
    }
}
