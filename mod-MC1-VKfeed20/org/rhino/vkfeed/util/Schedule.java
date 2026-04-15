// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.vkfeed.util;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.rhino.vkfeed.event.EventHandlerManager;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public abstract class Schedule implements Runnable
{
    public Schedule() {
        EventHandlerManager.registerEventHandler(this);
    }
    
    @SubscribeEvent
    public void onTick(final TickEvent.ClientTickEvent event) {
        this.run();
        EventHandlerManager.unregisterEventHandler(this);
    }
}
