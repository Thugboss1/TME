// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.events;

import com.zeitheron.hammercore.asm.McHooks;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.Event;

@SideOnly(Side.CLIENT)
public class RenderEntityEvent extends Event
{
    private final Entity e;
    
    public RenderEntityEvent(final Entity e) {
        this.e = e;
    }
    
    public Entity getEntity() {
        return this.e;
    }
    
    public boolean isCancelable() {
        return false;
    }
    
    public static void enable() {
        McHooks.enableFeature(McHooks.EnumMcHook.RENDER_ENTITY);
    }
}
