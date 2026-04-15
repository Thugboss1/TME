// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.farmables;

import forestry.farming.logic.crops.CropDestroyDouble;
import forestry.api.farming.ICrop;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;

public class FarmableDoubleCrop extends FarmableBase
{
    private final IBlockState topMatureState;
    
    public FarmableDoubleCrop(final ItemStack germling, final IBlockState plantedState, final IBlockState matureState, final IBlockState topMatureState, final boolean replant) {
        super(germling, plantedState, matureState, replant);
        this.topMatureState = topMatureState;
    }
    
    @Override
    public boolean isSaplingAt(final World world, final BlockPos pos, final IBlockState blockState) {
        return blockState.func_177230_c() == this.plantedState.func_177230_c() && blockState != this.topMatureState;
    }
    
    @Override
    public ICrop getCropAt(final World world, final BlockPos pos, final IBlockState blockState) {
        final BlockPos posUp = pos.func_177984_a();
        final IBlockState stateUp = world.func_180495_p(posUp);
        if (blockState != this.matureState || stateUp != this.topMatureState) {
            return null;
        }
        return new CropDestroyDouble(world, blockState, stateUp, pos, this.replant ? this.plantedState : null);
    }
}
