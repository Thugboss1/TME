// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.farming;

import java.util.Collection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public interface IFarmListener
{
    boolean beforeCropHarvest(final ICrop p0);
    
    void afterCropHarvest(final NonNullList<ItemStack> p0, final ICrop p1);
    
    void hasCollected(final NonNullList<ItemStack> p0, final IFarmLogic p1);
    
    void hasCultivated(final IFarmLogic p0, final BlockPos p1, final FarmDirection p2, final int p3);
    
    void hasScheduledHarvest(final Collection<ICrop> p0, final IFarmLogic p1, final BlockPos p2, final FarmDirection p3, final int p4);
    
    boolean cancelTask(final IFarmLogic p0, final FarmDirection p1);
}
