// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.world.mapgen;

import net.minecraft.init.Biomes;
import net.minecraft.world.biome.Biome;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import net.minecraft.init.Blocks;
import com.google.common.base.MoreObjects;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import java.util.Random;
import net.minecraft.world.chunk.ChunkPrimer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.gen.MapGenBase;

public class MapGenCaves extends MapGenBase
{
    protected static final IBlockState BLK_LAVA;
    protected static final IBlockState BLK_AIR;
    protected static final IBlockState BLK_SANDSTONE;
    protected static final IBlockState BLK_RED_SANDSTONE;
    
    protected void addRoom(final long p_180703_1_, final int p_180703_3_, final int p_180703_4_, final ChunkPrimer p_180703_5_, final double p_180703_6_, final double p_180703_8_, final double p_180703_10_) {
        this.addTunnel(p_180703_1_, p_180703_3_, p_180703_4_, p_180703_5_, p_180703_6_, p_180703_8_, p_180703_10_, 1.0f + this.field_75038_b.nextFloat() * 6.0f, 0.0f, 0.0f, -1, -1, 0.5);
    }
    
    protected void addTunnel(final long p_180702_1_, final int p_180702_3_, final int p_180702_4_, final ChunkPrimer p_180702_5_, double p_180702_6_, double p_180702_8_, double p_180702_10_, final float p_180702_12_, float p_180702_13_, float p_180702_14_, int p_180702_15_, int p_180702_16_, final double p_180702_17_) {
        final double d0 = p_180702_3_ * 16 + 8;
        final double d2 = p_180702_4_ * 16 + 8;
        float f = 0.0f;
        float f2 = 0.0f;
        final Random random = new Random(p_180702_1_);
        if (p_180702_16_ <= 0) {
            final int i = this.field_75040_a * 16 - 16;
            p_180702_16_ = i - random.nextInt(i / 4);
        }
        boolean flag2 = false;
        if (p_180702_15_ == -1) {
            p_180702_15_ = p_180702_16_ / 2;
            flag2 = true;
        }
        final int j = random.nextInt(p_180702_16_ / 2) + p_180702_16_ / 4;
        final boolean flag3 = random.nextInt(6) == 0;
        while (p_180702_15_ < p_180702_16_) {
            final double d3 = 1.5 + MathHelper.func_76126_a(p_180702_15_ * 3.1415927f / p_180702_16_) * p_180702_12_;
            final double d4 = d3 * p_180702_17_;
            final float f3 = MathHelper.func_76134_b(p_180702_14_);
            final float f4 = MathHelper.func_76126_a(p_180702_14_);
            p_180702_6_ += MathHelper.func_76134_b(p_180702_13_) * f3;
            p_180702_8_ += f4;
            p_180702_10_ += MathHelper.func_76126_a(p_180702_13_) * f3;
            if (flag3) {
                p_180702_14_ *= 0.92f;
            }
            else {
                p_180702_14_ *= 0.7f;
            }
            p_180702_14_ += f2 * 0.1f;
            p_180702_13_ += f * 0.1f;
            f2 *= 0.9f;
            f *= 0.75f;
            f2 += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 2.0f;
            f += (random.nextFloat() - random.nextFloat()) * random.nextFloat() * 4.0f;
            if (!flag2 && p_180702_15_ == j && p_180702_12_ > 1.0f && p_180702_16_ > 0) {
                this.addTunnel(random.nextLong(), p_180702_3_, p_180702_4_, p_180702_5_, p_180702_6_, p_180702_8_, p_180702_10_, random.nextFloat() * 0.5f + 0.5f, p_180702_13_ - 1.5707964f, p_180702_14_ / 3.0f, p_180702_15_, p_180702_16_, 1.0);
                this.addTunnel(random.nextLong(), p_180702_3_, p_180702_4_, p_180702_5_, p_180702_6_, p_180702_8_, p_180702_10_, random.nextFloat() * 0.5f + 0.5f, p_180702_13_ + 1.5707964f, p_180702_14_ / 3.0f, p_180702_15_, p_180702_16_, 1.0);
                return;
            }
            if (flag2 || random.nextInt(4) != 0) {
                final double d5 = p_180702_6_ - d0;
                final double d6 = p_180702_10_ - d2;
                final double d7 = p_180702_16_ - p_180702_15_;
                final double d8 = p_180702_12_ + 2.0f + 16.0f;
                if (d5 * d5 + d6 * d6 - d7 * d7 > d8 * d8) {
                    return;
                }
                if (p_180702_6_ >= d0 - 16.0 - d3 * 2.0 && p_180702_10_ >= d2 - 16.0 - d3 * 2.0 && p_180702_6_ <= d0 + 16.0 + d3 * 2.0 && p_180702_10_ <= d2 + 16.0 + d3 * 2.0) {
                    int k2 = MathHelper.func_76128_c(p_180702_6_ - d3) - p_180702_3_ * 16 - 1;
                    int l = MathHelper.func_76128_c(p_180702_6_ + d3) - p_180702_3_ * 16 + 1;
                    int l2 = MathHelper.func_76128_c(p_180702_8_ - d4) - 1;
                    int m = MathHelper.func_76128_c(p_180702_8_ + d4) + 1;
                    int i2 = MathHelper.func_76128_c(p_180702_10_ - d3) - p_180702_4_ * 16 - 1;
                    int i3 = MathHelper.func_76128_c(p_180702_10_ + d3) - p_180702_4_ * 16 + 1;
                    if (k2 < 0) {
                        k2 = 0;
                    }
                    if (l > 16) {
                        l = 16;
                    }
                    if (l2 < 1) {
                        l2 = 1;
                    }
                    if (m > 248) {
                        m = 248;
                    }
                    if (i2 < 0) {
                        i2 = 0;
                    }
                    if (i3 > 16) {
                        i3 = 16;
                    }
                    boolean flag4 = false;
                    for (int j2 = k2; !flag4 && j2 < l; ++j2) {
                        for (int k3 = i2; !flag4 && k3 < i3; ++k3) {
                            for (int l3 = m + 1; !flag4 && l3 >= l2 - 1; --l3) {
                                if (l3 >= 0 && l3 < 256) {
                                    if (this.isOceanBlock(p_180702_5_, j2, l3, k3, p_180702_3_, p_180702_4_)) {
                                        flag4 = true;
                                    }
                                    if (l3 != l2 - 1 && j2 != k2 && j2 != l - 1 && k3 != i2 && k3 != i3 - 1) {
                                        l3 = l2;
                                    }
                                }
                            }
                        }
                    }
                    if (!flag4) {
                        final BlockPos.MutableBlockPos blockpos$mutableblockpos = new BlockPos.MutableBlockPos();
                        for (int j3 = k2; j3 < l; ++j3) {
                            final double d9 = (j3 + p_180702_3_ * 16 + 0.5 - p_180702_6_) / d3;
                            for (int i4 = i2; i4 < i3; ++i4) {
                                final double d10 = (i4 + p_180702_4_ * 16 + 0.5 - p_180702_10_) / d3;
                                boolean flag5 = false;
                                if (d9 * d9 + d10 * d10 < 1.0) {
                                    for (int j4 = m; j4 > l2; --j4) {
                                        final double d11 = (j4 - 1 + 0.5 - p_180702_8_) / d4;
                                        if (d11 > -0.7 && d9 * d9 + d11 * d11 + d10 * d10 < 1.0) {
                                            final IBlockState iblockstate1 = p_180702_5_.func_177856_a(j3, j4, i4);
                                            final IBlockState iblockstate2 = (IBlockState)MoreObjects.firstNonNull((Object)p_180702_5_.func_177856_a(j3, j4 + 1, i4), (Object)MapGenCaves.BLK_AIR);
                                            if (this.isTopBlock(p_180702_5_, j3, j4, i4, p_180702_3_, p_180702_4_)) {
                                                flag5 = true;
                                            }
                                            this.digBlock(p_180702_5_, j3, j4, i4, p_180702_3_, p_180702_4_, flag5, iblockstate1, iblockstate2);
                                        }
                                    }
                                }
                            }
                        }
                        if (flag2) {
                            break;
                        }
                    }
                }
            }
            ++p_180702_15_;
        }
    }
    
