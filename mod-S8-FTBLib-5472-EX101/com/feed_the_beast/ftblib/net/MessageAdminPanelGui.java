// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.net;

import com.feed_the_beast.ftblib.lib.data.AdminPanelAction;
import java.util.Iterator;
import com.feed_the_beast.ftblib.lib.data.ForgePlayer;
import java.util.List;
import java.util.Collection;
import com.feed_the_beast.ftblib.FTBLibCommon;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.lib.data.Universe;
import com.feed_the_beast.ftblib.lib.data.Action;
import java.util.ArrayList;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.net.MessageToServer;

public class MessageAdminPanelGui extends MessageToServer
{
    @Override
    public NetworkWrapper getWrapper() {
        return FTBLibNetHandler.GENERAL;
    }
    
    @Override
    public void onMessage(final EntityPlayerMP player) {
        final List<Action.Inst> actions = new ArrayList<Action.Inst>();
        final ForgePlayer p = Universe.get().getPlayer((ICommandSender)player);
        final NBTTagCompound data = new NBTTagCompound();
        for (final Action a : FTBLibCommon.ADMIN_PANEL_ACTIONS.values()) {
            final Action.Type type = a.getType(p, data);
            if (type.isVisible()) {
                actions.add(new Action.Inst(a, type));
            }
        }
        new MessageAdminPanelGuiResponse(actions).sendTo(player);
    }
}
