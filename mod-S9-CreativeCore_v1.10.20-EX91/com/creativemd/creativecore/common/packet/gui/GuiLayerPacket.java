// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.packet.gui;

import com.creativemd.creativecore.common.gui.container.SubContainer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.common.gui.container.SubGui;
import com.creativemd.creativecore.common.gui.mc.ContainerSub;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.ByteBufUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import com.creativemd.creativecore.common.packet.CreativeCorePacket;

public class GuiLayerPacket extends CreativeCorePacket
{
    public NBTTagCompound nbt;
    public int layer;
    public boolean closed;
    
    public GuiLayerPacket() {
    }
    
    public GuiLayerPacket(final NBTTagCompound nbt, final int layer, final boolean closed) {
        this.nbt = nbt;
        this.layer = layer;
        this.closed = closed;
    }
    
    @Override
    public void writeBytes(final ByteBuf buf) {
        ByteBufUtils.writeTag(buf, this.nbt);
        buf.writeInt(this.layer);
        buf.writeBoolean(this.closed);
    }
    
    @Override
    public void readBytes(final ByteBuf buf) {
        this.nbt = ByteBufUtils.readTag(buf);
        this.layer = buf.readInt();
        this.closed = buf.readBoolean();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void executeClient(final EntityPlayer player) {
        if (player.field_71070_bA instanceof ContainerSub) {
            if (this.closed) {
                ((ContainerSub)player.field_71070_bA).gui.getLayers().get(this.layer).closeLayer(this.nbt, true);
            }
            else {
                ((ContainerSub)player.field_71070_bA).gui.getLayers().get(this.layer).openNewLayer(this.nbt, true);
            }
        }
    }
    
    @Override
    public void executeServer(final EntityPlayer player) {
        if (player.field_71070_bA instanceof ContainerSub) {
            if (this.closed) {
                ((ContainerSub)player.field_71070_bA).layers.get(this.layer).closeLayer(this.nbt, true);
            }
            else {
                ((ContainerSub)player.field_71070_bA).layers.get(this.layer).openNewLayer(this.nbt, true);
            }
        }
    }
}
