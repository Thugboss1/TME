// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.reward;

import com.feed_the_beast.ftbquests.events.CustomRewardEvent;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftbquests.quest.Quest;

public class CustomReward extends Reward
{
    public CustomReward(final Quest quest) {
        super(quest);
    }
    
    @Override
    public RewardType getType() {
        return FTBQuestsRewards.CUSTOM;
    }
    
    @Override
    public void claim(final EntityPlayerMP player, final boolean notify) {
        new CustomRewardEvent(this, player, notify).post();
    }
}
