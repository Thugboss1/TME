// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.tiles;

import net.minecraft.block.state.IBlockState;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import forestry.farming.blocks.BlockFarm;
import net.minecraft.util.EnumFacing;
import forestry.api.farming.FarmDirection;
import forestry.api.farming.IFarmLogic;
import forestry.api.farming.DefaultFarmListener;
import forestry.api.farming.IFarmListener;
import forestry.api.multiblock.IFarmComponent;

public class TileFarmControl extends TileFarm implements IFarmComponent.Listener
{
    private final IFarmListener farmListener;
    
    public TileFarmControl() {
        this.farmListener = new ControlFarmListener(this);
    }
    
    @Override
    public IFarmListener getFarmListener() {
        return this.farmListener;
    }
    
    private static class ControlFarmListener extends DefaultFarmListener
    {
        private final TileFarmControl tile;
        
        public ControlFarmListener(final TileFarmControl tile) {
            this.tile = tile;
        }
        
        @Override
        public boolean cancelTask(final IFarmLogic logic, final FarmDirection direction) {
            for (final EnumFacing facing : new EnumFacing[] { EnumFacing.UP, EnumFacing.DOWN, direction.getFacing() }) {
                final BlockPos pos = this.tile.func_174877_v();
                final World world = this.tile.getWorldObj();
                final IBlockState blockState = world.func_180495_p(pos.func_177972_a(facing));
                if (!(blockState.func_177230_c() instanceof BlockFarm) && world.func_175651_c(pos, facing) > 0) {
                    return true;
                }
            }
            return false;
        }
    }
}
