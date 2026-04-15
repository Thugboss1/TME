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
import forestry.core.network.PacketBufferForestry;
import forestry.core.network.PacketIdClient;
import forestry.core.circuits.ISocketable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.util.math.BlockPos;
import forestry.core.network.IForestryPacketClient;
import forestry.core.network.ForestryPacket;

public class PacketSocketUpdate extends ForestryPacket implements IForestryPacketClient
{
    private final BlockPos pos;
    private final NonNullList<ItemStack> itemStacks;
    
    public <T extends TileEntity & ISocketable> PacketSocketUpdate(final T tile) {
        this.pos = tile.func_174877_v();
        this.itemStacks = (NonNullList<ItemStack>)NonNullList.func_191197_a(tile.getSocketCount(), (Object)ItemStack.field_190927_a);
        for (int i = 0; i < tile.getSocketCount(); ++i) {
            this.itemStacks.set(i, (Object)tile.getSocket(i));
        }
    }
    
    @Override
    public PacketIdClient getPacketId() {
        return PacketIdClient.SOCKET_UPDATE;
    }
    
    @Override
    protected void writeData(final PacketBufferForestry data) {
        data.func_179255_a(this.pos);
        data.writeItemStacks(this.itemStacks);
    }
    
    @SideOnly(Side.CLIENT)
    public static class Handler implements IForestryPacketHandlerClient
    {
        @Override
        public void onPacketData(final PacketBufferForestry data, final EntityPlayer player) throws IOException {
            final BlockPos pos = data.func_179259_c();
            final NonNullList<ItemStack> itemStacks = data.readItemStacks();
            TileUtil.actOnTile((IBlockAccess)player.field_70170_p, pos, ISocketable.class, socketable -> {
                for (int i = 0; i < itemStacks.size(); ++i) {
                    socketable.setSocket(i, (ItemStack)itemStacks.get(i));
                }
            });
        }
    }
}
