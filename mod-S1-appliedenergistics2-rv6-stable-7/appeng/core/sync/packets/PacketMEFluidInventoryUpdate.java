// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import java.nio.BufferOverflowException;
import appeng.core.AELog;
import net.minecraftforge.fml.common.network.internal.FMLProxyPacket;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;
import appeng.fluids.client.gui.GuiFluidTerminal;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import java.io.OutputStream;
import appeng.fluids.util.AEFluidStack;
import io.netty.buffer.Unpooled;
import java.util.zip.GZIPInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.LinkedList;
import java.util.zip.GZIPOutputStream;
import io.netty.buffer.ByteBuf;
import javax.annotation.Nullable;
import appeng.api.storage.data.IAEFluidStack;
import java.util.List;
import appeng.core.sync.AppEngPacket;

public class PacketMEFluidInventoryUpdate extends AppEngPacket
{
    private static final int UNCOMPRESSED_PACKET_BYTE_LIMIT = 16777216;
    private static final int OPERATION_BYTE_LIMIT = 2048;
    private static final int TEMP_BUFFER_SIZE = 1024;
    private static final int STREAM_MASK = 255;
    @Nullable
    private final List<IAEFluidStack> list;
    private final byte ref;
    @Nullable
    private final ByteBuf data;
    @Nullable
    private final GZIPOutputStream compressFrame;
    private int writtenBytes;
    private boolean empty;
    
    public PacketMEFluidInventoryUpdate(final ByteBuf stream) throws IOException {
        this.writtenBytes = 0;
        this.empty = true;
        this.data = null;
        this.compressFrame = null;
        this.list = new LinkedList<IAEFluidStack>();
        this.ref = stream.readByte();
        try (final GZIPInputStream gzReader = new GZIPInputStream(new InputStream() {
            @Override
            public int read() throws IOException {
                if (stream.readableBytes() <= 0) {
                    return -1;
                }
                return stream.readByte() & 0xFF;
            }
        })) {
            final ByteBuf uncompressed = Unpooled.buffer(stream.readableBytes());
            final byte[] tmp = new byte[1024];
            while (gzReader.available() != 0) {
                final int bytes = gzReader.read(tmp);
                if (bytes > 0) {
                    uncompressed.writeBytes(tmp, 0, bytes);
                }
            }
            while (uncompressed.readableBytes() > 0) {
                this.list.add(AEFluidStack.fromPacket(uncompressed));
            }
        }
        this.empty = this.list.isEmpty();
    }
    
    public PacketMEFluidInventoryUpdate() throws IOException {
        this((byte)0);
    }
    
    public PacketMEFluidInventoryUpdate(final byte ref) throws IOException {
        this.writtenBytes = 0;
        this.empty = true;
        this.ref = ref;
        (this.data = Unpooled.buffer(2048)).writeInt(this.getPacketID());
        this.data.writeByte((int)this.ref);
        this.compressFrame = new GZIPOutputStream(new OutputStream() {
            @Override
            public void write(final int value) throws IOException {
                PacketMEFluidInventoryUpdate.this.data.writeByte(value);
            }
        });
        this.list = null;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void clientPacketData(final INetworkInfo network, final AppEngPacket packet, final EntityPlayer player) {
        final GuiScreen gs = Minecraft.func_71410_x().field_71462_r;
        if (gs instanceof GuiFluidTerminal) {
            ((GuiFluidTerminal)gs).postUpdate(this.list);
        }
    }
    
    @Nullable
    @Override
    public FMLProxyPacket getProxy() {
        try {
            this.compressFrame.close();
            this.configureWrite(this.data);
            return super.getProxy();
        }
        catch (final IOException e) {
            AELog.debug(e);
            return null;
        }
    }
    
    public void appendFluid(final IAEFluidStack fs) throws IOException, BufferOverflowException {
        final ByteBuf tmp = Unpooled.buffer(2048);
        fs.writeToPacket(tmp);
        this.compressFrame.flush();
        if (this.writtenBytes + tmp.readableBytes() > 16777216) {
            throw new BufferOverflowException();
        }
        this.writtenBytes += tmp.readableBytes();
        this.compressFrame.write(tmp.array(), 0, tmp.readableBytes());
        this.empty = false;
    }
    
    public int getLength() {
        return this.data.readableBytes();
    }
    
    public boolean isEmpty() {
        return this.empty;
    }
}
