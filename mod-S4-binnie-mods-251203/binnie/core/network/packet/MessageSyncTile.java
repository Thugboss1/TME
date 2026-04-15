// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.network.packet;

import javax.annotation.Nullable;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.io.IOException;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public class MessageSyncTile extends MessageNBT
{
    private int posX;
    private int posY;
    private int posZ;
    
    public MessageSyncTile(final MessageBinnie message) {
        super(message);
    }
    
    public MessageSyncTile(final int id, final TileEntity tile, final NBTTagCompound nbt) {
        super(id, nbt);
        this.posX = tile.func_174877_v().func_177958_n();
        this.posY = tile.func_174877_v().func_177956_o();
        this.posZ = tile.func_174877_v().func_177952_p();
    }
    
    @Override
    public void writeData(final ByteBuf data) throws IOException {
        data.writeInt(this.posX);
        data.writeInt(this.posY);
        data.writeInt(this.posZ);
        super.writeData(data);
    }
    
    @Override
    public void readData(final ByteBuf data) throws IOException {
        this.posX = data.readInt();
        this.posY = data.readInt();
        this.posZ = data.readInt();
        super.readData(data);
    }
    
    @Nullable
    public TileEntity getTarget(final World world) {
        return world.func_175625_s(new BlockPos(this.posX, this.posY, this.posZ));
    }
    
    public int getX() {
        return this.posX;
    }
    
    public int getY() {
        return this.posY;
    }
    
    public int getZ() {
        return this.posZ;
    }
}
