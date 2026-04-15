// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.asm;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.player.PlayerEvent;

@Event.HasResult
public class PlayerFlightCheckEvent extends PlayerEvent
{
    public PlayerFlightCheckEvent(final EntityPlayer player) {
        super(player);
    }
}
