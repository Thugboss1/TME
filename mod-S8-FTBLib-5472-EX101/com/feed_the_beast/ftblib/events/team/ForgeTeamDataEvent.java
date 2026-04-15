// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events.team;

import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import com.feed_the_beast.ftblib.lib.data.NBTDataStorage;
import java.util.function.Consumer;

public class ForgeTeamDataEvent extends ForgeTeamEvent
{
    private final Consumer<NBTDataStorage.Data> callback;
    
    public ForgeTeamDataEvent(final ForgeTeam team, final Consumer<NBTDataStorage.Data> c) {
        super(team);
        this.callback = c;
    }
    
    public void register(final NBTDataStorage.Data data) {
        this.callback.accept(data);
    }
}
