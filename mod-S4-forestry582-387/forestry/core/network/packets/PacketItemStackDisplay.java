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
import forestry.core.tiles.IItemStackDisplay;
import forestry.core.tiles.TileForestry;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketItemStackDisplay extends ForestryPacket implements IForestryPacketClient
{
    private final BlockPos pos;
    private final ItemStack itemStack;
    
    public <T extends TileForestry & IItemStackDisplay> PacketItemStackDisplay(final T tile, final ItemStack itemStack) {
        this.pos = tile.func_174877_v();
        this.itemStack = itemStack;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        data.func_150788_a(this.itemStack);
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.ITEMSTACK_DISPLAY;
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) throws IOException {
            final BlockPos pos = data.func_179259_c();
            final ItemStack itemStack = data.func_150791_c();
            TileUtil.actOnTile((IBlockAccess)player.field_70170_p, pos, IItemStackDisplay.class, tile -> tile.handleItemStackForDisplay(itemStack));
        }
    }
}
