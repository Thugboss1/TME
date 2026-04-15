// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.network.packets;

import net.minecraft.entity.player.EntityPlayer;
import forestry.mail.gui.ContainerLetter;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdServer;
import forestry.api.mail.EnumAddressee;
import forestry.core.network.IForestryPacketServer;
import forestry.core.network.ForestryPacket;

public class PacketLetterInfoRequest extends ForestryPacket implements IForestryPacketServer
{
    private final String recipientName;
    private final EnumAddressee addressType;
    
    public PacketLetterInfoRequest(final String recipientName, final EnumAddressee addressType) {
        this.recipientName = recipientName;
        this.addressType = addressType;
    }
    
    @Override
    public PacketIdServer getPacketId() {
        return PacketIdServer.LETTER_INFO_REQUEST;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_180714_a(this.recipientName);
        data.writeEnum(this.addressType, EnumAddressee.values());
    }
    
    public static class Handler implements IForestryPacketHandlerServer
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayerMP player) {
            final String recipientName = data.readString();
            final EnumAddressee addressType = data.readEnum(EnumAddressee.values());
            if (player.field_71070_bA instanceof ContainerLetter) {
                final ContainerLetter containerLetter = (ContainerLetter)player.field_71070_bA;
                containerLetter.handleRequestLetterInfo((EntityPlayer)player, recipientName, addressType);
            }
        }
    }
}
