// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketIdClient;
import net.minecraft.network.PacketBuffer;
import forestry.core.network.PacketBufferForestry;
import forestry.api.core.IErrorLogicSource;
import net.minecraft.tileentity.TileEntity;
import forestry.api.core.IErrorLogic;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketErrorUpdate extends ForestryPacket implements IForestryPacketClient
{
    private final BlockPos pos;
    private final IErrorLogic errorLogic;
    
    public PacketErrorUpdate(final TileEntity tile, final IErrorLogicSource errorLogicSource) {
        this.pos = tile.func_174877_v();
        this.errorLogic = errorLogicSource.getErrorLogic();
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        this.errorLogic.writeData(data);
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.ERROR_UPDATE;
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) {
            final BlockPos pos = data.func_179259_c();
            TileUtil.actOnTile((IBlockAccess)player.field_70170_p, pos, IErrorLogicSource.class, errorSourceTile -> {
                final IErrorLogic errorLogic = errorSourceTile.getErrorLogic();
                errorLogic.readData(data);
            });
        }
    }
}
