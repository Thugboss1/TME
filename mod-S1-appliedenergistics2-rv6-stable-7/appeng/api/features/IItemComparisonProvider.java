// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.features;

import net.minecraft.item.ItemStack;

public interface IItemComparisonProvider
{
    IItemComparison getComparison(final ItemStack p0);
    
    boolean canHandle(final ItemStack p0);
}
