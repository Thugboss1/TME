// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.farming;

import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public interface IFarmInventory
{
    boolean hasResources(final NonNullList<ItemStack> p0);
    
    void removeResources(final NonNullList<ItemStack> p0);
    
    boolean acceptsAsGermling(final ItemStack p0);
    
    boolean acceptsAsResource(final ItemStack p0);
    
    boolean acceptsAsFertilizer(final ItemStack p0);
    
    IInventory getProductInventory();
    
    IInventory getGermlingsInventory();
    
    IInventory getResourcesInventory();
    
    IInventory getFertilizerInventory();
}
