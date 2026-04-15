// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftbquests.quest.QuestObject;
import net.minecraft.client.gui.toasts.IToast;
import com.feed_the_beast.ftbquests.gui.ToastQuestObject;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageDisplayCompletionToast extends MessageToClient
{
    public int id;
    
    public MessageDisplayCompletionToast() {
    }
    
    public MessageDisplayCompletionToast(final int i) {
        this.id = i;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsNetHandler.GENERAL;
    }
    
    public void writeData(final DataOut data) {
        data.writeInt(this.id);
    }
    
    public void readData(final DataIn data) {
        this.id = data.readInt();
    }
    
    @SideOnly(Side.CLIENT)
    public void onMessage() {
        if (ClientQuestFile.exists()) {
            final QuestObject object = ClientQuestFile.INSTANCE.get(this.id);
            if (object != null) {
                Minecraft.func_71410_x().func_193033_an().func_192988_a((IToast)new ToastQuestObject(object));
            }
            ClientQuestFile.INSTANCE.questTreeGui.questPanel.refreshWidgets();
            ClientQuestFile.INSTANCE.questTreeGui.chapterPanel.refreshWidgets();
            ClientQuestFile.INSTANCE.questTreeGui.viewQuestPanel.refreshWidgets();
        }
    }
}
