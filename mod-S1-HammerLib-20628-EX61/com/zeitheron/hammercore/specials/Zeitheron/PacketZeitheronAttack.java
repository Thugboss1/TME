// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.specials.Zeitheron;

import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.net.PacketContext;
import com.zeitheron.hammercore.net.IPacket;

public class PacketZeitheronAttack implements IPacket
{
    public static int lastAttackTime;
    public int time;
    
    public PacketZeitheronAttack setTime(final int time) {
        this.time = time;
        return this;
    }
    
    @Override
    public void executeOnClient2(final PacketContext net) {
        PacketZeitheronAttack.lastAttackTime = this.time;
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
        IPacket.handle(PacketZeitheronAttack.class, PacketZeitheronAttack::new);
    }
}
