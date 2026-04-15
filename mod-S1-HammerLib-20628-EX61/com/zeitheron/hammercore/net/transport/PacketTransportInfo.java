// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.transport;

import java.util.List;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.net.IPacket;

public class PacketTransportInfo implements IPacket
{
    public String id;
    public int length;
    public String clas;
    
    public PacketTransportInfo(final String id, final String clas, final int size) {
        this.id = id;
        this.clas = clas;
        this.length = size;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74778_a("i", this.id);
        nbt.func_74778_a("c", this.clas);
        nbt.func_74768_a("l", this.length);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.id = nbt.func_74779_i("i");
        this.clas = nbt.func_74779_i("c");
        this.length = nbt.func_74762_e("l");
    }
    
    @Override
    public IPacket execute(final Side side, final PacketContext ctx) {
        try {
            final Class<? extends ITransportAcceptor> cl = Class.forName(this.clas).asSubclass(ITransportAcceptor.class);
            final ITransportAcceptor it = (ITransportAcceptor)cl.getDeclaredConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            it.setInitialContext(side, ctx);
            new TransportSession(this.id, cl, null, it, this.length);
            return new PacketRequestFurther(this.id, true);
        }
        catch (final Throwable t) {
            return new PacketRequestFurther(this.id, false);
        }
    }
    
    static {
        IPacket.handle(PacketTransportInfo.class, () -> new PacketTransportInfo(null, null, 0));
    }
}
