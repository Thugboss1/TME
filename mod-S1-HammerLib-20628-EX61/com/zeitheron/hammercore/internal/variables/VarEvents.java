// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.internal.variables;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import com.zeitheron.hammercore.annotations.MCFBus;

@MCFBus
public class VarEvents
{
    @SubscribeEvent
    public void serverTick(final TickEvent.ServerTickEvent evt) {
        VariableManager.updateManager();
    }
    
    @SubscribeEvent
    public void playerJoin(final PlayerEvent.PlayerLoggedInEvent evt) {
        if (evt.player instanceof EntityPlayerMP) {
            VariableManager.sendVarsTo((EntityPlayerMP)evt.player);
        }
    }
}
