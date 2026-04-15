// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.wrench;

import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public interface IWrenchItem
{
    boolean canWrench(final ItemStack p0);
    
    void onWrenchUsed(final EntityPlayer p0, final BlockPos p1, final EnumHand p2);
}
