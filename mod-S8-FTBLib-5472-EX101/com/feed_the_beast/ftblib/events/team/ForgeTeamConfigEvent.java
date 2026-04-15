// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events.team;

import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;

public class ForgeTeamConfigEvent extends ForgeTeamEvent
{
    private final ConfigGroup config;
    
    public ForgeTeamConfigEvent(final ForgeTeam team, final ConfigGroup s) {
        super(team);
        this.config = s;
    }
    
    public ConfigGroup getConfig() {
        return this.config;
    }
}
