// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.network.packets;

import forestry.mail.gui.ContainerLetter;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdServer;
import forestry.core.network.IForestryPacketServer;
import forestry.core.network.ForestryPacket;

public class PacketLetterTextSet extends ForestryPacket implements IForestryPacketServer
{
    private final String string;
    
    public PacketLetterTextSet(final String string) {
        this.string = string;
    }
    
    @Override
    public PacketIdServer getPacketId() {
        return PacketIdServer.LETTER_TEXT_SET;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_180714_a(this.string);
    }
    
    public static class Handler implements IForestryPacketHandlerServer
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayerMP player) {
            if (player.field_71070_bA instanceof ContainerLetter) {
                final String string = data.readString();
                ((ContainerLetter)player.field_71070_bA).handleSetText(string);
            }
        }
    }
}
