// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events;

import com.feed_the_beast.ftblib.client.SidebarButton;

public class SidebarButtonCreatedEvent extends FTBLibEvent
{
    private final SidebarButton button;
    
    public SidebarButtonCreatedEvent(final SidebarButton b) {
        this.button = b;
    }
    
    public SidebarButton getButton() {
        return this.button;
    }
}
