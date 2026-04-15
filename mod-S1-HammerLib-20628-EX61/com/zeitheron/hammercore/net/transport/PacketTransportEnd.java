// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.transport;

import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.relauncher.Side;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.net.IPacket;

public class PacketTransportEnd implements IPacket
{
    public String id;
    
    public PacketTransportEnd(final String id) {
        this.id = id;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74778_a("i", this.id);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.id = nbt.func_74779_i("i");
    }
    
    @Override
    public void executeOnServer2(final PacketContext net) {
        final TransportSession s = NetTransport.getSession(Side.SERVER, this.id);
        if (s != null) {
            s.end(Side.SERVER, net);
        }
    }
    
    @Override
    public void executeOnClient2(final PacketContext net) {
        final TransportSession s = NetTransport.getSession(Side.CLIENT, this.id);
        if (s != null) {
            s.end(Side.CLIENT, net);
        }
    }
    
    @Override
    public boolean executeOnMainThread() {
        final Side effectiveSide = FMLCommonHandler.instance().getEffectiveSide();
        final TransportSession s = NetTransport.getSession(effectiveSide, this.id);
        return super.executeOnMainThread() || (s != null && s.acceptori != null && s.acceptori.executeOnMainThread());
    }
    
    static {
        IPacket.handle(PacketTransportEnd.class, () -> new PacketTransportEnd(null));
    }
}
