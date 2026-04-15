// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.net;

import net.minecraft.command.ICommandSender;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.lib.gui.misc.GuiEditConfig;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.net.NetworkWrapper;
import com.feed_the_beast.ftblib.lib.config.ConfigGroup;
import com.feed_the_beast.ftblib.lib.config.IConfigCallback;
import com.feed_the_beast.ftblib.lib.net.MessageToClient;

public class MessageEditConfig extends MessageToClient
{
    private static final IConfigCallback RX_CONFIG_TREE;
    private ConfigGroup group;
    
    public MessageEditConfig() {
    }
    
    public MessageEditConfig(final ConfigGroup _group) {
        this.group = _group;
    }
    
    @Override
    public NetworkWrapper getWrapper() {
        return FTBLibNetHandler.EDIT_CONFIG;
    }
    
    @Override
    public void writeData(final DataOut data) {
        ConfigGroup.SERIALIZER.write(data, this.group);
    }
    
    @Override
    public void readData(final DataIn data) {
        this.group = ConfigGroup.DESERIALIZER.read(data);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onMessage() {
        new GuiEditConfig(this.group, MessageEditConfig.RX_CONFIG_TREE).openGui();
    }
    
    static {
        RX_CONFIG_TREE = ((group, sender) -> new MessageEditConfigResponse(group.serializeNBT()).sendToServer());
    }
}
