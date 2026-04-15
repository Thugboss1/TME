// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.packet.gui;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.common.gui.container.SubContainer;
import com.creativemd.creativecore.common.gui.mc.ContainerSub;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import com.creativemd.creativecore.common.packet.CreativeCorePacket;

public class GuiUpdatePacket extends CreativeCorePacket
{
    public NBTTagCompound value;
    public boolean isOpening;
    public int layer;
    
    public GuiUpdatePacket() {
    }
    
    public GuiUpdatePacket(final NBTTagCompound value, final boolean isOpening, final int layer) {
        this.value = value;
        this.isOpening = isOpening;
        this.layer = layer;
    }
    
    @Override
    public void writeBytes(final ByteBuf bytes) {
        ByteBufUtils.writeTag(bytes, this.value);
        bytes.writeBoolean(this.isOpening);
        bytes.writeInt(this.layer);
    }
    
    @Override
    public void readBytes(final ByteBuf bytes) {
        this.value = ByteBufUtils.readTag(bytes);
        this.isOpening = bytes.readBoolean();
        this.layer = bytes.readInt();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void executeClient(final EntityPlayer player) {
        if (player.field_71070_bA instanceof ContainerSub) {
            ((ContainerSub)player.field_71070_bA).layers.get(this.layer).receivePacket(this.value);
        }
    }
    
    @Override
    public void executeServer(final EntityPlayer player) {
        if (player.field_71070_bA instanceof ContainerSub) {
            ((ContainerSub)player.field_71070_bA).layers.get(this.layer).receivePacket(this.value);
        }
    }
}
