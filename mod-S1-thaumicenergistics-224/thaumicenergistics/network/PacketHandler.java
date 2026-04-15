// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.network;

import io.netty.buffer.ByteBuf;
import thaumicenergistics.util.ThELog;
import io.netty.buffer.Unpooled;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.entity.player.EntityPlayerMP;
import thaumicenergistics.network.packets.PacketCraftRequest;
import thaumicenergistics.network.packets.PacketOpenGUI;
import thaumicenergistics.network.packets.PacketJEIRecipe;
import thaumicenergistics.network.packets.PacketUIAction;
import thaumicenergistics.network.packets.PacketSettingChange;
import thaumicenergistics.network.packets.PacketVisUpdate;
import thaumicenergistics.network.packets.PacketInvHeldUpdate;
import thaumicenergistics.network.packets.PacketMEItemUpdate;
import thaumicenergistics.network.packets.PacketMEEssentiaUpdate;
import net.minecraftforge.fml.relauncher.Side;
import thaumicenergistics.network.packets.PacketEssentiaFilter;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class PacketHandler
{
    public static SimpleNetworkWrapper INSTANCE;
    private static int PACKETID;
    
    public static int nextID() {
        return PacketHandler.PACKETID++;
    }
    
    public static void register() {
        if (PacketHandler.INSTANCE != null) {
            return;
        }
        (PacketHandler.INSTANCE = NetworkRegistry.INSTANCE.newSimpleChannel("thaumicenergistics")).registerMessage((Class)PacketEssentiaFilter.Handler.class, (Class)PacketEssentiaFilter.class, nextID(), Side.CLIENT);
        PacketHandler.INSTANCE.registerMessage((Class)PacketMEEssentiaUpdate.Handler.class, (Class)PacketMEEssentiaUpdate.class, nextID(), Side.CLIENT);
        PacketHandler.INSTANCE.registerMessage((Class)PacketMEItemUpdate.Handler.class, (Class)PacketMEItemUpdate.class, nextID(), Side.CLIENT);
        PacketHandler.INSTANCE.registerMessage((Class)PacketInvHeldUpdate.Handler.class, (Class)PacketInvHeldUpdate.class, nextID(), Side.CLIENT);
        PacketHandler.INSTANCE.registerMessage((Class)PacketVisUpdate.Handler.class, (Class)PacketVisUpdate.class, nextID(), Side.CLIENT);
        PacketHandler.INSTANCE.registerMessage((Class)PacketSettingChange.HandlerClient.class, (Class)PacketSettingChange.class, nextID(), Side.CLIENT);
        PacketHandler.INSTANCE.registerMessage((Class)PacketUIAction.Handler.class, (Class)PacketUIAction.class, nextID(), Side.SERVER);
        PacketHandler.INSTANCE.registerMessage((Class)PacketSettingChange.HandlerServer.class, (Class)PacketSettingChange.class, nextID(), Side.SERVER);
        PacketHandler.INSTANCE.registerMessage((Class)PacketJEIRecipe.Handler.class, (Class)PacketJEIRecipe.class, nextID(), Side.SERVER);
        PacketHandler.INSTANCE.registerMessage((Class)PacketOpenGUI.Handler.class, (Class)PacketOpenGUI.class, nextID(), Side.SERVER);
        PacketHandler.INSTANCE.registerMessage((Class)PacketCraftRequest.Handler.class, (Class)PacketCraftRequest.class, nextID(), Side.SERVER);
    }
    
    public static void sendToPlayer(final EntityPlayerMP player, final IMessage message) {
        if (!(message instanceof PacketVisUpdate)) {
            final ByteBuf buf = Unpooled.buffer();
            message.toBytes(buf);
            ThELog.trace("sendToPlayer readableBytes {} | read {} | write {} | message {}", buf.readableBytes(), buf.readerIndex(), buf.writerIndex(), message.getClass().getSimpleName());
        }
        PacketHandler.INSTANCE.sendTo(message, player);
    }
    
    public static void sendToServer(final IMessage message) {
        if (!(message instanceof PacketVisUpdate)) {
            final ByteBuf buf = Unpooled.buffer();
            message.toBytes(buf);
            ThELog.trace("sendToServer readableBytes {} | read {} | write {} | message {}", buf.readableBytes(), buf.readerIndex(), buf.writerIndex(), message.getClass().getSimpleName());
        }
        PacketHandler.INSTANCE.sendToServer(message);
    }
    
    public static void sendToAll(final IMessage message) {
        if (!(message instanceof PacketVisUpdate)) {
            final ByteBuf buf = Unpooled.buffer();
            message.toBytes(buf);
            ThELog.trace("sendToAll readableBytes {} | read {} | write {} | message {}", buf.readableBytes(), buf.readerIndex(), buf.writerIndex(), message.getClass().getSimpleName());
        }
        PacketHandler.INSTANCE.sendToAll(message);
    }
    
    static {
        PacketHandler.INSTANCE = null;
        PacketHandler.PACKETID = 0;
    }
}
