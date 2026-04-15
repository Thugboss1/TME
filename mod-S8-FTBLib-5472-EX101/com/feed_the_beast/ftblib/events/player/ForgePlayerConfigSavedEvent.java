// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events.player;

import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;

public class ForgePlayerConfigSavedEvent extends ForgePlayerEvent
{
    private final ConfigGroup config;
    private final ICommandSender sender;
    
    public ForgePlayerConfigSavedEvent(final ForgePlayer player, final ConfigGroup s, final ICommandSender ics) {
        super(player);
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
