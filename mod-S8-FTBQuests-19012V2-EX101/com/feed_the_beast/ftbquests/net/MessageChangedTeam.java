// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import java.util.UUID;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageChangedTeam extends MessageToClient
{
    public UUID player;
    public short team;
    
    public MessageChangedTeam() {
    }
    
    public MessageChangedTeam(final UUID id, final short t) {
        this.player = id;
        this.team = t;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsNetHandler.GENERAL;
    }
    
    public void writeData(final DataOut data) {
        data.writeUUID(this.player);
        data.writeShort((int)this.team);
    }
    
    public void readData(final DataIn data) {
        this.player = data.readUUID();
        this.team = data.readShort();
    }
    
    @SideOnly(Side.CLIENT)
    public void onMessage() {
        if (ClientQuestFile.exists()) {
            if (this.team == 0) {
                ClientQuestFile.INSTANCE.playerTeams.removeShort((Object)this.player);
            }
            else {
                ClientQuestFile.INSTANCE.playerTeams.put((Object)this.player, this.team);
            }
            if (this.player.equals(Minecraft.func_71410_x().field_71439_g.func_110124_au())) {
                ClientQuestFile.INSTANCE.self = ClientQuestFile.INSTANCE.getData(this.team);
            }
        }
    }
}
