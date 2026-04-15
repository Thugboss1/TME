// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.core.network;

import net.minecraft.network.NetHandlerPlayServer;
import net.minecraft.client.network.NetHandlerPlayClient;
import net.minecraft.network.PacketBuffer;
import io.netty.buffer.ByteBuf;
import java.util.UUID;

public class SpecialParticlePacket extends AbstractPacketThreadsafe
{
    public UUID uuid;
    
    public SpecialParticlePacket(final UUID uuid) {
        this.uuid = uuid;
    }
    
    public SpecialParticlePacket() {
    }
    
    public void fromBytes(final ByteBuf buf) {
        final PacketBuffer buffer = new PacketBuffer(buf);
        this.uuid = buffer.func_179253_g();
    }
    
    public void toBytes(final ByteBuf buf) {
        final PacketBuffer buffer = new PacketBuffer(buf);
        buffer.func_179252_a(this.uuid);
    }
    
    @Override
    public void handleClientSafe(final NetHandlerPlayClient netHandler) {
    }
    
    @Override
    public void handleServerSafe(final NetHandlerPlayServer netHandler) {
        throw new UnsupportedOperationException("Serverside only");
    }
}
