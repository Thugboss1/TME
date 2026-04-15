// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.network;

import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdClient;
import forestry.arboriculture.tiles.TileLeaves;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketRipeningUpdate extends ForestryPacket implements IForestryPacketClient
{
    private final BlockPos pos;
    private final int value;
    
    public PacketRipeningUpdate(final TileLeaves leaves) {
        this.pos = leaves.func_174877_v();
        this.value = leaves.getFruitColour();
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.RIPENING_UPDATE;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        data.func_150787_b(this.value);
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) {
            final BlockPos pos = data.func_179259_c();
            final int value = data.func_150792_a();
            TileUtil.actOnTile((IBlockAccess)player.field_70170_p, pos, IRipeningPacketReceiver.class, tile -> tile.fromRipeningPacket(value));
        }
    }
}
