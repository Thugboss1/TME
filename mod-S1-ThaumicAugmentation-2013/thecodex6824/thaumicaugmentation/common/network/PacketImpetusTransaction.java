// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.common.network;

import java.io.DataOutputStream;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import thecodex6824.thaumicaugmentation.ThaumicAugmentation;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.zip.GZIPInputStream;
import java.io.ByteArrayInputStream;
import io.netty.buffer.ByteBuf;
import java.util.Arrays;
import thecodex6824.thaumicaugmentation.api.util.DimensionalBlockPos;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;

public class PacketImpetusTransaction implements IMessage
{
    public static int maxPathLength;
    private DimensionalBlockPos[] positions;
    
    public PacketImpetusTransaction() {
    }
    
    public PacketImpetusTransaction(final DimensionalBlockPos[] path) {
        this.positions = Arrays.copyOf(path, path.length);
    }
    
    public void fromBytes(final ByteBuf buf) {
        final byte[] buffer = new byte[Math.min(buf.readInt(), PacketImpetusTransaction.maxPathLength * 16)];
        buf.readBytes(buffer);
        try (final DataInputStream stream = new DataInputStream(new GZIPInputStream(new ByteArrayInputStream(buffer)))) {
            this.positions = new DimensionalBlockPos[Math.min(stream.readInt(), PacketImpetusTransaction.maxPathLength)];
            for (int i = 0; i < this.positions.length; ++i) {
                this.positions[i] = new DimensionalBlockPos(stream.readInt(), stream.readInt(), stream.readInt(), stream.readInt());
            }
        }
        catch (final IOException ex) {
            ThaumicAugmentation.getLogger().error("Unable to deserialize PacketImpetusTransaction: " + ex.getMessage());
        }
    }
    
    public void toBytes(final ByteBuf buf) {
        try (final ByteArrayOutputStream stream = new ByteArrayOutputStream(4 + this.positions.length * 4 * 4);
             final DataOutputStream data = new DataOutputStream(new GZIPOutputStream(stream))) {
            data.writeInt(this.positions.length);
            for (final DimensionalBlockPos pos : this.positions) {
                data.writeInt(pos.getPos().func_177958_n());
                data.writeInt(pos.getPos().func_177956_o());
                data.writeInt(pos.getPos().func_177952_p());
                data.writeInt(pos.getDimension());
            }
            data.close();
            final byte[] buffer = stream.toByteArray();
            buf.writeInt(buffer.length);
            buf.writeBytes(buffer);
        }
        catch (final IOException ex) {
            ThaumicAugmentation.getLogger().error("Unable to serialize PacketImpetusTransaction: " + ex.getMessage());
        }
    }
    
    public DimensionalBlockPos[] getPositions() {
        return this.positions;
    }
    
    static {
        PacketImpetusTransaction.maxPathLength = 1024;
    }
}
