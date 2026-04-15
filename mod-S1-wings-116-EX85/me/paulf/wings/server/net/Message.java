// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.net;

import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public abstract class Message implements IMessage
{
    public final void toBytes(final ByteBuf buf) {
        this.serialize(new PacketBuffer(buf));
    }
    
    public final void fromBytes(final ByteBuf buf) {
        this.deserialize(new PacketBuffer(buf));
    }
    
    protected abstract void serialize(final PacketBuffer p0);
    
    protected abstract void deserialize(final PacketBuffer p0);
    
    protected abstract void process(final MessageContext p0);
}
