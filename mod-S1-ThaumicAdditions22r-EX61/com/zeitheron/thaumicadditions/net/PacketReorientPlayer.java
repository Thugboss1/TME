// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.net;

import java.util.function.Supplier;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zeitheron.thaumicadditions.utils.ThaumicScheduler;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.net.IPacket;

public class PacketReorientPlayer implements IPacket
{
    public float yaw;
    
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74776_a("Yaw", this.yaw);
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        this.yaw = nbt.func_74760_g("Yaw");
    }
    
    @SideOnly(Side.CLIENT)
    public IPacket executeOnClient(final PacketContext net) {
        ThaumicScheduler.schedule(5, () -> Minecraft.func_71410_x().field_71439_g.field_70177_z = this.yaw);
        return null;
    }
    
    static {
        IPacket.handle((Class)PacketReorientPlayer.class, (Supplier)PacketReorientPlayer::new);
    }
}
