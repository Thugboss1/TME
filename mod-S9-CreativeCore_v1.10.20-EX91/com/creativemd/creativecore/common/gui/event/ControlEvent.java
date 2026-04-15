// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.event;

import com.creativemd.creativecore.common.gui.CoreControl;
import com.n247s.api.eventapi.eventsystem.EventType;

public abstract class ControlEvent extends EventType
{
    public CoreControl source;
    
    public ControlEvent(final CoreControl source) {
        this.source = source;
    }
}
