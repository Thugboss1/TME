// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.internal;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.server.management.PlayerChunkMapEntry;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.network.Packet;
import net.minecraft.world.WorldServer;
import net.minecraft.tileentity.TileEntity;

public final class VanillaPacketDispatcher
{
    public static void dispatchTEToNearbyPlayers(final TileEntity tile) {
        final SPacketUpdateTileEntity packet = tile.func_189518_D_();
        if (packet != null && tile.func_145831_w() instanceof WorldServer) {
            final PlayerChunkMapEntry chunk = ((WorldServer)tile.func_145831_w()).func_184164_w().func_187301_b(tile.func_174877_v().func_177958_n() >> 4, tile.func_174877_v().func_177952_p() >> 4);
            if (chunk != null) {
                chunk.func_187267_a((Packet)packet);
            }
        }
    }
    
    public static void dispatchTEToNearbyPlayers(final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile != null) {
            dispatchTEToNearbyPlayers(tile);
        }
    }
    
    public static float pointDistancePlane(final double x1, final double y1, final double x2, final double y2) {
        return (float)Math.hypot(x1 - x2, y1 - y2);
    }
}