    protected boolean canReplaceBlock(final IBlockState p_175793_1_, final IBlockState p_175793_2_) {
        return p_175793_1_.func_177230_c() == Blocks.field_150348_b || p_175793_1_.func_177230_c() == Blocks.field_150346_d || p_175793_1_.func_177230_c() == Blocks.field_150349_c || p_175793_1_.func_177230_c() == Blocks.field_150405_ch || p_175793_1_.func_177230_c() == Blocks.field_150406_ce || p_175793_1_.func_177230_c() == Blocks.field_150322_A || p_175793_1_.func_177230_c() == Blocks.field_180395_cM || p_175793_1_.func_177230_c() == Blocks.field_150391_bh || p_175793_1_.func_177230_c() == Blocks.field_150431_aC || ((p_175793_1_.func_177230_c() == Blocks.field_150354_m || p_175793_1_.func_177230_c() == Blocks.field_150351_n) && p_175793_2_.func_185904_a() != Material.field_151586_h);
    }
    
    protected void func_180701_a(final World worldIn, final int chunkX, final int chunkZ, final int originalX, final int originalZ, final ChunkPrimer chunkPrimerIn) {
        int i = this.field_75038_b.nextInt(this.field_75038_b.nextInt(this.field_75038_b.nextInt(15) + 1) + 1);
        if (this.field_75038_b.nextInt(7) != 0) {
            i = 0;
        }
        for (int j = 0; j < i; ++j) {
            final double d0 = chunkX * 16 + this.field_75038_b.nextInt(16);
            final double d2 = this.field_75038_b.nextInt(this.field_75038_b.nextInt(120) + 8);
            final double d3 = chunkZ * 16 + this.field_75038_b.nextInt(16);
            int k = 1;
            if (this.field_75038_b.nextInt(4) == 0) {
                this.addRoom(this.field_75038_b.nextLong(), originalX, originalZ, chunkPrimerIn, d0, d2, d3);
                k += this.field_75038_b.nextInt(4);
            }
            for (int l = 0; l < k; ++l) {
                final float f = this.field_75038_b.nextFloat() * 6.2831855f;
                final float f2 = (this.field_75038_b.nextFloat() - 0.5f) * 2.0f / 8.0f;
                float f3 = this.field_75038_b.nextFloat() * 2.0f + this.field_75038_b.nextFloat();
                if (this.field_75038_b.nextInt(10) == 0) {
                    f3 *= this.field_75038_b.nextFloat() * this.field_75038_b.nextFloat() * 3.0f + 1.0f;
                }
                this.addTunnel(this.field_75038_b.nextLong(), originalX, originalZ, chunkPrimerIn, d0, d2, d3, f3, f, f2, 0, 0, 1.0);
            }
        }
    }
    
