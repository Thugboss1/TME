// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.asm;

import net.minecraft.init.Blocks;
import com.zeitheron.hammercore.utils.WorldLocation;
import java.util.Random;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class SnowfallHooks
{
    private static void meltSnow(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
    }
    
    public static void updateTick(final World world, final BlockPos pos, final IBlockState state, final Random rand) {
    }
    
    public static boolean canSnowAtBody(final World world, final BlockPos pos, final boolean checkLight) {
        return false;
    }
    
    private static int findSmallest(final WorldLocation loc, final int smallest) {
        if (loc.getBlock() == Blocks.field_150431_aC) {
            return Math.min(loc.getMeta(), smallest);
        }
        if (Blocks.field_150431_aC.func_176196_c(loc.getWorld(), loc.getPos())) {
            return -1;
        }
        return smallest;
    }
    
    private static void grow(final WorldLocation loc, final int layers) {
        if ((loc.getBlock() == Blocks.field_150431_aC && loc.getMeta() == layers) || (layers == -1 && Blocks.field_150431_aC.func_176196_c(loc.getWorld(), loc.getPos()))) {
            loc.setMeta(layers + 1);
        }
    }
}
