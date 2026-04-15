// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.network;

import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;
import thelm.packageddraconic.packet.PacketSyncCrafter;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import thelm.packagedauto.network.ISelfHandleMessage;

public class PacketHandler<REQ extends ISelfHandleMessage<? extends IMessage>> implements IMessageHandler<REQ, IMessage>
{
    public static final SimpleNetworkWrapper INSTANCE;
    
    public static void registerPackets() {
        int id = 0;
        PacketHandler.INSTANCE.registerMessage((IMessageHandler)get(), (Class)PacketSyncCrafter.class, id++, Side.CLIENT);
    }
    
    public static <REQ extends ISelfHandleMessage<? extends IMessage>> PacketHandler<REQ> get() {
        return new PacketHandler<REQ>();
    }
    
    public IMessage onMessage(final REQ message, final MessageContext ctx) {
        return message.onMessage(ctx);
    }
    
    static {
        INSTANCE = NetworkRegistry.INSTANCE.newSimpleChannel("packageddraconic");
    }
}
