// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.gui.opener;

import com.creativemd.creativecore.common.gui.mc.GuiContainerSub;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.creativemd.creativecore.common.packet.CreativeCorePacket;
import com.creativemd.creativecore.common.packet.PacketHandler;
import com.creativemd.creativecore.common.packet.gui.OpenGuiPacket;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import com.creativemd.creativecore.CreativeCore;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import java.util.HashMap;
import com.creativemd.creativecore.common.gui.mc.ContainerSub;
import java.util.ArrayList;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class GuiHandler implements IGuiHandler
{
    public static ArrayList<ContainerSub> openContainers;
    private static HashMap<String, CustomGuiHandler> guihandlers;
    
    public static void registerGuiHandler(final String id, final CustomGuiHandler handler) {
        GuiHandler.guihandlers.put(id, handler);
    }
    
    public static CustomGuiHandler getHandler(final String id) {
        return GuiHandler.guihandlers.get(id);
    }
    
    public static void openGuiItem(final EntityPlayer player, final World world) {
        if (!world.field_72995_K) {
            ((EntityPlayerMP)player).openGui((Object)CreativeCore.instance, 1, world, (int)player.field_70165_t, (int)player.field_70163_u, (int)player.field_70161_v);
        }
    }
    
    public static void openGui(final EntityPlayer player, final World world, final BlockPos pos) {
        if (!world.field_72995_K) {
            ((EntityPlayerMP)player).openGui((Object)CreativeCore.instance, 0, world, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p());
        }
    }
    
    public static void openGui(final String id, final NBTTagCompound nbt, final EntityPlayer player) {
        if (player.func_130014_f_().field_72995_K) {
            openGui(id, nbt);
        }
        else {
            final OpenGuiPacket packet = new OpenGuiPacket(id, nbt);
            PacketHandler.sendPacketToPlayer(packet, (EntityPlayerMP)player);
            packet.executeServer(player);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public static void openGui(final String id, final NBTTagCompound nbt) {
        final OpenGuiPacket packet = new OpenGuiPacket(id, nbt);
        PacketHandler.sendPacketToServer(packet);
    }
    
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        switch (ID) {
            case 0: {
                final BlockPos pos = new BlockPos(x, y, z);
                final IBlockState state = world.func_180495_p(pos);
                if (state.func_177230_c() instanceof IGuiCreator) {
                    final ContainerSub container = new ContainerSub(player, ((IGuiCreator)state.func_177230_c()).getContainer(player, null, world, pos, state));
                    container.coord = pos;
                    GuiHandler.openContainers.add(container);
                    return container;
                }
            }
            case 1: {
                ItemStack stack = player.func_184614_ca();
                if (stack == null || !(stack.func_77973_b() instanceof IGuiCreator)) {
                    stack = player.func_184592_cb();
                }
                if (stack != null && stack.func_77973_b() instanceof IGuiCreator) {
                    return new ContainerSub(player, ((IGuiCreator)stack.func_77973_b()).getContainer(player, stack, null, null, null));
                }
                break;
            }
        }
        return null;
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        switch (ID) {
            case 0: {
                final BlockPos pos = new BlockPos(x, y, z);
                final IBlockState state = world.func_180495_p(pos);
                if (state.func_177230_c() instanceof IGuiCreator) {
                    return new GuiContainerSub(player, ((IGuiCreator)state.func_177230_c()).getGui(player, null, world, pos, state), ((IGuiCreator)state.func_177230_c()).getContainer(player, null, world, pos, state));
                }
            }
            case 1: {
                ItemStack stack = player.func_184614_ca();
                if (stack == null || !(stack.func_77973_b() instanceof IGuiCreator)) {
                    stack = player.func_184592_cb();
                }
                if (stack != null && stack.func_77973_b() instanceof IGuiCreator) {
                    return new GuiContainerSub(player, ((IGuiCreator)stack.func_77973_b()).getGui(player, stack, null, null, null), ((IGuiCreator)stack.func_77973_b()).getContainer(player, stack, null, null, null));
                }
                break;
            }
        }
        return null;
    }
    
    static {
        GuiHandler.openContainers = new ArrayList<ContainerSub>();
        GuiHandler.guihandlers = new HashMap<String, CustomGuiHandler>();
    }
}
