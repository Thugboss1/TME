// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api;

import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IRecipeHandler;
import mezz.jei.api.gui.IRecipeLayoutDrawable;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import net.minecraft.inventory.Container;
import mezz.jei.api.recipe.IRecipeWrapper;
import mezz.jei.api.recipe.IFocus;
import javax.annotation.Nullable;
import mezz.jei.api.recipe.IRecipeCategory;
import java.util.List;

public interface IRecipeRegistry
{
    List<IRecipeCategory> getRecipeCategories();
    
    List<IRecipeCategory> getRecipeCategories(final List<String> p0);
    
    @Nullable
    IRecipeCategory getRecipeCategory(final String p0);
    
     <V> IFocus<V> createFocus(final IFocus.Mode p0, final V p1);
    
     <V> List<IRecipeCategory> getRecipeCategories(final IFocus<V> p0);
    
     <T extends IRecipeWrapper, V> List<T> getRecipeWrappers(final IRecipeCategory<T> p0, final IFocus<V> p1);
    
     <T extends IRecipeWrapper> List<T> getRecipeWrappers(final IRecipeCategory<T> p0);
    
    @Nullable
    IRecipeWrapper getRecipeWrapper(final Object p0, final String p1);
    
    List<Object> getRecipeCatalysts(final IRecipeCategory p0);
    
    @Nullable
    IRecipeTransferHandler getRecipeTransferHandler(final Container p0, final IRecipeCategory p1);
    
    @Nullable
     <T extends IRecipeWrapper> IRecipeLayoutDrawable createRecipeLayoutDrawable(final IRecipeCategory<T> p0, final T p1, final IFocus<?> p2);
    
    void hideRecipe(final IRecipeWrapper p0, final String p1);
    
    void unhideRecipe(final IRecipeWrapper p0, final String p1);
    
    void hideRecipeCategory(final String p0);
    
    void unhideRecipeCategory(final String p0);
    
    @Deprecated
    void hideRecipe(final IRecipeWrapper p0);
    
    @Deprecated
    void unhideRecipe(final IRecipeWrapper p0);
    
    @Deprecated
    void addRecipe(final IRecipeWrapper p0, final String p1);
    
    @Deprecated
    void removeRecipe(final IRecipeWrapper p0, final String p1);
    
    @Deprecated
    @Nullable
     <T> IRecipeHandler<T> getRecipeHandler(final Class<? extends T> p0);
    
    @Deprecated
    void addSmeltingRecipe(final List<ItemStack> p0, final ItemStack p1);
    
    @Deprecated
    IRecipeWrapper createSmeltingRecipe(final List<ItemStack> p0, final ItemStack p1);
    
    @Deprecated
    IRecipeWrapper createAnvilRecipe(final ItemStack p0, final List<ItemStack> p1, final List<ItemStack> p2);
    
    @Deprecated
    IRecipeWrapper createBrewingRecipe(final List<ItemStack> p0, final ItemStack p1, final ItemStack p2);
    
    @Deprecated
    void addRecipe(final Object p0);
    
    @Deprecated
    void removeRecipe(final Object p0);
    
    @Deprecated
    List<ItemStack> getCraftingItems(final IRecipeCategory p0, @Nullable final IFocus p1);
    
    @Deprecated
    List<ItemStack> getCraftingItems(final IRecipeCategory p0);
}
