// 
// Decompiled by Procyon v0.6.0
// 

package appeng.recipes.handlers;

import appeng.api.exceptions.MissingIngredientException;
import appeng.api.exceptions.RegistrationException;
import net.minecraft.item.ItemStack;
import appeng.recipes.RecipeHandler;

public interface IWebsiteSerializer
{
    String getPattern(final RecipeHandler p0);
    
    boolean canCraft(final ItemStack p0) throws RegistrationException, MissingIngredientException;
}
