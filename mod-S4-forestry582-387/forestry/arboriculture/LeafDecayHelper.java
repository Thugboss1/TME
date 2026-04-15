// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture;

import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockLeaves;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import forestry.arboriculture.blocks.BlockAbstractLeaves;

public class LeafDecayHelper
{
    private static final byte SUSTAINS_LEAVES = 0;
    private static final byte NOT_SUSTAINS_LEAVES = -1;
    private static final byte IS_LEAVES = -2;
    private static final int ARRAY_SIZE = 32;
    private static final byte[][][] leafDecayValues;
    
    public static void leafDecay(final BlockAbstractLeaves leaves, final World world, final BlockPos pos) {
        if (world.field_72995_K) {
            return;
        }
        IBlockState state = world.func_180495_p(pos);
        if (!state.func_177228_b().containsKey((Object)BlockLeaves.field_176237_a)) {
            return;
        }
        if (!(boolean)state.func_177229_b((IProperty)BlockLeaves.field_176237_a)) {
            state = state.func_177226_a((IProperty)BlockLeaves.field_176237_a, (Comparable)true);
            world.func_175656_a(pos, state);
        }
        if ((boolean)state.func_177229_b((IProperty)BlockLeaves.field_176236_b) && (boolean)state.func_177229_b((IProperty)BlockLeaves.field_176237_a)) {
            final byte radius = 4;
            final int arrayOffset = 16;
            if (world.func_175697_a(pos, radius + 1)) {
                for (int xOffset = -radius; xOffset <= radius; ++xOffset) {
                    for (int yOffset = -radius; yOffset <= radius; ++yOffset) {
                        for (int zOffset = -radius; zOffset <= radius; ++zOffset) {
                            final BlockPos blockPos = pos.func_177982_a(xOffset, yOffset, zOffset);
                            final IBlockState blockState = world.func_180495_p(blockPos);
                            final Block block = blockState.func_177230_c();
                            if (!block.canSustainLeaves(blockState, (IBlockAccess)world, blockPos)) {
                                if (block.isLeaves(blockState, (IBlockAccess)world, blockPos)) {
                                    LeafDecayHelper.leafDecayValues[xOffset + arrayOffset][yOffset + arrayOffset][zOffset + arrayOffset] = -2;
                                }
                                else {
                                    LeafDecayHelper.leafDecayValues[xOffset + arrayOffset][yOffset + arrayOffset][zOffset + arrayOffset] = -1;
                                }
                            }
                            else {
                                LeafDecayHelper.leafDecayValues[xOffset + arrayOffset][yOffset + arrayOffset][zOffset + arrayOffset] = 0;
                            }
                        }
                    }
                }
                for (byte sustainedValue = 1; sustainedValue <= 8; ++sustainedValue) {
                    for (int xOffset2 = -radius; xOffset2 <= radius; ++xOffset2) {
                        for (int yOffset2 = -radius; yOffset2 <= radius; ++yOffset2) {
                            for (int zOffset2 = -radius; zOffset2 <= radius; ++zOffset2) {
                                if (LeafDecayHelper.leafDecayValues[xOffset2 + arrayOffset][yOffset2 + arrayOffset][zOffset2 + arrayOffset] == sustainedValue - 1) {
                                    if (LeafDecayHelper.leafDecayValues[xOffset2 + arrayOffset - 1][yOffset2 + arrayOffset][zOffset2 + arrayOffset] == -2) {
                                        LeafDecayHelper.leafDecayValues[xOffset2 + arrayOffset - 1][yOffset2 + arrayOffset][zOffset2 + arrayOffset] = sustainedValue;
                                    }
                                    if (LeafDecayHelper.leafDecayValues[xOffset2 + arrayOffset + 1][yOffset2 + arrayOffset][zOffset2 + arrayOffset] == -2) {
                                        LeafDecayHelper.leafDecayValues[xOffset2 + arrayOffset + 1][yOffset2 + arrayOffset][zOffset2 + arrayOffset] = sustainedValue;
                                    }
                                    if (LeafDecayHelper.leafDecayValues[xOffset2 + arrayOffset][yOffset2 + arrayOffset - 1][zOffset2 + arrayOffset] == -2) {
                                        LeafDecayHelper.leafDecayValues[xOffset2 + arrayOffset][yOffset2 + arrayOffset - 1][zOffset2 + arrayOffset] = sustainedValue;
                                    }
                                    if (LeafDecayHelper.leafDecayValues[xOffset2 + arrayOffset][yOffset2 + arrayOffset + 1][zOffset2 + arrayOffset] == -2) {
                                        LeafDecayHelper.leafDecayValues[xOffset2 + arrayOffset][yOffset2 + arrayOffset + 1][zOffset2 + arrayOffset] = sustainedValue;
                                    }
                                    if (LeafDecayHelper.leafDecayValues[xOffset2 + arrayOffset][yOffset2 + arrayOffset][zOffset2 + arrayOffset - 1] == -2) {
                                        LeafDecayHelper.leafDecayValues[xOffset2 + arrayOffset][yOffset2 + arrayOffset][zOffset2 + arrayOffset - 1] = sustainedValue;
                                    }
                                    if (LeafDecayHelper.leafDecayValues[xOffset2 + arrayOffset][yOffset2 + arrayOffset][zOffset2 + arrayOffset + 1] == -2) {
                                        LeafDecayHelper.leafDecayValues[xOffset2 + arrayOffset][yOffset2 + arrayOffset][zOffset2 + arrayOffset + 1] = sustainedValue;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            final byte sustainValue = LeafDecayHelper.leafDecayValues[arrayOffset][arrayOffset][arrayOffset];
            if (sustainValue >= 0) {
                world.func_180501_a(pos, state.func_177226_a((IProperty)BlockLeaves.field_176236_b, (Comparable)false), 4);
            }
            else {
                leaves.func_176226_b(world, pos, state, 0);
                world.func_175698_g(pos);
            }
        }
    }
    
    static {
        leafDecayValues = new byte[32][32][32];
    }
}
