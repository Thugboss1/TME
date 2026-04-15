// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.network.packets;

import forestry.api.apiculture.IBeekeepingLogic;
import forestry.api.apiculture.IBeeHousing;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdServer;
import net.minecraft.entity.Entity;
import forestry.core.network.IForestryPacketServer;
import forestry.core.network.ForestryPacket;

public class PacketBeeLogicEntityRequest extends ForestryPacket implements IForestryPacketServer
{
    private final Entity entity;
    
    public PacketBeeLogicEntityRequest(final Entity entity) {
        this.entity = entity;
    }
    
    @Override
    public PacketIdServer getPacketId() {
        return PacketIdServer.BEE_LOGIC_ACTIVE_ENTITY_REQUEST;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.writeEntityById(this.entity);
    }
    
    public static class Handler implements IForestryPacketHandlerServer
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayerMP player) {
            final Entity entity = data.readEntityById(player.field_70170_p);
            if (entity instanceof IBeeHousing) {
                final IBeeHousing beeHousing = (IBeeHousing)entity;
                final IBeekeepingLogic beekeepingLogic = beeHousing.getBeekeepingLogic();
                beekeepingLogic.syncToClient(player);
            }
        }
    }
}
