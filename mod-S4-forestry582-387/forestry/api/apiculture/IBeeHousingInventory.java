// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import net.minecraft.item.ItemStack;

public interface IBeeHousingInventory
{
    ItemStack getQueen();
    
    ItemStack getDrone();
    
    void setQueen(final ItemStack p0);
    
    void setDrone(final ItemStack p0);
    
    boolean addProduct(final ItemStack p0, final boolean p1);
}
