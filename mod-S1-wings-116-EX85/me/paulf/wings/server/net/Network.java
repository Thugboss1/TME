// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.net;

import net.minecraft.network.Packet;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import me.paulf.wings.server.net.clientbound.MessageSetWingSettings;
import me.paulf.wings.server.net.clientbound.MessageSyncFlight;
import net.minecraftforge.fml.relauncher.Side;
import me.paulf.wings.server.net.serverbound.MessageControlFlying;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public final class Network implements IMessageHandler<Message, IMessage>
{
    private final SimpleNetworkWrapper network;
    
    public Network() {
        this.network = NetworkRegistry.INSTANCE.newSimpleChannel("wings");
        this.register(MessageControlFlying.class, 0, Side.SERVER);
        this.register(MessageSyncFlight.class, 1, Side.CLIENT);
        this.register(MessageSetWingSettings.class, 2, Side.CLIENT);
    }
    
    public void sendToServer(final IMessage message) {
        this.network.sendToServer(message);
    }
    
    public void sendToPlayer(final IMessage message, final EntityPlayerMP player) {
        this.network.sendTo(message, player);
    }
    
    public void sendToAllTracking(final IMessage message, final Entity entity) {
        this.network.sendToAllTracking(message, entity);
    }
    
    public IMessage onMessage(final Message message, final MessageContext ctx) {
        FMLCommonHandler.instance().getWorldThread(ctx.netHandler).func_152344_a(() -> message.process(ctx));
        return null;
    }
    
    public Packet<?> createPacket(final IMessage message) {
        return (Packet<?>)this.network.getPacketFrom(message);
    }
    
    private void register(final Class<? extends Message> cls, final int id, final Side side) {
        this.network.registerMessage((IMessageHandler)this, (Class)cls, id, side);
    }
}
