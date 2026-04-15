// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.network;

import mcp.mobius.waila.api.impl.DataAccessorCommon;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MessageReceiveData implements IMessage
{
    public NBTTagCompound tag;
    
    public MessageReceiveData() {
    }
    
    public MessageReceiveData(final NBTTagCompound tag) {
        this.tag = tag;
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.tag = ByteBufUtils.readTag(buf);
    }
    
    public void toBytes(final ByteBuf buf) {
        ByteBufUtils.writeTag(buf, this.tag);
    }
    
    public static class Handler implements IMessageHandler<MessageReceiveData, IMessage>
    {
        public IMessage onMessage(final MessageReceiveData message, final MessageContext ctx) {
            DataAccessorCommon.instance.setNBTData(message.tag);
            return null;
        }
    }
}
