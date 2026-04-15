// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import net.minecraft.item.ItemStack;
import forestry.core.gui.IContainerSocketed;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdServer;
import forestry.core.network.IForestryPacketServer;
import forestry.core.network.ForestryPacket;

public class PacketSolderingIronClick extends ForestryPacket implements IForestryPacketServer
{
    private final int slot;
    
    public PacketSolderingIronClick(final int slot) {
        this.slot = slot;
    }
    
    @Override
    public PacketIdServer getPacketId() {
        return PacketIdServer.SOLDERING_IRON_CLICK;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_150787_b(this.slot);
    }
    
    public static class Handler implements IForestryPacketHandlerServer
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayerMP player) {
            final int slot = data.func_150792_a();
            if (!(player.field_71070_bA instanceof IContainerSocketed)) {
                return;
            }
            final ItemStack itemstack = player.field_71071_by.func_70445_o();
            ((IContainerSocketed)player.field_71070_bA).handleSolderingIronClickServer(slot, player, itemstack);
        }
    }
}
