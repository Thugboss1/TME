// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.multipart;

import com.zeitheron.hammercore.internal.blocks.multipart.TileMultipart;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public interface IMultipartProvider
{
    MultipartSignature createSignature(final int p0, final ItemStack p1, final EntityPlayer p2, final World p3, final BlockPos p4, final EnumFacing p5, final float p6, final float p7, final float p8);
    
    default boolean canPlaceInto(final TileMultipart multipart, final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        return true;
    }
}
