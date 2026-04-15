// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib;

import com.feed_the_beast.ftblib.FTBLib;
import com.feed_the_beast.ftblib.FTBLibConfig;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.Event;

public class EventBase extends Event
{
    private boolean canPost;
    
    public EventBase() {
        this.canPost = true;
    }
    
    public boolean post() {
        if (this.canPost) {
            this.canPost = false;
            final boolean b = MinecraftForge.EVENT_BUS.post((Event)this);
            if (FTBLibConfig.debugging.log_events) {
                FTBLib.LOGGER.info("Event " + this.getClass().getName() + " fired, cancelled: " + b);
            }
            return b;
        }
        return false;
    }
}
