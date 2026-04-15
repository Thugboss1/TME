// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.events;

import com.zeitheron.hammercore.asm.McHooks;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.Event;

@SideOnly(Side.CLIENT)
public class DisableLightingEvent extends Event
{
    public static final DisableLightingEvent INSTANCE;
    
    private DisableLightingEvent() {
    }
    
    public boolean isCancelable() {
        return false;
    }
    
    public static void enable() {
        McHooks.enableFeature(McHooks.EnumMcHook.DISABLE_LIGHTING);
    }
    
    static {
        INSTANCE = new DisableLightingEvent();
    }
}
