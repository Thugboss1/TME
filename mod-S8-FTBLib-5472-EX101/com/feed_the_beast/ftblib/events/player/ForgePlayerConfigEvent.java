// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.events.player;

import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;

public class ForgePlayerConfigEvent extends ForgePlayerEvent
{
    private final ConfigGroup config;
    
    public ForgePlayerConfigEvent(final ForgePlayer player, final ConfigGroup s) {
        super(player);
        this.config = s;
    }
    
    public ConfigGroup getConfig() {
        return this.config;
    }
}
