// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.internal;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.net.MainThreaded;
import com.zeitheron.hammercore.net.IPacket;

@MainThreaded
public class PacketSyncMouseStack implements IPacket
{
    ItemStack mouse;
    
    public PacketSyncMouseStack(final ItemStack stack) {
        this.mouse = stack;
    }
    
    public PacketSyncMouseStack() {
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void executeOnClient2(final PacketContext net) {
        Minecraft.func_71410_x().field_71439_g.field_71071_by.func_70437_b(this.mouse.func_77946_l());
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        this.mouse.func_77955_b(nbt);
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        this.mouse = new ItemStack(nbt);
    }
    
    static {
        IPacket.handle(PacketSyncMouseStack.class, PacketSyncMouseStack::new);
    }
}
