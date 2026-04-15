// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.net;

import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.data.Universe;
import com.feed_the_beast.ftblib.FTBLibCommon;
import com.feed_the_beast.ftblib.lib.data.Action;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftblib.lib.net.MessageToServer;

public class MessageMyTeamAction extends MessageToServer
{
    private ResourceLocation action;
    private NBTTagCompound nbt;
    
    public MessageMyTeamAction() {
    }
    
    public MessageMyTeamAction(final ResourceLocation id, final NBTTagCompound data) {
        this.action = id;
        this.nbt = data;
    }
    
    @Override
    public NetworkWrapper getWrapper() {
        return FTBLibNetHandler.MY_TEAM;
    }
    
    @Override
    public void writeData(final DataOut data) {
        data.writeResourceLocation(this.action);
        data.writeNBT(this.nbt);
    }
    
    @Override
    public void readData(final DataIn data) {
        this.action = data.readResourceLocation();
        this.nbt = data.readNBT();
    }
    
    @Override
    public void onMessage(final EntityPlayerMP player) {
        final Action a = FTBLibCommon.TEAM_GUI_ACTIONS.get(this.action);
        if (a != null) {
            final ForgePlayer p = Universe.get().getPlayer((ICommandSender)player);
            if (p.hasTeam() && a.getType(p, this.nbt).isEnabled()) {
                a.onAction(p, this.nbt);
            }
        }
    }
}
