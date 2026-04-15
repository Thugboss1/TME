// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.item.addon.movility;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface ITransferAction
{
    boolean actionTransfer(final World p0, final BlockPos p1, final EnumFacing p2, final int p3);
}
