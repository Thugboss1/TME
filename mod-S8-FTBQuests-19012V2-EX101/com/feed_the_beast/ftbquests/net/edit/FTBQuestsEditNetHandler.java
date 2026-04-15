// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net.edit;

import com.feed_the_beast.ftblib.lib.net.MessageToClient;
import com.feed_the_beast.ftblib.lib.net.MessageToServer;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;

public class FTBQuestsEditNetHandler
{
    static final NetworkWrapper EDIT;
    
    public static void init() {
        FTBQuestsEditNetHandler.EDIT.register((MessageToServer)new MessageChangeProgress());
        FTBQuestsEditNetHandler.EDIT.register((MessageToClient)new MessageChangeProgressResponse());
        FTBQuestsEditNetHandler.EDIT.register((MessageToServer)new MessageCreateObject());
        FTBQuestsEditNetHandler.EDIT.register((MessageToClient)new MessageCreateObjectResponse());
        FTBQuestsEditNetHandler.EDIT.register((MessageToServer)new MessageCreateTaskAt());
        FTBQuestsEditNetHandler.EDIT.register((MessageToServer)new MessageDeleteObject());
        FTBQuestsEditNetHandler.EDIT.register((MessageToClient)new MessageDeleteObjectResponse());
        FTBQuestsEditNetHandler.EDIT.register((MessageToServer)new MessageEditObject());
        FTBQuestsEditNetHandler.EDIT.register((MessageToClient)new MessageEditObjectResponse());
        FTBQuestsEditNetHandler.EDIT.register((MessageToServer)new MessageMoveChapter());
        FTBQuestsEditNetHandler.EDIT.register((MessageToClient)new MessageMoveChapterResponse());
        FTBQuestsEditNetHandler.EDIT.register((MessageToServer)new MessageMoveQuest());
        FTBQuestsEditNetHandler.EDIT.register((MessageToClient)new MessageMoveQuestResponse());
    }
    
    static {
        EDIT = NetworkWrapper.newWrapper("ftbquests_edit");
    }
}
