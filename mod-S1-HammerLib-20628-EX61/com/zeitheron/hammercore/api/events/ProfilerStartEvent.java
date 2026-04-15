// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.events;

import com.zeitheron.hammercore.asm.McHooks;
import net.minecraftforge.fml.common.eventhandler.Event;

public class ProfilerStartEvent extends Event
{
    private final String section;
    
    public ProfilerStartEvent(final String section) {
        this.section = section;
    }
    
    public String getSection() {
        return this.section;
    }
    
    public boolean isCancelable() {
        return false;
    }
    
    public static void enable() {
        McHooks.enableFeature(McHooks.EnumMcHook.PROFILER_START);
    }
}
