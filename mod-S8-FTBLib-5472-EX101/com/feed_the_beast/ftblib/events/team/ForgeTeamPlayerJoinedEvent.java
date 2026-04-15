// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events.team;

import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import com.feed_the_beast.ftblib.events.player.ForgePlayerEvent;

public class ForgeTeamPlayerJoinedEvent extends ForgePlayerEvent
{
    private Runnable displayGui;
    
    public ForgeTeamPlayerJoinedEvent(final ForgePlayer player) {
        super(player);
    }
    
    public void setDisplayGui(final Runnable gui) {
        this.displayGui = gui;
    }
    
    @Nullable
    public Runnable getDisplayGui() {
        return this.displayGui;
    }
}
