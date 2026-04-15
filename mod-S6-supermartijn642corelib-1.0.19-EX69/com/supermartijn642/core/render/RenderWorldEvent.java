// 
// Decompiled by Procyon v0.6.0
// 

package com.supermartijn642.core.render;

import net.minecraftforge.fml.common.eventhandler.Event;

public class RenderWorldEvent extends Event
{
    private final float partialTicks;
    
    public RenderWorldEvent(final float partialTicks) {
        this.partialTicks = partialTicks;
    }
    
    public float getPartialTicks() {
        return this.partialTicks;
    }
}
