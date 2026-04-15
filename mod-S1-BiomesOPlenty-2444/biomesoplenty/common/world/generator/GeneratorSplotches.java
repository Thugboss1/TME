// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.world.generator;

import biomesoplenty.api.generation.BOPGeneratorBase;
import net.minecraft.init.Blocks;
import biomesoplenty.common.util.block.BlockQuery;
import net.minecraft.block.material.Material;
import biomesoplenty.api.generation.IGenerator;
import biomesoplenty.api.config.IConfigObj;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import biomesoplenty.common.util.biome.GeneratorUtils;
import net.minecraft.block.state.IBlockState;
import biomesoplenty.api.block.IBlockPosQuery;

public class GeneratorSplotches extends GeneratorReplacing
{
    protected int splotchSize;
    
    public GeneratorSplotches(final float amountPerChunk, final IBlockPosQuery placeOn, final IBlockPosQuery replace, final IBlockState with, final GeneratorUtils.ScatterYMethod scatterYMethod, final int splotchSize) {
        super(amountPerChunk, placeOn, replace, with, scatterYMethod);
        this.splotchSize = splotchSize;
    }
    
    public boolean func_180709_b(final World world, final Random random, final BlockPos pos) {
        if (!this.placeOn.matches(world, pos.func_177977_b())) {
            return false;
        }
        final float a = random.nextFloat() * 3.1415927f;
        final double x0 = pos.func_177958_n() + MathHelper.func_76126_a(a) * this.splotchSize / 8.0f;
        final double y0 = pos.func_177956_o() + random.nextInt(3) - 1;
        final double z0 = pos.func_177952_p() + MathHelper.func_76134_b(a) * this.splotchSize / 8.0f;
        final double x2 = pos.func_177958_n() - MathHelper.func_76126_a(a) * this.splotchSize / 8.0f;
        final double y2 = pos.func_177956_o() + random.nextInt(3) - 1;
        final double z2 = pos.func_177952_p() - MathHelper.func_76134_b(a) * this.splotchSize / 8.0f;
        for (int i = 0; i <= this.splotchSize; ++i) {
            final double x3 = x0 + (x2 - x0) * i / this.splotchSize;
            final double y3 = y0 + (y2 - y0) * i / this.splotchSize;
            final double z3 = z0 + (z2 - z0) * i / this.splotchSize;
            final double b = random.nextDouble() * this.splotchSize / 16.0;
            final double diameterXZ = (MathHelper.func_76126_a(i * 3.1415927f / this.splotchSize) + 1.0f) * b + 1.0;
            final double diameterY = (MathHelper.func_76126_a(i * 3.1415927f / this.splotchSize) + 1.0f) * b + 1.0;
            this.replaceInEllipsoid(world, x3, y3, z3, diameterXZ / 2.0, diameterY / 2.0, diameterXZ / 2.0);
        }
        return true;
    }
    
    public void replaceInEllipsoid(final World world, final double centerX, final double centerY, final double centerZ, final double radiusX, final double radiusY, final double radiusZ) {
        final int x0 = MathHelper.func_76128_c(centerX - radiusX + 0.5);
        final int y0 = MathHelper.func_76128_c(centerY - radiusY + 0.5);
        final int z0 = MathHelper.func_76128_c(centerZ - radiusZ + 0.5);
        final int x2 = MathHelper.func_76128_c(centerX + radiusX + 0.5);
        final int y2 = MathHelper.func_76128_c(centerY + radiusY + 0.5);
        final int z2 = MathHelper.func_76128_c(centerZ + radiusZ + 0.5);
        for (int x3 = x0; x3 <= x2; ++x3) {
            final double px = (x3 + 0.5 - centerX) / radiusX;
            if (px * px < 1.0) {
                for (int y3 = y0; y3 <= y2; ++y3) {
                    final double py = (y3 + 0.5 - centerY) / radiusY;
                    if (px * px + py * py < 1.0) {
                        for (int z3 = z0; z3 <= z2; ++z3) {
                            final double pz = (z3 + 0.5 - centerZ) / radiusZ;
                            if (px * px + py * py + pz * pz < 1.0) {
                                this.replaceAt(world, new BlockPos(x3, y3, z3));
                            }
                        }
                    }
                }
            }
        }
    }
    
    public void replaceAt(final World world, final BlockPos pos) {
        if (this.replace.matches(world, pos)) {
            world.func_180501_a(pos, this.with, 2);
        }
    }
    
    public void configure(final IConfigObj conf) {
        this.amountPerChunk = conf.getFloat("amountPerChunk", this.amountPerChunk);
        this.replace = conf.getBlockPosQuery("replace", this.replace);
        this.with = conf.getBlockState("with", this.with);
        this.splotchSize = conf.getInt("splotchSize", this.splotchSize);
        this.scatterYMethod = conf.getEnum("scatterYMethod", this.scatterYMethod, GeneratorUtils.ScatterYMethod.class);
    }
    
    public static class Builder extends InnerBuilder<Builder, GeneratorSplotches> implements IGenerator.IGeneratorBuilder<GeneratorSplotches>
    {
        protected int splotchSize;
        
        public Builder splotchSize(final int a) {
            this.splotchSize = a;
            return ((BOPGeneratorBase.InnerBuilder<Builder, G>)this).self();
        }
        
        public Builder() {
            this.amountPerChunk = 1.0f;
            this.placeOn = new BlockQuery.BlockQueryMaterial(new Material[] { Material.field_151577_b, Material.field_151578_c });
            this.replace = new BlockQuery.BlockQueryMaterial(new Material[] { Material.field_151577_b, Material.field_151578_c });
            this.with = Blocks.field_150347_e.func_176223_P();
            this.scatterYMethod = GeneratorUtils.ScatterYMethod.BELOW_SURFACE;
            this.splotchSize = 8;
        }
        
        @Override
        public GeneratorSplotches create() {
            return new GeneratorSplotches(this.amountPerChunk, this.placeOn, this.replace, this.with, this.scatterYMethod, this.splotchSize);
        }
    }
}
