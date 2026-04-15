// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.packet.gui;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.common.gui.ContainerControl;
import com.creativemd.creativecore.common.gui.container.SubContainer;
import com.creativemd.creativecore.common.gui.CoreControl;
import com.creativemd.creativecore.common.gui.mc.ContainerSub;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import com.creativemd.creativecore.common.packet.CreativeCorePacket;

public class ContainerControlUpdatePacket extends CreativeCorePacket
{
    public NBTTagCompound value;
    public String name;
    public int layer;
    
    public ContainerControlUpdatePacket() {
    }
    
    public ContainerControlUpdatePacket(final int layer, final String name, final NBTTagCompound value) {
        this.value = value;
        this.name = name;
        this.layer = layer;
    }
    
    @Override
    public void writeBytes(final ByteBuf bytes) {
        CreativeCorePacket.writeNBT(bytes, this.value);
        bytes.writeBoolean(this.name != null);
        if (this.name != null) {
            CreativeCorePacket.writeString(bytes, this.name);
        }
        bytes.writeInt(this.layer);
    }
    
    @Override
    public void readBytes(final ByteBuf bytes) {
        this.value = ByteBufUtils.readTag(bytes);
        if (bytes.readBoolean()) {
            this.name = CreativeCorePacket.readString(bytes);
        }
        this.layer = bytes.readInt();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void executeClient(final EntityPlayer player) {
        if (player.field_71070_bA instanceof ContainerSub) {
            CoreControl control = ((ContainerSub)player.field_71070_bA).layers.get(this.layer);
            if (this.name != null) {
                control = ((SubContainer)control).get(this.name);
            }
            if (control instanceof ContainerControl) {
                ((ContainerControl)control).receivePacket(this.value);
            }
        }
    }
    
    @Override
    public void executeServer(final EntityPlayer player) {
        if (player.field_71070_bA instanceof ContainerSub) {
            CoreControl control = ((ContainerSub)player.field_71070_bA).layers.get(this.layer);
            if (this.name != null) {
                control = ((SubContainer)control).get(this.name);
            }
            if (control instanceof ContainerControl) {
                ((ContainerControl)control).receivePacket(this.value);
            }
        }
    }
}
