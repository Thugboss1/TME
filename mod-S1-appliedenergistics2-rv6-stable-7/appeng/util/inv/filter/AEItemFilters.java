// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util.inv.filter;

import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;

public class AEItemFilters
{
    public static final IAEItemFilter INSERT_ONLY;
    public static final IAEItemFilter EXTRACT_ONLY;
    
    private AEItemFilters() {
    }
    
    static {
        INSERT_ONLY = new InsertOnlyFilter();
        EXTRACT_ONLY = new ExtractOnlyFilter();
    }
    
    private static class InsertOnlyFilter implements IAEItemFilter
    {
        @Override
        public boolean allowExtract(final IItemHandler inv, final int slot, final int amount) {
            return false;
        }
        
        @Override
        public boolean allowInsert(final IItemHandler inv, final int slot, final ItemStack stack) {
            return true;
        }
    }
    
    private static class ExtractOnlyFilter implements IAEItemFilter
    {
        @Override
        public boolean allowExtract(final IItemHandler inv, final int slot, final int amount) {
            return true;
        }
        
        @Override
        public boolean allowInsert(final IItemHandler inv, final int slot, final ItemStack stack) {
            return false;
        }
    }
}
