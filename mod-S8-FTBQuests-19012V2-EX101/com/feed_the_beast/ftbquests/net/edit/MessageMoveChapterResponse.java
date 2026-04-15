// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net.edit;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftbquests.quest.Chapter;
import com.feed_the_beast.ftblib.lib.client.ClientUtils;
import com.feed_the_beast.ftbquests.gui.tree.GuiQuestTree;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageMoveChapterResponse extends MessageToClient
{
    private int id;
    private boolean up;
    
    public MessageMoveChapterResponse() {
    }
    
    public MessageMoveChapterResponse(final int i, final boolean u) {
        this.id = i;
        this.up = u;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsEditNetHandler.EDIT;
    }
    
    public void writeData(final DataOut data) {
        data.writeInt(this.id);
        data.writeBoolean(this.up);
    }
    
    public void readData(final DataIn data) {
        this.id = data.readInt();
        this.up = data.readBoolean();
    }
    
    @SideOnly(Side.CLIENT)
    public void onMessage() {
        if (ClientQuestFile.INSTANCE != null) {
            final Chapter chapter = ClientQuestFile.INSTANCE.getChapter(this.id);
            if (chapter != null) {
                final int index = ClientQuestFile.INSTANCE.chapters.indexOf(chapter);
                if (index != -1 && this.up) {
                    if (index <= 0) {
                        return;
                    }
                }
                else if (index >= ClientQuestFile.INSTANCE.chapters.size() - 1) {
                    return;
                }
                ClientQuestFile.INSTANCE.chapters.remove(index);
                ClientQuestFile.INSTANCE.chapters.add(this.up ? (index - 1) : (index + 1), chapter);
                ClientQuestFile.INSTANCE.refreshIDMap();
                final GuiQuestTree gui = (GuiQuestTree)ClientUtils.getCurrentGuiAs((Class)GuiQuestTree.class);
                if (gui != null) {
                    gui.chapterPanel.refreshWidgets();
                    gui.chapterPanel.alignWidgets();
                }
            }
        }
    }
}
