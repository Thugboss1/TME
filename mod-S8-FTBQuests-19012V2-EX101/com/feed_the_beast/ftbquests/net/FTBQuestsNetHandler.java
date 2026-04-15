// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net;

import com.feed_the_beast.ftbquests.net.edit.FTBQuestsEditNetHandler;
import com.feed_the_beast.ftblib.lib.net.MessageToServer;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;

public class FTBQuestsNetHandler
{
    static final NetworkWrapper GENERAL;
    
    public static void init() {
        FTBQuestsNetHandler.GENERAL.register((MessageToClient)new MessageSyncQuests());
        FTBQuestsNetHandler.GENERAL.register((MessageToClient)new MessageUpdateTaskProgress());
        FTBQuestsNetHandler.GENERAL.register((MessageToServer)new MessageSubmitTask());
        FTBQuestsNetHandler.GENERAL.register((MessageToServer)new MessageClaimReward());
        FTBQuestsNetHandler.GENERAL.register((MessageToClient)new MessageClaimRewardResponse());
        FTBQuestsNetHandler.GENERAL.register((MessageToClient)new MessageSyncEditingMode());
        FTBQuestsNetHandler.GENERAL.register((MessageToServer)new MessageGetEmergencyItems());
        FTBQuestsNetHandler.GENERAL.register((MessageToClient)new MessageCreateTeamData());
        FTBQuestsNetHandler.GENERAL.register((MessageToClient)new MessageDeleteTeamData());
        FTBQuestsNetHandler.GENERAL.register((MessageToClient)new MessageChangedTeam());
        FTBQuestsNetHandler.GENERAL.register((MessageToServer)new MessageClaimAllRewards());
        FTBQuestsNetHandler.GENERAL.register((MessageToServer)new MessageClaimChoiceReward());
        FTBQuestsNetHandler.GENERAL.register((MessageToClient)new MessageDisplayCompletionToast());
        FTBQuestsNetHandler.GENERAL.register((MessageToClient)new MessageDisplayRewardToast());
        FTBQuestsNetHandler.GENERAL.register((MessageToClient)new MessageDisplayItemRewardToast());
        FTBQuestsNetHandler.GENERAL.register((MessageToServer)new MessageTogglePinned());
        FTBQuestsNetHandler.GENERAL.register((MessageToClient)new MessageTogglePinnedResponse());
        FTBQuestsNetHandler.GENERAL.register((MessageToServer)new MessageSetCustomIcon());
        FTBQuestsNetHandler.GENERAL.register((MessageToClient)new MessageOpenQuestBook());
        FTBQuestsEditNetHandler.init();
    }
    
    static {
        GENERAL = NetworkWrapper.newWrapper("ftbquests");
    }
}
