// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftbquests.quest.QuestData;
import com.feed_the_beast.ftbquests.quest.reward.Reward;
import com.feed_the_beast.ftblib.lib.client.ClientUtils;
import com.feed_the_beast.ftbquests.gui.tree.GuiQuestTree;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import java.util.UUID;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageClaimRewardResponse extends MessageToClient
{
    private short team;
    private UUID player;
    private int id;
    
    public MessageClaimRewardResponse() {
    }
    
    public MessageClaimRewardResponse(final short t, final UUID p, final int i) {
        this.team = t;
        this.player = p;
        this.id = i;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsNetHandler.GENERAL;
    }
    
    public void writeData(final DataOut data) {
        data.writeShort((int)this.team);
        data.writeUUID(this.player);
        data.writeInt(this.id);
    }
    
    public void readData(final DataIn data) {
        this.team = data.readShort();
        this.player = data.readUUID();
        this.id = data.readInt();
    }
    
    @SideOnly(Side.CLIENT)
    public void onMessage() {
        if (ClientQuestFile.exists()) {
            final Reward reward = ClientQuestFile.INSTANCE.getReward(this.id);
            if (reward == null) {
                return;
            }
            final QuestData data = ClientQuestFile.INSTANCE.getData(this.team);
            if (data == null) {
                return;
            }
            data.setRewardClaimed(this.player, reward);
            reward.quest.checkRepeatableQuests(data, this.player);
            if (data == ClientQuestFile.INSTANCE.self) {
                final GuiQuestTree treeGui = (GuiQuestTree)ClientUtils.getCurrentGuiAs((Class)GuiQuestTree.class);
                if (treeGui != null) {
                    treeGui.viewQuestPanel.refreshWidgets();
                    treeGui.otherButtonsTopPanel.refreshWidgets();
                }
            }
        }
    }
}
