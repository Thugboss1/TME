// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.farming;

import java.util.Collection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class DefaultFarmListener implements IFarmListener
{
    @Override
    public boolean beforeCropHarvest(final ICrop crop) {
        return false;
    }
    
    @Override
    public void afterCropHarvest(final NonNullList<ItemStack> harvested, final ICrop crop) {
    }
    
    @Override
    public void hasCollected(final NonNullList<ItemStack> collected, final IFarmLogic logic) {
    }
    
    @Override
    public void hasCultivated(final IFarmLogic logic, final BlockPos pos, final FarmDirection direction, final int extent) {
    }
    
    @Override
    public void hasScheduledHarvest(final Collection<ICrop> harvested, final IFarmLogic logic, final BlockPos pos, final FarmDirection direction, final int extent) {
    }
    
    @Override
    public boolean cancelTask(final IFarmLogic logic, final FarmDirection direction) {
        return false;
    }
}
