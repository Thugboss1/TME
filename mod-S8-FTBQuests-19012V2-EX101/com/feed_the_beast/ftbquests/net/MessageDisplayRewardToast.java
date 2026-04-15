// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.net;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.toasts.IToast;
import com.feed_the_beast.ftbquests.gui.RewardToast;
import net.minecraft.client.Minecraft;
import com.feed_the_beast.ftbquests.gui.IRewardListenerGui;
import com.feed_the_beast.ftbquests.gui.RewardKey;
import com.feed_the_beast.ftbquests.client.ClientQuestFile;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageDisplayRewardToast extends MessageToClient
{
    private int id;
    private ITextComponent text;
    private Icon icon;
    
    public MessageDisplayRewardToast() {
    }
    
    public MessageDisplayRewardToast(final int _id, final ITextComponent t, final Icon i) {
        this.id = _id;
        this.text = t;
        this.icon = i;
    }
    
    public NetworkWrapper getWrapper() {
        return FTBQuestsNetHandler.GENERAL;
    }
    
    public void writeData(final DataOut data) {
        data.writeInt(this.id);
        data.writeTextComponent(this.text);
        data.writeIcon(this.icon);
    }
    
    public void readData(final DataIn data) {
        this.id = data.readInt();
        this.text = data.readTextComponent();
        this.icon = data.readIcon();
    }
    
    @SideOnly(Side.CLIENT)
    public void onMessage() {
        final Icon i = this.icon.isEmpty() ? ClientQuestFile.INSTANCE.getBase(this.id).getIcon() : this.icon;
        if (!IRewardListenerGui.add(new RewardKey(this.text.func_150260_c(), i), 1)) {
            Minecraft.func_71410_x().func_193033_an().func_192988_a((IToast)new RewardToast(this.text.func_150254_d(), i));
        }
    }
}
