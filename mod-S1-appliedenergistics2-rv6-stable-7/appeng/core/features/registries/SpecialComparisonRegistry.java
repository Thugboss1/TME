// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features.registries;

import java.util.Iterator;
import appeng.api.features.IItemComparison;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import appeng.api.features.IItemComparisonProvider;
import java.util.List;
import appeng.api.features.ISpecialComparisonRegistry;

public class SpecialComparisonRegistry implements ISpecialComparisonRegistry
{
    private final List<IItemComparisonProvider> CompRegistry;
    
    public SpecialComparisonRegistry() {
        this.CompRegistry = new ArrayList<IItemComparisonProvider>();
    }
    
    @Override
    public IItemComparison getSpecialComparison(final ItemStack stack) {
        for (final IItemComparisonProvider i : this.CompRegistry) {
            final IItemComparison comp = i.getComparison(stack);
            if (comp != null) {
                return comp;
            }
        }
        return null;
    }
    
    @Override
    public void addComparisonProvider(final IItemComparisonProvider prov) {
        this.CompRegistry.add(prov);
    }
}
