// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.net;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiActionList;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.data.TeamAction;
import java.util.Iterator;
import com.feed_the_beast.ftblib.FTBLibCommon;
import net.minecraft.nbt.NBTTagCompound;
import java.util.ArrayList;
import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import com.feed_the_beast.ftblib.lib.data.Action;
import java.util.Collection;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageMyTeamGuiResponse extends MessageToClient
{
    private ITextComponent title;
    private Collection<Action.Inst> actions;
    
    public MessageMyTeamGuiResponse() {
    }
    
    public MessageMyTeamGuiResponse(final ForgePlayer player) {
        this.title = player.team.getTitle();
        this.actions = new ArrayList<Action.Inst>();
        final NBTTagCompound emptyData = new NBTTagCompound();
        for (final Action action : FTBLibCommon.TEAM_GUI_ACTIONS.values()) {
            final Action.Type type = action.getType(player, emptyData);
            if (type.isVisible()) {
                this.actions.add(new Action.Inst(action, type));
            }
        }
    }
    
    @Override
    public NetworkWrapper getWrapper() {
        return FTBLibNetHandler.MY_TEAM;
    }
    
    @Override
    public void writeData(final DataOut data) {
        data.writeTextComponent(this.title);
        data.writeCollection(this.actions, Action.Inst.SERIALIZER);
    }
    
    @Override
    public void readData(final DataIn data) {
        this.title = data.readTextComponent();
        this.actions = data.readCollection(Action.Inst.DESERIALIZER);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onMessage() {
        new GuiActionList(this.title.func_150254_d(), this.actions, id -> {
            new MessageMyTeamAction(id, new NBTTagCompound());
            final MessageMyTeamAction messageMyTeamAction;
            messageMyTeamAction.sendToServer();
        }).openGui();
    }
}
