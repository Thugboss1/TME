// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.network;

import com.brandon3055.brandonscore.utils.LogHelperBC;
import net.minecraft.entity.player.EntityPlayer;
import codechicken.lib.data.MCDataOutput;
import com.brandon3055.brandonscore.registry.ModConfigParser;
import codechicken.lib.packet.PacketCustom;
import net.minecraft.entity.player.EntityPlayerMP;

public class PacketDispatcher
{
    public static final int C_TILE_DATA_MANAGER = 1;
    public static final int C_TILE_MESSAGE = 2;
    public static final int C_SERVER_CONFIG_SYNC = 3;
    public static final int C_NO_CLIP = 4;
    public static final int C_PLAYER_ACCESS = 5;
    public static final int C_PLAYER_ACCESS_UPDATE = 6;
    public static final int C_INDEXED_LOCALIZED_CHAT = 7;
    public static final int S_TILE_MESSAGE = 1;
    public static final int S_PLAYER_ACCESS_BUTTON = 2;
    
    public static void sendConfigToClient(final EntityPlayerMP player) {
        final PacketCustom packet = new PacketCustom((Object)"BCPCChannel", 3);
        ModConfigParser.writeConfigForSync((MCDataOutput)packet);
        packet.sendToPlayer((EntityPlayer)player);
        LogHelperBC.dev((Object)("Sending Config To Client: " + player));
    }
    
    public static void sendNoClip(final EntityPlayerMP player, final boolean enabled) {
        final PacketCustom packet = new PacketCustom((Object)"BCPCChannel", 3);
        packet.writeBoolean(enabled);
        packet.sendToPlayer((EntityPlayer)player);
        LogHelperBC.dev((Object)("Sending NoClip update to player: " + player + " Enabled: " + enabled));
    }
    
    public static void sendOpenPlayerAccessUI(final EntityPlayerMP player, final int windowID) {
        final PacketCustom packet = new PacketCustom((Object)"BCPCChannel", 5);
        packet.writeInt(windowID);
        packet.sendToPlayer((EntityPlayer)player);
    }
    
    public static void sendPlayerAccessUIUpdate(final EntityPlayerMP player, final EntityPlayer target) {
        final PacketCustom packet = new PacketCustom((Object)"BCPCChannel", 6);
        packet.writeString(target.func_70005_c_());
        packet.writePos(target.func_180425_c());
        packet.writeInt(target.field_71093_bK);
        packet.sendToPlayer((EntityPlayer)player);
    }
    
    public static void sendPlayerAccessButton(final int button) {
        final PacketCustom packet = new PacketCustom((Object)"BCPCChannel", 2);
        packet.writeByte(button);
        packet.sendToServer();
    }
    
    public static void sendIndexedLocalizedChat(final EntityPlayerMP player, final String unlocalizedText, final int index) {
        final PacketCustom packet = new PacketCustom((Object)"BCPCChannel", 7);
        packet.writeString(unlocalizedText);
        packet.writeInt(index);
        packet.sendToPlayer((EntityPlayer)player);
    }
}
