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
import forestry.core.network.PacketIdClient;
import forestry.core.network.PacketBufferForestry;
import forestry.api.core.ILocatable;
import forestry.core.network.IStreamableGui;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketGuiUpdate extends ForestryPacket implements IForestryPacketClient
{
    private final BlockPos pos;
    private final IStreamableGui guiDataTile;
    
    public <T extends IStreamableGui & ILocatable> PacketGuiUpdate(final T guiDataTile) {
        this.pos = guiDataTile.getCoordinates();
        this.guiDataTile = guiDataTile;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        this.guiDataTile.writeGuiData(data);
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.GUI_UPDATE;
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) throws IOException {
            final BlockPos pos = data.func_179259_c();
            final IStreamableGui tile = TileUtil.getTile((IBlockAccess)player.field_70170_p, pos, IStreamableGui.class);
            if (tile != null) {
                tile.readGuiData(data);
            }
        }
    }
}
