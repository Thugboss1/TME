// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.gui;

import com.feed_the_beast.ftblib.lib.client.ClientUtils;

public interface IRewardListenerGui
{
    void rewardReceived(final RewardKey p0, final int p1);
    
    default boolean add(final RewardKey key, final int count) {
        final IRewardListenerGui gui = (IRewardListenerGui)ClientUtils.getCurrentGuiAs((Class)IRewardListenerGui.class);
        if (gui != null) {
            gui.rewardReceived(key, count);
            return true;
        }
        return false;
    }
}
