// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.power.player;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;

public interface IPlayerPowerCreator
{
    PlayerPower createPower(final EntityPlayer p0, final ItemStack p1);
    
    default boolean shouldOverride(final PlayerPower playerPower, final EntityPlayer player, final ItemStack stack, final boolean isSelected) {
        return false;
    }
}
