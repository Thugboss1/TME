// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.events;

import com.zeitheron.hammercore.asm.McHooks;

public class ProfilerEndStartEvent extends ProfilerStartEvent
{
    public ProfilerEndStartEvent(final String section) {
        super(section);
    }
    
    public static void enable() {
        McHooks.enableFeature(McHooks.EnumMcHook.PROFILER_END_START);
    }
}
