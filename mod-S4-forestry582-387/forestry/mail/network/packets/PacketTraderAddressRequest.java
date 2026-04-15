// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.network.packets;

import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdServer;
import forestry.mail.tiles.TileTrader;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketServer;
import forestry.core.network.ForestryPacket;

public class PacketTraderAddressRequest extends ForestryPacket implements IForestryPacketServer
{
    private final BlockPos pos;
    private final String addressName;
    
    public PacketTraderAddressRequest(final TileTrader tile, final String addressName) {
        this.pos = tile.func_174877_v();
        this.addressName = addressName;
    }
    
    @Override
    public PacketIdServer getPacketId() {
        return PacketIdServer.TRADING_ADDRESS_REQUEST;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        data.func_180714_a(this.addressName);
    }
    
    public static class Handler implements IForestryPacketHandlerServer
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayerMP player) {
            final BlockPos pos = data.func_179259_c();
            final String addressName = data.readString();
            TileUtil.actOnTile((IBlockAccess)player.field_70170_p, pos, TileTrader.class, tile -> tile.handleSetAddressRequest(addressName));
        }
    }
}
