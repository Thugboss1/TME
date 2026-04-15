// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.network;

import com.zuxelus.energycontrol.EnergyControl;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import java.util.Iterator;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import java.util.HashMap;
import io.netty.buffer.ByteBuf;
import com.zuxelus.energycontrol.OreHelper;
import java.util.Map;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketOreHelper implements IMessage, IMessageHandler<PacketOreHelper, IMessage>
{
    private Map<String, OreHelper> helper;
    
    public PacketOreHelper() {
    }
    
    public PacketOreHelper(final Map<String, OreHelper> helper) {
        this.helper = helper;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.helper = new HashMap<String, OreHelper>();
        for (int size = buf.readInt(), i = 0; i < size; ++i) {
            final String name = ByteBufUtils.readUTF8String(buf);
            this.helper.put(name, new OreHelper(buf));
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.helper.size());
        for (final Map.Entry<String, OreHelper> entry : this.helper.entrySet()) {
            ByteBufUtils.writeUTF8String(buf, (String)entry.getKey());
            entry.getValue().writeToBuf(buf);
        }
    }
    
    public IMessage onMessage(final PacketOreHelper message, final MessageContext ctx) {
        EnergyControl.oreHelper = message.helper;
        return null;
    }
}
