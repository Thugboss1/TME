// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.packet.gui;

import com.creativemd.creativecore.common.gui.mc.ContainerSub;
import net.minecraft.entity.player.EntityPlayer;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import com.creativemd.creativecore.common.packet.CreativeCorePacket;

public class GuiNBTPacket extends CreativeCorePacket
{
    public NBTTagCompound value;
    
    public GuiNBTPacket(final NBTTagCompound nbt) {
        this.value = nbt;
    }
    
    public GuiNBTPacket() {
    }
    
    @Override
    public void writeBytes(final ByteBuf buf) {
        CreativeCorePacket.writeNBT(buf, this.value);
    }
    
    @Override
    public void readBytes(final ByteBuf buf) {
        this.value = CreativeCorePacket.readNBT(buf);
    }
    
    @Override
    public void executeClient(final EntityPlayer player) {
        if (player.field_71070_bA instanceof ContainerSub) {
            ((ContainerSub)player.field_71070_bA).gui.getTopLayer().receiveContainerPacket(this.value);
        }
    }
    
    @Override
    public void executeServer(final EntityPlayer player) {
    }
}
