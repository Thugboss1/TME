// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.packet.gui;

import net.minecraft.inventory.Container;
import com.creativemd.creativecore.common.gui.mc.ContainerSub;
import com.creativemd.creativecore.common.packet.PacketHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.common.gui.container.SubContainer;
import com.creativemd.creativecore.common.gui.container.SubGui;
import com.creativemd.creativecore.common.gui.opener.CustomGuiHandler;
import com.creativemd.creativecore.common.gui.mc.GuiContainerSub;
import net.minecraftforge.fml.common.FMLCommonHandler;
import com.creativemd.creativecore.common.gui.opener.GuiHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import io.netty.buffer.ByteBuf;
import net.minecraft.nbt.NBTTagCompound;
import com.creativemd.creativecore.common.packet.CreativeCorePacket;

public class OpenGuiPacket extends CreativeCorePacket
{
    public String name;
    public NBTTagCompound nbt;
    
    public OpenGuiPacket() {
    }
    
    public OpenGuiPacket(final String name, final NBTTagCompound nbt) {
        this.name = name;
        this.nbt = nbt;
    }
    
    @Override
    public void writeBytes(final ByteBuf buf) {
        CreativeCorePacket.writeString(buf, this.name);
        CreativeCorePacket.writeNBT(buf, this.nbt);
    }
    
    @Override
    public void readBytes(final ByteBuf buf) {
        this.name = CreativeCorePacket.readString(buf);
        this.nbt = CreativeCorePacket.readNBT(buf);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void executeClient(final EntityPlayer player) {
        if (!Minecraft.func_71410_x().func_71356_B() && Minecraft.func_71410_x().func_147104_D() == null) {
            return;
        }
        final CustomGuiHandler handler = GuiHandler.getHandler(this.name);
        if (handler != null) {
            final SubGui gui = handler.getGui(player, this.nbt);
            final SubContainer container = handler.getContainer(player, this.nbt);
            if (gui != null && container != null) {
                FMLCommonHandler.instance().showGuiScreen((Object)new GuiContainerSub(player, gui, container));
            }
        }
    }
    
    @Override
    public void executeServer(final EntityPlayer player) {
        PacketHandler.sendPacketToPlayer(this, (EntityPlayerMP)player);
        final CustomGuiHandler handler = GuiHandler.getHandler(this.name);
        if (handler != null) {
            final SubContainer container = handler.getContainer(player, this.nbt);
            if (container != null) {
                CreativeCorePacket.openContainerOnServer((EntityPlayerMP)player, new ContainerSub(player, container));
            }
        }
    }
}
