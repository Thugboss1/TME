// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.net;

import com.feed_the_beast.ftblib.lib.net.MessageToServer;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;

public class FTBLibNetHandler
{
    static final NetworkWrapper GENERAL;
    static final NetworkWrapper EDIT_CONFIG;
    static final NetworkWrapper MY_TEAM;
    
    public static void init() {
        FTBLibNetHandler.GENERAL.register(new MessageSyncData());
        FTBLibNetHandler.GENERAL.registerBlank();
        FTBLibNetHandler.GENERAL.register(new MessageCloseGui());
        FTBLibNetHandler.GENERAL.register(new MessageAdminPanelGui());
        FTBLibNetHandler.GENERAL.register(new MessageAdminPanelGuiResponse());
        FTBLibNetHandler.GENERAL.register(new MessageAdminPanelAction());
        FTBLibNetHandler.EDIT_CONFIG.register(new MessageEditConfig());
        FTBLibNetHandler.EDIT_CONFIG.register(new MessageEditConfigResponse());
        FTBLibNetHandler.MY_TEAM.register(new MessageSelectTeamGui());
        FTBLibNetHandler.MY_TEAM.register(new MessageMyTeamGui());
        FTBLibNetHandler.MY_TEAM.register(new MessageMyTeamGuiResponse());
        FTBLibNetHandler.MY_TEAM.register(new MessageMyTeamAction());
        FTBLibNetHandler.MY_TEAM.register(new MessageMyTeamPlayerList());
    }
    
    static {
        GENERAL = NetworkWrapper.newWrapper("ftblib");
        EDIT_CONFIG = NetworkWrapper.newWrapper("ftblib_edit_config");
        MY_TEAM = NetworkWrapper.newWrapper("ftblib_my_team");
    }
}
