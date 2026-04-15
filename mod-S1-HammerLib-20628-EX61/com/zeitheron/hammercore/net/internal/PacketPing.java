// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.internal;

import com.zeitheron.hammercore.client.HammerCoreClient;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.net.IPacket;

public class PacketPing implements IPacket
{
    public long create;
    
    public PacketPing(final long start) {
        this.create = start;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.create = nbt.func_74763_f("Create");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74772_a("Create", this.create);
    }
    
    @Override
    public void executeOnClient2(final PacketContext ctx) {
        HammerCoreClient.ping = System.currentTimeMillis() - this.create;
    }
    
    @Override
    public void executeOnServer2(final PacketContext ctx) {
        ctx.withReply(this);
    }
    
    static {
        IPacket.handle(PacketPing.class, () -> new PacketPing(0L));
    }
}
