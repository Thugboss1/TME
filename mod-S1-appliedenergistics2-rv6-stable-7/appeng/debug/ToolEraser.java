// 
// Decompiled by Procyon v0.6.0
// 

package appeng.debug;

import java.util.Iterator;
import java.util.List;
import net.minecraft.block.state.IBlockState;
import appeng.core.AELog;
import java.util.ArrayList;
import appeng.util.Platform;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import appeng.items.AEBaseItem;

public class ToolEraser extends AEBaseItem
{
    private static final int BLOCK_ERASE_LIMIT = 90000;
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (Platform.isClient()) {
            return EnumActionResult.PASS;
        }
        final IBlockState state = world.func_180495_p(pos);
        List<BlockPos> next = new ArrayList<BlockPos>();
        next.add(pos);
        int blocks = 0;
        while (blocks < 90000 && !next.isEmpty()) {
            final List<BlockPos> c = next;
            next = new ArrayList<BlockPos>();
            for (final BlockPos wc : c) {
                final IBlockState c_state = world.func_180495_p(wc);
                if (state == c_state) {
                    ++blocks;
                    world.func_175698_g(wc);
                    next.add(wc.func_177982_a(1, 0, 0));
                    next.add(wc.func_177982_a(-1, 0, 0));
                    next.add(wc.func_177982_a(0, 1, 0));
                    next.add(wc.func_177982_a(0, -1, 0));
                    next.add(wc.func_177982_a(0, 0, 1));
                    next.add(wc.func_177982_a(0, 0, -1));
                }
            }
        }
        AELog.info("Delete " + blocks + " blocks", new Object[0]);
        return EnumActionResult.SUCCESS;
    }
}
