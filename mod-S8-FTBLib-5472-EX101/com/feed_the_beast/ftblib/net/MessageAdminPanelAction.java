// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.net;

import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.data.Universe;
import com.feed_the_beast.ftblib.FTBLibCommon;
import com.feed_the_beast.ftblib.lib.data.Action;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import net.minecraft.util.ResourceLocation;
import com.feed_the_beast.ftblib.lib.net.MessageToServer;

public class MessageAdminPanelAction extends MessageToServer
{
    private ResourceLocation action;
    
    public MessageAdminPanelAction() {
    }
    
    public MessageAdminPanelAction(final ResourceLocation id) {
        this.action = id;
    }
    
    @Override
    public NetworkWrapper getWrapper() {
        return FTBLibNetHandler.GENERAL;
    }
    
    @Override
    public void writeData(final DataOut data) {
        data.writeResourceLocation(this.action);
    }
    
    @Override
    public void readData(final DataIn data) {
        this.action = data.readResourceLocation();
    }
    
    @Override
    public void onMessage(final EntityPlayerMP player) {
        final Action a = FTBLibCommon.ADMIN_PANEL_ACTIONS.get(this.action);
        if (a != null) {
            final ForgePlayer p = Universe.get().getPlayer((ICommandSender)player);
            final NBTTagCompound data = new NBTTagCompound();
            if (a.getType(p, data).isEnabled()) {
                a.onAction(p, data);
            }
        }
    }
}
