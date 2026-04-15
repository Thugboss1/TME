// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.farming;

import java.util.Collection;
import java.util.Arrays;
import net.minecraft.item.ItemStack;

public interface IFarmableInfo
{
    String getIdentifier();
    
    default void addGermlings(final ItemStack... germlings) {
        this.addGermlings(Arrays.asList(germlings));
    }
    
    void addGermlings(final Collection<ItemStack> p0);
    
    Collection<ItemStack> getGermlings();
    
    default void addProducts(final ItemStack... products) {
        this.addProducts(Arrays.asList(products));
    }
    
    void addProducts(final Collection<ItemStack> p0);
    
    Collection<ItemStack> getProducts();
}
