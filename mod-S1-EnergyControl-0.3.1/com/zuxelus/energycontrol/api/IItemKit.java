// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.api;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public interface IItemKit
{
    ItemStack getSensorCard(final ItemStack p0, final EntityPlayer p1, final World p2, final BlockPos p3, final EnumFacing p4);
}
