// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.network;

import com.brandon3055.brandonscore.client.BCClientEventHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import java.util.HashMap;
import java.util.Iterator;
import io.netty.buffer.ByteBuf;
import java.util.Map;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketTickTime implements IMessage
{
    public Map<Integer, Integer> tickTimes;
    public int overall;
    
    public PacketTickTime() {
    }
    
    public PacketTickTime(final Map<Integer, Integer> dimTimes, final int overall) {
        this.tickTimes = dimTimes;
        this.overall = overall;
    }
    
    public void toBytes(final ByteBuf buf) {
        buf.writeInt(this.overall - Integer.MAX_VALUE);
        buf.writeShort(this.tickTimes.size());
        for (final Integer dim : this.tickTimes.keySet()) {
            buf.writeShort((int)dim);
            buf.writeShort(this.tickTimes.get(dim) - 32767);
        }
    }
    
    public void fromBytes(final ByteBuf buf) {
        this.overall = buf.readInt() + Integer.MAX_VALUE;
        this.tickTimes = new HashMap<Integer, Integer>();
        for (int dimCount = buf.readShort(), i = 0; i < dimCount; ++i) {
            this.tickTimes.put((int)buf.readShort(), buf.readShort() + 32767);
        }
    }
    
    public static class Handler extends MessageHandlerWrapper<PacketTickTime, IMessage>
    {
        @Override
        public IMessage handleMessage(final PacketTickTime message, final MessageContext ctx) {
            if (ctx.side == Side.CLIENT) {
                BCClientEventHandler.handleTickPacket(message);
            }
            return null;
        }
    }
}
