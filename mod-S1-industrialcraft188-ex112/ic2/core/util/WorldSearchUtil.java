// 
// Decompiled by Procyon v0.6.0
// 

package ic2.core.util;

import java.util.Iterator;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class WorldSearchUtil
{
    public static void findTileEntities(final World world, final BlockPos center, final int range, final ITileEntityResultHandler handler) {
        final int minX = center.func_177958_n() - range;
        final int minY = center.func_177956_o() - range;
        final int minZ = center.func_177952_p() - range;
        final int maxX = center.func_177958_n() + range;
        final int maxY = center.func_177956_o() + range;
        final int maxZ = center.func_177952_p() + range;
        final int xS = minX >> 4;
        final int zS = minZ >> 4;
        final int xE = maxX >> 4;
        final int zE = maxZ >> 4;
        for (int x = xS; x <= xE; ++x) {
            for (int z = zS; z <= zE; ++z) {
                final Chunk chunk = world.func_72964_e(x, z);
                for (final TileEntity te : chunk.func_177434_r().values()) {
                    final BlockPos pos = te.func_174877_v();
                    if (pos.func_177956_o() >= minY && pos.func_177956_o() <= maxY && pos.func_177958_n() >= minX && pos.func_177958_n() <= maxX && pos.func_177952_p() >= minZ && pos.func_177952_p() <= maxZ && handler.onMatch(te)) {
                        return;
                    }
                }
            }
        }
    }
    
    public interface ITileEntityResultHandler
    {
        boolean onMatch(final TileEntity p0);
    }
}
