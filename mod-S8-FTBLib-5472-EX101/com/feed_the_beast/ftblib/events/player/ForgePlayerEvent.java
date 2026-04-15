// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events.player;

import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import com.feed_the_beast.ftblib.events.team.ForgeTeamEvent;

public abstract class ForgePlayerEvent extends ForgeTeamEvent
{
    private final ForgePlayer player;
    
    public ForgePlayerEvent(final ForgePlayer p) {
        super(p.team);
        this.player = p;
    }
    
    public ForgePlayer getPlayer() {
        return this.player;
    }
}
