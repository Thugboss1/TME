// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator;

import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.api.block.BOPBlocks;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.block.material.Material;
import biomesoplenty.api.block.BlockQueries;
import biomesoplenty.api.generation.IGenerator;
import org.apache.commons.lang3.tuple.Pair;
import biomesoplenty.api.config.IConfigObj;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;

public class GeneratorSpike extends GeneratorReplacing
{
    protected int minHeight;
    protected int maxHeight;
    protected int minRadius;
    protected int maxRadius;
    
    public GeneratorSpike(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState with, final GeneratorUtils.ScatterYMethod scatterYMethod, final int minHeight, final int maxHeight, final int minRadius, final int maxRadius) {
        super(amountPerChunk, placeOn, replace, with, scatterYMethod);
        this.minHeight = minHeight;
        this.maxHeight = maxHeight;
        this.minRadius = minRadius;
        this.maxRadius = maxRadius;
    }
    
    public boolean func_180709_b(final World world, final Random rand, final BlockPos position) {
        final int maxRadius = this.minRadius + rand.nextInt(this.maxRadius - this.minRadius + 1);
        final int centreHeight = this.minHeight + rand.nextInt(this.maxHeight - this.minHeight + 1);
        if (!this.canPlaceHere(world, position, centreHeight, maxRadius)) {
            return false;
        }
        final int layerHeight = centreHeight / (maxRadius - 1);
        this.createCircleWithChance(world, position, this.with, maxRadius - 1, true, 1.0f);
        this.createCircleWithChance(world, position, this.with, maxRadius, true, 0.15f);
        final BlockPos layerStartPos = position.func_177984_a();
        for (int y = 0; y <= centreHeight + 2; ++y) {
            if (y > centreHeight) {
                world.func_175656_a(layerStartPos.func_177982_a(0, y, 0), this.with);
            }
            else {
                final int layer = y / layerHeight;
                final int layerIndex = y % layerHeight;
                final int radius = maxRadius - 1 - layer;
                if (radius == 0) {
                    world.func_175656_a(layerStartPos.func_177982_a(0, y, 0), this.with);
                }
                else if (layerIndex == layerHeight - 1) {
                    this.createCircleWithChance(world, layerStartPos.func_177982_a(0, y, 0), this.with, radius - 1, true, 1.0f);
                    this.createMidpointsWithChance(world, layerStartPos.func_177982_a(0, y, 0), this.with, radius, 0.7f);
                }
                else if (layerIndex == layerHeight - 2) {
                    this.createCircleWithChance(world, layerStartPos.func_177982_a(0, y, 0), this.with, radius - 1, true, 1.0f);
                    this.createCircleWithChance(world, layerStartPos.func_177982_a(0, y, 0), this.with, radius, true, 0.1f / (layer + 1));
                }
                else {
                    this.createCircleWithChance(world, layerStartPos.func_177982_a(0, y, 0), this.with, radius, true, 1.0f);
                }
            }
        }
        return true;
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
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.placeOn = conf.getBlockPosQuery("placeUnder", this.placeOn);
        this.replace = conf.getBlockPosQuery("replace", this.replace);
        this.with = conf.getBlockState("with", this.with);
        this.scatterYMethod = conf.getEnum("scatterYMethod", this.scatterYMethod, GeneratorUtils.ScatterYMethod.class);
        final int minHeight = conf.getInt("minHeight", this.minHeight);
        final int maxHeight = conf.getInt("maxHeight", this.maxHeight);
        final Pair<Integer, Integer> heights = GeneratorUtils.validateMinMaxHeight(minHeight, maxHeight);
        this.minHeight = (int)heights.getLeft();
        this.maxHeight = (int)heights.getRight();
        final int minRadius = conf.getInt("minRadius", this.minRadius);
        final int maxRadius = conf.getInt("maxRadius", this.maxRadius);
        final Pair<Integer, Integer> radii = GeneratorUtils.validateMinMaxHeight(minRadius, maxRadius);
        this.minRadius = (int)radii.getLeft();
        this.maxRadius = (int)radii.getRight();
    }
    
    private void createCircleWithChance(final World world, final BlockPos middle, final IBlockState state, final int maxRadius, final boolean fill, final float chance) {
        final double increment = 0.05;
        for (int radius = maxRadius; radius >= 0; --radius) {
            for (double angle = 0.0; angle <= 6.283185307179586; angle += increment) {
                final BlockPos pos = middle.func_177963_a((double)Math.round(radius * Math.cos(angle)), 0.0, (double)Math.round(radius * Math.sin(angle)));
                this.setBlockWithChance(world, pos, state, chance);
            }
            if (!fill) {
                break;
            }
        }
    }
    
    private void createMidpointsWithChance(final World world, final BlockPos middle, final IBlockState state, final int radius, final float chance) {
        BlockPos midpoint;
        if (world.func_180495_p((midpoint = middle.func_177982_a(-radius, 0, 0)).func_177977_b()) == state) {
            this.setBlockWithChance(world, midpoint, state, chance);
        }
        if (world.func_180495_p((midpoint = middle.func_177982_a(radius, 0, 0)).func_177977_b()) == state) {
            this.setBlockWithChance(world, midpoint, state, chance);
        }
        if (world.func_180495_p((midpoint = middle.func_177982_a(0, 0, -radius)).func_177977_b()) == state) {
            this.setBlockWithChance(world, midpoint, state, chance);
        }
        if (world.func_180495_p((midpoint = middle.func_177982_a(0, 0, radius)).func_177977_b()) == state) {
            this.setBlockWithChance(world, midpoint, state, chance);
        }
    }
    
    private void setBlockWithChance(final World world, final BlockPos pos, final IBlockState state, final float chance) {
        if (world.field_73012_v.nextFloat() < chance) {
            world.func_175656_a(pos, state);
        }
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorSpike> implements IGenerator.IGeneratorBuilder<GeneratorSpike>
    {
        protected int minHeight;
        protected int maxHeight;
        protected int minRadius;
        protected int maxRadius;
        
        public Builder minHeight(final int a) {
            this.minHeight = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder maxHeight(final int a) {
            this.maxHeight = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder minRadius(final int a) {
            this.minRadius = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder maxRadius(final int a) {
            this.maxRadius = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.placeOn = BlockQueries.solid;
            this.replace = new BlockQuery.BlockQueryMaterial(new Material[] { Material.field_151579_a });
            this.with = BOPBlocks.dried_sand.func_176223_P();
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.AT_SURFACE;
            this.minHeight = 8;
            this.maxHeight = 12;
            this.minRadius = 3;
            this.maxRadius = 3;
        }
        
        @Override
        public GeneratorSpike create() {
            return new GeneratorSpike(this.amountPerChunk, this.placeOn, this.replace, this.with, this.scatterYMethod, this.minHeight, this.maxHeight, this.minRadius, this.maxRadius);
        }
    }
}
