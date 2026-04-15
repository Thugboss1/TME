// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.sync.packets;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;
import appeng.client.gui.implementations.GuiInterfaceTerminal;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import appeng.core.sync.network.INetworkInfo;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.OutputStream;
import io.netty.buffer.Unpooled;
import net.minecraft.nbt.CompressedStreamTools;
import java.io.DataInputStream;
import java.util.zip.GZIPInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import appeng.core.sync.AppEngPacket;

public class PacketCompressedNBT extends AppEngPacket
{
    private final NBTTagCompound in;
    private final ByteBuf data;
    private final GZIPOutputStream compressFrame;
    
    public PacketCompressedNBT(final ByteBuf stream) throws IOException {
        this.data = null;
        this.compressFrame = null;
        final GZIPInputStream gzReader = new GZIPInputStream(new InputStream() {
            @Override
            public int read() throws IOException {
                if (stream.readableBytes() <= 0) {
                    return -1;
                }
                return stream.readByte() & 0xFF;
            }
        });
        final DataInputStream inStream = new DataInputStream(gzReader);
        this.in = CompressedStreamTools.func_74794_a(inStream);
        inStream.close();
    }
    
    public PacketCompressedNBT(final NBTTagCompound din) throws IOException {
        (this.data = Unpooled.buffer(2048)).writeInt(this.getPacketID());
        this.in = din;
        this.compressFrame = new GZIPOutputStream(new OutputStream() {
            @Override
            public void write(final int value) throws IOException {
                PacketCompressedNBT.this.data.writeByte(value);
            }
        });
        CompressedStreamTools.func_74800_a(din, (DataOutput)new DataOutputStream(this.compressFrame));
        this.compressFrame.close();
        this.configureWrite(this.data);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void clientPacketData(final INetworkInfo network, final AppEngPacket packet, final EntityPlayer player) {
        final GuiScreen gs = Minecraft.func_71410_x().field_71462_r;
        if (gs instanceof GuiInterfaceTerminal) {
            ((GuiInterfaceTerminal)gs).postUpdate(this.in);
        }
    }
}
