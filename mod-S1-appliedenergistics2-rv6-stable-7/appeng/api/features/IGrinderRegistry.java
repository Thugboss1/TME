// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.features;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import javax.annotation.Nonnull;

public interface IGrinderRegistry
{
    @Nonnull
    IGrinderRecipeBuilder builder();
    
    @Nonnull
    Collection<IGrinderRecipe> getRecipes();
    
    boolean addRecipe(final IGrinderRecipe p0);
    
    boolean removeRecipe(@Nonnull final IGrinderRecipe p0);
    
    @Nullable
    IGrinderRecipe getRecipeForInput(@Nonnull final ItemStack p0);
    
    void addDustRatio(@Nonnull final String p0, final int p1);
    
    boolean removeDustRatio(@Nonnull final String p0);
}
