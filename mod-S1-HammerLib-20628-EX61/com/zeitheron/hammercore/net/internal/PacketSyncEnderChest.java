// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.net.internal;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.eventhandler.Event;
import com.zeitheron.hammercore.event.client.EnderInventoryAcceptEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.Minecraft;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.inventory.InventoryEnderChest;
import com.zeitheron.hammercore.net.IPacket;

public class PacketSyncEnderChest implements IPacket
{
    public InventoryEnderChest inventory;
    
    public PacketSyncEnderChest withInventory(final InventoryEnderChest inventory) {
        this.inventory = inventory;
        return this;
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74782_a("Items", (NBTBase)this.inventory.func_70487_g());
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbt) {
        (this.inventory = new InventoryEnderChest()).func_70486_a(nbt.func_150295_c("Items", 10));
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void executeOnClient2(final PacketContext net) {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        if (player != null) {
            player.func_71005_bN().func_70486_a(this.inventory.func_70487_g());
        }
        MinecraftForge.EVENT_BUS.post((Event)new EnderInventoryAcceptEvent(player));
    }
    
    static {
        IPacket.handle(PacketSyncEnderChest.class, PacketSyncEnderChest::new);
    }
}
