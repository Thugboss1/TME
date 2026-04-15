// 
// Decompiled by Procyon v0.6.0
// 

package assets.minecraft.optifine.proxy;

import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class HandshakeMsg implements IMessage
{
    public Long id;
    public long stamp;
    
    public void fromBytes(final ByteBuf buf) {
        this.stamp = (FMLCommonHandler.instance().getSide().isClient() ? Minecraft.func_71386_F() : System.currentTimeMillis());
        this.id = buf.readLong();
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeLong((this.id == null) ? System.currentTimeMillis() : ((long)this.id));
    }
    
    public static class Handler extends ProxyNetworkHandler.MsgHandler<HandshakeMsg, IMessage>
    {
        public Handler(final ProxyNetworkHandler networkHandler) {
            super(networkHandler);
        }
        
        public IMessage onMessage(final HandshakeMsg message, final MessageContext ctx) {
            this.networkHandler.receiveHandshakeMsg(message, ctx);
            return null;
        }
    }
}
