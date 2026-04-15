// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.lib.network;

import net.minecraft.network.play.client.CPacketCustomPayload;
import net.minecraft.network.play.client.CPacketClientSettings;
import net.minecraft.network.play.client.CPacketTabComplete;
import net.minecraft.network.play.client.CPacketKeepAlive;
import net.minecraft.network.play.client.CPacketUpdateSign;
import net.minecraft.network.play.client.CPacketConfirmTransaction;
import net.minecraft.network.play.client.CPacketCreativeInventoryAction;
import net.minecraft.network.play.client.CPacketEnchantItem;
import net.minecraft.network.play.client.CPacketClickWindow;
import net.minecraft.network.play.client.CPacketCloseWindow;
import net.minecraft.network.play.client.CPacketClientStatus;
import net.minecraft.network.play.client.CPacketUseEntity;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.CPacketPlayer;
import net.minecraft.network.play.client.CPacketInput;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.NetworkManager;
import net.minecraft.server.MinecraftServer;
import net.minecraft.network.NetHandlerPlayServer;

public class FakeNetHandlerPlayServer extends NetHandlerPlayServer
{
    public FakeNetHandlerPlayServer(final MinecraftServer server, final NetworkManager networkManagerIn, final EntityPlayerMP playerIn) {
        super(server, networkManagerIn, playerIn);
    }
    
    public void func_73660_a() {
    }
    
    public void func_147358_a(final CPacketInput packetIn) {
    }
    
    public void func_147347_a(final CPacketPlayer packetIn) {
    }
    
    public void func_147359_a(final Packet packetIn) {
    }
    
    public void func_147340_a(final CPacketUseEntity packetIn) {
    }
    
    public void func_147342_a(final CPacketClientStatus packetIn) {
    }
    
    public void func_147356_a(final CPacketCloseWindow packetIn) {
    }
    
    public void func_147351_a(final CPacketClickWindow packetIn) {
    }
    
    public void func_147338_a(final CPacketEnchantItem packetIn) {
    }
    
    public void func_147344_a(final CPacketCreativeInventoryAction packetIn) {
    }
    
    public void func_147339_a(final CPacketConfirmTransaction packetIn) {
    }
    
    public void func_147343_a(final CPacketUpdateSign packetIn) {
    }
    
    public void func_147353_a(final CPacketKeepAlive packetIn) {
    }
    
    public void func_147341_a(final CPacketTabComplete packetIn) {
    }
    
    public void func_147352_a(final CPacketClientSettings packetIn) {
    }
    
    public void func_147349_a(final CPacketCustomPayload packetIn) {
    }
}
