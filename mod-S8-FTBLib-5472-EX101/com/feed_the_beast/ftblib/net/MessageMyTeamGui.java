// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.net;

import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.data.Universe;
import com.feed_the_beast.ftblib.lib.data.FTBLibAPI;
import com.feed_the_beast.ftblib.FTBLibGameRules;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.net.MessageToServer;

public class MessageMyTeamGui extends MessageToServer
{
    @Override
    public NetworkWrapper getWrapper() {
        return FTBLibNetHandler.MY_TEAM;
    }
    
    @Override
    public void onMessage(final EntityPlayerMP player) {
        if (!FTBLibGameRules.canCreateTeam(player.field_70170_p) && !FTBLibGameRules.canJoinTeam(player.field_70170_p)) {
            FTBLibAPI.sendCloseGuiPacket(player);
        }
        else {
            final ForgePlayer p = Universe.get().getPlayer((ICommandSender)player);
            (p.hasTeam() ? new MessageMyTeamGuiResponse(p) : new MessageSelectTeamGui(p, FTBLibGameRules.canCreateTeam(player.field_70170_p))).sendTo(player);
        }
    }
}
