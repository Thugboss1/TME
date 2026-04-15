// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.network;

import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;

public class PacketTileInfo extends PacketBase
{
    public static void initialize() {
        PacketHandler.INSTANCE.registerPacket(PacketTileInfo.class);
    }
    
    public PacketTileInfo() {
    }
    
    public PacketTileInfo(final TileEntity tile) {
        this.addInt(tile.func_174877_v().func_177958_n());
        this.addInt(tile.func_174877_v().func_177956_o());
        this.addInt(tile.func_174877_v().func_177952_p());
    }
    
    @Override
    public void handleClientSide(final EntityPlayer player) {
        this.handlePacket(player, false);
    }
    
    @Override
    public void handleServerSide(final EntityPlayer player) {
        this.handlePacket(player, true);
    }
    
    @Override
    public void handlePacket(final EntityPlayer player, final boolean isServer) {
        final TileEntity tile = player.field_70170_p.func_175625_s(new BlockPos(this.getInt(), this.getInt(), this.getInt()));
        if (tile instanceof ITileInfoPacketHandler) {
            ((ITileInfoPacketHandler)tile).handleTileInfoPacket(this, isServer, player);
        }
    }
    
    public static PacketTileInfo newPacket(final TileEntity tile) {
        return new PacketTileInfo(tile);
    }
}
