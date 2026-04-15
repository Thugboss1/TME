// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.network.packets;

import java.io.IOException;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import forestry.factory.tiles.TileFabricator;
import forestry.core.utils.NetworkUtil;
import forestry.factory.tiles.TileCarpenter;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.network.IForestryPacketHandlerServer;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketIdServer;
import forestry.core.network.PacketBufferForestry;
import forestry.core.tiles.TileBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketServer;
import forestry.core.network.ForestryPacket;

public class PacketRecipeTransferRequest extends ForestryPacket implements IForestryPacketServer
{
    private final BlockPos pos;
    private final NonNullList<ItemStack> craftingInventory;
    
    public PacketRecipeTransferRequest(final TileBase base, final NonNullList<ItemStack> craftingInventory) {
        this.pos = base.func_174877_v();
        this.craftingInventory = craftingInventory;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        data.writeItemStacks(this.craftingInventory);
    }
    
    @Override
    public PacketIdServer getPacketId() {
        return PacketIdServer.RECIPE_TRANSFER_REQUEST;
    }
    
    public static class Handler implements IForestryPacketHandlerServer
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayerMP player) throws IOException {
            final BlockPos pos = data.func_179259_c();
            final NonNullList<ItemStack> craftingInventory = data.readItemStacks();
            final TileEntity tile = TileUtil.getTile((IBlockAccess)player.field_70170_p, pos);
            if (tile instanceof TileCarpenter) {
                final TileCarpenter carpenter = (TileCarpenter)tile;
                int index = 0;
                for (final ItemStack stack : craftingInventory) {
                    carpenter.getCraftingInventory().func_70299_a(index, stack);
                    ++index;
                }
                NetworkUtil.sendNetworkPacket(new PacketRecipeTransferUpdate(carpenter, craftingInventory), pos, player.field_70170_p);
            }
            else if (tile instanceof TileFabricator) {
                final TileFabricator fabricator = (TileFabricator)tile;
                int index = 0;
                for (final ItemStack stack : craftingInventory) {
                    fabricator.getCraftingInventory().func_70299_a(index, stack);
                    ++index;
                }
                NetworkUtil.sendNetworkPacket(new PacketRecipeTransferUpdate(fabricator, craftingInventory), pos, player.field_70170_p);
            }
        }
    }
}
