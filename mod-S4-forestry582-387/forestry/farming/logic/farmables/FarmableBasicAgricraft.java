// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.farmables;

import forestry.farming.logic.crops.CropBasicAgriCraft;
import forestry.api.farming.ICrop;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;

public class FarmableBasicAgricraft extends FarmableBase
{
    public FarmableBasicAgricraft(final ItemStack germling, final IBlockState plantedState, final IBlockState matureState, final boolean replant) {
        super(germling, plantedState, matureState, replant);
    }
    
    @Override
    public ICrop getCropAt(final World world, final BlockPos pos, final IBlockState blockState) {
        if (blockState != this.matureState) {
            return null;
        }
        return new CropBasicAgriCraft(world, blockState, pos);
    }
}
