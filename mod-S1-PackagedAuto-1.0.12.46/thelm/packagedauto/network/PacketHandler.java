// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.network;

import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import thelm.packagedauto.network.packet.PacketChangePackaging;
import thelm.packagedauto.network.packet.PacketSetItemStack;
import thelm.packagedauto.network.packet.PacketChangeBlocking;
import thelm.packagedauto.network.packet.PacketLoadRecipeList;
import thelm.packagedauto.network.packet.PacketSetRecipe;
import thelm.packagedauto.network.packet.PacketSaveRecipeList;
import thelm.packagedauto.network.packet.PacketCycleRecipeType;
import thelm.packagedauto.network.packet.PacketSetPatternIndex;
import net.minecraftforge.fml.relauncher.Side;
import thelm.packagedauto.network.packet.PacketSyncEnergy;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketHandler<REQ extends ISelfHandleMessage<? extends IMessage>> implements IMessageHandler<REQ, IMessage>
{
    public static final SimpleNetworkWrapper INSTANCE;
    
    public static void registerPackets() {
        int id = 0;
        PacketHandler.INSTANCE.registerMessage((IMessageHandler)get(), (Class)PacketSyncEnergy.class, id++, Side.CLIENT);
        PacketHandler.INSTANCE.registerMessage((IMessageHandler)get(), (Class)PacketSetPatternIndex.class, id++, Side.SERVER);
        PacketHandler.INSTANCE.registerMessage((IMessageHandler)get(), (Class)PacketCycleRecipeType.class, id++, Side.SERVER);
        PacketHandler.INSTANCE.registerMessage((IMessageHandler)get(), (Class)PacketSaveRecipeList.class, id++, Side.SERVER);
        PacketHandler.INSTANCE.registerMessage((IMessageHandler)get(), (Class)PacketSetRecipe.class, id++, Side.SERVER);
        PacketHandler.INSTANCE.registerMessage((IMessageHandler)get(), (Class)PacketLoadRecipeList.class, id++, Side.SERVER);
        PacketHandler.INSTANCE.registerMessage((IMessageHandler)get(), (Class)PacketChangeBlocking.class, id++, Side.SERVER);
        PacketHandler.INSTANCE.registerMessage((IMessageHandler)get(), (Class)PacketSetItemStack.class, id++, Side.SERVER);
        PacketHandler.INSTANCE.registerMessage((IMessageHandler)get(), (Class)PacketChangePackaging.class, id++, Side.SERVER);
    }
    
    public static <REQ extends ISelfHandleMessage<? extends IMessage>> PacketHandler<REQ> get() {
        return new PacketHandler<REQ>();
    }
    
    public IMessage onMessage(final REQ message, final MessageContext ctx) {
        return ((ISelfHandleMessage<IMessage>)message).onMessage(ctx);
    }
    
    static {
        INSTANCE = NetworkRegistry.INSTANCE.newSimpleChannel("packagedauto");
    }
}
