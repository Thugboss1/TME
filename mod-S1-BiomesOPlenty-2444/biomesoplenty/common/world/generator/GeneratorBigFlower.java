// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator;

import biomesoplenty.api.block.BlockQueries;
import net.minecraft.block.Block;
import biomesoplenty.common.util.block.BlockQuery;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.enums.BOPWoods;
import biomesoplenty.common.block.BlockBOPLog;
import biomesoplenty.api.config.IConfigObj;
import net.minecraft.block.BlockLog;
import net.minecraft.util.EnumFacing;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLeaves;
import biomesoplenty.api.enums.BOPTrees;
import biomesoplenty.common.block.BlockBOPLeaves;
import biomesoplenty.api.block.IBlockPosQuery;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.generation.BOPGeneratorBase;

public class GeneratorBigFlower extends BOPGeneratorBase
{
    protected static IBlockState stem;
    protected IBlockPosQuery placeOn;
    protected IBlockPosQuery replace;
    protected BigFlowerType flowerType;
    protected IBlockState petalState;
    
    public GeneratorBigFlower(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final BigFlowerType flowerType) {
        super(amountPerChunk);
        this.placeOn = placeOn;
        this.replace = replace;
        this.setFlowerType(flowerType);
    }
    
    public void setFlowerType(final BigFlowerType type) {
        this.flowerType = type;
        switch (type) {
            case RED: {
                this.petalState = BlockBOPLeaves.paging.getVariantState(BOPTrees.RED_BIG_FLOWER);
                break;
            }
            case YELLOW: {
                this.petalState = BlockBOPLeaves.paging.getVariantState(BOPTrees.YELLOW_BIG_FLOWER);
                break;
            }
        }
        this.petalState = this.petalState.func_177226_a((IProperty)BlockLeaves.field_176236_b, (Comparable)false).func_177226_a((IProperty)BlockLeaves.field_176237_a, (Comparable)false);
    }
    
    @Override
    public BlockPos getScatterY(final World world, final Random random, final int x, final int z) {
        return GeneratorUtils.ScatterYMethod.AT_SURFACE.getBlockPos(world, random, x, z);
    }
    
