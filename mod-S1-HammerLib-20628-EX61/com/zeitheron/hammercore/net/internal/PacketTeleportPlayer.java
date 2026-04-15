// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.internal;

import net.minecraft.entity.player.EntityPlayerMP;
import com.zeitheron.hammercore.utils.WorldUtil;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3d;
import com.zeitheron.hammercore.net.MainThreaded;
import com.zeitheron.hammercore.net.IPacket;

@MainThreaded
public class PacketTeleportPlayer implements IPacket
{
    Vec3d target;
    Integer dimension;
    
    public PacketTeleportPlayer withTarget(final Vec3d target) {
        this.target = target;
        return this;
    }
    
    public PacketTeleportPlayer withDimension(final int dimension) {
        this.dimension = dimension;
        return this;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        Helper.setVec3d(nbt, "Target", this.target);
        if (this.dimension != null) {
            nbt.func_74768_a("Dim", (int)this.dimension);
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.target = Helper.getVec3d(nbt, "Target");
        if (nbt.func_150297_b("Dim", 3)) {
            this.dimension = nbt.func_74762_e("Dim");
        }
    }
    
    @Override
    public void executeOnServer2(final PacketContext net) {
        final EntityPlayerMP mp = net.getSender();
        if (mp == null) {
            return;
        }
        WorldUtil.teleportPlayer(mp, (this.dimension != null) ? ((int)this.dimension) : mp.field_70170_p.field_73011_w.getDimension(), this.target.field_72450_a, this.target.field_72448_b, this.target.field_72449_c);
    }
    
    static {
        IPacket.handle(PacketTeleportPlayer.class, PacketTeleportPlayer::new);
    }
}
