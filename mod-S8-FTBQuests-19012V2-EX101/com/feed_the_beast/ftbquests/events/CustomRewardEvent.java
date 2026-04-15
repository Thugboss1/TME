// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.events;

import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.quest.reward.CustomReward;
import net.minecraftforge.fml.common.eventhandler.Cancelable;

@Cancelable
public class CustomRewardEvent extends FTBQuestsEvent
{
    private final CustomReward reward;
    private final EntityPlayerMP player;
    private final boolean notify;
    
    public CustomRewardEvent(final CustomReward r, final EntityPlayerMP p, final boolean n) {
        this.reward = r;
        this.player = p;
        this.notify = n;
    }
    
    public CustomReward getReward() {
        return this.reward;
    }
    
    public EntityPlayerMP getPlayer() {
        return this.player;
    }
    
    public boolean getNotify() {
        return this.notify;
    }
}
