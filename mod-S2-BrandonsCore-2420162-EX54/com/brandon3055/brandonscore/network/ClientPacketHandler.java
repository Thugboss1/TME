// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.network;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.command.ICommandSender;
import com.brandon3055.brandonscore.lib.ChatHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.brandonscore.client.gui.GuiPlayerAccess;
import com.brandon3055.brandonscore.handlers.BCEventHandler;
import com.brandon3055.brandonscore.registry.ModConfigParser;
import com.brandon3055.brandonscore.blocks.TileBCBase;
import codechicken.lib.data.MCDataInput;
import com.brandon3055.brandonscore.lib.datamanager.IDataManagerProvider;
import net.minecraft.network.play.INetHandlerPlayClient;
import net.minecraft.client.Minecraft;
import codechicken.lib.packet.PacketCustom;
import codechicken.lib.packet.ICustomPacketHandler;

public class ClientPacketHandler implements ICustomPacketHandler.IClientPacketHandler
{
    public void handlePacket(final PacketCustom packet, final Minecraft mc, final INetHandlerPlayClient handler) {
        switch (packet.getType()) {
            case 1: {
                final BlockPos pos = packet.readPos();
                final TileEntity tile = Minecraft.func_71410_x().field_71441_e.func_175625_s(pos);
                if (tile instanceof IDataManagerProvider) {
                    ((IDataManagerProvider)tile).getDataManager().receiveSyncData((MCDataInput)packet);
                    break;
                }
                break;
            }
            case 2: {
                final BlockPos pos = packet.readPos();
                final TileEntity tile = Minecraft.func_71410_x().field_71441_e.func_175625_s(pos);
                if (tile instanceof TileBCBase) {
                    final int id = packet.readByte() & 0xFF;
                    ((TileBCBase)tile).receivePacketFromServer((MCDataInput)packet, id);
                    break;
                }
                break;
            }
            case 3: {
                ModConfigParser.readConfigForSync((MCDataInput)packet);
                break;
            }
            case 4: {
                final boolean enable = packet.readBoolean();
                if (enable) {
                    BCEventHandler.noClipPlayers.add(mc.field_71439_g.func_70005_c_());
                    break;
                }
                BCEventHandler.noClipPlayers.add(mc.field_71439_g.func_70005_c_());
                break;
            }
            case 5: {
                final int windowID = packet.readInt();
                final GuiPlayerAccess guiPlayerAccess = new GuiPlayerAccess((EntityPlayer)mc.field_71439_g);
                mc.func_147108_a((GuiScreen)guiPlayerAccess);
                mc.field_71439_g.field_71070_bA.field_75152_c = windowID;
                break;
            }
            case 6: {
                final GuiPlayerAccess gui = (mc.field_71462_r instanceof GuiPlayerAccess) ? mc.field_71462_r : null;
                if (gui != null) {
                    gui.name = packet.readString();
                    gui.pos = packet.readPos();
                    gui.dimension = packet.readInt();
                    break;
                }
                break;
            }
            case 7: {
                ChatHelper.indexedMsg((ICommandSender)mc.field_71439_g, I18n.func_135052_a(packet.readString(), new Object[0]), packet.readInt());
                break;
            }
        }
    }
}
