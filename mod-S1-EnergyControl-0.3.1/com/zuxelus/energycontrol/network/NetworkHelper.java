// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.network;

import com.zuxelus.zlib.network.PacketTileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.inventory.IContainerListener;
import java.util.Iterator;
import java.util.List;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;

public class NetworkHelper
{
    public static SimpleNetworkWrapper network;
    
    public static void createChannel(final String name) {
        NetworkHelper.network = NetworkRegistry.INSTANCE.newSimpleChannel(name);
    }
    
    public static <REQ extends IMessage, REPLY extends IMessage> void registerClientToServer(final Class<? extends IMessageHandler<REQ, REPLY>> handler, final Class<REQ> request, final int id) {
        NetworkHelper.network.registerMessage((Class)handler, (Class)request, id, Side.SERVER);
    }
    
    public static <REQ extends IMessage, REPLY extends IMessage> void registerServerToClient(final Class<? extends IMessageHandler<REQ, REPLY>> handler, final Class<REQ> request, final int id) {
        NetworkHelper.network.registerMessage((Class)handler, (Class)request, id, Side.CLIENT);
    }
    
    public static void sendPacketToAllAround(final World world, final BlockPos pos, final int dist, final IMessage packet) {
        final List<EntityPlayer> players = world.field_73010_i;
        for (final EntityPlayer player : players) {
            if (player instanceof EntityPlayerMP) {
                final double dx = pos.func_177958_n() - player.field_70165_t;
                final double dy = pos.func_177956_o() - player.field_70163_u;
                final double dz = pos.func_177952_p() - player.field_70161_v;
                if (dx * dx + dy * dy + dz * dz >= dist * dist) {
                    continue;
                }
                NetworkHelper.network.sendTo(packet, (EntityPlayerMP)player);
            }
        }
    }
    
    public static void updateClientTileEntity(final IContainerListener crafter, final BlockPos pos, final int type, final int value) {
        if (!(crafter instanceof EntityPlayerMP)) {
            return;
        }
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("type", type);
        tag.func_74768_a("value", value);
        NetworkHelper.network.sendTo((IMessage)new PacketTileEntity(pos, tag), (EntityPlayerMP)crafter);
    }
    
    public static void updateClientTileEntity(final IContainerListener crafter, final BlockPos pos, final int type, final double value) {
        if (!(crafter instanceof EntityPlayerMP)) {
            return;
        }
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("type", type);
        tag.func_74780_a("value", value);
        NetworkHelper.network.sendTo((IMessage)new PacketTileEntity(pos, tag), (EntityPlayerMP)crafter);
    }
    
    public static void updateClientTileEntity(final IContainerListener crafter, final BlockPos pos, final NBTTagCompound tag) {
        if (!(crafter instanceof EntityPlayerMP)) {
            return;
        }
        NetworkHelper.network.sendTo((IMessage)new PacketTileEntity(pos, tag), (EntityPlayerMP)crafter);
    }
    
    public static void updateClientTileEntity(final World world, final BlockPos pos, final NBTTagCompound tag) {
        sendPacketToAllAround(world, pos, 64, (IMessage)new PacketTileEntity(pos, tag));
    }
    
    public static void updateSeverTileEntity(final BlockPos pos, final int type, final String string) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("type", type);
        tag.func_74778_a("string", string);
        NetworkHelper.network.sendToServer((IMessage)new PacketTileEntity(pos, tag));
    }
    
    public static void updateSeverTileEntity(final BlockPos pos, final int type, final int value) {
        final NBTTagCompound tag = new NBTTagCompound();
        tag.func_74768_a("type", type);
        tag.func_74768_a("value", value);
        NetworkHelper.network.sendToServer((IMessage)new PacketTileEntity(pos, tag));
    }
    
    public static void updateSeverTileEntity(final BlockPos pos, final NBTTagCompound tag) {
        NetworkHelper.network.sendToServer((IMessage)new PacketTileEntity(pos, tag));
    }
}
