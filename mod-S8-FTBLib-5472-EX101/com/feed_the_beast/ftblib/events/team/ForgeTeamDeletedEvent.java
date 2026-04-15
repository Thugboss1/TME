// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events.team;

import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import java.io.File;

public class ForgeTeamDeletedEvent extends ForgeTeamEvent
{
    private final File folder;
    
    public ForgeTeamDeletedEvent(final ForgeTeam team, final File f) {
        super(team);
        this.folder = f;
    }
    
    public File getDataFolder() {
        return this.folder;
    }
}
