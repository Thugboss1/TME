// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import java.io.IOException;
import net.minecraft.tileentity.TileEntity;
import forestry.api.climate.IClimateListener;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import forestry.api.climate.ClimateCapabilities;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketIdServer;
import forestry.core.network.PacketBufferForestry;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketServer;
import forestry.core.network.ForestryPacket;

public class PacketClimateListenerUpdateRequest extends ForestryPacket implements IForestryPacketServer
{
    private final BlockPos pos;
    
    public PacketClimateListenerUpdateRequest(final BlockPos pos) {
        this.pos = pos;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
    }
    
    @Override
    public PacketIdServer getPacketId() {
        return PacketIdServer.CLIMATE_LISTENER_UPDATE_REQUEST;
    }
    
    public static class Handler implements IForestryPacketHandlerServer
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayerMP player) throws IOException {
            final BlockPos pos = data.func_179259_c();
            final TileEntity tileEntity = player.field_70170_p.func_175625_s(pos);
            if (tileEntity != null && tileEntity.hasCapability((Capability)ClimateCapabilities.CLIMATE_LISTENER, (EnumFacing)null)) {
                final IClimateListener listener = (IClimateListener)tileEntity.getCapability((Capability)ClimateCapabilities.CLIMATE_LISTENER, (EnumFacing)null);
                if (listener != null) {
                    listener.syncToClient(player);
                }
            }
        }
    }
}
