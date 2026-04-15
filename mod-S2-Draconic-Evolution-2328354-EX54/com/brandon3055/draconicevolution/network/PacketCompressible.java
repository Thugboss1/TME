// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.network;

import java.util.zip.Deflater;
import io.netty.handler.codec.EncoderException;
import io.netty.buffer.Unpooled;
import java.util.zip.Inflater;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public abstract class PacketCompressible implements IMessage
{
    public abstract void writeBytes(final ByteBuf p0);
    
    public abstract void readBytes(final ByteBuf p0);
    
    public void fromBytes(ByteBuf buf) {
        final boolean isCompressed = buf.readBoolean();
        if (!isCompressed) {
            this.readBytes(buf);
            return;
        }
        final Inflater inflater = new Inflater();
        try {
            final int rawSize = buf.readInt();
            final byte[] compressedBytes = new byte[buf.readableBytes()];
            buf.readBytes(compressedBytes);
            buf = Unpooled.buffer();
            inflater.setInput(compressedBytes);
            final byte[] rawBytes = new byte[rawSize];
            inflater.inflate(rawBytes);
            buf.clear();
            buf.writeBytes(rawBytes);
            buf.readerIndex(0);
            this.readBytes(buf);
        }
        catch (final Exception e) {
            e.printStackTrace();
            throw new EncoderException((Throwable)e);
        }
        finally {
            inflater.end();
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        final Deflater deflater = new Deflater();
        try {
            buf.writeBoolean(false);
            this.writeBytes(buf);
            buf.readerIndex(2);
            final int rawSize = buf.readableBytes();
            deflater.setInput(buf.array(), buf.readerIndex(), rawSize);
            deflater.finish();
            final byte[] cBytes = new byte[rawSize];
            final int cSize = deflater.deflate(cBytes);
            if (cSize >= rawSize - 6 || !deflater.finished()) {
                return;
            }
            buf.readerIndex(0);
            final byte packetId = buf.readByte();
            final byte[] out = new byte[cSize];
            System.arraycopy(cBytes, 0, out, 0, out.length);
            buf.clear();
            buf.writeByte((int)packetId);
            buf.writeBoolean(true);
            buf.writeInt(rawSize);
            buf.writeBytes(out);
        }
        catch (final Exception e) {
            throw new EncoderException((Throwable)e);
        }
        finally {
            buf.readerIndex(0);
            deflater.end();
        }
    }
}
