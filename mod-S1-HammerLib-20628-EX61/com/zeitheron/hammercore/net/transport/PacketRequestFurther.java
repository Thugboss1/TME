// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.transport;

import com.zeitheron.hammercore.net.HCNet;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.net.IPacket;

public class PacketRequestFurther implements IPacket
{
    public String id;
    public boolean state;
    
    public PacketRequestFurther(final String id, final boolean state) {
        this.state = state;
        this.id = id;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74757_a("s", this.state);
        nbt.func_74778_a("i", this.id);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.state = nbt.func_74767_n("s");
        this.id = nbt.func_74779_i("i");
    }
    
    @Override
    public IPacket execute(final Side side, final PacketContext ctx) {
        final TransportSession s = NetTransport.getSession(side, this.id);
        if (s != null) {
            if (this.state) {
                if (!s.pending.isEmpty()) {
                    return new PacketTransport(this.id, s.pending.remove(0));
                }
                s.end(side, ctx);
                return new PacketTransportEnd(this.id);
            }
            else {
                s.end(side, ctx);
            }
        }
        return null;
    }
    
    static {
        HCNet.INSTANCE.handle(PacketRequestFurther.class, () -> new PacketRequestFurther(null, false));
    }
}
