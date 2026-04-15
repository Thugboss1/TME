// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events.team;

import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;

public class ForgeTeamConfigSavedEvent extends ForgeTeamEvent
{
    private final ConfigGroup config;
    private final ICommandSender sender;
    
    public ForgeTeamConfigSavedEvent(final ForgeTeam team, final ConfigGroup s, final ICommandSender ics) {
        super(team);
        this.config = s;
        this.sender = ics;
    }
    
    public ConfigGroup getConfig() {
        return this.config;
    }
    
    public ICommandSender getSender() {
        return this.sender;
    }
}
