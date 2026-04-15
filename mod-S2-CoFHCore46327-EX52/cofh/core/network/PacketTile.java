// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.network;

import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;

public class PacketTile extends PacketBase
{
    public static void initialize() {
        PacketHandler.INSTANCE.registerPacket(PacketTile.class);
    }
    
    public PacketTile() {
    }
    
    public PacketTile(final TileEntity tile) {
        this.addInt(tile.func_174877_v().func_177958_n());
        this.addInt(tile.func_174877_v().func_177956_o());
        this.addInt(tile.func_174877_v().func_177952_p());
    }
    
    @Override
    public void handlePacket(final EntityPlayer player, final boolean isServer) {
        final TileEntity tile = player.field_70170_p.func_175625_s(new BlockPos(this.getInt(), this.getInt(), this.getInt()));
        if (!isServer && tile instanceof ITilePacketHandler) {
            ((ITilePacketHandler)tile).handleTilePacket(this);
            final IBlockState state = tile.func_145831_w().func_180495_p(tile.func_174877_v());
            tile.func_145831_w().func_184138_a(tile.func_174877_v(), state, state, 3);
        }
    }
    
    public static PacketTile newPacket(final TileEntity tile) {
        return new PacketTile(tile);
    }
}
