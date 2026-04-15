// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.features;

import net.minecraft.item.ItemStack;

public interface ISpecialComparisonRegistry
{
    IItemComparison getSpecialComparison(final ItemStack p0);
    
    void addComparisonProvider(final IItemComparisonProvider p0);
}
