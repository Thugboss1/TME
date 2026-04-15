// 
// Decompiled by Procyon v0.6.0
// 

package forestry.mail.network.packets;

import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdClient;
import forestry.mail.tiles.TileTrader;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketTraderAddressResponse extends ForestryPacket implements IForestryPacketClient
{
    private final BlockPos pos;
    private final String addressName;
    
    public PacketTraderAddressResponse(final TileTrader tile, final String addressName) {
        this.pos = tile.func_174877_v();
        this.addressName = addressName;
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.TRADING_ADDRESS_RESPONSE;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        data.func_180714_a(this.addressName);
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) {
            final BlockPos pos = data.func_179259_c();
            final String addressName = data.readString();
            TileUtil.actOnTile((IBlockAccess)player.field_70170_p, pos, TileTrader.class, tile -> tile.handleSetAddressResponse(addressName));
        }
    }
}
