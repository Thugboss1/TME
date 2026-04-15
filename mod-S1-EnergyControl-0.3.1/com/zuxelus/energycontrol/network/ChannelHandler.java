// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.network;

import net.minecraft.world.World;
import com.zuxelus.energycontrol.tileentities.TileEntityInfoPanel;
import net.minecraft.item.ItemStack;
import com.zuxelus.zlib.network.PacketTileEntity;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class ChannelHandler
{
    public static void init() {
        NetworkHelper.createChannel("energycontrol");
        NetworkHelper.registerServerToClient((Class<? extends net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler<PacketAlarm, IMessage>>)PacketAlarm.class, PacketAlarm.class, 1);
        NetworkHelper.registerServerToClient((Class<? extends net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler<PacketCard, IMessage>>)PacketCard.class, PacketCard.class, 2);
        NetworkHelper.registerClientToServer((Class<? extends net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler<PacketCard, IMessage>>)PacketCard.class, PacketCard.class, 3);
        NetworkHelper.registerClientToServer((Class<? extends net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler<PacketKeys, IMessage>>)PacketKeys.class, PacketKeys.class, 4);
        NetworkHelper.registerServerToClient((Class<? extends net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler<PacketTileEntity, IMessage>>)PacketTileEntity.class, PacketTileEntity.class, 5);
        NetworkHelper.registerClientToServer((Class<? extends net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler<PacketTileEntity, IMessage>>)PacketTileEntity.class, PacketTileEntity.class, 6);
        NetworkHelper.registerServerToClient((Class<? extends net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler<PacketOreHelper, IMessage>>)PacketOreHelper.class, PacketOreHelper.class, 8);
    }
    
    public static void updateClientCard(final ItemStack card, final TileEntityInfoPanel panel, final int slot) {
        if (card.func_190926_b() || panel == null || slot < 0) {
            return;
        }
        final World world = panel.func_145831_w();
        if (world == null || world.field_72995_K) {
            return;
        }
        NetworkHelper.sendPacketToAllAround(world, panel.func_174877_v(), 64, (IMessage)new PacketCard(card, panel.func_174877_v(), slot));
    }
    
    public static void updateServerCard(final ItemStack card, final TileEntityInfoPanel panel, final int slot) {
        if (card.func_190926_b() || panel == null || slot < 0) {
            return;
        }
        final World world = panel.func_145831_w();
        if (world == null || !world.field_72995_K) {
            return;
        }
        NetworkHelper.network.sendToServer((IMessage)new PacketCard(card, panel.func_174877_v(), slot));
    }
    
    public static void updateSeverKeys(final boolean altPressed) {
        NetworkHelper.network.sendToServer((IMessage)new PacketKeys(altPressed));
    }
}
