// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.ctgui.api.events;

import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.Event;

public class CTGUIEvent extends Event
{
    private final EntityPlayer player;
    private final World world;
    private final String guiName;
    
    public CTGUIEvent(final EntityPlayer player, final World world, final String guiName) {
        this.player = player;
        this.world = world;
        this.guiName = guiName;
    }
    
    public EntityPlayer getPlayer() {
        return this.player;
    }
    
    public World getWorld() {
        return this.world;
    }
    
    public String getGuiName() {
        return this.guiName;
    }
}
