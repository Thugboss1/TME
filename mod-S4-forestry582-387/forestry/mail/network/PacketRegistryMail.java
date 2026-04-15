// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.network;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.mail.network.packets.PacketPOBoxInfoResponse;
import forestry.mail.network.packets.PacketTraderAddressResponse;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.mail.network.packets.PacketLetterInfoResponse;
import forestry.core.network.PacketIdClient;
import forestry.mail.network.packets.PacketLetterTextSet;
import forestry.mail.network.packets.PacketTraderAddressRequest;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.mail.network.packets.PacketLetterInfoRequest;
import forestry.core.network.PacketIdServer;
import forestry.core.network.IPacketRegistry;

public class PacketRegistryMail implements IPacketRegistry
{
    @Override
    public void registerPacketsServer() {
        PacketIdServer.LETTER_INFO_REQUEST.setPacketHandler(new PacketLetterInfoRequest.Handler());
        PacketIdServer.TRADING_ADDRESS_REQUEST.setPacketHandler(new PacketTraderAddressRequest.Handler());
        PacketIdServer.LETTER_TEXT_SET.setPacketHandler(new PacketLetterTextSet.Handler());
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerPacketsClient() {
        PacketIdClient.LETTER_INFO_RESPONSE.setPacketHandler(new PacketLetterInfoResponse.Handler());
        PacketIdClient.TRADING_ADDRESS_RESPONSE.setPacketHandler(new PacketTraderAddressResponse.Handler());
        PacketIdClient.POBOX_INFO_RESPONSE.setPacketHandler(new PacketPOBoxInfoResponse.Handler());
    }
}
