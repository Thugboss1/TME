// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.farmables;

import java.util.Collection;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import forestry.api.farming.IFarmableInfo;

public class FarmableInfo implements IFarmableInfo
{
    private final List<ItemStack> germlings;
    private final List<ItemStack> products;
    private final String identifier;
    
    public FarmableInfo(final String identifier) {
        this.germlings = new ArrayList<ItemStack>();
        this.products = new ArrayList<ItemStack>();
        this.identifier = identifier;
    }
    
    @Override
    public String getIdentifier() {
        return this.identifier;
    }
    
    @Override
    public void addGermlings(final Collection<ItemStack> germlings) {
        this.germlings.addAll(germlings);
    }
    
    @Override
    public Collection<ItemStack> getGermlings() {
        return this.germlings;
    }
    
    @Override
    public void addProducts(final Collection<ItemStack> products) {
        this.products.addAll(products);
    }
    
    @Override
    public Collection<ItemStack> getProducts() {
        return this.products;
    }
}