    protected boolean isOceanBlock(final ChunkPrimer data, final int x, final int y, final int z, final int chunkX, final int chunkZ) {
        final Block block = data.func_177856_a(x, y, z).func_177230_c();
        return block == Blocks.field_150358_i || block == Blocks.field_150355_j;
    }
    
    private boolean isExceptionBiome(final Biome biome) {
        return biome == Biomes.field_76787_r || biome == Biomes.field_76769_d;
    }
    
    private boolean isTopBlock(final ChunkPrimer data, final int x, final int y, final int z, final int chunkX, final int chunkZ) {
        final Biome biome = this.field_75039_c.func_180494_b(new BlockPos(x + chunkX * 16, 0, z + chunkZ * 16));
        final IBlockState state = data.func_177856_a(x, y, z);
        return this.isExceptionBiome(biome) ? (state.func_177230_c() == Blocks.field_150349_c) : (state.func_177230_c() == biome.field_76752_A);
    }
    
    protected void digBlock(final ChunkPrimer data, final int x, final int y, final int z, final int chunkX, final int chunkZ, final boolean foundTop, final IBlockState state, final IBlockState up) {
        final Biome biome = this.field_75039_c.func_180494_b(new BlockPos(x + chunkX * 16, 0, z + chunkZ * 16));
        final IBlockState top = biome.field_76752_A;
        final IBlockState filler = biome.field_76753_B;
        if (this.canReplaceBlock(state, up) || state.func_177230_c() == top.func_177230_c() || state.func_177230_c() == filler.func_177230_c()) {
            if (y - 1 < 10) {
                data.func_177855_a(x, y, z, MapGenCaves.BLK_LAVA);
            }
            else {
                data.func_177855_a(x, y, z, MapGenCaves.BLK_AIR);
                if (foundTop && data.func_177856_a(x, y - 1, z).func_177230_c() == filler.func_177230_c()) {
                    data.func_177855_a(x, y - 1, z, top.func_177230_c().func_176223_P());
                }
            }
        }
    }
    
    static {
        BLK_LAVA = Blocks.field_150353_l.func_176223_P();
        BLK_AIR = Blocks.field_150350_a.func_176223_P();
        BLK_SANDSTONE = Blocks.field_150322_A.func_176223_P();
        BLK_RED_SANDSTONE = Blocks.field_180395_cM.func_176223_P();
    }
}
