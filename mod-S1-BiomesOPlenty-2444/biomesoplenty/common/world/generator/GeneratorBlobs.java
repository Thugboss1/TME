// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator;

import biomesoplenty.api.generation.BOPGeneratorBase;
import biomesoplenty.api.block.BlockQueries;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import biomesoplenty.common.util.block.BlockQuery;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.config.IConfigObj;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;

public class GeneratorBlobs extends GeneratorReplacing
{
    protected float minRadius;
    protected float maxRadius;
    protected float radiusFalloff;
    protected int numBalls;
    
    public GeneratorBlobs(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState with, final GeneratorUtils.ScatterYMethod scatterYMethod, final float minRadius, final float maxRadius, final float radiusFalloff, final int numBalls) {
        super(amountPerChunk, placeOn, replace, with, scatterYMethod);
        this.minRadius = minRadius;
        this.maxRadius = maxRadius;
        this.radiusFalloff = radiusFalloff;
        this.numBalls = numBalls;
    }
    
    public boolean func_180709_b(final World world, final Random rand, BlockPos pos) {
        while (pos.func_177956_o() > 3 && !this.placeOn.matches(world, pos.func_177977_b())) {
            pos = pos.func_177977_b();
        }
        if (pos.func_177956_o() <= 3) {
            return false;
        }
        float minRadius = this.minRadius;
        float maxRadius = this.maxRadius;
        float x = pos.func_177958_n() + rand.nextFloat() + 0.5f;
        float y = pos.func_177956_o() + rand.nextFloat() + 0.5f;
        float z = pos.func_177952_p() + rand.nextFloat() + 0.5f;
        for (int i = 0; minRadius >= 0.0f && i < this.numBalls; minRadius *= this.radiusFalloff, maxRadius *= this.radiusFalloff, ++i) {
            this.fillBall(world, rand, x, y, z, minRadius, maxRadius - minRadius);
            x += rand.nextFloat() * (minRadius + 2.0f) - (minRadius + 1.0f);
            y -= rand.nextFloat() * 2.0f;
            z += rand.nextFloat() * (minRadius + 2.0f) - (minRadius + 1.0f);
        }
        return true;
    }
    
    protected void fillBall(final World world, final Random rand, final float centerX, final float centerY, final float centerZ, final float minRadius, final float radiusVariation) {
        final float radiusRand = rand.nextFloat() * 0.5f * radiusVariation;
        final float radiusX = minRadius + radiusRand + rand.nextFloat() * radiusVariation * 0.5f;
        final float radiusY = minRadius + radiusRand + rand.nextFloat() * radiusVariation * 0.5f;
        final float radiusZ = minRadius + radiusRand + rand.nextFloat() * radiusVariation * 0.5f;
        final int x0 = MathHelper.func_76141_d(centerX - radiusX + 0.5f);
        final int y0 = MathHelper.func_76141_d(centerY - radiusY + 0.5f);
        final int z0 = MathHelper.func_76141_d(centerZ - radiusZ + 0.5f);
        final int x2 = MathHelper.func_76141_d(centerX + radiusX + 0.5f);
        final int y2 = MathHelper.func_76141_d(centerY + radiusY + 0.5f);
        final int z2 = MathHelper.func_76141_d(centerZ + radiusZ + 0.5f);
        for (int x3 = x0; x3 <= x2; ++x3) {
            final double px = (x3 + 0.5 - centerX) / radiusX;
            if (px * px < 1.0) {
                for (int y3 = y0; y3 <= y2; ++y3) {
                    final double py = (y3 + 0.5 - centerY) / radiusY;
                    if (px * px + py * py < 1.0) {
                        for (int z3 = z0; z3 <= z2; ++z3) {
                            final double pz = (z3 + 0.5 - centerZ) / radiusZ;
                            if (px * px + py * py + pz * pz < 1.0) {
                                final BlockPos pos = new BlockPos(x3, y3, z3);
                                if (this.replace.matches(world, pos)) {
                                    world.func_175656_a(pos, this.with);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.placeOn = conf.getBlockPosQuery("placeOn", this.placeOn);
        this.with = conf.getBlockState("with", this.with);
        this.minRadius = conf.getFloat("innerRadius", this.minRadius);
        this.radiusFalloff = conf.getFloat("radiusFalloff", this.radiusFalloff);
        this.numBalls = conf.getInt("numBalls", this.numBalls);
        this.scatterYMethod = conf.getEnum("scatterYMethod", this.scatterYMethod, GeneratorUtils.ScatterYMethod.class);
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorBlobs> implements IGenerator.IGeneratorBuilder<GeneratorBlobs>
    {
        protected float minRadius;
        protected float maxRadius;
        protected float radiusFalloff;
        protected int numBalls;
        
        public Builder minRadius(final float a) {
            this.minRadius = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder maxRadius(final float a) {
            this.maxRadius = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder radiusFalloff(final float a) {
            this.radiusFalloff = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder numBalls(final int a) {
            this.numBalls = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.placeOn = BlockQuery.buildOr().blocks(Blocks.field_150348_b).materials(Material.field_151578_c, Material.field_151577_b).create();
            this.replace = BlockQueries.breakable;
            this.with = Blocks.field_150347_e.func_176223_P();
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.BELOW_SURFACE;
            this.minRadius = 0.0f;
            this.maxRadius = 3.0f;
            this.radiusFalloff = 0.5f;
            this.numBalls = 3;
        }
        
        @Override
        public GeneratorBlobs create() {
            return new GeneratorBlobs(this.amountPerChunk, this.placeOn, this.replace, this.with, this.scatterYMethod, this.minRadius, this.maxRadius, this.radiusFalloff, this.numBalls);
        }
    }
}
