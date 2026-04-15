// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.world.feature;

import net.minecraft.util.math.MathHelper;
import java.util.Random;
import net.minecraft.block.properties.IProperty;
import thecodex6824.thaumicaugmentation.api.block.property.ITAStoneType;
import thecodex6824.thaumicaugmentation.api.TABlocks;
import net.minecraft.world.biome.Biome;
import thecodex6824.thaumicaugmentation.common.world.biome.IBiomeSpecificSpikeBlockProvider;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.WorldGenerator;

public class WorldGenVoidStoneSpike extends WorldGenerator
{
    protected void func_175903_a(final World world, final BlockPos pos, final IBlockState state) {
        world.func_180501_a(pos, state, 18);
    }
    
    protected IBlockState getBlockStateToPlace(final World world, final BlockPos pos) {
        final Biome biome = world.func_180494_b(pos);
        if (biome instanceof IBiomeSpecificSpikeBlockProvider) {
            return ((IBiomeSpecificSpikeBlockProvider)biome).getSpikeState(world, pos);
        }
        return biome.field_76753_B;
    }
    
    protected boolean isValidGroundBlock(final IBlockState state) {
        return state.func_177230_c() == TABlocks.STONE && (state.func_177229_b((IProperty)ITAStoneType.STONE_TYPE) == ITAStoneType.StoneType.STONE_VOID || state.func_177229_b((IProperty)ITAStoneType.STONE_TYPE) == ITAStoneType.StoneType.STONE_TAINT_NODECAY || state.func_177229_b((IProperty)ITAStoneType.STONE_TYPE) == ITAStoneType.StoneType.SOIL_STONE_TAINT_NODECAY);
    }
    
    public boolean func_180709_b(final World world, final Random rand, BlockPos position) {
        position = position.func_177977_b();
        if (this.isValidGroundBlock(world.func_180495_p(position))) {
            final BlockPos ground = position;
            position = position.func_177981_b(rand.nextInt(4));
            final int height = rand.nextInt(4) + 7;
            final int width = height / 4 + rand.nextInt(2);
            boolean tall = false;
            if (width > 1 && rand.nextInt(5) == 0) {
                position = position.func_177981_b(10 + rand.nextInt(30));
                tall = true;
            }
            final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos(position);
            for (int y = position.func_177956_o(); y > ground.func_177956_o(); --y) {
                for (int x = -1; x < 2; ++x) {
                    for (int z = -1; z < 2; ++z) {
                        pos.func_181079_c(x + ground.func_177958_n(), y, z + ground.func_177952_p());
                        if (!world.func_175623_d((BlockPos)pos) && !this.isValidGroundBlock(world.func_180495_p((BlockPos)pos))) {
                            return false;
                        }
                    }
                }
            }
            if (!tall || rand.nextBoolean()) {
                for (int y = 0; y < height; ++y) {
                    final float f = (1.0f - y / (float)height) * width;
                    for (int l = MathHelper.func_76123_f(f), x2 = -l; x2 <= l; ++x2) {
                        final float f2 = MathHelper.func_76130_a(x2) - 0.25f;
                        for (int z2 = -l; z2 <= l; ++z2) {
                            final float f3 = MathHelper.func_76130_a(z2) - 0.25f;
                            if (((x2 == 0 && z2 == 0) || f2 * f2 + f3 * f3 <= f * f) && ((x2 != -l && x2 != l && z2 != -l && z2 != l) || rand.nextFloat() <= 0.75f)) {
                                pos.func_181079_c(x2 + position.func_177958_n(), y + position.func_177956_o(), z2 + position.func_177952_p());
                                if (world.func_175623_d((BlockPos)pos)) {
                                    this.func_175903_a(world, (BlockPos)pos, this.getBlockStateToPlace(world, (BlockPos)pos));
                                }
                                if (y != 0 && l > 1) {
                                    pos.func_185336_p(position.func_177956_o() - y);
                                    if (world.func_175623_d((BlockPos)pos)) {
                                        this.func_175903_a(world, (BlockPos)pos, this.getBlockStateToPlace(world, (BlockPos)pos));
                                    }
                                }
                            }
                        }
                    }
                }
            }
            for (int length = MathHelper.func_76125_a(width - 1, 0, 1), x = -length; x <= length; ++x) {
                for (int z = -length; z <= length; ++z) {
                    pos.func_181079_c(position.func_177958_n() + x, position.func_177956_o() - 1, position.func_177952_p());
                    int heightLeft = 50;
                    if (Math.abs(x) == 1 && Math.abs(z) == 1) {
                        heightLeft = rand.nextInt(5);
                    }
                    while (pos.func_177956_o() > 0 && (world.func_175623_d((BlockPos)pos) || this.isValidGroundBlock(world.func_180495_p((BlockPos)pos)))) {
                        this.func_175903_a(world, (BlockPos)pos, this.getBlockStateToPlace(world, (BlockPos)pos));
                        if (rand.nextBoolean()) {
                            if (x == -length || x == length) {
                                final int zDir = rand.nextBoolean() ? 1 : -1;
                                int numBlocks = rand.nextInt(4) + 2;
                                numBlocks = ((numBlocks > 4) ? 1 : numBlocks);
                                int zOffset = 1;
                                for (int i = 0; i < numBlocks; ++i) {
                                    if (world.func_175623_d(pos.func_177982_a(0, 0, zOffset))) {
                                        this.func_175903_a(world, pos.func_177982_a(0, 0, zOffset), this.getBlockStateToPlace(world, (BlockPos)pos));
                                    }
                                    zOffset += zDir;
                                }
                            }
                        }
                        else if (z == -length || z == length) {
                            final int xDir = rand.nextBoolean() ? 1 : -1;
                            int numBlocks = rand.nextInt(5) + 3;
                            numBlocks = ((numBlocks > 5) ? 1 : numBlocks);
                            int xOffset = 1;
                            for (int i = 0; i < numBlocks; ++i) {
                                if (world.func_175623_d(pos.func_177982_a(xOffset, 0, 0))) {
                                    this.func_175903_a(world, pos.func_177982_a(xOffset, 0, 0), this.getBlockStateToPlace(world, (BlockPos)pos));
                                }
                                xOffset += xDir;
                            }
                        }
                        pos.func_185336_p(pos.func_177956_o() - 1);
                        if (--heightLeft <= 0) {
                            pos.func_185336_p(pos.func_177956_o() - (rand.nextInt(5) + 1));
                            heightLeft = rand.nextInt(5);
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }
}
