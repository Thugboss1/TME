// 
// Decompiled by Procyon v0.6.0
// 

package com.prototype.clientfixer.mixin;

import org.spongepowered.asm.mixin.Overwrite;
import java.util.zip.DataFormatException;
import io.netty.buffer.Unpooled;
import com.prototype.clientfixer.ClientFixer;
import io.netty.handler.codec.DecoderException;
import net.minecraft.network.PacketBuffer;
import java.util.List;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import org.spongepowered.asm.mixin.Final;
import java.util.zip.Inflater;
import org.spongepowered.asm.mixin.Shadow;
import net.minecraft.network.NettyCompressionDecoder;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ NettyCompressionDecoder.class })
public class NettyCompressionDecoderMixin
{
    @Shadow
    private int field_179304_b;
    @Shadow
    @Final
    private Inflater field_179305_a;
    
    @Overwrite
    protected void decode(final ChannelHandlerContext context, final ByteBuf byteBuf, final List<Object> objects) throws DataFormatException, Exception {
        if (byteBuf.readableBytes() != 0) {
            final PacketBuffer packetbuffer = new PacketBuffer(byteBuf);
            final int i = packetbuffer.func_150792_a();
            if (i == 0) {
                objects.add(packetbuffer.readBytes(packetbuffer.readableBytes()));
            }
            else {
                if (i < this.field_179304_b) {
                    throw new DecoderException("Badly compressed packet - size of " + i + " is below server threshold of " + this.field_179304_b);
                }
                if (i > 2097152) {
                    System.out.println("Badly compressed packet - size of " + i + " is larger than protocol maximum of " + 2097152);
                }
                if (i > ClientFixer.max) {
                    throw new DecoderException("Badly compressed packet - size of " + i + " is larger than protocol maximum of " + ClientFixer.max);
                }
                final byte[] bytes = new byte[packetbuffer.readableBytes()];
                packetbuffer.readBytes(bytes);
                this.field_179305_a.setInput(bytes);
                final byte[] abyte1 = new byte[i];
                this.field_179305_a.inflate(abyte1);
                objects.add(Unpooled.wrappedBuffer(abyte1));
                this.field_179305_a.reset();
            }
        }
    }
}
