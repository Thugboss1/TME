// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.events;

import com.zeitheron.hammercore.asm.McHooks;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.fml.common.eventhandler.Event;

@SideOnly(Side.CLIENT)
public class RenderTileEntityEvent extends Event
{
    private final TileEntity e;
    
    public RenderTileEntityEvent(final TileEntity e) {
        this.e = e;
    }
    
    public TileEntity getTile() {
        return this.e;
    }
    
    public boolean isCancelable() {
        return false;
    }
    
    public static void enable() {
        McHooks.enableFeature(McHooks.EnumMcHook.RENDER_TILE_ENTITY);
    }
}
