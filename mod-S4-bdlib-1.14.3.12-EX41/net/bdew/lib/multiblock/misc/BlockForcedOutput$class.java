// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.multiblock.misc;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.bdew.lib.multiblock.block.BlockModule;

public abstract class BlockForcedOutput$class
{
    public static boolean rotateBlock(final BlockModule $this, final World world, final BlockPos pos, final EnumFacing axis) {
        return ((TileForcedOutput)$this.getTE(world, pos)).switchSideForced(axis);
    }
    
    public static void $init$(final BlockModule $this) {
    }
}
