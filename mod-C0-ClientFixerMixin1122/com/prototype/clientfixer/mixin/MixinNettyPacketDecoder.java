// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.clientfixer.mixin;

import org.spongepowered.asm.mixin.Overwrite;
import net.minecraft.network.Packet;
import java.io.IOException;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.EnumConnectionState;
import net.minecraft.network.PacketBuffer;
import java.util.List;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.Logger;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.NettyPacketDecoder;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ NettyPacketDecoder.class })
public class MixinNettyPacketDecoder
{
    @Shadow
    @Final
    private EnumPacketDirection field_152499_c;
    @Shadow
    @Final
    private static Logger field_150800_a;
    @Shadow
    @Final
    private static Marker field_150799_b;
    
    @Overwrite
    protected void decode(final ChannelHandlerContext context, final ByteBuf buf, final List<Object> list) throws Exception {
        if (buf.readableBytes() != 0) {
            final boolean dump = buf.readableBytes() > 2097152;
            final PacketBuffer packetbuffer = new PacketBuffer(buf);
            final int i = packetbuffer.func_150792_a();
            final Packet<?> packet = (Packet<?>)((EnumConnectionState)context.channel().attr(NetworkManager.field_150739_c).get()).func_179244_a(this.field_152499_c, i);
            if (packet == null) {
                throw new IOException("Bad packet id " + i);
            }
            packet.func_148837_a(packetbuffer);
            if (packetbuffer.readableBytes() > 0) {
                throw new IOException("Packet " + ((EnumConnectionState)context.channel().attr(NetworkManager.field_150739_c).get()).func_150759_c() + "/" + i + " (" + packet.getClass().getSimpleName() + ") was larger than I expected, found " + packetbuffer.readableBytes() + " bytes extra whilst reading packet " + i);
            }
            list.add(packet);
            if (MixinNettyPacketDecoder.field_150800_a.isDebugEnabled()) {
                MixinNettyPacketDecoder.field_150800_a.debug(MixinNettyPacketDecoder.field_150799_b, " IN: [{}:{}] {}", context.channel().attr(NetworkManager.field_150739_c).get(), (Object)i, (Object)packet.getClass().getName());
            }
        }
    }
}
