// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.incense;

import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import java.util.List;

public class IncenseTranquilityRegistry
{
    public static List<ITranquilityHandler> handlerList;
    
    public static void registerTranquilityHandler(final ITranquilityHandler handler) {
        IncenseTranquilityRegistry.handlerList.add(handler);
    }
    
    public static TranquilityStack getTranquilityOfBlock(final World world, final BlockPos pos, final Block block, final IBlockState state) {
        for (final ITranquilityHandler handler : IncenseTranquilityRegistry.handlerList) {
            final TranquilityStack tranq = handler.getTranquilityOfBlock(world, pos, block, state);
            if (tranq != null) {
                return tranq;
            }
        }
        return null;
    }
    
    static {
        IncenseTranquilityRegistry.handlerList = new ArrayList<ITranquilityHandler>();
    }
}
