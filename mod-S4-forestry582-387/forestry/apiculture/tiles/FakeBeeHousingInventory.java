// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.tiles;

import net.minecraft.item.ItemStack;
import forestry.api.apiculture.IBeeHousingInventory;

public class FakeBeeHousingInventory implements IBeeHousingInventory
{
    public static final FakeBeeHousingInventory instance;
    
    private FakeBeeHousingInventory() {
    }
    
    @Override
    public ItemStack getQueen() {
        return ItemStack.field_190927_a;
    }
    
    @Override
    public ItemStack getDrone() {
        return ItemStack.field_190927_a;
    }
    
    @Override
    public void setQueen(final ItemStack itemstack) {
    }
    
    @Override
    public void setDrone(final ItemStack itemstack) {
    }
    
    @Override
    public boolean addProduct(final ItemStack product, final boolean all) {
        return false;
    }
    
    static {
        instance = new FakeBeeHousingInventory();
    }
}
