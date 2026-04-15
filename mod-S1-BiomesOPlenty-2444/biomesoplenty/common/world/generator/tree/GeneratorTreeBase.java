// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator.tree;

import net.minecraft.block.BlockNewLeaf;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.BlockLeaves;
import biomesoplenty.common.block.BlockBOPLeaves;
import biomesoplenty.api.enums.BOPTrees;
import net.minecraft.block.BlockNewLog;
import net.minecraft.block.BlockOldLog;
import net.minecraft.init.Blocks;
import net.minecraft.block.BlockPlanks;
import biomesoplenty.common.block.BlockBOPLog;
import biomesoplenty.api.enums.BOPWoods;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.BlockVine;
import net.minecraft.block.BlockLog;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;
import biomesoplenty.api.generation.BOPGeneratorBase;

public abstract class GeneratorTreeBase extends BOPGeneratorBase
{
    protected IBlockPosQuery placeOn;
    protected IBlockPosQuery replace;
    protected IBlockState log;
    protected IBlockState leaves;
    protected IBlockState vine;
    protected IBlockState hanging;
    protected IBlockState trunkFruit;
    protected IBlockState altLeaves;
    protected int minHeight;
    protected int maxHeight;
    protected IProperty logAxisProperty;
    protected GeneratorUtils.ScatterYMethod scatterYMethod;
    
    protected GeneratorTreeBase(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState log, final IBlockState leaves, final IBlockState vine, final IBlockState hanging, final IBlockState trunkFruit, final IBlockState altLeaves, final int minHeight, final int maxHeight, final GeneratorUtils.ScatterYMethod scatterYMethod) {
        super(amountPerChunk);
        this.placeOn = placeOn;
        this.replace = replace;
        this.log = log;
        this.leaves = leaves;
        this.vine = vine;
        this.hanging = hanging;
        this.trunkFruit = trunkFruit;
        this.altLeaves = altLeaves;
        this.minHeight = minHeight;
        this.maxHeight = maxHeight;
        this.logAxisProperty = GeneratorUtils.getAxisProperty(log);
        this.scatterYMethod = scatterYMethod;
    }
    
    @Override
    public BlockPos getScatterY(final World world, final Random random, final int x, final int z) {
        return this.scatterYMethod.getBlockPos(world, random, x, z);
    }
    
    public boolean setLeaves(final World world, final BlockPos pos) {
        if (this.replace.matches(world, pos)) {
            world.func_180501_a(pos, this.leaves, 2);
            return true;
        }
        return false;
    }
    
    public boolean setLog(final World world, final BlockPos pos) {
        return this.setLog(world, pos, null);
    }
    
    public boolean setLog(final World world, final BlockPos pos, final EnumFacing.Axis axis) {
        final IBlockState directedLog = (axis != null && this.logAxisProperty != null) ? this.log.func_177226_a(this.logAxisProperty, (Comparable)BlockLog.EnumAxis.func_176870_a(axis)) : this.log;
        if (this.replace.matches(world, pos)) {
            world.func_180501_a(pos, directedLog, 2);
            return true;
        }
        return false;
    }
    
    public boolean setVine(final World world, final Random rand, BlockPos pos, final EnumFacing side, int length) {
        if (this.vine == null) {
            return false;
        }
        final IBlockState vineState = (this.vine.func_177230_c() instanceof BlockVine) ? this.vine.func_177226_a((IProperty)BlockVine.field_176273_b, (Comparable)(side == EnumFacing.NORTH)).func_177226_a((IProperty)BlockVine.field_176278_M, (Comparable)(side == EnumFacing.EAST)).func_177226_a((IProperty)BlockVine.field_176279_N, (Comparable)(side == EnumFacing.SOUTH)).func_177226_a((IProperty)BlockVine.field_176280_O, (Comparable)(side == EnumFacing.WEST)) : this.vine;
        boolean setOne = false;
        while (world.func_180495_p(pos).func_177230_c().isAir(world.func_180495_p(pos), (IBlockAccess)world, pos) && length > 0 && rand.nextInt(12) > 0) {
            world.func_180501_a(pos, vineState, 2);
            setOne = true;
            --length;
            pos = pos.func_177977_b();
        }
        return setOne;
    }
    
    public boolean setHanging(final World world, final BlockPos pos) {
        if (this.hanging == null) {
            return false;
        }
        if (this.replace.matches(world, pos)) {
            world.func_180501_a(pos, this.hanging, 2);
        }
        return false;
    }
    
    public boolean setTrunkFruit(final World world, final BlockPos pos) {
        if (this.trunkFruit == null) {
            return false;
        }
        if (this.replace.matches(world, pos)) {
            world.func_180501_a(pos, this.trunkFruit, 2);
        }
        return false;
    }
    
    public boolean setAltLeaves(final World world, final BlockPos pos) {
        if (this.replace.matches(world, pos)) {
            world.func_180501_a(pos, this.altLeaves, 2);
            return true;
        }
        return false;
    }
    
