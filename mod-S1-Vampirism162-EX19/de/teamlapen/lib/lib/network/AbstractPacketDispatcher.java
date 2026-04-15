// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.network;

import net.minecraftforge.fml.relauncher.Side;
import java.util.Iterator;
import net.minecraft.entity.EntityTracker;
import net.minecraft.world.WorldServer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public abstract class AbstractPacketDispatcher
{
    private final SimpleNetworkWrapper dispatcher;
    private byte packetId;
    
    protected AbstractPacketDispatcher(final String channelName) {
        this.packetId = 0;
        this.dispatcher = NetworkRegistry.INSTANCE.newSimpleChannel(channelName);
    }
    
    public abstract void registerPackets();
    
    public final void sendTo(final IMessage message, final EntityPlayerMP player) {
        this.dispatcher.sendTo(message, player);
    }
    
    public final void sendToAll(final IMessage message) {
        this.dispatcher.sendToAll(message);
    }
    
    public final void sendToAllAround(final IMessage message, final int dimension, final double x, final double y, final double z, final double range) {
        this.sendToAllAround(message, new NetworkRegistry.TargetPoint(dimension, x, y, z, range));
    }
    
    public final void sendToAllAround(final IMessage message, final NetworkRegistry.TargetPoint point) {
        this.dispatcher.sendToAllAround(message, point);
    }
    
    public final void sendToAllAround(final IMessage message, final EntityPlayer player, final double range) {
        this.sendToAllAround(message, player.func_130014_f_().field_73011_w.getDimension(), player.field_70165_t, player.field_70163_u, player.field_70161_v, range);
    }
    
    public final void sendToAllTrackingPlayers(final IMessage message, final Entity target) {
        final EntityTracker et = ((WorldServer)target.func_130014_f_()).func_73039_n();
        if (target instanceof EntityPlayerMP) {
            this.sendTo(message, (EntityPlayerMP)target);
        }
        for (final EntityPlayer player : et.getTrackingPlayers(target)) {
            if (player instanceof EntityPlayerMP) {
                this.sendTo(message, (EntityPlayerMP)player);
            }
        }
    }
    
    public final void sendToDimension(final IMessage message, final int dimensionId) {
        this.dispatcher.sendToDimension(message, dimensionId);
    }
    
    public final void sendToServer(final IMessage message) {
        this.dispatcher.sendToServer(message);
    }
    
    protected final void registerMessage(final Class handlerClass, final Class messageClass, final Side side) {
        final SimpleNetworkWrapper dispatcher = this.dispatcher;
        final byte packetId = this.packetId;
        this.packetId = (byte)(packetId + 1);
        dispatcher.registerMessage(handlerClass, messageClass, (int)packetId, side);
    }
}
