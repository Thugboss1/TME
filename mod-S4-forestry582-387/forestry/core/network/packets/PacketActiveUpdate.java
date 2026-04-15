// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.network.packets;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.client.multiplayer.WorldClient;
import forestry.api.multiblock.IMultiblockComponent;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdClient;
import forestry.core.tiles.IActivatable;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketActiveUpdate extends ForestryPacket implements IForestryPacketClient
{
    private final BlockPos pos;
    private final boolean active;
    
    public PacketActiveUpdate(final IActivatable tile) {
        this.pos = tile.getCoordinates();
        this.active = tile.isActive();
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.TILE_FORESTRY_ACTIVE;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        data.writeBoolean(this.active);
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) {
            final BlockPos pos = data.func_179259_c();
            final boolean active = data.readBoolean();
            final WorldClient world = Minecraft.func_71410_x().field_71441_e;
            final TileEntity tile = TileUtil.getTile((IBlockAccess)world, pos);
            if (tile instanceof IActivatable) {
                ((IActivatable)tile).setActive(active);
            }
            else if (tile instanceof IMultiblockComponent) {
                final IMultiblockComponent component = (IMultiblockComponent)tile;
                if (component.getMultiblockLogic().isConnected() && component.getMultiblockLogic().getController() instanceof IActivatable) {
                    ((IActivatable)component.getMultiblockLogic().getController()).setActive(active);
                }
            }
        }
    }
}
