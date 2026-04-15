// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.net;

import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.ChatAllowedCharacters;
import com.zeitheron.thaumicadditions.inventory.container.ContainerRepairVoid;
import com.zeitheron.hammercore.net.PacketContext;
import net.minecraft.nbt.NBTTagCompound;
import com.zeitheron.hammercore.net.MainThreaded;
import com.zeitheron.hammercore.net.IPacket;

@MainThreaded
public class PacketSetVoidItemName implements IPacket
{
    String name;
    
    public static PacketSetVoidItemName create(final String name) {
        final PacketSetVoidItemName p = new PacketSetVoidItemName();
        p.name = name;
        return p;
    }
    
    public void writeToNBT(final NBTTagCompound nbt) {
        nbt.func_74778_a("s", this.name);
    }
    
    public void readFromNBT(final NBTTagCompound nbt) {
        this.name = nbt.func_74779_i("s");
    }
    
    public void executeOnServer2(final PacketContext net) {
        final EntityPlayerMP player = net.getSender();
        if (player.field_71070_bA instanceof ContainerRepairVoid) {
            final ContainerRepairVoid containerrepair = (ContainerRepairVoid)player.field_71070_bA;
            if (this.name != null && this.name.length() > 0) {
                final String s5 = ChatAllowedCharacters.func_71565_a(this.name);
                if (s5.length() <= 35) {
                    containerrepair.updateItemName(s5);
                }
            }
            else {
                containerrepair.updateItemName("");
            }
        }
    }
}
