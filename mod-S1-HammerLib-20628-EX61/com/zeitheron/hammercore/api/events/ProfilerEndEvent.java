// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.events;

import com.zeitheron.hammercore.asm.McHooks;
import net.minecraftforge.fml.common.eventhandler.Event;

public class ProfilerEndEvent extends Event
{
    public static final ProfilerEndEvent INSTANCE;
    
    private ProfilerEndEvent() {
    }
    
    public boolean isCancelable() {
        return false;
    }
    
    public static void enable() {
        McHooks.enableFeature(McHooks.EnumMcHook.PROFILER_END);
    }
    
    static {
        INSTANCE = new ProfilerEndEvent();
    }
}
