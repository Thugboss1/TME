// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.handler;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.RayTraceResult;
import biomesoplenty.common.block.IBOPBlock;
import net.minecraftforge.event.world.BlockEvent;

public class SilkTouchEventHandler
{
    @SubscribeEvent
    public void onSilkTouched(final BlockEvent.HarvestDropsEvent event) {
        final IBlockState state = event.getState();
        if (state.func_177230_c() instanceof IBOPBlock && event.isSilkTouching()) {
            event.getDrops().clear();
            event.getDrops().add(state.func_177230_c().getPickBlock(state, (RayTraceResult)null, event.getWorld(), event.getPos(), event.getHarvester()));
        }
    }
}
