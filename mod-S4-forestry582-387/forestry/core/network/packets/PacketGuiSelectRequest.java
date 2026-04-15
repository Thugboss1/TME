// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import net.minecraft.inventory.Container;
import forestry.core.gui.IGuiSelectable;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdServer;
import forestry.core.network.IForestryPacketServer;
import forestry.core.network.ForestryPacket;

public class PacketGuiSelectRequest extends ForestryPacket implements IForestryPacketServer
{
    private final int primaryIndex;
    private final int secondaryIndex;
    
    public PacketGuiSelectRequest(final int primaryIndex, final int secondaryIndex) {
        this.primaryIndex = primaryIndex;
        this.secondaryIndex = secondaryIndex;
    }
    
    @Override
    public PacketIdServer getPacketId() {
        return PacketIdServer.GUI_SELECTION_REQUEST;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_150787_b(this.primaryIndex);
        data.func_150787_b(this.secondaryIndex);
    }
    
    public static class Handler implements IForestryPacketHandlerServer
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayerMP player) {
            final int primary = data.func_150792_a();
            final int secondary = data.func_150792_a();
            final Container container = player.field_71070_bA;
            if (container instanceof IGuiSelectable) {
                final IGuiSelectable guiSelectable = (IGuiSelectable)container;
                guiSelectable.handleSelectionRequest(player, primary, secondary);
            }
        }
    }
}
