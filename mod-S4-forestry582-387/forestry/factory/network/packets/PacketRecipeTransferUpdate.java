// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.network.packets;

import java.io.IOException;
import java.util.Iterator;
import net.minecraft.tileentity.TileEntity;
import forestry.factory.tiles.TileFabricator;
import forestry.factory.tiles.TileCarpenter;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.core.network.IForestryPacketHandlerClient;
import forestry.core.network.IPacketId;
import forestry.core.network.PacketIdClient;
import forestry.core.network.PacketBufferForestry;
import forestry.core.tiles.TileBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketRecipeTransferUpdate extends ForestryPacket implements IForestryPacketClient
{
    private final BlockPos pos;
    private final NonNullList<ItemStack> craftingInventory;
    
    public PacketRecipeTransferUpdate(final TileBase base, final NonNullList<ItemStack> craftingInventory) {
        this.pos = base.func_174877_v();
        this.craftingInventory = craftingInventory;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        data.writeItemStacks(this.craftingInventory);
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.RECIPE_TRANSFER_UPDATE;
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) throws IOException {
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
            }
            else if (tile instanceof TileFabricator) {
                final TileFabricator fabricator = (TileFabricator)tile;
                int index = 0;
                for (final ItemStack stack : craftingInventory) {
                    fabricator.getCraftingInventory().func_70299_a(index, stack);
                    ++index;
                }
            }
        }
    }
}
