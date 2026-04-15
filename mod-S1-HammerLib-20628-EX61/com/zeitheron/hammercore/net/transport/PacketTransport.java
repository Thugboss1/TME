// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.transport;

import com.zeitheron.hammercore.net.PacketContext;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.net.IPacket;

public class PacketTransport implements IPacket
{
    public String id;
    public byte[] data;
    
    public PacketTransport(final String id, final byte[] data) {
        this.id = id;
        this.data = data;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.id = nbt.func_74779_i("i");
        if (nbt.func_150297_b("r", 7)) {
            this.data = nbt.func_74770_j("r");
        }
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74778_a("i", this.id);
        if (this.data != null) {
            nbt.func_74773_a("r", this.data);
        }
    }
    
    @Override
    public IPacket execute(final Side side, final PacketContext ctx) {
        final TransportSession s = NetTransport.getSession(side, this.id);
        if (s != null && s.pos != null && this.data != null) {
            s.accept(this.data);
            return new PacketRequestFurther(this.id, true);
        }
        return new PacketRequestFurther(this.id, false);
    }
    
    static {
        IPacket.handle(PacketTransport.class, () -> new PacketTransport(null, null));
    }
}
