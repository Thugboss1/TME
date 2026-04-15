// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net;

import java.util.Iterator;
import com.feed_the_beast.ftbquests.quest.reward.Reward;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftbquests.quest.Chapter;
import com.feed_the_beast.ftbquests.quest.ServerQuestFile;
import com.feed_the_beast.ftbquests.util.ServerQuestData;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.data.Universe;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.net.MessageToServer;

public class MessageClaimAllRewards extends MessageToServer
{
    public NetworkWrapper getWrapper() {
        return FTBQuestsNetHandler.GENERAL;
    }
    
    public void writeData(final DataOut data) {
    }
    
    public void readData(final DataIn data) {
    }
    
    public void onMessage(final EntityPlayerMP player) {
        final ServerQuestData teamData = ServerQuestData.get(Universe.get().getPlayer((ICommandSender)player).team);
        for (final Chapter chapter : ServerQuestFile.INSTANCE.chapters) {
            for (final Quest quest : chapter.quests) {
                if (quest.isComplete(teamData)) {
                    for (final Reward reward : quest.rewards) {
                        if (!reward.getExcludeFromClaimAll()) {
                            teamData.claimReward(player, reward, true);
                        }
                    }
                }
            }
        }
    }
}
