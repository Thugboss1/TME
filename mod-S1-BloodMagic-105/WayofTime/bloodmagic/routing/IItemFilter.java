// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.routing;

import net.minecraftforge.items.IItemHandler;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemStack;
import java.util.List;

public interface IItemFilter extends IRoutingFilter
{
    void initializeFilter(final List<ItemStack> p0, final TileEntity p1, final IItemHandler p2, final boolean p3);
    
    ItemStack transferStackThroughOutputFilter(final ItemStack p0);
    
    int transferThroughInputFilter(final IItemFilter p0, final int p1);
    
    boolean doesStackMatchFilter(final ItemStack p0);
    
    boolean doStacksMatch(final ItemStack p0, final ItemStack p1);
}
