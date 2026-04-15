// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator.tree;

import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.block.material.Material;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.api.generation.IGenerator;
import org.apache.commons.lang3.tuple.Pair;
import biomesoplenty.api.config.IConfigObj;
import net.minecraft.block.BlockVine;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockCocoa;
import java.util.Iterator;
import net.minecraft.block.Block;
import net.minecraftforge.common.IPlantable;
import net.minecraft.world.IBlockAccess;
import net.minecraft.init.Blocks;
import net.minecraft.block.BlockSapling;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;

public class GeneratorBasicTree extends GeneratorTreeBase
{
    protected boolean updateNeighbours;
    protected int leafLayers;
    protected int leavesOffset;
    protected int maxLeavesRadius;
    protected int leavesLayerHeight;
    protected IBlockPosQuery placeVinesOn;
    protected float hangingChance;
    
    public GeneratorBasicTree(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState log, final IBlockState leaves, final IBlockState vine, final IBlockState hanging, final IBlockState trunkFruit, final IBlockState altLeaves, final int minHeight, final int maxHeight, final boolean updateNeighbours, final int leafLayers, final int leavesOffset, final int maxLeavesRadius, final int leavesLayerHeight, final IBlockPosQuery placeVinesOn, final float hangingChance, final GeneratorUtils.ScatterYMethod scatterYMethod) {
        super(amountPerChunk, placeOn, replace, log, leaves, vine, hanging, trunkFruit, altLeaves, minHeight, maxHeight, scatterYMethod);
        this.updateNeighbours = updateNeighbours;
        this.leavesOffset = leavesOffset;
        this.leafLayers = leafLayers;
        this.maxLeavesRadius = maxLeavesRadius;
        this.leavesLayerHeight = leavesLayerHeight;
        this.placeVinesOn = placeVinesOn;
        this.hangingChance = hangingChance;
    }
    
