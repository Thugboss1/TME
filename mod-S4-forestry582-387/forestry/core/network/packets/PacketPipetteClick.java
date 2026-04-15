// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import forestry.core.gui.IContainerLiquidTanks;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketIdServer;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.IForestryPacketServer;
import forestry.core.network.ForestryPacket;

public class PacketPipetteClick extends ForestryPacket implements IForestryPacketServer
{
    private final int slot;
    
    public PacketPipetteClick(final int slot) {
        this.slot = slot;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_150787_b(this.slot);
    }
    
    @Override
    public PacketIdServer getPacketId() {
        return PacketIdServer.PIPETTE_CLICK;
    }
    
    public static class Handler implements IForestryPacketHandlerServer
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayerMP player) {
            final int slot = data.func_150792_a();
            if (player.field_71070_bA instanceof IContainerLiquidTanks) {
                ((IContainerLiquidTanks)player.field_71070_bA).handlePipetteClick(slot, player);
            }
        }
    }
}
