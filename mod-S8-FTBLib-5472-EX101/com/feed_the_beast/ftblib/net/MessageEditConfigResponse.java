// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.net;

import net.minecraft.command.ICommandSender;
import com.feed_the_beast.ftblib.FTBLibCommon;
import net.minecraft.entity.player.EntityPlayerMP;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import net.minecraft.nbt.NBTTagCompound;
import com.feed_the_beast.ftblib.lib.net.MessageToServer;

public class MessageEditConfigResponse extends MessageToServer
{
    private NBTTagCompound nbt;
    
    public MessageEditConfigResponse() {
    }
    
    public MessageEditConfigResponse(final NBTTagCompound n) {
        this.nbt = n;
    }
    
    @Override
    public NetworkWrapper getWrapper() {
        return FTBLibNetHandler.EDIT_CONFIG;
    }
    
    @Override
    public void writeData(final DataOut data) {
        data.writeNBT(this.nbt);
    }
    
    @Override
    public void readData(final DataIn data) {
        this.nbt = data.readNBT();
    }
    
    @Override
    public void onMessage(final EntityPlayerMP player) {
        final FTBLibCommon.EditingConfig c = FTBLibCommon.TEMP_SERVER_CONFIG.get(player.func_146103_bH().getId());
        if (c != null) {
            c.group.deserializeNBT(this.nbt);
            c.callback.onConfigSaved(c.group, (ICommandSender)player);
            FTBLibCommon.TEMP_SERVER_CONFIG.remove(player.func_110124_au());
        }
    }
}
