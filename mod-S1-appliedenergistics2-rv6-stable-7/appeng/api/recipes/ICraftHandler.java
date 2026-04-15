// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.recipes;

import appeng.api.exceptions.MissingIngredientException;
import appeng.api.exceptions.RegistrationException;
import appeng.api.exceptions.RecipeException;
import java.util.List;

@Deprecated
public interface ICraftHandler
{
    void setup(final List<List<IIngredient>> p0, final List<List<IIngredient>> p1) throws RecipeException;
    
    void register() throws RegistrationException, MissingIngredientException;
}
