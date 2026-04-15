// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.util;

import net.minecraft.block.Block;
import net.minecraftforge.fluids.IFluidBlock;
import net.minecraft.block.state.IBlockState;
import java.util.Set;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLiquid;
import net.minecraft.util.math.Vec3i;
import java.util.HashSet;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class PumpUtil
{
    private static int moveUp(final World world, final BlockPos.MutableBlockPos pos) {
        pos.func_181079_c(pos.func_177958_n(), pos.func_177956_o() + 1, pos.func_177952_p());
        int newDecay = getFlowDecay(world, (BlockPos)pos);
        if (newDecay >= 0) {
            return newDecay;
        }
        pos.func_181079_c(pos.func_177958_n() + 1, pos.func_177956_o(), pos.func_177952_p());
        newDecay = getFlowDecay(world, (BlockPos)pos);
        if (newDecay >= 0) {
            return newDecay;
        }
        pos.func_181079_c(pos.func_177958_n() - 2, pos.func_177956_o(), pos.func_177952_p());
        newDecay = getFlowDecay(world, (BlockPos)pos);
        if (newDecay >= 0) {
            return newDecay;
        }
        pos.func_181079_c(pos.func_177958_n() + 1, pos.func_177956_o(), pos.func_177952_p() + 1);
        newDecay = getFlowDecay(world, (BlockPos)pos);
        if (newDecay >= 0) {
            return newDecay;
        }
        pos.func_181079_c(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p() - 2);
        newDecay = getFlowDecay(world, (BlockPos)pos);
        if (newDecay >= 0) {
            return newDecay;
        }
        pos.func_181079_c(pos.func_177958_n(), pos.func_177956_o() - 1, pos.func_177952_p() + 1);
        return -1;
    }
    
    private static int moveSideways(final World world, final BlockPos.MutableBlockPos pos, final int decay) {
        pos.func_181079_c(pos.func_177958_n() - 1, pos.func_177956_o(), pos.func_177952_p());
        int newDecay = getFlowDecay(world, (BlockPos)pos);
        if (newDecay >= 0 && newDecay < decay) {
            return newDecay;
        }
        pos.func_181079_c(pos.func_177958_n() + 1, pos.func_177956_o(), pos.func_177952_p() + 1);
        newDecay = getFlowDecay(world, (BlockPos)pos);
        if (newDecay >= 0 && newDecay < decay) {
            return newDecay;
        }
        pos.func_181079_c(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p() - 2);
        newDecay = getFlowDecay(world, (BlockPos)pos);
        if (newDecay >= 0 && newDecay < decay) {
            return newDecay;
        }
        pos.func_181079_c(pos.func_177958_n() + 1, pos.func_177956_o(), pos.func_177952_p() + 1);
        newDecay = getFlowDecay(world, (BlockPos)pos);
        if (newDecay >= 0 && newDecay < decay) {
            return newDecay;
        }
        pos.func_181079_c(pos.func_177958_n() - 1, pos.func_177956_o(), pos.func_177952_p());
        return -1;
    }
    
    public static BlockPos searchFluidSource(final World world, final BlockPos startPos) {
        final BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
        pos.func_181079_c(startPos.func_177958_n(), startPos.func_177956_o(), startPos.func_177952_p());
        int decay = getFlowDecay(world, (BlockPos)pos);
        for (int i = 0; i < 64; ++i) {
            int newDecay = moveUp(world, pos);
            if (newDecay < 0) {
                newDecay = moveSideways(world, pos, decay);
                if (newDecay < 0) {
                    break;
                }
            }
            decay = newDecay;
        }
        final Set<BlockPos> visited = new HashSet<BlockPos>(64);
        for (int j = 0; j < 64; ++j) {
            visited.add(new BlockPos((Vec3i)pos));
            pos.func_181079_c(pos.func_177958_n() - 1, pos.func_177956_o(), pos.func_177952_p());
            if (!visited.contains(pos)) {
                final int newDecay2 = getFlowDecay(world, (BlockPos)pos);
                if (newDecay2 >= 0) {
                    if (newDecay2 == 0) {
                        return (BlockPos)pos;
                    }
                    continue;
                }
            }
            pos.func_181079_c(pos.func_177958_n() + 1, pos.func_177956_o(), pos.func_177952_p() + 1);
            if (!visited.contains(pos)) {
                final int newDecay2 = getFlowDecay(world, (BlockPos)pos);
                if (newDecay2 >= 0) {
                    if (newDecay2 == 0) {
                        return (BlockPos)pos;
                    }
                    continue;
                }
            }
            pos.func_181079_c(pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p() - 2);
            if (!visited.contains(pos)) {
                final int newDecay2 = getFlowDecay(world, (BlockPos)pos);
                if (newDecay2 >= 0) {
                    if (newDecay2 == 0) {
                        return (BlockPos)pos;
                    }
                    continue;
                }
            }
            pos.func_181079_c(pos.func_177958_n() + 1, pos.func_177956_o(), pos.func_177952_p() + 1);
            if (!visited.contains(pos)) {
                final int newDecay2 = getFlowDecay(world, (BlockPos)pos);
                if (newDecay2 >= 0) {
                    if (newDecay2 == 0) {
                        return (BlockPos)pos;
                    }
                    continue;
                }
            }
            pos.func_181079_c(pos.func_177958_n() - 1, pos.func_177956_o(), pos.func_177952_p());
            break;
        }
        final BlockPos.MutableBlockPos cPos = new BlockPos.MutableBlockPos();
        for (int ix = -2; ix <= 2; ++ix) {
            for (int iz = -2; iz <= 2; ++iz) {
                cPos.func_181079_c(pos.func_177958_n() + ix, pos.func_177956_o(), pos.func_177952_p() + iz);
                final IBlockState state = world.func_180495_p((BlockPos)cPos);
                decay = getFlowDecay(state, world, (BlockPos)cPos);
                if (decay >= 0) {
                    if (decay == 0) {
                        return (BlockPos)cPos;
                    }
                    if (decay >= 1 && decay < 7 && state.func_177230_c() instanceof BlockLiquid) {
                        world.func_175656_a((BlockPos)cPos, state.func_177226_a((IProperty)BlockLiquid.field_176367_b, (Comparable)(decay + 1)));
                    }
                    else {
                        world.func_175698_g((BlockPos)cPos);
                    }
                }
            }
        }
        return null;
    }
    
    protected static int getFlowDecay(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        return getFlowDecay(state, world, pos);
    }
    
    protected static int getFlowDecay(final IBlockState state, final World world, final BlockPos pos) {
        final Block block = state.func_177230_c();
        if (block instanceof IFluidBlock) {
            final IFluidBlock fb = (IFluidBlock)block;
            if (fb.canDrain(world, pos)) {
                return 0;
            }
            final float level = Math.abs(fb.getFilledPercentage(world, pos));
            return 7 - Util.limit(Math.round(6.0f * level), 0, 6);
        }
        else {
            if (block instanceof BlockLiquid) {
                return (int)state.func_177229_b((IProperty)BlockLiquid.field_176367_b);
            }
            return -1;
        }
    }
    
    protected static boolean isExistInArray(final int x, final int y, final int z, final int[][] xyz, final int end_i) {
        for (int i = 0; i <= end_i; ++i) {
            if (xyz[i][0] == x && xyz[i][1] == y && xyz[i][2] == z) {
                return true;
            }
        }
        return false;
    }
}
