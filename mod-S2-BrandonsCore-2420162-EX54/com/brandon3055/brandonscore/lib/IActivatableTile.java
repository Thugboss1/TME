// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;

public interface IActivatableTile
{
    boolean onBlockActivated(final IBlockState p0, final EntityPlayer p1, final EnumHand p2, final EnumFacing p3, final float p4, final float p5, final float p6);
}
