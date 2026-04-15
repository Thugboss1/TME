// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.network;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import com.brandon3055.brandonscore.command.BCUtilCommands;
import net.minecraft.entity.Entity;
import com.brandon3055.brandonscore.lib.TeleportUtils;
import com.brandon3055.brandonscore.inventory.ContainerPlayerAccess;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.util.text.Style;
import net.minecraft.util.text.TextComponentString;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import codechicken.lib.data.MCDataInput;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.blocks.TileBCBase;
import net.minecraft.network.play.INetHandlerPlayServer;
import net.minecraft.entity.player.EntityPlayerMP;
import codechicken.lib.packet.PacketCustom;
import codechicken.lib.packet.ICustomPacketHandler;

public class ServerPacketHandler implements ICustomPacketHandler.IServerPacketHandler
{
    public void handlePacket(final PacketCustom packet, final EntityPlayerMP sender, final INetHandlerPlayServer handler) {
        try {
            if (packet.getType() == 1) {
                final BlockPos pos = packet.readPos();
                final TileEntity tile = sender.field_70170_p.func_175625_s(pos);
                if (tile instanceof TileBCBase && ((TileBCBase)tile).verifyPlayerPermission((EntityPlayer)sender)) {
                    final int id = packet.readByte() & 0xFF;
                    ((TileBCBase)tile).receivePacketFromClient((MCDataInput)packet, sender, id);
                }
            }
        }
        catch (final Throwable e) {
            LogHelperBC.error((Object)("Something went wrong while attempting to read a packet sent from this client: " + sender));
            e.printStackTrace();
        }
        if (packet.getType() == 2) {
            final int button = packet.readByte();
            if (!sender.func_70003_b(3, "bcore_util")) {
                sender.func_145747_a(new TextComponentString("You do not have permission to use that command").func_150255_a(new Style().func_150238_a(TextFormatting.RED)));
                return;
            }
            final ContainerPlayerAccess container = (sender.field_71070_bA instanceof ContainerPlayerAccess) ? ((ContainerPlayerAccess)sender.field_71070_bA) : null;
            if (container == null) {
                return;
            }
            final EntityPlayer other = container.playerAccess;
            switch (button) {
                case 0: {
                    TeleportUtils.teleportEntity((Entity)sender, other.field_71093_bK, other.field_70165_t, other.field_70163_u, other.field_70161_v, other.field_70177_z, other.field_70125_A);
                    break;
                }
                case 1: {
                    if (other instanceof BCUtilCommands.OfflinePlayer) {
                        ((BCUtilCommands.OfflinePlayer)other).tpTo((EntityPlayer)sender);
                        break;
                    }
                    TeleportUtils.teleportEntity((Entity)other, sender.field_71093_bK, sender.field_70165_t, sender.field_70163_u, sender.field_70161_v, sender.field_70177_z, sender.field_70125_A);
                    break;
                }
                case 2: {
                    other.field_71071_by.func_174888_l();
                    break;
                }
            }
        }
    }
}
