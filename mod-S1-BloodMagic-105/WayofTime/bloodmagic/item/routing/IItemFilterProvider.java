// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.routing;

import WayofTime.bloodmagic.routing.IItemFilter;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;

public interface IItemFilterProvider extends IRoutingFilterProvider
{
    IItemFilter getInputItemFilter(final ItemStack p0, final TileEntity p1, final IItemHandler p2);
    
    IItemFilter getOutputItemFilter(final ItemStack p0, final TileEntity p1, final IItemHandler p2);
}
