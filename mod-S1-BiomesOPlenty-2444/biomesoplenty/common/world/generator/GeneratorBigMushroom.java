// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator;

import biomesoplenty.api.block.BlockQueries;
import net.minecraft.block.Block;
import biomesoplenty.common.util.block.BlockQuery;
import biomesoplenty.api.generation.IGenerator;
import net.minecraft.init.Blocks;
import biomesoplenty.api.config.IConfigObj;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockHugeMushroom;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;
import biomesoplenty.api.generation.BOPGeneratorBase;

public class GeneratorBigMushroom extends BOPGeneratorBase
{
    protected int minHeight;
    protected int maxHeight;
    protected IBlockPosQuery placeOn;
    protected IBlockPosQuery replace;
    protected BigMushroomType mushroomType;
    protected IBlockState mushroomState;
    protected GeneratorUtils.ScatterYMethod scatterYMethod;
    
    public GeneratorBigMushroom(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final BigMushroomType mushroomType, final GeneratorUtils.ScatterYMethod scatterYMethod, final int minHeight, final int maxHeight) {
        super(amountPerChunk);
        this.minHeight = minHeight;
        this.maxHeight = maxHeight;
        this.placeOn = placeOn;
        this.replace = replace;
        this.setMushroomType(mushroomType);
        this.scatterYMethod = scatterYMethod;
    }
    
    public void setMushroomType(final BigMushroomType type) {
        this.mushroomType = type;
        this.mushroomState = type.getDefaultState();
    }
    
    @Override
    public BlockPos getScatterY(final World world, final Random random, final int x, final int z) {
        return this.scatterYMethod.getBlockPos(world, random, x, z);
    }
    
    protected void replaceWithMushroom(final World world, final BlockPos pos, final BlockHugeMushroom.EnumType side) {
        if (this.replace.matches(world, pos)) {
            world.func_180501_a(pos, this.mushroomState.func_177226_a((IProperty)BlockHugeMushroom.field_176380_a, (Comparable)side), 2);
        }
    }
    
