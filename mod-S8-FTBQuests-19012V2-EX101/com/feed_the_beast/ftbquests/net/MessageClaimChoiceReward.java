// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net;

import com.feed_the_beast.ftbquests.quest.reward.Reward;
import com.feed_the_beast.ftbquests.quest.loot.WeightedReward;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.util.ServerQuestData;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.data.Universe;
import com.feed_the_beast.ftbquests.quest.reward.ChoiceReward;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.net.MessageToServer;

public class MessageClaimChoiceReward extends MessageToServer
{
    private int id;
    private int index;
    
    public MessageClaimChoiceReward() {
    }
    
    public MessageClaimChoiceReward(final int i, final int idx) {
        this.id = i;
        this.index = idx;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsNetHandler.GENERAL;
    }
    
    public void writeData(final DataOut data) {
        data.writeInt(this.id);
        data.writeVarInt(this.index);
    }
    
    public void readData(final DataIn data) {
        this.id = data.readInt();
        this.index = data.readVarInt();
    }
    
    public void onMessage(final EntityPlayerMP player) {
        final Reward reward = ServerQuestFile.INSTANCE.getReward(this.id);
        if (reward instanceof ChoiceReward) {
            final ChoiceReward r = (ChoiceReward)reward;
            final ServerQuestData teamData = ServerQuestData.get(Universe.get().getPlayer((ICommandSender)player).team);
            if (r.getTable() != null && reward.quest.isComplete(teamData) && this.index >= 0 && this.index < r.getTable().rewards.size()) {
                r.getTable().rewards.get(this.index).reward.claim(player, true);
                teamData.claimReward(player, reward, true);
            }
        }
    }
}
