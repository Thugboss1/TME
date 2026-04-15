// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.event;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.event.entity.player.PlayerEvent;

public class PlayerLoadReadyEvent extends PlayerEvent
{
    public final EntityPlayerMP playerMP;
    
    public PlayerLoadReadyEvent(final EntityPlayerMP player) {
        super((EntityPlayer)player);
        this.playerMP = player;
    }
}
