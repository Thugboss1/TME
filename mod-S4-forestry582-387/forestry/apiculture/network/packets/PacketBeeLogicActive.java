// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.network.packets;

import java.io.IOException;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import net.minecraft.network.PacketBuffer;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdClient;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.apiculture.IBeekeepingLogic;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketBeeLogicActive extends ForestryPacket implements IForestryPacketClient
{
    private final BlockPos tilePos;
    private final IBeekeepingLogic beekeepingLogic;
    
    public PacketBeeLogicActive(final IBeeHousing tile) {
        this.tilePos = tile.getCoordinates();
        this.beekeepingLogic = tile.getBeekeepingLogic();
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.BEE_LOGIC_ACTIVE;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.tilePos);
        this.beekeepingLogic.writeData(data);
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) throws IOException {
            final BlockPos tilePos = data.func_179259_c();
            final IBeeHousing beeHousing = TileUtil.getTile((IBlockAccess)player.field_70170_p, tilePos, IBeeHousing.class);
            if (beeHousing != null) {
                final IBeekeepingLogic beekeepingLogic = beeHousing.getBeekeepingLogic();
                beekeepingLogic.readData(data);
            }
        }
    }
}
