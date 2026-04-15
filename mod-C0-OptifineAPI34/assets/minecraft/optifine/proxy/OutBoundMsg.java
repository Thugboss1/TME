// 
// Decompiled by Procyon v0.6.0
// 

package assets.minecraft.optifine.proxy;

import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class OutBoundMsg implements IMessage
{
    public double x;
    public double z;
    
    public OutBoundMsg() {
    }
    
    public OutBoundMsg(final double x, final double z) {
        this.x = x;
        this.z = z;
    }
    
    public void fromBytes(final ByteBuf buf) {
    }
    
    public void toBytes(final ByteBuf buf) {
    }
    
    public static class Handler extends ProxyNetworkHandler.MsgHandler<OutBoundMsg, IMessage>
    {
        public Handler(final ProxyNetworkHandler networkHandler) {
            super(networkHandler);
        }
        
        public IMessage onMessage(final OutBoundMsg message, final MessageContext ctx) {
            this.networkHandler.receiveOutBoundMsg(message, ctx);
            return null;
        }
    }
}
