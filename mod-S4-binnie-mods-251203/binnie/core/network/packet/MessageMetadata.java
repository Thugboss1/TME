// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.network.packet;

import java.io.IOException;
import io.netty.buffer.ByteBuf;
import binnie.core.network.BinnieCorePacketID;
import net.minecraft.util.math.BlockPos;

public class MessageMetadata extends MessageCoordinates
{
    private int meta;
    
    public MessageMetadata(final BlockPos coordinates, final int meta) {
        super(BinnieCorePacketID.TILE_METADATA.ordinal(), coordinates);
        this.meta = meta;
    }
    
    public MessageMetadata(final MessageBinnie message) {
        super(message);
    }
    
    @Override
    public void writeData(final ByteBuf data) throws IOException {
        super.writeData(data);
        data.writeInt(this.meta);
    }
    
    @Override
    public void readData(final ByteBuf data) throws IOException {
        super.readData(data);
        this.meta = data.readInt();
    }
    
    public int getMeta() {
        return this.meta;
    }
}
