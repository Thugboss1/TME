// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.network.ccnetwork;

import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.blocks.tileentity.TileDislocatorReceptacle;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.client.Minecraft;
import codechicken.lib.packet.PacketCustom;
import codechicken.lib.packet.ICustomPacketHandler;

public class ClientPacketHandler implements ICustomPacketHandler.IClientPacketHandler
{
    public void handlePacket(final PacketCustom packet, final Minecraft mc, final INetHandlerPlayClient handler) {
        switch (packet.getType()) {
            case 1: {
                final TileEntity tile = mc.field_71441_e.func_175625_s(packet.readPos());
                if (tile instanceof TileDislocatorReceptacle) {
                    ((TileDislocatorReceptacle)tile).setHidden();
                    break;
                }
                break;
            }
        }
    }
}
