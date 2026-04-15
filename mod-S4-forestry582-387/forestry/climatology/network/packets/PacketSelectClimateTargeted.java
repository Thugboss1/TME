// 
// Decompiled by Procyon v0.6.0
// 

package forestry.climatology.network.packets;

import forestry.api.climate.IClimateTransformer;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.api.climate.IClimateHousing;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdServer;
import forestry.api.climate.IClimateState;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketServer;
import forestry.core.network.ForestryPacket;

public class PacketSelectClimateTargeted extends ForestryPacket implements IForestryPacketServer
{
    private final BlockPos pos;
    private final IClimateState climateState;
    
    public PacketSelectClimateTargeted(final BlockPos pos, final IClimateState climateState) {
        this.pos = pos;
        this.climateState = climateState;
    }
    
    @Override
    public PacketIdServer getPacketId() {
        return PacketIdServer.SELECT_CLIMATE_TARGETED;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        data.writeClimateState(this.climateState);
    }
    
    public static class Handler implements IForestryPacketHandlerServer
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayerMP player) {
            final BlockPos pos = data.func_179259_c();
            final IClimateState climateState = data.readClimateState();
            final IClimateHousing housing = TileUtil.getTile((IBlockAccess)player.field_70170_p, pos, IClimateHousing.class);
            if (housing != null) {
                final IClimateTransformer transformer = housing.getTransformer();
                transformer.setTarget(climateState);
            }
        }
    }
}
