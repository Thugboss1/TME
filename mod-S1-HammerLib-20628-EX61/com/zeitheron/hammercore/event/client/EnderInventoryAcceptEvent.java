// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.event.client;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.event.entity.player.PlayerEvent;

@SideOnly(Side.CLIENT)
public class EnderInventoryAcceptEvent extends PlayerEvent
{
    public EnderInventoryAcceptEvent(final EntityPlayer player) {
        super(player);
    }
}
