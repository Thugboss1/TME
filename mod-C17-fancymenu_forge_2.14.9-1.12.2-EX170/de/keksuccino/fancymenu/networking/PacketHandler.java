// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.networking;

import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class PacketHandler
{
    public static final SimpleNetworkWrapper INSTANCE;
    private static int messageIndex;
    
    public static <REQ extends IMessage, REPLY extends IMessage> void registerMessage(final Class<? extends IMessageHandler<REQ, REPLY>> messageHandler, final Class<REQ> requestMessageType, final Side side) {
        ++PacketHandler.messageIndex;
        PacketHandler.INSTANCE.registerMessage((Class)messageHandler, (Class)requestMessageType, PacketHandler.messageIndex, side);
    }
    
    public static void sendToServer(final IMessage message) {
        PacketHandler.INSTANCE.sendToServer(message);
    }
    
    public static void sendTo(final EntityPlayerMP target, final IMessage message) {
        PacketHandler.INSTANCE.sendTo(message, target);
    }
    
    public static void sendToAll(final IMessage message) {
        PacketHandler.INSTANCE.sendToAll(message);
    }
    
    static {
        INSTANCE = NetworkRegistry.INSTANCE.newSimpleChannel("fancymenu_play");
        PacketHandler.messageIndex = -1;
    }
}