    public boolean isEnoughSpace(final World world, final BlockPos pos) {
        if (pos.func_177956_o() < 1 || pos.func_177956_o() + 8 > 255) {
            return false;
        }
        for (int y = pos.func_177956_o(); y <= pos.func_177956_o() + 8; ++y) {
            for (int radius = (y <= pos.func_177956_o() + 4) ? 0 : 2, x = pos.func_177958_n() - radius; x <= pos.func_177958_n() + radius; ++x) {
                for (int z = pos.func_177952_p() - radius; z <= pos.func_177952_p() + radius; ++z) {
                    if (!this.replace.matches(world, new BlockPos(x, y, z))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    public boolean setStem(final World world, final BlockPos pos) {
        return this.setStem(world, pos, EnumFacing.Axis.Y);
    }
    
    public boolean setStem(final World world, final BlockPos pos, final EnumFacing.Axis axis) {
        final IBlockState directedStem = (axis == null) ? GeneratorBigFlower.stem : GeneratorBigFlower.stem.func_177226_a((IProperty)BlockLog.field_176299_a, (Comparable)BlockLog.EnumAxis.func_176870_a(axis));
        if (this.replace.matches(world, pos)) {
            world.func_180501_a(pos, directedStem, 2);
            return true;
        }
        return false;
    }
    
    public boolean setPetal(final World world, final BlockPos pos) {
        if (this.replace.matches(world, pos)) {
            world.func_180501_a(pos, this.petalState, 2);
            return true;
        }
        return false;
    }
    
    public boolean func_180709_b(final World world, final Random rand, final BlockPos pos) {
        if (!this.isEnoughSpace(world, pos)) {
            return false;
        }
        if (!this.placeOn.matches(world, pos.func_177977_b())) {
            return false;
        }
        world.func_180495_p(pos.func_177977_b()).func_177230_c().onPlantGrow(world.func_180495_p(pos.func_177977_b()), world, pos.func_177977_b(), pos);
        this.setStem(world, pos);
        this.setStem(world, pos.func_177981_b(1));
        this.setStem(world, pos.func_177981_b(2));
        this.setStem(world, pos.func_177981_b(3));
        this.setStem(world, pos.func_177981_b(4));
        switch (this.flowerType) {
            case RED: {
                this.setPetal(world, pos.func_177982_a(-1, 4, 0));
                this.setPetal(world, pos.func_177982_a(1, 4, 0));
                this.setPetal(world, pos.func_177982_a(0, 4, -1));
                this.setPetal(world, pos.func_177982_a(0, 4, 1));
                this.setPetal(world, pos.func_177982_a(0, 5, 0));
                this.setPetal(world, pos.func_177982_a(-1, 5, 0));
                this.setPetal(world, pos.func_177982_a(1, 5, 0));
                this.setPetal(world, pos.func_177982_a(0, 5, -1));
                this.setPetal(world, pos.func_177982_a(0, 5, 1));
                this.setPetal(world, pos.func_177982_a(1, 5, 1));
                this.setPetal(world, pos.func_177982_a(1, 5, -1));
                this.setPetal(world, pos.func_177982_a(-1, 5, 1));
                this.setPetal(world, pos.func_177982_a(-1, 5, -1));
                this.setPetal(world, pos.func_177982_a(2, 5, 0));
                this.setPetal(world, pos.func_177982_a(-2, 5, 0));
                this.setPetal(world, pos.func_177982_a(0, 5, 2));
                this.setPetal(world, pos.func_177982_a(0, 5, -2));
                this.setPetal(world, pos.func_177982_a(1, 6, 1));
                this.setPetal(world, pos.func_177982_a(1, 6, -1));
                this.setPetal(world, pos.func_177982_a(-1, 6, 1));
                this.setPetal(world, pos.func_177982_a(-1, 6, -1));
                this.setPetal(world, pos.func_177982_a(2, 6, 0));
                this.setPetal(world, pos.func_177982_a(-2, 6, 0));
                this.setPetal(world, pos.func_177982_a(0, 6, 2));
                this.setPetal(world, pos.func_177982_a(0, 6, -2));
                this.setPetal(world, pos.func_177982_a(2, 6, 2));
                this.setPetal(world, pos.func_177982_a(2, 6, -2));
                this.setPetal(world, pos.func_177982_a(-2, 6, 2));
                this.setPetal(world, pos.func_177982_a(-2, 6, -2));
                this.setPetal(world, pos.func_177982_a(2, 7, 0));
                this.setPetal(world, pos.func_177982_a(-2, 7, 0));
                this.setPetal(world, pos.func_177982_a(0, 7, 2));
                this.setPetal(world, pos.func_177982_a(0, 7, -2));
                this.setPetal(world, pos.func_177982_a(3, 8, 0));
                this.setPetal(world, pos.func_177982_a(-3, 8, 0));
                this.setPetal(world, pos.func_177982_a(0, 8, 3));
                this.setPetal(world, pos.func_177982_a(0, 8, -3));
                break;
            }
            case YELLOW: {
                this.setPetal(world, pos.func_177982_a(-1, 4, 0));
                this.setPetal(world, pos.func_177982_a(1, 4, 0));
                this.setPetal(world, pos.func_177982_a(0, 4, -1));
                this.setPetal(world, pos.func_177982_a(0, 4, 1));
                this.setPetal(world, pos.func_177982_a(2, 4, 2));
                this.setPetal(world, pos.func_177982_a(2, 4, -2));
                this.setPetal(world, pos.func_177982_a(-2, 4, 2));
                this.setPetal(world, pos.func_177982_a(-2, 4, -2));
                this.setPetal(world, pos.func_177982_a(0, 5, 0));
                this.setPetal(world, pos.func_177982_a(-1, 5, 0));
                this.setPetal(world, pos.func_177982_a(1, 5, 0));
                this.setPetal(world, pos.func_177982_a(0, 5, -1));
                this.setPetal(world, pos.func_177982_a(0, 5, 1));
                this.setPetal(world, pos.func_177982_a(1, 5, 1));
                this.setPetal(world, pos.func_177982_a(1, 5, -1));
                this.setPetal(world, pos.func_177982_a(-1, 5, 1));
                this.setPetal(world, pos.func_177982_a(-1, 5, -1));
                this.setPetal(world, pos.func_177982_a(2, 5, 0));
                this.setPetal(world, pos.func_177982_a(-2, 5, 0));
                this.setPetal(world, pos.func_177982_a(0, 5, 2));
                this.setPetal(world, pos.func_177982_a(0, 5, -2));
                this.setPetal(world, pos.func_177982_a(0, 6, 0));
                this.setPetal(world, pos.func_177982_a(3, 6, 0));
                this.setPetal(world, pos.func_177982_a(-3, 6, 0));
                this.setPetal(world, pos.func_177982_a(0, 6, 3));
                this.setPetal(world, pos.func_177982_a(0, 6, -3));
                break;
            }
        }
        return true;
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.setFlowerType(conf.getEnum("type", this.flowerType, BigFlowerType.class));
    }
    
    static {
        GeneratorBigFlower.stem = BlockBOPLog.paging.getVariantState(BOPWoods.GIANT_FLOWER);
    }
    
    public enum BigFlowerType
    {
        RED, 
        YELLOW;
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorBigFlower> implements IGenerator.IGeneratorBuilder<GeneratorBigFlower>
    {
        protected BigFlowerType flowerType;
        protected IBlockPosQuery placeOn;
        protected IBlockPosQuery replace;
        
        public Builder flowerType(final BigFlowerType a) {
            this.flowerType = a;
            return this;
        }
        
        public Builder placeOn(final IBlockPosQuery a) {
            this.placeOn = a;
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder placeOn(final String a) throws BlockQuery.BlockQueryParseException {
            this.placeOn = BlockQuery.parseQueryString(a);
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder placeOn(final Block a) {
            this.placeOn = new BlockQuery.BlockQueryBlock(new Block[] { a });
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder placeOn(final IBlockState a) {
            this.placeOn = new BlockQuery.BlockQueryState(new IBlockState[] { a });
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder replace(final IBlockPosQuery a) {
            this.replace = a;
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder replace(final String a) throws BlockQuery.BlockQueryParseException {
            this.replace = BlockQuery.parseQueryString(a);
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder replace(final Block a) {
            this.replace = new BlockQuery.BlockQueryBlock(new Block[] { a });
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder replace(final IBlockState a) {
            this.replace = new BlockQuery.BlockQueryState(new IBlockState[] { a });
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.flowerType = BigFlowerType.RED;
            this.placeOn = BlockQueries.fertile;
            this.replace = BlockQueries.airOrLeaves;
        }
        
        @Override
        public GeneratorBigFlower create() {
            return new GeneratorBigFlower(this.amountPerChunk, this.placeOn, this.replace, this.flowerType);
        }
    }
}
