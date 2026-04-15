// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events.team;

import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import com.feed_the_beast.ftblib.lib.data.ForgePlayer;

public class ForgeTeamOwnerChangedEvent extends ForgeTeamEvent
{
    private final ForgePlayer oldOwner;
    
    public ForgeTeamOwnerChangedEvent(final ForgeTeam team, @Nullable final ForgePlayer o0) {
        super(team);
        this.oldOwner = o0;
    }
    
    @Nullable
    public ForgePlayer getOldOwner() {
        return this.oldOwner;
    }
}
