// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events.team;

import java.util.Objects;
import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import com.feed_the_beast.ftblib.events.universe.UniverseEvent;

public class ForgeTeamEvent extends UniverseEvent
{
    private final ForgeTeam team;
    
    public ForgeTeamEvent(final ForgeTeam t) {
        super(t.universe);
        this.team = Objects.requireNonNull(t, "Null ForgeTeam in ForgeTeamEvent!");
    }
    
    public ForgeTeam getTeam() {
        return this.team;
    }
}
