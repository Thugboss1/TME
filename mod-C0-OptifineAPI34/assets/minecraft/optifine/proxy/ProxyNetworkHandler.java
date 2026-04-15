// 
// Decompiled by Procyon v0.6.0
// 

package assets.minecraft.optifine.proxy;

import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public abstract class ProxyNetworkHandler
{
    protected SimpleNetworkWrapper channel;
    
    public void initialize() {
        (this.channel = NetworkRegistry.INSTANCE.newSimpleChannel("optifineapi")).registerMessage((IMessageHandler)new MapMsg.Handler(this), (Class)MapMsg.class, 0, Side.CLIENT);
        this.channel.registerMessage((IMessageHandler)new OutBoundMsg.Handler(this), (Class)OutBoundMsg.class, 1, Side.SERVER);
        this.channel.registerMessage((IMessageHandler)new HandshakeMsg.Handler(this), (Class)HandshakeMsg.class, 2, Side.CLIENT);
        this.channel.registerMessage((IMessageHandler)new HandshakeMsg.Handler(this), (Class)HandshakeMsg.class, 2, Side.SERVER);
    }
    
    public SimpleNetworkWrapper getChannel() {
        return this.channel;
    }
    
    public abstract void receiveMapMsg(final MapMsg p0, final MessageContext p1);
    
    public abstract void receiveOutBoundMsg(final OutBoundMsg p0, final MessageContext p1);
    
    public abstract void receiveHandshakeMsg(final HandshakeMsg p0, final MessageContext p1);
    
    public abstract static class MsgHandler<REQ extends IMessage, REPLY extends IMessage> implements IMessageHandler<REQ, REPLY>
    {
        protected final ProxyNetworkHandler networkHandler;
        
        public MsgHandler(final ProxyNetworkHandler networkHandler) {
            this.networkHandler = networkHandler;
        }
    }
}
