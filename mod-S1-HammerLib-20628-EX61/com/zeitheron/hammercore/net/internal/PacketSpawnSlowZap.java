// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.internal;

import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.HammerCore;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.util.math.Vec3d;
import com.zeitheron.hammercore.net.IPacket;

public class PacketSpawnSlowZap implements IPacket
{
    public int world;
    public int color;
    public int maxTicks;
    public float ampl;
    public Vec3d start;
    public Vec3d end;
    
    @Override
    public void executeOnClient2(final PacketContext net) {
        HammerCore.particleProxy.spawnSlowZap(this.world, this.start, this.end, this.color, this.maxTicks, this.ampl);
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        Helper.setVec3d(nbt, "s", this.start);
        Helper.setVec3d(nbt, "e", this.end);
        nbt.func_74768_a("dm", this.world);
        nbt.func_74768_a("cl", this.color);
        nbt.func_74768_a("mt", this.maxTicks);
        nbt.func_74776_a("am", this.ampl);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.start = Helper.getVec3d(nbt, "s");
        this.end = Helper.getVec3d(nbt, "e");
        this.world = nbt.func_74762_e("dm");
        this.color = nbt.func_74762_e("cl");
        this.maxTicks = nbt.func_74762_e("mt");
        this.ampl = nbt.func_74760_g("am");
    }
    
    static {
        IPacket.handle(PacketSpawnSlowZap.class, PacketSpawnSlowZap::new);
    }
}
