// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.network.packet;

import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import net.minecraft.util.math.BlockPos;

public class MessageCoordinates extends MessageBase
{
    private int posX;
    private int posY;
    private int posZ;
    
    public MessageCoordinates(final MessageBinnie message) {
        super(message);
    }
    
    public MessageCoordinates(final int id, final BlockPos coordinates) {
        this(id, coordinates.func_177958_n(), coordinates.func_177956_o(), coordinates.func_177952_p());
    }
    
    public MessageCoordinates(final int id, final int posX, final int posY, final int posZ) {
        super(id);
        this.posX = posX;
        this.posY = posY;
        this.posZ = posZ;
    }
    
    @Override
    public void writeData(final ByteBuf data) throws IOException {
        data.writeInt(this.posX);
        data.writeInt(this.posY);
        data.writeInt(this.posZ);
    }
    
    @Override
    public void readData(final ByteBuf data) throws IOException {
        this.posX = data.readInt();
        this.posY = data.readInt();
        this.posZ = data.readInt();
    }
    
    public BlockPos getCoordinates() {
        return new BlockPos(this.posX, this.posY, this.posZ);
    }
    
    @Nullable
    public TileEntity getTileEntity(final World world) {
        return world.func_175625_s(this.getCoordinates());
    }
}
