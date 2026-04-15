// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.packet;

import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class SplittedPacketReceiver implements IMessageHandler<CreativeSplittedMessageHandler, IMessage>
{
    @SideOnly(Side.CLIENT)
    public void executeClient(final IMessage message) {
        if (message instanceof CreativeSplittedMessageHandler) {
            final CreativeSplittedMessageHandler cm = (CreativeSplittedMessageHandler)message;
            final PacketReciever.PacketKey key = new PacketReciever.PacketKey(cm.packetId, cm.uuid);
            final PacketReciever.PacketValue value = PacketReciever.clientSplittedPackets.get(key);
            if (value == null) {
                System.out.println("Something went wrong! Either a packet got lost or the receiving time has expired. " + key);
                return;
            }
            try {
                value.receivePacket(cm.buffer, 0, cm.length);
            }
            catch (final IllegalAccessException e) {
                e.printStackTrace();
            }
            if (cm.isLast) {
                if (value != null && value.isComplete()) {
                    value.packet.readBytes(value.buf);
                    Minecraft.func_71410_x().func_152344_a((Runnable)new Runnable() {
                        @Override
                        public void run() {
                            value.packet.executeClient((EntityPlayer)Minecraft.func_71410_x().field_71439_g);
                        }
                    });
                    PacketReciever.clientSplittedPackets.remove(key);
                }
                else {
                    System.out.println("Something went wrong! Either a packet got lost or the receiving time has expired. " + key);
                }
            }
            PacketReciever.refreshQueue(false);
        }
    }
    
    public CreativeMessageHandler onMessage(final CreativeSplittedMessageHandler message, final MessageContext ctx) {
        if (ctx.side.isClient()) {
            this.executeClient((IMessage)message);
        }
        else if (message instanceof CreativeSplittedMessageHandler) {
            final CreativeSplittedMessageHandler cm = message;
            final PacketReciever.PacketKey key = new PacketReciever.PacketKey(cm.packetId, cm.uuid);
            final PacketReciever.PacketValue value = PacketReciever.splittedPackets.get(key);
            try {
                if (value == null) {
                    System.out.println("Something went wrong! Either a packet got lost or the receiving time has expired. " + key);
                    return null;
                }
                value.receivePacket(cm.buffer, 0, cm.length);
                if (cm.isLast) {
                    if (value != null && value.isComplete()) {
                        value.packet.readBytes(value.buf);
                        ctx.getServerHandler().field_147369_b.func_184102_h().func_152344_a((Runnable)new Runnable() {
                            @Override
                            public void run() {
                                value.packet.executeServer((EntityPlayer)ctx.getServerHandler().field_147369_b);
                            }
                        });
                        PacketReciever.splittedPackets.remove(key);
                    }
                    else {
                        System.out.println("Something went wrong! Either a packet got lost or the receiving time has expired. " + key);
                    }
                }
            }
            catch (final IllegalAccessException e) {
                e.printStackTrace();
            }
            PacketReciever.refreshQueue(true);
        }
        return null;
    }
}