    protected abstract static class InnerBuilder<T extends InnerBuilder<T, G>, G extends GeneratorTreeBase> extends BOPGeneratorBase.InnerBuilder<T, G>
    {
        protected IBlockPosQuery placeOn;
        protected IBlockPosQuery replace;
        protected IBlockState log;
        protected IBlockState leaves;
        protected IBlockState vine;
        protected IBlockState hanging;
        protected IBlockState trunkFruit;
        protected IBlockState altLeaves;
        protected int minHeight;
        protected int maxHeight;
        protected boolean updateNeighbours;
        protected GeneratorUtils.ScatterYMethod scatterYMethod;
        
        public T placeOn(final IBlockPosQuery a) {
            this.placeOn = a;
            return this.self();
        }
        
        public T placeOn(final String a) throws BlockQuery.BlockQueryParseException {
            this.placeOn = BlockQuery.parseQueryString(a);
            return this.self();
        }
        
        public T placeOn(final Block a) {
            this.placeOn = new BlockQuery.BlockQueryBlock(new Block[] { a });
            return this.self();
        }
        
        public T placeOn(final IBlockState a) {
            this.placeOn = new BlockQuery.BlockQueryState(new IBlockState[] { a });
            return this.self();
        }
        
        public T placeOn(final Material... a) {
            this.placeOn = new BlockQuery.BlockQueryMaterial(a);
            return this.self();
        }
        
        public T replace(final IBlockPosQuery a) {
            this.replace = a;
            return this.self();
        }
        
        public T replace(final String a) throws BlockQuery.BlockQueryParseException {
            this.replace = BlockQuery.parseQueryString(a);
            return this.self();
        }
        
        public T replace(final Block a) {
            this.replace = new BlockQuery.BlockQueryBlock(new Block[] { a });
            return this.self();
        }
        
        public T replace(final IBlockState a) {
            this.replace = new BlockQuery.BlockQueryState(new IBlockState[] { a });
            return this.self();
        }
        
        public T replace(final Material... a) {
            this.replace = new BlockQuery.BlockQueryMaterial(a);
            return this.self();
        }
        
        public T log(final IBlockState a) {
            this.log = a;
            return this.self();
        }
        
        public T log(final BOPWoods a) {
            this.log = BlockBOPLog.paging.getVariantState(a);
            return this.self();
        }
        
        public T log(final BlockPlanks.EnumType a) {
            if (a.func_176839_a() < 4) {
                this.log = Blocks.field_150364_r.func_176223_P().func_177226_a((IProperty)BlockOldLog.field_176301_b, (Comparable)a);
            }
            else {
                this.log = Blocks.field_150363_s.func_176223_P().func_177226_a((IProperty)BlockNewLog.field_176300_b, (Comparable)a);
            }
            return this.self();
        }
        
        public T leaves(final IBlockState a) {
            this.leaves = a;
            return this.self();
        }
        
        public T leaves(final BOPTrees a) {
            this.leaves = BlockBOPLeaves.paging.getVariantState(a).func_177226_a((IProperty)BlockLeaves.field_176236_b, (Comparable)false);
            return this.self();
        }
        
        public T leaves(final BlockPlanks.EnumType a) {
            if (a.func_176839_a() < 4) {
                this.leaves = Blocks.field_150362_t.func_176223_P().func_177226_a((IProperty)BlockLeaves.field_176236_b, (Comparable)false).func_177226_a((IProperty)BlockOldLeaf.field_176239_P, (Comparable)a);
            }
            else {
                this.leaves = Blocks.field_150361_u.func_176223_P().func_177226_a((IProperty)BlockLeaves.field_176236_b, (Comparable)false).func_177226_a((IProperty)BlockNewLeaf.field_176240_P, (Comparable)a);
            }
            return this.self();
        }
        
        public T vine(final IBlockState a) {
            this.vine = a;
            return this.self();
        }
        
        public T hanging(final IBlockState a) {
            this.hanging = a;
            return this.self();
        }
        
        public T trunkFruit(final IBlockState a) {
            this.trunkFruit = a;
            return this.self();
        }
        
        public T altLeaves(final IBlockState a) {
            this.altLeaves = a;
            return this.self();
        }
        
        public T altLeaves(final BOPTrees a) {
            this.altLeaves = BlockBOPLeaves.paging.getVariantState(a).func_177226_a((IProperty)BlockLeaves.field_176236_b, (Comparable)false);
            return this.self();
        }
        
        public T altLeaves(final BlockPlanks.EnumType a) {
            if (a.func_176839_a() < 4) {
                this.altLeaves = Blocks.field_150362_t.func_176223_P().func_177226_a((IProperty)BlockLeaves.field_176236_b, (Comparable)false).func_177226_a((IProperty)BlockOldLeaf.field_176239_P, (Comparable)a);
            }
            else {
                this.altLeaves = Blocks.field_150361_u.func_176223_P().func_177226_a((IProperty)BlockLeaves.field_176236_b, (Comparable)false).func_177226_a((IProperty)BlockNewLeaf.field_176240_P, (Comparable)a);
            }
            return this.self();
        }
        
        public T minHeight(final int a) {
            this.minHeight = a;
            return this.self();
        }
        
        public T maxHeight(final int a) {
            this.maxHeight = a;
            return this.self();
        }
        
        public T updateNeighbours(final boolean a) {
            this.updateNeighbours = a;
            return this.self();
        }
        
        public T scatterYMethod(final GeneratorUtils.ScatterYMethod a) {
            this.scatterYMethod = a;
            return this.self();
        }
    }
}
