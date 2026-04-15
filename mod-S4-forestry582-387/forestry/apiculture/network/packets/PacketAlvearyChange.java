// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.network.packets;

import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.api.multiblock.IMultiblockComponent;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdClient;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketAlvearyChange extends ForestryPacket implements IForestryPacketClient
{
    private final BlockPos controllerPos;
    
    public PacketAlvearyChange(final BlockPos controllerPos) {
        this.controllerPos = controllerPos;
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.ALVERAY_CONTROLLER_CHANGE;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.controllerPos);
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) {
            final BlockPos pos = data.func_179259_c();
            TileUtil.actOnTile((IBlockAccess)player.field_70170_p, pos, IMultiblockComponent.class, tile -> tile.getMultiblockLogic().getController().reassemble());
        }
    }
}
