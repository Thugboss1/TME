// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.packet;

import java.util.Set;
import net.minecraft.entity.Entity;
import net.minecraft.world.WorldServer;
import com.creativemd.creativecore.common.world.CreativeWorld;
import com.creativemd.creativecore.common.world.IOrientatedWorld;
import java.util.Iterator;
import javax.annotation.Nullable;
import com.google.common.base.Predicate;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import com.creativemd.creativecore.CreativeCore;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraft.entity.player.EntityPlayer;
import java.util.ArrayList;

public class PacketHandler
{
    private static ArrayList<CreativeSplittedMessageHandler> queuedMessages;
    
    public static void addQueueMessage(final CreativeSplittedMessageHandler message) {
        PacketHandler.queuedMessages.add(message);
    }
    
    private static void sendQueuedMessage(final EntityPlayer player) {
        for (int i = 0; i < PacketHandler.queuedMessages.size(); ++i) {
            sendMessage(PacketHandler.queuedMessages.get(i).type, player, (IMessage)PacketHandler.queuedMessages.get(i));
        }
        PacketHandler.queuedMessages.clear();
    }
    
    public static void sendMessage(final CreativeMessageHandler.MessageType type, final EntityPlayer player, final IMessage message) {
        switch (type) {
            case ToAllPlayer: {
                CreativeCore.network.sendToAll(message);
                break;
            }
            case ToPlayer: {
                CreativeCore.network.sendTo(message, (EntityPlayerMP)player);
                break;
            }
            case ToServer: {
                CreativeCore.network.sendToServer(message);
                break;
            }
        }
    }
    
    public static void sendPacketToAllPlayers(final CreativeCorePacket packet) {
        CreativeCore.network.sendToAll((IMessage)new CreativeMessageHandler(packet, CreativeMessageHandler.MessageType.ToAllPlayer, null));
        sendQueuedMessage(null);
    }
    
    public static void sendPacketToServer(final CreativeCorePacket packet) {
        CreativeCore.network.sendToServer((IMessage)new CreativeMessageHandler(packet, CreativeMessageHandler.MessageType.ToServer, null));
        sendQueuedMessage(null);
    }
    
    public static void sendPacketsToAllPlayers(final List<CreativeCorePacket> packets) {
        for (int i = 0; i < packets.size(); ++i) {
            sendPacketToAllPlayers(packets.get(i));
        }
    }
    
    public static void sendPacketToNearPlayers(final World world, final CreativeCorePacket packet, final int distance, final BlockPos pos) {
        for (final EntityPlayerMP entityplayermp : world.func_175661_b((Class)EntityPlayerMP.class, (Predicate)new Predicate<EntityPlayerMP>() {
            public boolean apply(@Nullable final EntityPlayerMP p_apply_1_) {
                return p_apply_1_.func_174818_b(pos) < Math.pow(distance, 2.0);
            }
        })) {
            sendPacketToPlayer(packet, entityplayermp);
        }
    }
    
    public static void sendPacketToPlayer(final CreativeCorePacket packet, final EntityPlayerMP player) {
        CreativeCore.network.sendTo((IMessage)new CreativeMessageHandler(packet, CreativeMessageHandler.MessageType.ToPlayer, (EntityPlayer)player), player);
        sendQueuedMessage((EntityPlayer)player);
    }
    
    public static void sendPacketToPlayers(final CreativeCorePacket packet, final Iterable<? extends EntityPlayer> players) {
        for (final EntityPlayer player : players) {
            sendPacketToPlayer(packet, (EntityPlayerMP)player);
        }
    }
    
    public static void sendPacketToPlayers(final CreativeCorePacket packet, final Iterable<? extends EntityPlayer> players, @Nullable final Predicate<EntityPlayer> predicate) {
        for (final EntityPlayer player : players) {
            if (predicate == null || predicate.apply((Object)player)) {
                sendPacketToPlayer(packet, (EntityPlayerMP)player);
            }
        }
    }
    
    private static CreativeWorld getParentSubWorld(final IOrientatedWorld world) {
        if (world.getParent() instanceof IOrientatedWorld) {
            return getParentSubWorld((IOrientatedWorld)world.getParent());
        }
        return (CreativeWorld)world;
    }
    
    public static void sendPacketToTrackingPlayers(final CreativeCorePacket packet, final World world, final BlockPos pos, @Nullable final Predicate<EntityPlayer> predicate) {
        if (world instanceof IOrientatedWorld) {
            final CreativeWorld subWorld = getParentSubWorld((IOrientatedWorld)world);
            sendPacketToTrackingPlayers(packet, subWorld.parent, (WorldServer)((IOrientatedWorld)world).getRealWorld(), predicate);
        }
        else {
            sendPacketToPlayers(packet, ((WorldServer)world).func_184164_w().func_187301_b(pos.func_177958_n() >> 4, pos.func_177952_p() >> 4).getWatchingPlayers(), predicate);
        }
    }
    
    public static void sendPacketToTrackingPlayers(final CreativeCorePacket packet, final Entity entity, final WorldServer world, @Nullable final Predicate<EntityPlayer> predicate) {
        for (final EntityPlayer player : world.func_73039_n().getTrackingPlayers(entity)) {
            if (predicate == null || predicate.apply((Object)player)) {
                sendPacketToPlayer(packet, (EntityPlayerMP)player);
            }
        }
    }
    
    public static void sendPacketToTrackingPlayers(final CreativeCorePacket packet, final EntityPlayerMP player) {
        final Set<? extends EntityPlayer> players = player.func_71121_q().func_73039_n().getTrackingPlayers((Entity)player);
        for (final EntityPlayer entityPlayer : players) {
            sendPacketToPlayer(packet, (EntityPlayerMP)entityPlayer);
        }
    }
    
    static {
        PacketHandler.queuedMessages = new ArrayList<CreativeSplittedMessageHandler>();
    }
}
