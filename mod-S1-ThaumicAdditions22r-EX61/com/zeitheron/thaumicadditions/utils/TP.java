// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.utils;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;

public class TP
{
    public static double teleport(final EntityPlayer player, final double x, final double y, final double z) {
        final double ox = player.field_70165_t;
        final double oz = player.field_70161_v;
        final float r = 3.0f;
        player.func_70634_a(x, y, z);
        if (player instanceof EntityPlayerMP) {
            ((EntityPlayerMP)player).field_71135_a.func_147364_a(x, y, z, player.field_70177_z, player.field_70125_A);
        }
        return Math.sqrt((ox - x) * (ox - x) + (oz - z) * (oz - z));
    }
}
