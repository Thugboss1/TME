// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import java.io.IOException;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdClient;
import net.minecraft.tileentity.TileEntity;
import forestry.core.network.IStreamable;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketTileStream extends ForestryPacket implements IForestryPacketClient
{
    private final BlockPos pos;
    private final IStreamable streamable;
    
    public <T extends TileEntity & IStreamable> PacketTileStream(final T streamable) {
        this.pos = streamable.func_174877_v();
        this.streamable = streamable;
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.TILE_FORESTRY_UPDATE;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        this.streamable.writeData(data);
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) throws IOException {
            final BlockPos pos = data.func_179259_c();
            final IStreamable tile = TileUtil.getTile((IBlockAccess)player.field_70170_p, pos, IStreamable.class);
            if (tile != null) {
                tile.readData(data);
            }
        }
    }
}
