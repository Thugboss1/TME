// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events.team;

import com.feed_the_beast.ftblib.lib.data.ForgeTeam;

public class ForgeTeamChangedEvent extends ForgeTeamEvent
{
    private final ForgeTeam oldTeam;
    
    public ForgeTeamChangedEvent(final ForgeTeam team, final ForgeTeam o) {
        super(team);
        this.oldTeam = o;
    }
    
    public ForgeTeam getOldTeam() {
        return this.oldTeam;
    }
}
