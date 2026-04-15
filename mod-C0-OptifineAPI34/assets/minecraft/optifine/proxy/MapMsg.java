// 
// Decompiled by Procyon v0.6.0
// 

package assets.minecraft.optifine.proxy;

import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class MapMsg implements IMessage
{
    public Bounds bounds;
    
    public MapMsg() {
    }
    
    public MapMsg(final Bounds bounds) {
        this.bounds = bounds;
    }
    
    public void fromBytes(final ByteBuf buf) {
        if (buf.readBoolean()) {
            this.bounds = new Bounds(buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readDouble(), buf.readBoolean());
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        if (this.bounds == null) {
            buf.writeBoolean(false);
        }
        else {
            buf.writeBoolean(true);
            buf.writeDouble(this.bounds.x);
            buf.writeDouble(this.bounds.z);
            buf.writeDouble(this.bounds.radiusX);
            buf.writeDouble(this.bounds.radiusZ);
            buf.writeBoolean(this.bounds.round);
        }
    }
    
    public static class Handler extends ProxyNetworkHandler.MsgHandler<MapMsg, IMessage>
    {
        public Handler(final ProxyNetworkHandler networkHandler) {
            super(networkHandler);
        }
        
        public IMessage onMessage(final MapMsg message, final MessageContext ctx) {
            this.networkHandler.receiveMapMsg(message, ctx);
            return null;
        }
    }
}
