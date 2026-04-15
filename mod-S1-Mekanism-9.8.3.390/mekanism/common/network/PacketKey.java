// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.network;

import io.netty.buffer.ByteBuf;
import mekanism.common.PacketHandler;
import mekanism.common.Mekanism;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketKey implements IMessageHandler<KeyMessage, IMessage>
{
    public IMessage onMessage(final KeyMessage message, final MessageContext context) {
        if (message.add) {
            Mekanism.keyMap.add(PacketHandler.getPlayer(context), message.key);
        }
        else {
            Mekanism.keyMap.remove(PacketHandler.getPlayer(context), message.key);
        }
        return null;
    }
    
    public static class KeyMessage implements IMessage
    {
        public int key;
        public boolean add;
        
        public KeyMessage() {
        }
        
        public KeyMessage(final int k, final boolean a) {
            this.key = k;
            this.add = a;
        }
        
        public void toBytes(final ByteBuf dataStream) {
            dataStream.writeInt(this.key);
            dataStream.writeBoolean(this.add);
        }
        
        public void fromBytes(final ByteBuf dataStream) {
            this.key = dataStream.readInt();
            this.add = dataStream.readBoolean();
        }
    }
}
