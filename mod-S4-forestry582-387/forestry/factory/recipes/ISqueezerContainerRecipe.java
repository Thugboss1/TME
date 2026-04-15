// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes;

import javax.annotation.Nullable;
import forestry.api.recipes.ISqueezerRecipe;
import net.minecraft.item.ItemStack;

public interface ISqueezerContainerRecipe
{
    ItemStack getEmptyContainer();
    
    int getProcessingTime();
    
    ItemStack getRemnants();
    
    float getRemnantsChance();
    
    @Nullable
    ISqueezerRecipe getSqueezerRecipe(final ItemStack p0);
}
