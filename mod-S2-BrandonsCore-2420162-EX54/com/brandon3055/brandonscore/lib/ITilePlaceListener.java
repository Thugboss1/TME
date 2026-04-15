// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public interface ITilePlaceListener
{
    void onTilePlaced(final World p0, final BlockPos p1, final EnumFacing p2, final float p3, final float p4, final float p5, final EntityPlayer p6, final ItemStack p7);
}
