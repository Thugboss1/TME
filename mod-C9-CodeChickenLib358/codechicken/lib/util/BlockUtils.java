// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.util;

import net.minecraft.util.EnumFacing;
import java.util.LinkedList;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;

public class BlockUtils
{
    public static boolean isEntityInRange(final BlockPos pos, final Entity entity, final int range) {
        return entity.func_70092_e(pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5) <= range;
    }
    
    public static void fireLightUpdate(final World world, final BlockPos position) {
        world.func_175679_n(position);
    }
    
    public static void fireBlockUpdate(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        world.func_184138_a(pos, state, state, 3);
    }
    
    public static void fireBlockUpdate(final TileEntity tileEntity) {
        fireBlockUpdate(tileEntity.func_145831_w(), tileEntity.func_174877_v());
    }
    
    public static List<BlockPos> getAdjacent(final BlockPos pos, final boolean includeVertical) {
        final LinkedList<BlockPos> adjacentPositions = new LinkedList<BlockPos>();
        for (final EnumFacing step : includeVertical ? EnumFacing.field_82609_l : EnumFacing.field_176754_o) {
            adjacentPositions.add(pos.func_177972_a(step));
        }
        return adjacentPositions;
    }
}
