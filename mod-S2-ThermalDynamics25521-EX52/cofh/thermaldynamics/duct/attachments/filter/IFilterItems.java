// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.attachments.filter;

import net.minecraft.item.ItemStack;

public interface IFilterItems
{
    public static final IFilterItems nullFilter = new IFilterItems() {
        @Override
        public boolean matchesFilter(final ItemStack item) {
            return true;
        }
        
        @Override
        public boolean shouldIncRouteItems() {
            return true;
        }
        
        @Override
        public int getMaxStock() {
            return Integer.MAX_VALUE;
        }
    };
    
    boolean matchesFilter(final ItemStack p0);
    
    boolean shouldIncRouteItems();
    
    int getMaxStock();
}
