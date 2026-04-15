// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import forestry.core.fluids.ITankManager;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdClient;
import forestry.core.tiles.ILiquidTankTile;
import javax.annotation.Nullable;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketTankLevelUpdate extends ForestryPacket implements IForestryPacketClient
{
    private final BlockPos pos;
    private final int tankIndex;
    @Nullable
    private final FluidStack contents;
    
    public PacketTankLevelUpdate(final ILiquidTankTile tileEntity, final int tankIndex, @Nullable final FluidStack contents) {
        this.pos = tileEntity.getCoordinates();
        this.tankIndex = tankIndex;
        this.contents = contents;
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.TANK_LEVEL_UPDATE;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        data.func_150787_b(this.tankIndex);
        data.writeFluidStack(this.contents);
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) {
            final BlockPos pos = data.func_179259_c();
            final int tankIndex = data.func_150792_a();
            final FluidStack contents = data.readFluidStack();
            TileUtil.actOnTile((IBlockAccess)player.field_70170_p, pos, ILiquidTankTile.class, tile -> {
                final ITankManager tankManager = tile.getTankManager();
                tankManager.processTankUpdate(tankIndex, contents);
            });
        }
    }
}