    public boolean isEnoughSpace(final World world, final BlockPos pos, final int height) {
        if (pos.func_177956_o() < 1 || pos.func_177956_o() + height > 255) {
            return false;
        }
        for (int y = pos.func_177956_o(); y <= pos.func_177956_o() + height; ++y) {
            for (int radius = (y <= pos.func_177956_o() + 3) ? 0 : 3, x = pos.func_177958_n() - radius; x <= pos.func_177958_n() + radius; ++x) {
                for (int z = pos.func_177952_p() - radius; z <= pos.func_177952_p() + radius; ++z) {
                    if (!this.replace.matches(world, new BlockPos(x, y, z))) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
    
    public boolean func_180709_b(final World world, final Random rand, final BlockPos pos) {
        final int height = rand.nextInt(this.maxHeight - this.minHeight) + this.minHeight;
        if (!this.isEnoughSpace(world, pos, height)) {
            return false;
        }
        if (!this.placeOn.matches(world, pos.func_177977_b())) {
            return false;
        }
        for (int y = height - this.mushroomType.getCapHeight(height); y < height; ++y) {
            for (int radius = (this.mushroomType.getCapDiameter(y, height) - 1) / 2, x = -radius; x <= radius; ++x) {
                for (int z = -radius; z <= radius; ++z) {
                    BlockHugeMushroom.EnumType side;
                    if (x == -radius) {
                        if (z == radius) {
                            side = BlockHugeMushroom.EnumType.SOUTH_WEST;
                        }
                        else if (z == -radius) {
                            side = BlockHugeMushroom.EnumType.NORTH_WEST;
                        }
                        else {
                            side = BlockHugeMushroom.EnumType.WEST;
                        }
                    }
                    else if (x == radius) {
                        if (z == radius) {
                            side = BlockHugeMushroom.EnumType.SOUTH_EAST;
                        }
                        else if (z == -radius) {
                            side = BlockHugeMushroom.EnumType.NORTH_EAST;
                        }
                        else {
                            side = BlockHugeMushroom.EnumType.EAST;
                        }
                    }
                    else if (z == radius) {
                        side = BlockHugeMushroom.EnumType.SOUTH;
                    }
                    else if (z == -radius) {
                        side = BlockHugeMushroom.EnumType.NORTH;
                    }
                    else {
                        side = BlockHugeMushroom.EnumType.CENTER;
                    }
                    if (this.mushroomType.cutCorners(y, height)) {
                        if (x == -radius || x == radius) {
                            if (z == -radius) {
                                continue;
                            }
                            if (z == radius) {
                                continue;
                            }
                        }
                        if (x == -(radius - 1) && z == -radius) {
                            side = BlockHugeMushroom.EnumType.NORTH_WEST;
                        }
                        if (x == -radius && z == -(radius - 1)) {
                            side = BlockHugeMushroom.EnumType.NORTH_WEST;
                        }
                        if (x == radius - 1 && z == -radius) {
                            side = BlockHugeMushroom.EnumType.NORTH_EAST;
                        }
                        if (x == radius && z == -(radius - 1)) {
                            side = BlockHugeMushroom.EnumType.NORTH_EAST;
                        }
                        if (x == -(radius - 1) && z == radius) {
                            side = BlockHugeMushroom.EnumType.SOUTH_WEST;
                        }
                        if (x == -radius && z == radius - 1) {
                            side = BlockHugeMushroom.EnumType.SOUTH_WEST;
                        }
                        if (x == radius - 1 && z == radius) {
                            side = BlockHugeMushroom.EnumType.SOUTH_EAST;
                        }
                        if (x == radius && z == radius - 1) {
                            side = BlockHugeMushroom.EnumType.SOUTH_EAST;
                        }
                    }
                    if (side == BlockHugeMushroom.EnumType.CENTER && y < height - 1) {
                        if (height > 2) {
                            continue;
                        }
                        side = BlockHugeMushroom.EnumType.ALL_INSIDE;
                    }
                    this.replaceWithMushroom(world, pos.func_177982_a(x, y, z), side);
                }
            }
        }
        for (int y = 0; y < height - 1; ++y) {
            this.replaceWithMushroom(world, pos.func_177981_b(y), BlockHugeMushroom.EnumType.STEM);
        }
        return true;
    }
    
    public void configure(final IConfigObj conf) {
        this.minHeight = conf.getInt("minHeight", this.minHeight);
        this.maxHeight = conf.getInt("maxHeight", this.maxHeight);
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.setMushroomType(conf.getEnum("type", this.mushroomType, BigMushroomType.class));
    }
    
    public enum BigMushroomType
    {
        BROWN, 
        RED;
        
        public IBlockState getDefaultState() {
            switch (this) {
                case BROWN: {
                    return Blocks.field_150420_aW.func_176223_P();
                }
                default: {
                    return Blocks.field_150419_aX.func_176223_P();
                }
            }
        }
        
        public int getCapHeight(final int height) {
            switch (this) {
                case BROWN: {
                    return 1;
                }
                default: {
                    return 4;
                }
            }
        }
        
        public int getCapDiameter(final int y, final int height) {
            switch (this) {
                case BROWN: {
                    return 7;
                }
                default: {
                    return (y < height - 1) ? 5 : 3;
                }
            }
        }
        
        public boolean cutCorners(final int y, final int height) {
            switch (this) {
                case BROWN: {
                    return true;
                }
                default: {
                    return y < height - 1;
                }
            }
        }
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorBigMushroom> implements IGenerator.IGeneratorBuilder<GeneratorBigMushroom>
    {
        protected int minHeight;
        protected int maxHeight;
        protected BigMushroomType mushroomType;
        protected IBlockPosQuery placeOn;
        protected IBlockPosQuery replace;
        protected GeneratorUtils.ScatterYMethod scatterYMethod;
        
        public Builder minHeight(final int a) {
            this.minHeight = a;
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder maxHeight(final int a) {
            this.maxHeight = a;
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder mushroomType(final BigMushroomType a) {
            this.mushroomType = a;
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
        
        public Builder scatterYMethod(final GeneratorUtils.ScatterYMethod a) {
            this.scatterYMethod = a;
            return ((InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder() {
            this.minHeight = 5;
            this.maxHeight = 8;
            this.amountPerChunk = 1.0f;
            this.mushroomType = BigMushroomType.BROWN;
            this.placeOn = BlockQueries.fertile;
            this.replace = BlockQueries.airOrLeaves;
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.AT_SURFACE;
        }
        
        @Override
        public GeneratorBigMushroom create() {
            return new GeneratorBigMushroom(this.amountPerChunk, this.placeOn, this.replace, this.mushroomType, this.scatterYMethod, this.minHeight, this.maxHeight);
        }
    }
}
