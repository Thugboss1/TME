// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.features;

import net.minecraft.item.ItemStack;
import java.util.Set;
import java.util.Collection;
import javax.annotation.Nonnull;

public interface IInscriberRegistry
{
    @Nonnull
    IInscriberRecipeBuilder builder();
    
    @Nonnull
    Collection<IInscriberRecipe> getRecipes();
    
    @Nonnull
    Set<ItemStack> getOptionals();
    
    @Nonnull
    Set<ItemStack> getInputs();
    
    boolean addRecipe(final IInscriberRecipe p0);
    
    boolean removeRecipe(final IInscriberRecipe p0);
}
