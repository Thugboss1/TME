// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.fakeplayer;

import net.minecraft.network.play.client.CPacketClientSettings;
import net.minecraft.network.play.client.CPacketTabComplete;
import net.minecraft.network.play.client.CPacketPlayerAbilities;
import net.minecraft.network.play.client.CPacketKeepAlive;
import net.minecraft.network.play.client.CPacketUpdateSign;
import net.minecraft.network.play.client.CPacketConfirmTransaction;
import net.minecraft.network.play.client.CPacketCreativeInventoryAction;
import net.minecraft.network.play.client.CPacketEnchantItem;
import net.minecraft.network.play.client.CPacketClickWindow;
import net.minecraft.network.play.client.CPacketCloseWindow;
import net.minecraft.network.play.client.CPacketClientStatus;
import net.minecraft.network.play.client.CPacketUseEntity;
import net.minecraft.network.play.client.CPacketEntityAction;
import net.minecraft.network.play.client.CPacketAnimation;
import net.minecraft.network.play.client.CPacketChatMessage;
import net.minecraft.network.play.client.CPacketHeldItemChange;
import net.minecraft.network.Packet;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.network.play.client.CPacketSteerBoat;
import net.minecraft.network.play.client.CPacketResourcePackStatus;
import javax.annotation.Nonnull;
import net.minecraft.network.play.client.CPacketSpectate;
import net.minecraft.network.play.client.CPacketCustomPayload;
import net.minecraft.network.play.client.CPacketPlayerTryUseItem;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.network.play.server.SPacketPlayerPosLook;
import java.util.Set;
import net.minecraft.network.play.client.CPacketPlayer;
import net.minecraft.network.play.client.CPacketConfirmTeleport;
import net.minecraft.network.play.client.CPacketVehicleMove;
import net.minecraft.network.play.client.CPacketInput;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.EnumPacketDirection;
import net.minecraft.network.NetHandlerPlayServer;

public class FakeServerHandler extends NetHandlerPlayServer
{
    public FakeServerHandler(final XUFakePlayer playerIn) {
        super(playerIn.field_71133_b, new NetworkManager(EnumPacketDirection.SERVERBOUND), (EntityPlayerMP)playerIn);
    }
    
    public void func_73660_a() {
    }
    
    public void func_147360_c(final String p_147360_1_) {
    }
    
    public void func_147358_a(final CPacketInput packetIn) {
    }
    
    public void func_184338_a(final CPacketVehicleMove packetIn) {
    }
    
    public void func_184339_a(final CPacketConfirmTeleport packetIn) {
    }
    
    public void func_147347_a(final CPacketPlayer packetIn) {
    }
    
    public void func_147364_a(final double x, final double y, final double z, final float yaw, final float pitch) {
    }
    
    public void func_175089_a(final double x, final double y, final double z, final float yaw, final float pitch, final Set<SPacketPlayerPosLook.EnumFlags> relativeSet) {
    }
    
    public void func_147345_a(final CPacketPlayerDigging packetIn) {
    }
    
    public void func_184337_a(final CPacketPlayerTryUseItemOnBlock packetIn) {
    }
    
    public void func_147346_a(final CPacketPlayerTryUseItem packetIn) {
    }
    
    public void func_147349_a(final CPacketCustomPayload packetIn) {
    }
    
    public void func_175088_a(@Nonnull final CPacketSpectate packetIn) {
    }
    
    public void func_175086_a(final CPacketResourcePackStatus packetIn) {
    }
    
    public void func_184340_a(@Nonnull final CPacketSteerBoat packetIn) {
    }
    
    public void func_147231_a(final ITextComponent reason) {
    }
    
    public void func_147359_a(@Nonnull final Packet<?> packetIn) {
    }
    
    public void func_147355_a(final CPacketHeldItemChange packetIn) {
    }
    
    public void func_147354_a(@Nonnull final CPacketChatMessage packetIn) {
    }
    
    public void func_175087_a(final CPacketAnimation packetIn) {
    }
    
    public void func_147357_a(final CPacketEntityAction packetIn) {
    }
    
    public void func_147340_a(final CPacketUseEntity packetIn) {
    }
    
    public void func_147342_a(final CPacketClientStatus packetIn) {
    }
    
    public void func_147356_a(@Nonnull final CPacketCloseWindow packetIn) {
    }
    
    public void func_147351_a(final CPacketClickWindow packetIn) {
    }
    
    public void func_147338_a(final CPacketEnchantItem packetIn) {
    }
    
    public void func_147344_a(@Nonnull final CPacketCreativeInventoryAction packetIn) {
    }
    
    public void func_147339_a(@Nonnull final CPacketConfirmTransaction packetIn) {
    }
    
    public void func_147343_a(final CPacketUpdateSign packetIn) {
    }
    
    public void func_147353_a(final CPacketKeepAlive packetIn) {
    }
    
    public void func_147348_a(final CPacketPlayerAbilities packetIn) {
    }
    
    public void func_147341_a(final CPacketTabComplete packetIn) {
    }
    
    public void func_147352_a(@Nonnull final CPacketClientSettings packetIn) {
    }
}
