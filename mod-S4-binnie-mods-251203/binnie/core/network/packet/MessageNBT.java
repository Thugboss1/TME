// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.network.packet;

import java.io.IOException;
import io.netty.buffer.ByteBuf;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;

public class MessageNBT extends MessageBase
{
    @Nullable
    private NBTTagCompound nbt;
    
    public MessageNBT(final int id) {
        super(id);
    }
    
    public MessageNBT(final int id, final NBTTagCompound nbt) {
        this(id);
        this.setTagCompound(nbt);
    }
    
    public MessageNBT(final MessageBinnie message) {
        super(message);
    }
    
    @Nullable
    public NBTTagCompound getTagCompound() {
        return this.nbt;
    }
    
    void setTagCompound(final NBTTagCompound nbt) {
        this.nbt = nbt;
    }
    
    @Override
    public void writeData(final ByteBuf data) throws IOException {
        this.writeNBTTagCompound(this.nbt, data);
    }
    
    @Override
    public void readData(final ByteBuf data) throws IOException {
        this.nbt = this.readNBTTagCompound(data);
    }
}
