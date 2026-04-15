// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.net;

import java.util.UUID;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.client.teamsgui.GuiTransferOwnership;
import com.feed_the_beast.ftblib.client.teamsgui.GuiManageEnemies;
import com.feed_the_beast.ftblib.client.teamsgui.GuiManageModerators;
import com.feed_the_beast.ftblib.client.teamsgui.GuiManageAllies;
import com.feed_the_beast.ftblib.client.teamsgui.GuiManageMembers;
import com.feed_the_beast.ftblib.lib.data.FTBLibTeamGuiActions;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import java.util.Iterator;
import java.util.ArrayList;
import com.feed_the_beast.ftblib.lib.EnumTeamStatus;
import java.util.function.Predicate;
import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import java.util.Collection;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageMyTeamPlayerList extends MessageToClient
{
    private ResourceLocation id;
    private Collection<Entry> entries;
    
    public MessageMyTeamPlayerList() {
    }
    
    public MessageMyTeamPlayerList(final ResourceLocation _id, final ForgePlayer player, final Predicate<EnumTeamStatus> predicate) {
        this.id = _id;
        this.entries = new ArrayList<Entry>();
        for (final ForgePlayer p : player.team.universe.getPlayers()) {
            if (p != player) {
                final EnumTeamStatus status = player.team.getHighestStatus(p);
                if (status == EnumTeamStatus.OWNER || !predicate.test(status)) {
                    continue;
                }
                this.entries.add(new Entry(p, status, player.team.isRequestingInvite(p)));
            }
        }
    }
    
    @Override
    public NetworkWrapper getWrapper() {
        return FTBLibNetHandler.MY_TEAM;
    }
    
    @Override
    public void writeData(final DataOut data) {
        data.writeResourceLocation(this.id);
        data.writeCollection(this.entries, Entry.SERIALIZER);
    }
    
    @Override
    public void readData(final DataIn data) {
        this.id = data.readResourceLocation();
        this.entries = data.readCollection(Entry.DESERIALIZER);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onMessage() {
        if (this.id.equals((Object)FTBLibTeamGuiActions.MEMBERS.getId())) {
            new GuiManageMembers(this.entries).openGui();
        }
        else if (this.id.equals((Object)FTBLibTeamGuiActions.ALLIES.getId())) {
            new GuiManageAllies(this.entries).openGui();
        }
        else if (this.id.equals((Object)FTBLibTeamGuiActions.MODERATORS.getId())) {
            new GuiManageModerators(this.entries).openGui();
        }
        else if (this.id.equals((Object)FTBLibTeamGuiActions.ENEMIES.getId())) {
            new GuiManageEnemies(this.entries).openGui();
        }
        else if (this.id.equals((Object)FTBLibTeamGuiActions.TRANSFER_OWNERSHIP.getId())) {
            new GuiTransferOwnership(this.entries).openGui();
        }
    }
    
    public static class Entry implements Comparable<Entry>
    {
        private static final DataOut.Serializer<Entry> SERIALIZER;
        private static final DataIn.Deserializer<Entry> DESERIALIZER;
        public final UUID uuid;
        public final String name;
        public EnumTeamStatus status;
        public boolean requestingInvite;
        
        private Entry(final DataIn data) {
            this.uuid = data.readUUID();
            this.name = data.readString();
            this.status = EnumTeamStatus.NAME_MAP.read(data);
            this.requestingInvite = data.readBoolean();
        }
        
        public Entry(final ForgePlayer player, final EnumTeamStatus s, final boolean i) {
            this.uuid = player.getId();
            this.name = player.getDisplayNameString();
            this.status = s;
            this.requestingInvite = i;
        }
        
        private void writeData(final DataOut data) {
            data.writeUUID(this.uuid);
            data.writeString(this.name);
            EnumTeamStatus.NAME_MAP.write(data, this.status);
            data.writeBoolean(this.requestingInvite);
        }
        
        public int getSortIndex() {
            return this.requestingInvite ? 1000 : Math.max(this.status.getStatus(), (this.status == EnumTeamStatus.ENEMY) ? 1 : 0);
        }
        
        @Override
        public int compareTo(final Entry o) {
            final int o1s = this.getSortIndex();
            final int o2s = o.getSortIndex();
            return (o1s == o2s) ? this.name.compareToIgnoreCase(o.name) : (o2s - o1s);
        }
        
        static {
            SERIALIZER = ((data, object) -> object.writeData(data));
            DESERIALIZER = Entry::new;
        }
    }
}
