// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.net;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.client.teamsgui.GuiSelectTeam;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import com.feed_the_beast.ftblib.lib.data.Universe;
import java.util.ArrayList;
import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import com.feed_the_beast.ftblib.client.teamsgui.PublicTeamData;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageSelectTeamGui extends MessageToClient
{
    private Collection<PublicTeamData> teams;
    private boolean canCreate;
    
    public MessageSelectTeamGui() {
    }
    
    public MessageSelectTeamGui(final ForgePlayer player, final boolean c) {
        this.teams = new ArrayList<PublicTeamData>();
        for (final ForgeTeam team : Universe.get().getTeams()) {
            PublicTeamData.Type type = PublicTeamData.Type.NEEDS_INVITE;
            if (team.isEnemy(player)) {
                type = PublicTeamData.Type.ENEMY;
            }
            else if (team.isInvited(player)) {
                type = PublicTeamData.Type.CAN_JOIN;
            }
            else if (team.isRequestingInvite(player)) {
                type = PublicTeamData.Type.REQUESTING_INVITE;
            }
            this.teams.add(new PublicTeamData(team, type));
        }
        this.canCreate = c;
    }
    
    @Override
    public NetworkWrapper getWrapper() {
        return FTBLibNetHandler.MY_TEAM;
    }
    
    @Override
    public void writeData(final DataOut data) {
        data.writeCollection(this.teams, PublicTeamData.SERIALIZER);
        data.writeBoolean(this.canCreate);
    }
    
    @Override
    public void readData(final DataIn data) {
        this.teams = data.readCollection(null, PublicTeamData.DESERIALIZER);
        this.canCreate = data.readBoolean();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onMessage() {
        new GuiSelectTeam(this.teams, this.canCreate).openGui();
    }
}
