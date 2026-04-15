// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.integration.kubejs;

import com.feed_the_beast.ftbquests.quest.reward.CustomReward;
import net.minecraft.entity.Entity;
import dev.latvian.kubejs.entity.EntityJS;
import com.feed_the_beast.ftbquests.events.CustomRewardEvent;
import dev.latvian.kubejs.player.PlayerEventJS;

public class CustomRewardEventJS extends PlayerEventJS
{
    public final transient CustomRewardEvent event;
    
    public CustomRewardEventJS(final CustomRewardEvent e) {
        this.event = e;
    }
    
    public boolean canCancel() {
        return true;
    }
    
    public EntityJS getEntity() {
        return this.entityOf((Entity)this.event.getPlayer());
    }
    
    public CustomReward getReward() {
        return this.event.getReward();
    }
    
    public boolean getNotify() {
        return this.event.getNotify();
    }
}
