// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.item.tfbp;

import net.minecraft.block.state.IBlockState;
import net.minecraft.block.BlockMushroom;
import ic2.core.util.BiomeUtil;
import net.minecraft.init.Biomes;
import net.minecraft.util.math.Vec3i;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import ic2.core.block.machine.tileentity.TileEntityTerra;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

class Mushroom extends TerraformerBase
{
    @Override
    boolean terraform(final World world, BlockPos pos) {
        pos = TileEntityTerra.getFirstSolidBlockFrom(world, pos, 20);
        return pos != null && growBlockWithDependancy(world, pos, Blocks.field_150420_aW, (Block)Blocks.field_150338_P);
    }
    
    private static boolean growBlockWithDependancy(final World world, final BlockPos pos, final Block target, final Block dependancy) {
        final BlockPos.MutableBlockPos cPos = new BlockPos.MutableBlockPos();
        for (int xm = pos.func_177958_n() - 1; dependancy != null && xm < pos.func_177958_n() + 1; ++xm) {
            for (int zm = pos.func_177952_p() - 1; zm < pos.func_177952_p() + 1; ++zm) {
                for (int ym = pos.func_177956_o() + 5; ym > pos.func_177956_o() - 2; --ym) {
                    cPos.func_181079_c(xm, ym, zm);
                    final IBlockState state = world.func_180495_p((BlockPos)cPos);
                    final Block block = state.func_177230_c();
                    if (dependancy == Blocks.field_150391_bh) {
                        if (block == dependancy || block == Blocks.field_150420_aW) {
                            break;
                        }
                        if (block == Blocks.field_150419_aX) {
                            break;
                        }
                        if (!block.isAir(state, (IBlockAccess)world, (BlockPos)cPos)) {
                            if (block == Blocks.field_150346_d || block == Blocks.field_150349_c) {
                                final BlockPos dstPos = new BlockPos((Vec3i)cPos);
                                world.func_175656_a(dstPos, dependancy.func_176223_P());
                                BiomeUtil.setBiome(world, dstPos, Biomes.field_76789_p);
                                return true;
                            }
                        }
                    }
                    else if (dependancy == Blocks.field_150338_P) {
                        if (block == Blocks.field_150338_P) {
                            break;
                        }
                        if (block == Blocks.field_150337_Q) {
                            break;
                        }
                        if (!block.isAir(state, (IBlockAccess)world, (BlockPos)cPos)) {
                            if (growBlockWithDependancy(world, (BlockPos)cPos, (Block)Blocks.field_150338_P, (Block)Blocks.field_150391_bh)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        if (target != Blocks.field_150338_P) {
            if (target == Blocks.field_150420_aW) {
                final BlockPos above = pos.func_177984_a();
                final IBlockState state2 = world.func_180495_p(above);
                final Block base = state2.func_177230_c();
                if (base != Blocks.field_150338_P && base != Blocks.field_150337_Q) {
                    return false;
                }
                if (((BlockMushroom)base).func_176485_d(world, above, state2, world.field_73012_v)) {
                    for (int xm2 = pos.func_177958_n() - 1; xm2 < pos.func_177958_n() + 1; ++xm2) {
                        for (int zm2 = pos.func_177952_p() - 1; zm2 < pos.func_177952_p() + 1; ++zm2) {
                            cPos.func_181079_c(xm2, above.func_177956_o(), zm2);
                            final Block block2 = world.func_180495_p((BlockPos)cPos).func_177230_c();
                            if (block2 == Blocks.field_150338_P || block2 == Blocks.field_150337_Q) {
                                world.func_175698_g(new BlockPos((Vec3i)cPos));
                            }
                        }
                    }
                    return true;
                }
            }
            return false;
        }
        final Block base2 = world.func_180495_p(pos).func_177230_c();
        if (base2 != Blocks.field_150391_bh) {
            if (base2 != Blocks.field_150420_aW && base2 != Blocks.field_150419_aX) {
                return false;
            }
            world.func_175656_a(pos, Blocks.field_150391_bh.func_176223_P());
        }
        final BlockPos above2 = pos.func_177984_a();
        final IBlockState state3 = world.func_180495_p(above2);
        final Block block3 = state3.func_177230_c();
        if (!block3.isAir(state3, (IBlockAccess)world, above2) && block3 != Blocks.field_150329_H) {
            return false;
        }
        final Block shroom = (Block)(world.field_73012_v.nextBoolean() ? Blocks.field_150338_P : Blocks.field_150337_Q);
        world.func_175656_a(above2, shroom.func_176223_P());
        return true;
    }
}
