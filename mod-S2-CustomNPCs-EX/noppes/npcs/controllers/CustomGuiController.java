// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.controllers;

import net.minecraft.nbt.NBTTagList;
import java.io.IOException;
import net.minecraft.nbt.NBTTagString;
import io.netty.buffer.ByteBuf;
import noppes.npcs.api.wrapper.WrapperNpcAPI;
import net.minecraftforge.fml.common.eventhandler.Event;
import noppes.npcs.constants.EnumScriptType;
import noppes.npcs.api.NpcAPI;
import noppes.npcs.api.item.IItemStack;
import noppes.npcs.api.event.CustomGuiEvent;
import noppes.npcs.Server;
import noppes.npcs.constants.EnumPacketClient;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.containers.ContainerCustomGui;
import net.minecraft.world.World;
import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.CustomNpcs;
import net.minecraft.entity.player.EntityPlayerMP;
import noppes.npcs.api.wrapper.gui.CustomGuiWrapper;
import noppes.npcs.api.wrapper.PlayerWrapper;

public class CustomGuiController
{
    public static void openGui(final PlayerWrapper player, final CustomGuiWrapper gui) {
        ((EntityPlayerMP)player.getMCEntity()).openGui((Object)CustomNpcs.instance, EnumGuiType.CustomGui.ordinal(), (World)player.getWorld().getMCWorld(), gui.getSlots().size(), 0, 0);
        ((ContainerCustomGui)((EntityPlayerMP)player.getMCEntity()).field_71070_bA).setGui(gui, (EntityPlayer)player.getMCEntity());
        Server.sendDataDelayed((EntityPlayerMP)player.getMCEntity(), EnumPacketClient.GUI_DATA, 100, gui.toNBT());
    }
    
    public static boolean updateGui(final PlayerWrapper player, final CustomGuiWrapper gui) {
        if (((EntityPlayerMP)player.getMCEntity()).field_71070_bA instanceof ContainerCustomGui) {
            Server.sendData((EntityPlayerMP)player.getMCEntity(), EnumPacketClient.GUI_DATA, gui.toNBT());
            return true;
        }
        return false;
    }
    
    static boolean checkGui(final CustomGuiEvent event) {
        final EntityPlayer player = event.player.getMCEntity();
        return player.field_71070_bA instanceof ContainerCustomGui && ((ContainerCustomGui)player.field_71070_bA).customGui.getID() == event.gui.getID();
    }
    
    public static IItemStack[] getSlotContents(final EntityPlayer player) {
        IItemStack[] slotContents = new IItemStack[0];
        if (player.field_71070_bA instanceof ContainerCustomGui) {
            final ContainerCustomGui container = (ContainerCustomGui)player.field_71070_bA;
            slotContents = new IItemStack[container.guiInventory.func_70302_i_()];
            for (int i = 0; i < container.guiInventory.func_70302_i_(); ++i) {
                slotContents[i] = NpcAPI.Instance().getIItemStack(container.guiInventory.func_70301_a(i));
            }
        }
        return slotContents;
    }
    
    public static void onButton(final CustomGuiEvent.ButtonEvent event) {
        final EntityPlayer player = event.player.getMCEntity();
        if (checkGui(event) && getOpenGui(player).getScriptHandler() != null) {
            getOpenGui(player).getScriptHandler().run(EnumScriptType.CUSTOM_GUI_BUTTON, event);
        }
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onSlotChange(final CustomGuiEvent.SlotEvent event) {
        final EntityPlayer player = event.player.getMCEntity();
        if (checkGui(event) && getOpenGui(player).getScriptHandler() != null) {
            getOpenGui(player).getScriptHandler().run(EnumScriptType.CUSTOM_GUI_SLOT, event);
        }
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onScrollClick(final CustomGuiEvent.ScrollEvent event) {
        final EntityPlayer player = event.player.getMCEntity();
        if (checkGui(event) && getOpenGui(player).getScriptHandler() != null) {
            getOpenGui(player).getScriptHandler().run(EnumScriptType.CUSTOM_GUI_SCROLL, event);
        }
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static void onClose(final CustomGuiEvent.CloseEvent event) {
        final EntityPlayer player = event.player.getMCEntity();
        if (checkGui(event) && getOpenGui(player).getScriptHandler() != null) {
            getOpenGui(player).getScriptHandler().run(EnumScriptType.CUSTOM_GUI_CLOSED, event);
        }
        WrapperNpcAPI.EVENT_BUS.post((Event)event);
    }
    
    public static CustomGuiWrapper getOpenGui(final EntityPlayer player) {
        if (player.field_71070_bA instanceof ContainerCustomGui) {
            return ((ContainerCustomGui)player.field_71070_bA).customGui;
        }
        return null;
    }
    
    public static String[] readScrollSelection(final ByteBuf buffer) {
        try {
            final NBTTagList list = Server.readNBT(buffer).func_150295_c("selection", 8);
            final String[] selection = new String[list.func_74745_c()];
            for (int i = 0; i < list.func_74745_c(); ++i) {
                selection[i] = ((NBTTagString)list.func_179238_g(i)).func_150285_a_();
            }
            return selection;
        }
        catch (final IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
