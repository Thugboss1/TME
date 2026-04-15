// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.utils;

import net.minecraft.potion.PotionEffect;
import thaumcraft.api.capabilities.IPlayerWarp;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import thaumcraft.common.lib.potions.PotionWarpWard;
import net.minecraft.entity.player.EntityPlayer;

public class ThaumicHelper
{
    public static boolean applyWarpWard(final EntityPlayer player) {
        if (!player.field_70170_p.field_72995_K && !player.func_70644_a(PotionWarpWard.instance)) {
            final int warp = ThaumcraftCapabilities.getWarp(player).get(IPlayerWarp.EnumWarpType.PERMANENT);
            int div = 1;
            if (warp > 0) {
                div = (int)Math.sqrt(warp);
                if (div < 1) {
                    div = 1;
                }
            }
            player.func_70690_d(new PotionEffect(PotionWarpWard.instance, Math.min(32000, 200000 / div), 0, true, true));
            return true;
        }
        return false;
    }
}
