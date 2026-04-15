// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.internal;

import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.HammerCore;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.util.math.Vec3d;
import com.zeitheron.hammercore.net.IPacket;

public class PacketSpawnZap implements IPacket
{
    public int world;
    public Vec3d start;
    public Vec3d end;
    public int color;
    
    @Override
    public void executeOnClient2(final PacketContext net) {
        HammerCore.particleProxy.spawnZap(this.world, this.start, this.end, this.color);
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        Helper.setVec3d(nbt, "s", this.start);
        Helper.setVec3d(nbt, "e", this.end);
        nbt.func_74768_a("dm", this.world);
        nbt.func_74768_a("cl", this.color);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.start = Helper.getVec3d(nbt, "s");
        this.end = Helper.getVec3d(nbt, "e");
        this.world = nbt.func_74762_e("dm");
        this.color = nbt.func_74762_e("cl");
    }
    
    static {
        IPacket.handle(PacketSpawnZap.class, PacketSpawnZap::new);
    }
}
