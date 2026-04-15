// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import java.io.IOException;
import forestry.api.climate.IClimateTransformer;
import forestry.core.network.IStreamable;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.api.climate.IClimateHousing;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdClient;
import forestry.core.climate.ClimateTransformer;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketClimateUpdate extends ForestryPacket implements IForestryPacketClient
{
    private BlockPos pos;
    private ClimateTransformer container;
    
    public PacketClimateUpdate(final BlockPos pos, final ClimateTransformer container) {
        this.pos = pos;
        this.container = container;
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.UPDATE_CLIMATE;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        this.container.writeData(data);
    }
    
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) throws IOException {
            final BlockPos position = data.func_179259_c();
            final IClimateHousing housing = TileUtil.getTile((IBlockAccess)player.field_70170_p, position, IClimateHousing.class);
            if (housing == null) {
                return;
            }
            final IClimateTransformer transformer = housing.getTransformer();
            if (transformer instanceof IStreamable) {
                final IStreamable streamable = (IStreamable)transformer;
                streamable.readData(data);
            }
        }
    }
}
