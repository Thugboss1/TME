// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.network.packets;

import forestry.mail.gui.GuiMailboxInfo;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdClient;
import forestry.mail.POBoxInfo;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketPOBoxInfoResponse extends ForestryPacket implements IForestryPacketClient
{
    public final POBoxInfo poboxInfo;
    
    public PacketPOBoxInfoResponse(final POBoxInfo info) {
        this.poboxInfo = info;
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.POBOX_INFO_RESPONSE;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.writeInt(this.poboxInfo.playerLetters);
        data.writeInt(this.poboxInfo.tradeLetters);
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) {
            final POBoxInfo poboxInfo = new POBoxInfo(data.readInt(), data.readInt());
            GuiMailboxInfo.instance.setPOBoxInfo(player, poboxInfo);
        }
    }
}
