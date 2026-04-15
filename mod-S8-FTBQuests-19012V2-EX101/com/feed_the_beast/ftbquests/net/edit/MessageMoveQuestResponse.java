// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net.edit;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftbquests.quest.Quest;
import com.feed_the_beast.ftblib.lib.client.ClientUtils;
import com.feed_the_beast.ftbquests.gui.tree.GuiQuestTree;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageMoveQuestResponse extends MessageToClient
{
    private int id;
    private int chapter;
    private double x;
    private double y;
    
    public MessageMoveQuestResponse() {
    }
    
    public MessageMoveQuestResponse(final int i, final int c, final double _x, final double _y) {
        this.id = i;
        this.chapter = c;
        this.x = _x;
        this.y = _y;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsEditNetHandler.EDIT;
    }
    
    public void writeData(final DataOut data) {
        data.writeInt(this.id);
        data.writeInt(this.chapter);
        data.writeDouble(this.x);
        data.writeDouble(this.y);
    }
    
    public void readData(final DataIn data) {
        this.id = data.readInt();
        this.chapter = data.readInt();
        this.x = data.readDouble();
        this.y = data.readDouble();
    }
    
    @SideOnly(Side.CLIENT)
    public void onMessage() {
        if (ClientQuestFile.INSTANCE != null) {
            final Quest quest = ClientQuestFile.INSTANCE.getQuest(this.id);
            if (quest != null) {
                quest.moved(this.x, this.y, this.chapter);
                final GuiQuestTree gui = (GuiQuestTree)ClientUtils.getCurrentGuiAs((Class)GuiQuestTree.class);
                if (gui != null) {
                    final double sx = gui.questPanel.centerQuestX;
                    final double sy = gui.questPanel.centerQuestY;
                    gui.questPanel.refreshWidgets();
                    gui.questPanel.scrollTo(sx, sy);
                }
            }
        }
    }
}
