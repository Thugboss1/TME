// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.network;

import com.buuz135.industrial.item.infinity.OneThreeFiveHandler;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.ByteBuf;
import java.util.UUID;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class SpecialParticleMessage implements IMessage
{
    public UUID uuid;
    
    public SpecialParticleMessage(final UUID uuid) {
        this.uuid = uuid;
    }
    
    public SpecialParticleMessage() {
    }
    
    public void fromBytes(final ByteBuf buf) {
        final PacketBuffer buffer = new PacketBuffer(buf);
        this.uuid = buffer.func_179253_g();
    }
    
    public void toBytes(final ByteBuf buf) {
        final PacketBuffer buffer = new PacketBuffer(buf);
        buffer.func_179252_a(this.uuid);
    }
    
    public static class Handler implements IMessageHandler<SpecialParticleMessage, IMessage>
    {
        public IMessage onMessage(final SpecialParticleMessage message, final MessageContext ctx) {
            OneThreeFiveHandler.SPECIAL_ENTITIES.put(message.uuid, System.currentTimeMillis());
            return null;
        }
    }
}
