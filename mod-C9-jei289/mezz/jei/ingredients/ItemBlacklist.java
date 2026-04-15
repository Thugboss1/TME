// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.ingredients;

import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredientBlacklist;
import mezz.jei.api.IItemBlacklist;

@Deprecated
public class ItemBlacklist implements IItemBlacklist
{
    private final IIngredientBlacklist ingredientBlacklist;
    
    public ItemBlacklist(final IIngredientBlacklist ingredientBlacklist) {
        this.ingredientBlacklist = ingredientBlacklist;
    }
    
    @Override
    public void addItemToBlacklist(final ItemStack itemStack) {
        this.ingredientBlacklist.addIngredientToBlacklist(itemStack);
    }
    
    @Override
    public void removeItemFromBlacklist(final ItemStack itemStack) {
        this.ingredientBlacklist.removeIngredientFromBlacklist(itemStack);
    }
    
    @Override
    public boolean isItemBlacklisted(final ItemStack itemStack) {
        return this.ingredientBlacklist.isIngredientBlacklisted(itemStack);
    }
}
