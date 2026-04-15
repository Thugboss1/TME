// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.packet;

import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.ArrayList;
import java.util.HashMap;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class PacketReciever implements IMessageHandler<CreativeMessageHandler, IMessage>
{
    public static HashMap<PacketKey, PacketValue> splittedPackets;
    public static ArrayList<CreativeSplittedMessageHandler> packetsToSend;
    @SideOnly(Side.CLIENT)
    public static HashMap<PacketKey, PacketValue> clientSplittedPackets;
    @SideOnly(Side.CLIENT)
    public static ArrayList<CreativeSplittedMessageHandler> clientPacketsToSend;
    
    @SideOnly(Side.CLIENT)
    public static void initClient() {
        PacketReciever.clientSplittedPackets = new HashMap<PacketKey, PacketValue>();
        PacketReciever.clientPacketsToSend = new ArrayList<CreativeSplittedMessageHandler>();
    }
    
    public static void refreshQueue(final boolean isServer) {
        if (!isServer) {
            refreshQueueClient();
        }
        else {
            if (PacketReciever.splittedPackets.isEmpty()) {
                return;
            }
            final Iterator<Map.Entry<PacketKey, PacketValue>> iterator = PacketReciever.splittedPackets.entrySet().iterator();
            while (iterator.hasNext()) {
                final Map.Entry<PacketKey, PacketValue> entry = iterator.next();
                if (entry.getValue().isExpired()) {
                    System.out.println("Packet parts expired " + (entry.getValue().received + 1) + "/" + entry.getValue().amount);
                    iterator.remove();
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void refreshQueueClient() {
        if (PacketReciever.clientSplittedPackets.isEmpty()) {
            return;
        }
        final Iterator<Map.Entry<PacketKey, PacketValue>> iterator = PacketReciever.clientSplittedPackets.entrySet().iterator();
        while (iterator.hasNext()) {
            final Map.Entry<PacketKey, PacketValue> entry = iterator.next();
            if (entry.getValue().isExpired()) {
                System.out.println("Packet parts expired " + (entry.getValue().received + 1) + "/" + entry.getValue().amount);
                iterator.remove();
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void executeClient(final IMessage message) {
        if (message instanceof CreativeMessageHandler) {
            final CreativeMessageHandler cm = (CreativeMessageHandler)message;
            if (!cm.isLast) {
                final PacketKey key = new PacketKey(CreativeCorePacket.getId(cm.packet), cm.uuid);
                if (PacketReciever.clientSplittedPackets.containsKey(key)) {
                    System.out.println("Something went wrong! Received another packet of the same type with the same uuid id! " + key);
                }
                else {
                    PacketReciever.clientSplittedPackets.put(key, new PacketValue(cm.content, cm.uuid, cm.packet, cm.amount));
                }
            }
            else if (cm.packet != null) {
                Minecraft.func_71410_x().func_152344_a((Runnable)new Runnable() {
                    @Override
                    public void run() {
                        ((CreativeMessageHandler)message).packet.executeClient((EntityPlayer)Minecraft.func_71410_x().field_71439_g);
                    }
                });
            }
        }
    }
    
    public CreativeMessageHandler onMessage(final CreativeMessageHandler message, final MessageContext ctx) {
        if (ctx.side.isClient()) {
            this.executeClient((IMessage)message);
        }
        else if (message instanceof CreativeMessageHandler) {
            final CreativeMessageHandler cm = message;
            if (!cm.isLast) {
                final PacketKey key = new PacketKey(CreativeCorePacket.getId(cm.packet), cm.uuid);
                if (PacketReciever.splittedPackets.containsKey(key)) {
                    System.out.println("Something went wrong! Received another packet of the same type with the same uuid id! " + key);
                }
                else {
                    PacketReciever.splittedPackets.put(key, new PacketValue(cm.content, cm.uuid, cm.packet, cm.amount));
                }
            }
            else if (cm.packet != null) {
                ctx.getServerHandler().field_147369_b.func_184102_h().func_152344_a((Runnable)new Runnable() {
                    @Override
                    public void run() {
                        message.packet.executeServer((EntityPlayer)ctx.getServerHandler().field_147369_b);
                    }
                });
            }
        }
        return null;
    }
    
    static {
        PacketReciever.splittedPackets = new HashMap<PacketKey, PacketValue>();
        PacketReciever.packetsToSend = new ArrayList<CreativeSplittedMessageHandler>();
        if (FMLCommonHandler.instance().getSide().isClient()) {
            initClient();
        }
    }
    
    public static class PacketKey
    {
        public final int packetId;
        public final UUID uuid;
        
        public PacketKey(final int packetId, final UUID uuid) {
            this.packetId = packetId;
            this.uuid = uuid;
        }
        
        @Override
        public int hashCode() {
            return this.uuid.hashCode();
        }
        
        @Override
        public boolean equals(final Object object) {
            return object instanceof PacketKey && ((PacketKey)object).packetId == this.packetId && ((PacketKey)object).uuid.equals(this.uuid);
        }
        
        @Override
        public String toString() {
            return "[id=" + this.packetId + ",uuid=" + this.uuid + "]";
        }
    }
    
    public static class PacketValue
    {
        public static long timeToWait;
        public final ByteBuf buf;
        public final UUID uuid;
        public final CreativeCorePacket packet;
        public final int amount;
        public int received;
        public long lastReceivedPart;
        
        public PacketValue(final ByteBuf buf, final UUID uuid, final CreativeCorePacket packet, final int amount) {
            this.lastReceivedPart = System.currentTimeMillis();
            this.buf = buf;
            this.packet = packet;
            this.amount = amount;
            this.uuid = uuid;
        }
        
        public boolean isComplete() {
            return this.received == this.amount - 1;
        }
        
        public boolean isExpired() {
            return System.currentTimeMillis() - this.lastReceivedPart > PacketValue.timeToWait;
        }
        
        public void receivePacket(final ByteBuf toRead, final int index, final int length) throws IllegalAccessException {
            ++this.received;
            if (this.received >= this.amount) {
                throw new IllegalAccessException("This packet received more parts than it should! packetID=" + CreativeCorePacket.getId(this.packet) + ", uuid=" + this.uuid);
            }
            this.buf.writeBytes(toRead, index, length);
            this.lastReceivedPart = System.nanoTime();
        }
        
        static {
            PacketValue.timeToWait = 60000L;
        }
    }
}
