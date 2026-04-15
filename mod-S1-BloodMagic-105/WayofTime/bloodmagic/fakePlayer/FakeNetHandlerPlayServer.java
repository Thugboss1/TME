// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.fakePlayer;

import net.minecraft.network.play.client.CPacketResourcePackStatus;
import net.minecraft.network.play.client.CPacketSpectate;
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
import net.minecraft.network.play.client.CPacketPlayerDigging;
import net.minecraft.network.play.client.CPacketPlayer;
import net.minecraft.network.play.client.CPacketInput;
import net.minecraft.network.play.client.CPacketCustomPayload;
import net.minecraft.network.play.client.CPacketSteerBoat;
import net.minecraft.network.play.client.CPacketPlayerTryUseItem;
import net.minecraft.network.play.client.CPacketPlayerTryUseItemOnBlock;
import net.minecraft.network.play.server.SPacketPlayerPosLook;
import java.util.Set;
import net.minecraft.network.play.client.CPacketConfirmTeleport;
import net.minecraft.network.play.client.CPacketVehicleMove;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.EnumPacketDirection;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.NetHandlerPlayServer;

public class FakeNetHandlerPlayServer extends NetHandlerPlayServer
{
    public FakeNetHandlerPlayServer(final EntityPlayerMP p_i1530_3_) {
        super(FMLCommonHandler.instance().getMinecraftServerInstance(), new NetworkManager(EnumPacketDirection.CLIENTBOUND), p_i1530_3_);
    }
    
    public NetworkManager func_147362_b() {
        return null;
    }
    
    public void func_73660_a() {
    }
    
    public void func_194028_b(final ITextComponent textComponent) {
    }
    
    public void func_184338_a(final CPacketVehicleMove packetIn) {
    }
    
    public void func_184339_a(final CPacketConfirmTeleport packetIn) {
    }
    
    public void func_175089_a(final double x, final double y, final double z, final float yaw, final float pitch, final Set<SPacketPlayerPosLook.EnumFlags> relativeSet) {
    }
    
    public void func_184337_a(final CPacketPlayerTryUseItemOnBlock packetIn) {
    }
    
    public void func_147346_a(final CPacketPlayerTryUseItem packetIn) {
    }
    
    public void func_184340_a(final CPacketSteerBoat packetIn) {
    }
    
    public void func_147349_a(final CPacketCustomPayload packetIn) {
    }
    
    public void func_147358_a(final CPacketInput p_147358_1_) {
    }
    
    public void func_147347_a(final CPacketPlayer p_147347_1_) {
    }
    
    public void func_147364_a(final double p_147364_1_, final double p_147364_3_, final double p_147364_5_, final float p_147364_7_, final float p_147364_8_) {
    }
    
    public void func_147345_a(final CPacketPlayerDigging p_147345_1_) {
    }
    
    public void func_147231_a(final ITextComponent p_147231_1_) {
    }
    
    public void func_147359_a(final Packet<?> p_147359_1_) {
    }
    
    public void func_147355_a(final CPacketHeldItemChange p_147355_1_) {
    }
    
    public void func_147354_a(final CPacketChatMessage p_147354_1_) {
    }
    
    public void func_175087_a(final CPacketAnimation packetIn) {
    }
    
    public void func_147357_a(final CPacketEntityAction p_147357_1_) {
    }
    
    public void func_147340_a(final CPacketUseEntity p_147340_1_) {
    }
    
    public void func_147342_a(final CPacketClientStatus p_147342_1_) {
    }
    
    public void func_147356_a(final CPacketCloseWindow p_147356_1_) {
    }
    
    public void func_147351_a(final CPacketClickWindow p_147351_1_) {
    }
    
    public void func_147338_a(final CPacketEnchantItem p_147338_1_) {
    }
    
    public void func_147344_a(final CPacketCreativeInventoryAction p_147344_1_) {
    }
    
    public void func_147339_a(final CPacketConfirmTransaction p_147339_1_) {
    }
    
    public void func_147343_a(final CPacketUpdateSign p_147343_1_) {
    }
    
    public void func_147353_a(final CPacketKeepAlive p_147353_1_) {
    }
    
    public void func_147348_a(final CPacketPlayerAbilities p_147348_1_) {
    }
    
    public void func_147341_a(final CPacketTabComplete p_147341_1_) {
    }
    
    public void func_147352_a(final CPacketClientSettings p_147352_1_) {
    }
    
    public void func_175088_a(final CPacketSpectate packetIn) {
    }
    
    public void func_175086_a(final CPacketResourcePackStatus packetIn) {
    }
}
