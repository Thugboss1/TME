// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes;

import net.minecraft.item.ItemStack;
import forestry.api.recipes.IMoistenerRecipe;

public class MoistenerRecipe implements IMoistenerRecipe
{
    private final int timePerItem;
    private final ItemStack resource;
    private final ItemStack product;
    
    public MoistenerRecipe(final ItemStack resource, final ItemStack product, final int timePerItem) {
        this.timePerItem = timePerItem;
        this.resource = resource;
        this.product = product;
    }
    
    @Override
    public int getTimePerItem() {
        return this.timePerItem;
    }
    
    @Override
    public ItemStack getResource() {
        return this.resource;
    }
    
    @Override
    public ItemStack getProduct() {
        return this.product;
    }
}
