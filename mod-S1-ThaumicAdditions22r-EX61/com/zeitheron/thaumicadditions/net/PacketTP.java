// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.net;

import java.util.function.Supplier;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.zeitheron.hammercore.net.internal.PacketTeleportPlayer;
import com.zeitheron.thaumicadditions.utils.ThaumicScheduler;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.thaumicadditions.utils.TP;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.Vec3d;
import com.zeitheron.hammercore.net.IPacket;

public class PacketTP implements IPacket
{
    public Vec3d target;
    
    public void writeToNBT(final NBTTagCompound nbt) {
        IPacket.Helper.setVec3d(nbt, "Target", this.target);
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        this.target = IPacket.Helper.getVec3d(nbt, "Target");
    }
    
    @SideOnly(Side.CLIENT)
    public IPacket executeOnClient(final PacketContext net) {
        if (TP.teleport((EntityPlayer)Minecraft.func_71410_x().field_71439_g, this.target.field_72450_a, this.target.field_72448_b, this.target.field_72449_c) > 100.0) {
            ThaumicScheduler.schedule(15, Minecraft.func_71410_x().field_71438_f::func_72712_a);
        }
        return (IPacket)new PacketTeleportPlayer().withTarget(this.target);
    }
    
    static {
        IPacket.handle((Class)PacketTP.class, (Supplier)PacketTP::new);
    }
}
