// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.net;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiActionList;
import net.minecraft.client.resources.I18n;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.data.Action;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageAdminPanelGuiResponse extends MessageToClient
{
    private Collection<Action.Inst> actions;
    
    public MessageAdminPanelGuiResponse() {
    }
    
    public MessageAdminPanelGuiResponse(final Collection<Action.Inst> a) {
        this.actions = a;
    }
    
    @Override
    public NetworkWrapper getWrapper() {
        return FTBLibNetHandler.GENERAL;
    }
    
    @Override
    public void writeData(final DataOut data) {
        data.writeCollection(this.actions, Action.Inst.SERIALIZER);
    }
    
    @Override
    public void readData(final DataIn data) {
        this.actions = data.readCollection(Action.Inst.DESERIALIZER);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onMessage() {
        new GuiActionList(I18n.func_135052_a("sidebar_button.ftblib.admin_panel", new Object[0]), this.actions, id -> new MessageAdminPanelAction(id).sendToServer()).openGui();
    }
}
