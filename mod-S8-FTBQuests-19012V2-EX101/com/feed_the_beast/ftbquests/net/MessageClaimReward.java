// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net;

import com.feed_the_beast.ftbquests.quest.reward.Reward;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.util.ServerQuestData;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.data.Universe;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.net.MessageToServer;

public class MessageClaimReward extends MessageToServer
{
    private int id;
    private boolean notify;
    
    public MessageClaimReward() {
    }
    
    public MessageClaimReward(final int i, final boolean n) {
        this.id = i;
        this.notify = n;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsNetHandler.GENERAL;
    }
    
    public void writeData(final DataOut data) {
        data.writeInt(this.id);
        data.writeBoolean(this.notify);
    }
    
    public void readData(final DataIn data) {
        this.id = data.readInt();
        this.notify = data.readBoolean();
    }
    
    public void onMessage(final EntityPlayerMP player) {
        final Reward reward = ServerQuestFile.INSTANCE.getReward(this.id);
        if (reward != null) {
            final ServerQuestData teamData = ServerQuestData.get(Universe.get().getPlayer((ICommandSender)player).team);
            if (reward.quest.isComplete(teamData)) {
                teamData.claimReward(player, reward, this.notify);
            }
        }
    }
}
