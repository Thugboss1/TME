// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary.server.event;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.Event;

public class SurvivalTabClickEvent extends Event
{
    private String label;
    private EntityPlayer player;
    
    public SurvivalTabClickEvent(final String label, final EntityPlayer player) {
        this.label = label;
        this.player = player;
    }
    
    public String getLabel() {
        return this.label;
    }
    
    public EntityPlayer getPlayer() {
        return this.player;
    }
}
