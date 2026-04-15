// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.network.packets;

import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdClient;
import forestry.apiculture.tiles.TileCandle;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketCandleUpdate extends ForestryPacket implements IForestryPacketClient
{
    private final BlockPos pos;
    private final int colour;
    private final boolean lit;
    
    public PacketCandleUpdate(final TileCandle tileCandle) {
        this.pos = tileCandle.func_174877_v();
        this.colour = tileCandle.getColour();
        this.lit = tileCandle.isLit();
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.CANDLE_UPDATE;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        data.writeInt(this.colour);
        data.writeBoolean(this.lit);
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) {
            final BlockPos pos = data.func_179259_c();
            final int colour = data.readInt();
            final boolean lit = data.readBoolean();
            TileUtil.actOnTile((IBlockAccess)player.field_70170_p, pos, TileCandle.class, tile -> tile.onPacketUpdate(colour, lit));
        }
    }
}
