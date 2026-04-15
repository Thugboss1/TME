// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.world.gen;

import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockStone;
import net.minecraft.init.Blocks;
import com.zeitheron.hammercore.world.WorldGenHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import com.google.common.base.Predicate;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenMinableHC extends WorldGenerator
{
    public static final Predicate<IBlockState> stonePredicate;
    private final IBlockState oreBlock;
    private final int numberOfBlocks;
    private final Predicate<IBlockState> predicate;
    
    public WorldGenMinableHC(final IBlockState state, final int blockCount) {
        this(state, blockCount, WorldGenMinableHC.stonePredicate);
    }
    
    public WorldGenMinableHC(final IBlockState state, final int blockCount, final Predicate<IBlockState> predicate) {
        this.oreBlock = state;
        this.numberOfBlocks = blockCount;
        this.predicate = predicate;
    }
    
    public boolean func_180709_b(final World worldIn, final Random rand, final BlockPos position) {
        final float f = rand.nextFloat() * 3.1415927f;
        final double d0 = position.func_177958_n() + 8 + MathHelper.func_76126_a(f) * this.numberOfBlocks / 8.0f;
        final double d2 = position.func_177958_n() + 8 - MathHelper.func_76126_a(f) * this.numberOfBlocks / 8.0f;
        final double d3 = position.func_177952_p() + 8 + MathHelper.func_76134_b(f) * this.numberOfBlocks / 8.0f;
        final double d4 = position.func_177952_p() + 8 - MathHelper.func_76134_b(f) * this.numberOfBlocks / 8.0f;
        final double d5 = position.func_177956_o() + rand.nextInt(3) - 2;
        final double d6 = position.func_177956_o() + rand.nextInt(3) - 2;
        for (int i = 0; i < this.numberOfBlocks; ++i) {
            final float f2 = i / (float)this.numberOfBlocks;
            final double d7 = d0 + (d2 - d0) * f2;
            final double d8 = d5 + (d6 - d5) * f2;
            final double d9 = d3 + (d4 - d3) * f2;
            final double d10 = rand.nextDouble() * this.numberOfBlocks / 16.0;
            final double d11 = (MathHelper.func_76126_a(3.1415927f * f2) + 1.0f) * d10 + 1.0;
            final double d12 = (MathHelper.func_76126_a(3.1415927f * f2) + 1.0f) * d10 + 1.0;
            final int j = MathHelper.func_76128_c(d7 - d11 / 2.0);
            final int k = MathHelper.func_76128_c(d8 - d12 / 2.0);
            final int l = MathHelper.func_76128_c(d9 - d11 / 2.0);
            final int i2 = MathHelper.func_76128_c(d7 + d11 / 2.0);
            final int j2 = MathHelper.func_76128_c(d8 + d12 / 2.0);
            final int k2 = MathHelper.func_76128_c(d9 + d11 / 2.0);
            for (int l2 = j; l2 <= i2; ++l2) {
                final double d13 = (l2 + 0.5 - d7) / (d11 / 2.0);
                if (d13 * d13 < 1.0) {
                    for (int i3 = k; i3 <= j2; ++i3) {
                        final double d14 = (i3 + 0.5 - d8) / (d12 / 2.0);
                        if (d13 * d13 + d14 * d14 < 1.0) {
                            for (int j3 = l; j3 <= k2; ++j3) {
                                final double d15 = (j3 + 0.5 - d9) / (d11 / 2.0);
                                if (d13 * d13 + d14 * d14 + d15 * d15 < 1.0) {
                                    final BlockPos blockpos = new BlockPos(l2, i3, j3);
                                    final IBlockState state = worldIn.func_180495_p(blockpos);
                                    if (state.func_177230_c().isReplaceableOreGen(state, (IBlockAccess)worldIn, blockpos, (Predicate)this.predicate)) {
                                        WorldGenHelper.setBlockState(worldIn, blockpos, this.oreBlock, 2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
    
    static {
        stonePredicate = (state -> {
            if (state != null && state.func_177230_c() == Blocks.field_150348_b) {
                final BlockStone.EnumType blockstone$enumtype = (BlockStone.EnumType)state.func_177229_b((IProperty)BlockStone.field_176247_a);
                return blockstone$enumtype.func_190912_e();
            }
            return false;
        });
    }
}
