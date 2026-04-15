// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import java.io.IOException;
import forestry.api.climate.IClimateListener;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import forestry.api.climate.ClimateCapabilities;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketIdServer;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.entity.Entity;
import forestry.core.network.IForestryPacketServer;
import forestry.core.network.ForestryPacket;

public class PacketClimateListenerUpdateEntityRequest extends ForestryPacket implements IForestryPacketServer
{
    private final Entity entity;
    
    public PacketClimateListenerUpdateEntityRequest(final Entity entity) {
        this.entity = entity;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.writeEntityById(this.entity);
    }
    
    @Override
    public PacketIdServer getPacketId() {
        return PacketIdServer.CLIMATE_LISTENER_UPDATE_REQUEST_ENTITY;
    }
    
    public static class Handler implements IForestryPacketHandlerServer
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayerMP player) throws IOException {
            final Entity entity = data.readEntityById(player.field_70170_p);
            if (entity != null && entity.hasCapability((Capability)ClimateCapabilities.CLIMATE_LISTENER, (EnumFacing)null)) {
                final IClimateListener listener = (IClimateListener)entity.getCapability((Capability)ClimateCapabilities.CLIMATE_LISTENER, (EnumFacing)null);
                if (listener != null) {
                    listener.syncToClient(player);
                }
            }
        }
    }
}