    public boolean func_180709_b(final World world, final Random random, final BlockPos pos) {
        final int height = random.nextInt(this.maxHeight - this.minHeight) + this.minHeight;
        boolean hasSpace = true;
        if (pos.func_177956_o() < 1 || pos.func_177956_o() + height + 1 > 256) {
            return false;
        }
        for (int y = pos.func_177956_o(); y <= pos.func_177956_o() + 1 + height; ++y) {
            int radius = 1;
            if (y == pos.func_177956_o()) {
                radius = 0;
            }
            if (y >= pos.func_177956_o() + 1 + height - 2) {
                radius = 2;
            }
            for (int x = pos.func_177958_n() - radius; x <= pos.func_177958_n() + radius && hasSpace; ++x) {
                for (int z = pos.func_177952_p() - radius; z <= pos.func_177952_p() + radius && hasSpace; ++z) {
                    if (y >= 0 && y < 256) {
                        if (!this.replace.matches(world, new BlockPos(x, y, z))) {
                            hasSpace = false;
                        }
                    }
                    else {
                        hasSpace = false;
                    }
                }
            }
        }
        if (!hasSpace) {
            return false;
        }
        final BlockPos soilPos = pos.func_177977_b();
        final Block soil = world.func_180495_p(soilPos).func_177230_c();
        final boolean isSoil = soil.canSustainPlant(world.func_180495_p(soilPos), (IBlockAccess)world, soilPos, EnumFacing.UP, (IPlantable)Blocks.field_150345_g);
        if (this.placeOn.matches(world, soilPos) && isSoil && pos.func_177956_o() < 256 - height - 1) {
            soil.onPlantGrow(world.func_180495_p(soilPos), world, soilPos, pos);
            final int leavesLayers = this.leafLayers - 1;
            for (int y2 = pos.func_177956_o() + height - leavesLayers; y2 <= pos.func_177956_o() + height; ++y2) {
                final int currentLayer = y2 - (pos.func_177956_o() + height);
                for (int leavesRadius = this.maxLeavesRadius - currentLayer / this.leavesLayerHeight, x2 = pos.func_177958_n() - leavesRadius; x2 <= pos.func_177958_n() + leavesRadius; ++x2) {
                    final int xDiff = x2 - pos.func_177958_n();
                    for (int z2 = pos.func_177952_p() - leavesRadius; z2 <= pos.func_177952_p() + leavesRadius; ++z2) {
                        final int zDiff = z2 - pos.func_177952_p();
                        if (Math.abs(xDiff) != leavesRadius || Math.abs(zDiff) != leavesRadius || (random.nextInt(2) != 0 && currentLayer != 0)) {
                            final BlockPos leavesPos = new BlockPos(x2, y2, z2);
                            if (this.replace.matches(world, leavesPos)) {
                                if (this.altLeaves != null) {
                                    if (random.nextInt(4) == 0) {
                                        this.func_175903_a(world, leavesPos, this.altLeaves);
                                    }
                                    else {
                                        this.func_175903_a(world, leavesPos, this.leaves);
                                    }
                                }
                                else {
                                    this.func_175903_a(world, leavesPos, this.leaves);
                                }
                            }
                        }
                    }
                }
            }
            this.generateTrunk(world, pos, height);
            if (this.vine != null) {
                for (int y2 = pos.func_177956_o() - leavesLayers + height; y2 <= pos.func_177956_o() + height; ++y2) {
                    final int currentLayer = y2 - (pos.func_177956_o() + height);
                    for (int leavesRadius = this.maxLeavesRadius + this.leavesOffset - currentLayer / this.leavesLayerHeight, x2 = pos.func_177958_n() - leavesRadius; x2 <= pos.func_177958_n() + leavesRadius; ++x2) {
                        for (int z3 = pos.func_177952_p() - leavesRadius; z3 <= pos.func_177952_p() + leavesRadius; ++z3) {
                            final BlockPos blockpos3 = new BlockPos(x2, y2, z3);
                            if (world.func_180495_p(blockpos3).func_177230_c().isLeaves(world.func_180495_p(blockpos3), (IBlockAccess)world, blockpos3)) {
                                final BlockPos westPos = blockpos3.func_177976_e();
                                final BlockPos eastPos = blockpos3.func_177974_f();
                                final BlockPos northPos = blockpos3.func_177978_c();
                                final BlockPos southPos = blockpos3.func_177968_d();
                                if (random.nextInt(4) == 0 && this.placeVinesOn.matches(world, westPos)) {
                                    this.extendVines(world, westPos, EnumFacing.EAST);
                                }
                                if (random.nextInt(4) == 0 && this.placeVinesOn.matches(world, eastPos)) {
                                    this.extendVines(world, eastPos, EnumFacing.WEST);
                                }
                                if (random.nextInt(4) == 0 && this.placeVinesOn.matches(world, northPos)) {
                                    this.extendVines(world, northPos, EnumFacing.SOUTH);
                                }
                                if (random.nextInt(4) == 0 && this.placeVinesOn.matches(world, southPos)) {
                                    this.extendVines(world, southPos, EnumFacing.NORTH);
                                }
                            }
                        }
                    }
                }
            }
            if (this.hanging != null) {
                this.generateHanging(world, pos, height);
            }
            if (this.trunkFruit != null && random.nextInt(5) == 0 && height > 5) {
                for (int l3 = 0; l3 < 2; ++l3) {
                    for (final EnumFacing enumfacing : EnumFacing.Plane.HORIZONTAL) {
                        if (random.nextInt(4 - l3) == 0) {
                            final EnumFacing enumfacing2 = enumfacing.func_176734_d();
                            this.generateTrunkFruit(world, random.nextInt(3), pos.func_177982_a(enumfacing2.func_82601_c(), height - 5 + l3, enumfacing2.func_82599_e()), enumfacing);
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }
    
    protected void generateTrunk(final World world, final BlockPos start, final int height) {
        for (int layer = 0; layer < height; ++layer) {
            final BlockPos blockpos2 = start.func_177981_b(layer);
            if (this.replace.matches(world, blockpos2)) {
                this.func_175903_a(world, start.func_177981_b(layer), this.log);
            }
        }
    }
    
    protected void generateHanging(final World world, final BlockPos start, final int height) {
        final int y = start.func_177956_o() + (height - this.leafLayers);
        for (int x = start.func_177958_n() - (this.maxLeavesRadius + 1); x <= start.func_177958_n() + (this.maxLeavesRadius + 1); ++x) {
            for (int z = start.func_177952_p() - (this.maxLeavesRadius + 1); z <= start.func_177952_p() + (this.maxLeavesRadius + 1); ++z) {
                final BlockPos hangingPos = new BlockPos(x, y, z);
                if (!world.func_175623_d(hangingPos.func_177984_a()) && world.func_175623_d(hangingPos) && world.field_73012_v.nextFloat() <= this.hangingChance) {
                    this.setHanging(world, hangingPos);
                }
            }
        }
    }
    
    private void generateTrunkFruit(final World world, final int age, final BlockPos pos, final EnumFacing direction) {
        if (this.trunkFruit == Blocks.field_150375_by.func_176223_P()) {
            this.func_175903_a(world, pos, this.trunkFruit.func_177226_a((IProperty)BlockCocoa.field_176501_a, (Comparable)age).func_177226_a((IProperty)BlockCocoa.field_185512_D, (Comparable)direction));
        }
        else {
            this.func_175903_a(world, pos, this.trunkFruit.func_177226_a((IProperty)BlockCocoa.field_185512_D, (Comparable)direction));
        }
    }
    
    private IBlockState getVineStateForSide(final EnumFacing side) {
        return (this.vine.func_177230_c() instanceof BlockVine) ? this.vine.func_177226_a((IProperty)BlockVine.func_176267_a(side), (Comparable)true) : this.vine;
    }
    
    private void extendVines(final World world, BlockPos pos, final EnumFacing side) {
        final IBlockState vineState = this.getVineStateForSide(side);
        this.func_175903_a(world, pos, vineState);
        int length;
        for (length = 4, pos = pos.func_177977_b(); this.placeVinesOn.matches(world, pos) && length > 0; pos = pos.func_177977_b(), --length) {
            this.func_175903_a(world, pos, vineState);
        }
    }
    
    public void func_175903_a(final World world, final BlockPos pos, final IBlockState state) {
        if (this.updateNeighbours) {
            world.func_180501_a(pos, state, 3);
        }
        else {
            world.func_180501_a(pos, state, 2);
        }
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.updateNeighbours = conf.getBool("updateNeighbours", this.updateNeighbours);
        final int minHeight = conf.getInt("minHeight", this.minHeight);
        final int maxHeight = conf.getInt("maxHeight", this.maxHeight);
        final Pair<Integer, Integer> heights = GeneratorUtils.validateMinMaxHeight(minHeight, maxHeight);
        this.minHeight = (int)heights.getLeft();
        this.maxHeight = (int)heights.getRight();
        this.log = conf.getBlockState("logState", this.log);
        this.leaves = conf.getBlockState("leavesState", this.leaves);
        this.vine = conf.getBlockState("vineState", this.vine);
        this.hanging = conf.getBlockState("hangingState", this.hanging);
        this.trunkFruit = conf.getBlockState("trunkFruitState", this.trunkFruit);
        this.altLeaves = conf.getBlockState("altLeavesState", this.altLeaves);
        this.hangingChance = conf.getFloat("hangingChance", this.hangingChance);
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorBasicTree> implements IGenerator.IGeneratorBuilder<GeneratorBasicTree>
    {
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.placeOn = BlockQueries.anything;
            this.replace = new BlockQuery.BlockQueryMaterial(new Material[] { Material.field_151579_a, Material.field_151584_j });
            this.log = Blocks.field_150364_r.func_176223_P();
            this.leaves = Blocks.field_150362_t.func_176223_P();
            this.vine = null;
            this.hanging = null;
            this.trunkFruit = null;
            this.altLeaves = null;
            this.minHeight = 4;
            this.maxHeight = 7;
            this.updateNeighbours = false;
            this.leafLayers = 4;
            this.leavesOffset = 1;
            this.maxLeavesRadius = 1;
            this.leavesLayerHeight = 2;
            this.placeVinesOn = BlockQueries.air;
            this.hangingChance = 0.0f;
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.AT_SURFACE;
        }
        
        @Override
        public GeneratorBasicTree create() {
            return new GeneratorBasicTree(this.amountPerChunk, this.placeOn, this.replace, this.log, this.leaves, this.vine, this.hanging, this.trunkFruit, this.altLeaves, this.minHeight, this.maxHeight, this.updateNeighbours, this.leafLayers, this.leavesOffset, this.maxLeavesRadius, this.leavesLayerHeight, this.placeVinesOn, this.hangingChance, this.scatterYMethod);
        }
    }
    
    protected abstract static class InnerBuilder<T extends InnerBuilder<T, G>, G extends GeneratorBasicTree> extends GeneratorTreeBase.InnerBuilder<T, G>
    {
        protected int leafLayers;
        protected int leavesOffset;
        protected int maxLeavesRadius;
        protected int leavesLayerHeight;
        protected IBlockPosQuery placeVinesOn;
        protected float hangingChance;
        
        public T leafLayers(final int a) {
            this.leafLayers = a;
            return this.self();
        }
        
        public T leavesOffset(final int a) {
            this.leavesOffset = a;
            return this.self();
        }
        
        public T leavesLayerHeight(final int a) {
            this.leavesLayerHeight = a;
            return this.self();
        }
        
        public T maxLeavesRadius(final int a) {
            this.maxLeavesRadius = a;
            return this.self();
        }
        
        public T placeVinesOn(final IBlockPosQuery a) {
            this.placeVinesOn = a;
            return this.self();
        }
        
        public T placeVinesOn(final String a) throws BlockQuery.BlockQueryParseException {
            this.placeVinesOn = BlockQuery.parseQueryString(a);
            return this.self();
        }
        
        public T placeVinesOn(final Block a) {
            this.placeVinesOn = new BlockQuery.BlockQueryBlock(new Block[] { a });
            return this.self();
        }
        
        public T placeVinesOn(final IBlockState a) {
            this.placeVinesOn = new BlockQuery.BlockQueryState(new IBlockState[] { a });
            return this.self();
        }
        
        public T placeVinesOn(final Material... a) {
            this.placeVinesOn = new BlockQuery.BlockQueryMaterial(a);
            return this.self();
        }
        
        public T hangingChance(final float a) {
            this.hangingChance = a;
            return this.self();
        }
    }
}
