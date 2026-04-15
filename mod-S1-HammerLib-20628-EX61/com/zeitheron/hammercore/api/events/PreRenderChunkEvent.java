// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.events;

import com.zeitheron.hammercore.asm.McHooks;
import net.minecraft.client.renderer.chunk.RenderChunk;
import net.minecraftforge.fml.common.eventhandler.Event;

public class PreRenderChunkEvent extends Event
{
    private final RenderChunk rc;
    
    public PreRenderChunkEvent(final RenderChunk rc) {
        this.rc = rc;
    }
    
    public RenderChunk getRenderChunk() {
        return this.rc;
    }
    
    public static void enable() {
        McHooks.enableFeature(McHooks.EnumMcHook.PRE_RENDER_CHUNK);
    }
}
