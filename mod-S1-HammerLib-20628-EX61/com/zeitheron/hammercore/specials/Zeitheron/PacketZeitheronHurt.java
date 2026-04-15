// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.specials.Zeitheron;

import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.net.PacketContext;
import com.zeitheron.hammercore.net.IPacket;

public class PacketZeitheronHurt implements IPacket
{
    public static int lastHurtTime;
    public int time;
    
    public PacketZeitheronHurt setTime(final int time) {
        this.time = time;
        return this;
    }
    
    @Override
    public void executeOnClient2(final PacketContext net) {
        PacketZeitheronHurt.lastHurtTime = this.time;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74768_a("i", this.time);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.time = nbt.func_74762_e("i");
    }
    
    static {
        IPacket.handle(PacketZeitheronHurt.class, PacketZeitheronHurt::new);
    }
}
