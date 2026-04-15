// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events.client;

import net.minecraftforge.fml.common.eventhandler.Cancelable;
import com.feed_the_beast.ftblib.events.FTBLibEvent;

@Cancelable
public class GuideEvent extends FTBLibEvent
{
    private final String path;
    
    private GuideEvent(final String p) {
        this.path = p;
    }
    
    public String getPath() {
        return this.path;
    }
    
    public static class Check extends GuideEvent
    {
        private Check(final String path) {
            super(path, null);
        }
    }
    
    public static class Open extends GuideEvent
    {
        private Open(final String path) {
            super(path, null);
        }
    }
}
